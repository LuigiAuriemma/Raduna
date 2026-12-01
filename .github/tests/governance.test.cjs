const {test} = require('node:test');
const assert = require('node:assert/strict');
const fs = require('node:fs');
const path = require('node:path');
const AsyncFunction = Object.getPrototypeOf(async function () {}).constructor;
const workflows = path.join(__dirname, '../workflows');

function scripts(name) {
  const lines = fs.readFileSync(path.join(workflows, name), 'utf8').split(/\r?\n/);
  const blocks = [];
  for (let i = 0; i < lines.length; i++) {
    if (lines[i].trim() !== 'script: |') continue;
    const indent = lines[i].search(/\S/);
    const block = [];
    for (let j = i + 1; j < lines.length; j++) {
      if (lines[j].trim() && lines[j].search(/\S/) <= indent) break;
      block.push(lines[j].slice(indent + 2));
    }
    blocks.push(block.join('\n'));
  }
  return blocks;
}

test('all embedded JavaScript compiles', () => {
  for (const file of fs.readdirSync(workflows).filter(f => f.endsWith('.yml'))) {
    for (const block of scripts(file)) new AsyncFunction(block);
  }
});

async function governance(options = {}) {
  const errors = [];
  const pr = {
    number: 21, state: 'open', draft: false, body: '',
    user: {login: 'author', type: 'User'},
    base: {ref: 'main'},
    head: {sha: 'current', ref: 'Database', repo: {full_name: 'team/Raduna'}},
    ...options.pr,
  };
  if (options.branch) pr.head.ref = options.branch;
  const reviews = options.reviews ?? [{
    user: {login: 'reviewer', type: 'User'}, state: 'APPROVED', commit_id: 'current',
  }];
  const github = {
    rest: {
      pulls: {get: async () => ({data: pr}), listFiles: 'files', listReviews: 'reviews'},
      issues: {listComments: 'comments', get: async () => {
        if (!options.issue) throw Error('Manual PR must not require an Issue');
        return {data: options.issue};
      }},
      repos: {getCollaboratorPermissionLevel: async ({username}) => ({data: {
        permission: options.permissions?.[username] ?? 'write',
      }})},
      actions: {
        listWorkflowRunsForRepo: async () => ({data: {workflow_runs: options.runs ?? []}}),
        getWorkflowRun: async () => ({data: options.testerRun}),
      },
    },
    paginate: async method => {
      if (method === 'files') return [{filename: 'src/db/database.sql'}, {filename: 'docs/rad/RAD.pdf'}];
      if (method === 'reviews') return reviews;
      if (method === 'comments') return options.comments ?? [];
      throw Error('Unexpected API');
    },
  };
  await new AsyncFunction('github', 'context', 'core', scripts('governance.yml')[0])(
    github, {repo: {owner: 'team', repo: 'Raduna'}, payload: {pull_request: {number: 21}}},
    {setFailed: message => errors.push(message), notice() {}, warning() {}},
  );
  return errors.join('\n');
}

test('manual SQL and PDF PR passes without agent metadata or reports', async () => {
  assert.equal(await governance(), '');
});
test('optional Issue reference does not force manual work into agent workflow', async () => {
  assert.equal(await governance({pr: {body: 'Closes #12'}}), '');
});
for (const state of ['CHANGES_REQUESTED', 'COMMENTED', 'DISMISSED']) {
  test(`manual ${state} is not approval`, async () => {
    assert.match(await governance({reviews: [{user: {login: 'reviewer'}, state, commit_id: 'current'}]}), /APPROVED/);
  });
}
test('manual PR still requires review', async () => {
  assert.match(await governance({reviews: []}), /APPROVED/);
});
test('old commit approval is insufficient', async () => {
  assert.match(await governance({reviews: [{user: {login: 'reviewer'}, state: 'APPROVED', commit_id: 'old'}]}), /APPROVED/);
});
test('author cannot approve own PR', async () => {
  assert.match(await governance({reviews: [{user: {login: 'author'}, state: 'APPROVED', commit_id: 'current'}]}), /APPROVED/);
});
test('bot cannot replace human reviewer', async () => {
  assert.match(await governance({reviews: [{user: {login: 'robot', type: 'Bot'}, state: 'APPROVED', commit_id: 'current'}]}), /APPROVED/);
});
for (const username of ['author', 'reviewer']) {
  test(`${username} requires Write`, async () => {
    assert.notEqual(await governance({permissions: {[username]: 'read'}}), '');
  });
}
test('draft PR cannot pass', async () => {
  assert.match(await governance({pr: {draft: true}}), /Ready for review/);
});
test('reserved agent branch cannot claim manual mode through PR text', async () => {
  assert.match(await governance({branch: 'agent/issue-12-implementazione', pr: {body: 'Modalita manuale'}}), /Manca il report del Tester/);
});
test('bot PR remains automated after branch rename', async () => {
  assert.match(await governance({pr: {user: {login: 'github-actions[bot]', type: 'Bot'}}}), /Manca il report del Tester/);
});

function automatedOptions() {
  return {
    branch: 'agent/issue-12-implementazione',
    pr: {body: 'Closes #12\nAutorizzante: @assigned\nResponsabili assegnati: assigned'},
    issue: {state: 'open', assignees: [{login: 'assigned'}]},
    comments: [
      {user: {login: 'github-actions[bot]'}, body: '## Tester indipendente — PR #21\nCommit dopo il test: current\nRisultato dei test automatici (exit code): 0\nRun Tester: 123'},
      {user: {login: 'github-actions[bot]'}, body: '## Revisione AI — PR #21\nCommit esaminato: current\nESITO_REVISIONE: PASS'},
    ],
    runs: [{name: 'Revisore', head_sha: 'current', status: 'completed', conclusion: 'success'}],
    testerRun: {name: 'Tester indipendente', conclusion: 'success', head_branch: 'agent/issue-12-implementazione'},
  };
}
test('complete automated workflow passes with independent human approval', async () => {
  assert.equal(await governance(automatedOptions()), '');
});
test('assigned TM cannot act as independent reviewer of agent PR', async () => {
  assert.match(await governance({...automatedOptions(), reviews: [{user: {login: 'assigned'}, state: 'APPROVED', commit_id: 'current'}]}), /non assegnato/);
});
test('failed Tester run remains blocking despite success text in report', async () => {
  const options = automatedOptions();
  options.testerRun.conclusion = 'failure';
  assert.match(await governance(options), /run del Tester/);
});
test('old Reviewer run cannot validate current commit', async () => {
  const options = automatedOptions();
  options.runs[0].head_sha = 'old';
  assert.match(await governance(options), /Manca una run Revisore/);
});

async function authorization(file, options = {}) {
  const source = scripts(file)[0];
  const start = source.indexOf('const events=');
  const end = source.indexOf(file === 'implementa.yml' ? "core.setOutput('approver_login'" : "core.notice('Correzione entro", start);
  assert.ok(start >= 0 && end > start);
  const errors = [];
  const event = {event: 'labeled', label: {name: 'fase:implementazione'},
    actor: {login: 'assigned'}, created_at: '2026-12-01T12:00:00Z', ...options.event};
  const github = {
    rest: {issues: {listEvents: 'events'}, repos: {
      getCollaboratorPermissionLevel: async () => ({data: {permission: options.permission ?? 'write'}}),
    }},
    paginate: async () => options.events ?? [event],
  };
  const check = new AsyncFunction('github', 'context', 'core', 'issue', 'plan', 'assignedMembers', 'n', 'issueNumber', 'approver', source.slice(start, end) + '\nreturn true;');
  const result = await check(github, {repo: {}, actor: 'assigned'}, {setFailed: e => errors.push(e)},
    {labels: options.labels ?? [{name: 'fase:implementazione'}]},
    {created_at: '2026-12-01T11:00:00Z', updated_at: options.updatedAt ?? '2026-12-01T11:00:00Z'},
    new Set(['assigned']), 12, 12, options.approver ?? 'assigned');
  return {result, errors};
}

for (const file of ['implementa.yml', 'correzione.yml']) {
  test(`${file}: valid label event authorizes without comment`, async () => {
    assert.equal((await authorization(file)).result, true);
  });
  const cases = {
    'missing label': {labels: []},
    'missing event': {events: []},
    'removed label': {event: {event: 'unlabeled'}},
    'unassigned actor': {event: {actor: {login: 'outsider'}}},
    'label before updated plan': {updatedAt: '2026-12-01T13:00:00Z'},
    'read-only approver': {permission: 'read'},
  };
  for (const [name, options] of Object.entries(cases)) {
    test(`${file}: rejects ${name}`, async () => {
      assert.equal((await authorization(file, options)).errors.length, 1);
    });
  }
}
test('correction preserves frozen approver', async () => {
  assert.equal((await authorization('correzione.yml', {approver: 'other'})).errors.length, 1);
});

# Postmortem: task-mxij4bv0-5b4e134e

Status: failed · attempts 0 · rejects 0
Gate: not-run · judge: not-run
Task folder: /home/youssefvdel/Projects/custom-gboard/docs/tasks/task-mxij4bv0-5b4e134e

## Cause

plan artifact: /home/youssefvdel/Projects/custom-gboard/docs/tasks/task-mxij4bv0-5b4e134e/plan.yaml: plan.status: expected one of draft, review, approved, superseded; plan.steps[0].id: expected PLAN-<number>; plan.steps[0].check: expected CHECK-<number>; plan.steps[1].id: expected PLAN-<number>; plan.steps[1].check: expected CHECK-<number>; plan.steps[2].id: expected PLAN-<number>; plan.steps[2].check: expected CHECK-<number>; plan.steps[3].id: expected PLAN-<number>; plan.steps[3].check: expected CHECK-<number>; plan.steps[4].id: expected PLAN-<number>; plan.steps[4].check: expected CHECK-<number>; plan.steps[5].id: expected PLAN-<number>; plan.steps[5].check: expected CHECK-<number>; plan.steps[6].id: expected PLAN-<number>; plan.steps[6].check: expected CHECK-<number>; plan.checks[0].id: expected CHECK-<number>; plan.checks[1].id: expected CHECK-<number>; plan.checks[2].id: expected CHECK-<number>; plan.checks[3].id: expected CHECK-<number>; plan.checks[4].id: expected CHECK-<number>; plan.checks[5].id: expected CHECK-<number>; plan.acceptance_map[0].acc: expected ACC-<number>; plan.acceptance_map[0].checks[0]: expected CHECK-<number>; plan.acceptance_map[0].checks[1]: expected CHECK-<number>; plan.acceptance_map[1].acc: expected ACC-<number>; plan.acceptance_map[1].checks[0]: expected CHECK-<number>; plan.acceptance_map[1].checks[1]: expected CHECK-<number>; plan.acceptance_map[2].acc: expected ACC-<number>; plan.acceptance_map[2].checks[0]: expected CHECK-<number>; plan.acceptance_map[3].acc: expected ACC-<number>; plan.acceptance_map[3].checks[0]: expected CHECK-<number>; plan.acceptance_map[3].checks[1]: expected CHECK-<number>; plan.acceptance_map[4].acc: expected ACC-<number>; plan.acceptance_map[4].checks[0]: expected CHECK-<number>; plan.acceptance_map[5].acc: expected ACC-<number>; plan.acceptance_map[5].checks[0]: expected CHECK-<number>; plan.findings_answered[0].id: expected FIND-<number>; plan.findings_answered[1].id: expected FIND-<number>; plan.findings_answered[2].id: expected FIND-<number>; plan.findings_answered[3].id: expected FIND-<number>; plan.findings_answered[4].id: expected FIND-<number>; plan.findings_answered[5].id: expected FIND-<number>; plan.findings_answered[6].id: expected FIND-<number>

## Impact

Run status: failed. Attempts: 0. Judge rejects: 0. Gate: not-run. Judge: not-run.
Unlanded worktree: none — no worktree was created.
Unverified acceptance: none — every acceptance criterion carried a command.

## Fix

Repair /home/youssefvdel/Projects/custom-gboard/docs/tasks/task-mxij4bv0-5b4e134e/plan.yaml: fix the cause, then rerun the task; the release gate re-reads the artifact and the judge re-runs the acceptance commands.

## Prevents the repeat

no runnable check covers this class: the contract carries no acceptance commands

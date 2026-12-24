# Bug reports

These are practice bug reports. They are real issues in SWIFT, found by reviewing its own code and test cases on Dec 24, 2026, and left unfixed on purpose so they can be reproduced and retested.

## Template

```
ID / Title
Severity: Critical | High | Medium | Low      Priority: P1 | P2 | P3
Status: Open | In progress | Fixed | Closed
Environment: app version, device / emulator, Android version, API URL
Steps to reproduce: numbered
Expected result:
Actual result:
Evidence: screenshot, log, failing test
Related test case:
Notes / suggested fix:
```

| ID | Title | Severity | Status |
|---|---|---|---|
| [BUG-001](BUG-001-error-text-stays.md) | Error message stays after the input is fixed | Low | Open |
| [BUG-002](BUG-002-cancel-not-saved.md) | Cancel ride doesn't update the ride in Firestore | Medium | Open |
| [BUG-003](BUG-003-no-length-limit.md) | App accepts locations the API rejects | Medium | Open |

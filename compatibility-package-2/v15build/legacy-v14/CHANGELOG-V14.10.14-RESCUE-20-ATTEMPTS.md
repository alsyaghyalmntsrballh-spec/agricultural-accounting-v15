# V14.10.14 – Rescue recovery threshold

- Changed the maximum number of incorrect PIN attempts from 200 to 20.
- The rescue contact panel remains available after the first incorrect attempt.
- Users may continue trying the PIN until the twentieth failed attempt.
- At 20 failed attempts, normal PIN entry is paused and the recovery UI is shown.
- Recovery continues to require a valid rescue code; the app does not erase the PIN or accounting data automatically.

Security note: this release only changes the attempt threshold. The shared offline HMAC secret limitation documented in V14.10.13 remains and must be addressed before production use.

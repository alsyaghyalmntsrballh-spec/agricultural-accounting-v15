# V14.10.13 – Rescue recovery (initial implementation)

- The existing app lock now displays rescue contact options after the first incorrect PIN attempt.
- Users can continue entering the PIN after an incorrect attempt.
- Failed PIN attempts are persisted locally; after 20 failed attempts, normal PIN entry is paused and a recovery request ID is displayed.
- Added PIN reset UI that accepts an eight-digit rescue code and a new four-digit PIN.
- Added a separate Capacitor companion project at `rescue-companion/` for generating codes offline.
- Existing biometric plugin registration and lock settings were retained.

## Important security limitation

This is an initial offline prototype using a shared HMAC secret in both app source trees. A shared secret embedded in client APKs can be extracted. Do not deploy for sensitive production records until the rescue private key is moved into Android Keystore, the accounting app verifies signatures using only a public key, and the complete flow is security-tested. Rescue staff must verify the caller's identity before issuing a code.

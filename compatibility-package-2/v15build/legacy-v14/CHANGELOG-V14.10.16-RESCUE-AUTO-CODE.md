# V14.10.16 – Rescue companion auto-generation

- The rescue companion now generates the recovery code automatically as soon as a valid 12-character request ID is entered or pasted.
- Removed the extra Generate button; the Copy Code button remains available.
- The user/operator remains responsible for verifying the caller's identity before sharing a code.
- The agricultural app's 20-attempt threshold and recovery verification logic are unchanged.
- The shared offline HMAC secret limitation remains; do not use for production-sensitive data until the signing key is moved to secure Android Keystore storage and the app verifies with a public key.

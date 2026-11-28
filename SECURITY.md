# Security

Do not commit API keys, passwords, private keys, access tokens, or other credentials.

Before publishing changes:

- remove credentials from source and generated files
- rotate any credential that was committed, even if a later commit removed it
- review binary assets and build outputs for embedded secrets
- avoid storing credentials in scripts, environment defaults, or documentation

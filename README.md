# Simple Blockchain in Java

A minimal blockchain implementation built from scratch in Java to understand core concepts behind distributed ledgers, cryptographic hashing, and Proof-of-Work (PoW) consensus.

Inspired by the [Programmers Blockchain Java Tutorial](https://medium.com/programmers-blockchain/create-simple-blockchain-java-tutorial-from-scratch-6eeed3cb03fa).

## Features

- **Block Structure:** Stores payload data, timestamps, nonces, and cryptographic links (`previousHash`).
- **SHA-256 Hashing:** Generates digital fingerprints for each block using `java.security.MessageDigest`.
- **Proof-of-Work (Mining):** Adjustable mining difficulty requiring block hashes to start with a target number of leading zeros.
- **Chain Integrity Validation:** Verifies that no block has been tampered with, hash links remain intact, and every block meets the mining difficulty target.
- **JSON Serialization:** Outputs the entire blockchain structure in a readable JSON format using Google's `Gson` library.

## Project Structure

```text
├── src/
│   ├── Block.java         # Block model, hash calculation, and mining logic
│   ├── blockchain.java    # Main entry point, chain storage, and validation
│   └── util/
│       └── stringUtil.java # SHA-256 helper method
```

## Prerequisites

- **Java JDK** 21+ *(required for `ArrayList.getLast()`)*
- **Gson** (`com.google.code.gson:gson`)

## Getting Started

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/](https://github.com/)<your-username>/<your-repo-name>.git
   cd <your-repo-name>
   ```

2. **Compile and run:**
   Make sure the Gson JAR is included in your classpath (or managed via Maven/Gradle), then run `blockchain.java`:
   ```bash
   javac -cp path/to/gson.jar src/util/stringUtil.java src/Block.java src/blockchain.java
   java -cp path/to/gson.jar:src blockchain
   ```

## Example Output

```text
Trying to Mine block 1... 
Block Mined!!! : 000a8f5e...
Trying to Mine block 2... 
Block Mined!!! : 00041c9b...
Trying to Mine block 3... 
Block Mined!!! : 0009d2e1...

Blockchain is Valid: true
```
# Team roles and file ownership

Each member owns their implementation **and unit tests** for the listed module.
Place tests under `src/test/java`, not in production source. Avoid editing another
member's owned files without discussing it with that member first.

| Member | Owns | First tasks |
|---|---|---|
| **1 — Tracker Server** | `tracker/TrackerServer.java`, `tracker/PeerRegistry.java`, `tracker/HeartbeatManager.java`; registration/discovery; `ANNOUNCE`, `GET_PEERS`, `LEAVE`, `HEARTBEAT`; peer expiration and rate limiting | Implement registry behavior and unit tests; then implement tracker TCP lifecycle and message handling against the shared protocol |
| **2 — Peer Networking** | `peer/Peer.java`, `peer/PeerServer.java`, `peer/PeerClient.java`, `peer/PeerConnection.java`; TCP socket communication; `HANDSHAKE`, `BITFIELD`, `REQUEST`, `PIECE`, `HAVE`; concurrent uploads | Agree on framing/error behavior, then implement full-frame socket I/O and focused peer client/server unit tests |
| **3 — File Processing and Downloader** | `downloader/FileSplitter.java`, `downloader/DownloadManager.java`, `downloader/PieceManager.java`, `downloader/PieceScheduler.java`, `metadata/MetadataGenerator.java`; reconstruction, parallel downloads, rarest-first, progress and resume | Agree on piece layout/hash scope, then implement splitter and piece-state tests before orchestration |
| **4 — Security and Fault Tolerance** | `security/HashVerifier.java`, `security/MetadataSigner.java`, `security/MetadataVerifier.java`, `security/PeerReputation.java`; SHA-256, digital signatures, corrupted-piece rejection, malicious-peer handling | Agree on digest encoding and canonical metadata/signature format, then implement cryptography using standard Java APIs and focused tests |
| **5 — Integration, Testing and Performance** | Integration test infrastructure; `benchmark/` package; multi-peer scenarios; client-server vs P2P benchmarks; performance measurement; failure testing; CSV output; graphs; demonstration preparation | Define reproducible test/benchmark inputs and output schema; implement real integration scenarios and benchmark code after module contracts are agreed |

Member 5's work is intentionally not implemented here. There are no fake
benchmarks, integration scenarios, successful placeholder responses, or business
logic in this foundation. Test skeletons are disabled until implementation exists.

## Ownership boundaries

- Tracker handles discovery and liveness only; it must not proxy file pieces.
- Peer networking owns socket framing and the peer wire exchange.
- Downloader owns piece selection/state and output reconstruction.
- Security owns verification/signing; it does not own transport or scheduling.
- Integration and benchmark code should exercise public module contracts, not
  duplicate module internals.
- All members maintain tests for their owned code.

## Shared contract changes

Any proposed change to shared DTOs, interfaces, message types, payload fields, or
protocol framing must be discussed and agreed upon by **all affected members
before merging**. Record the decision in the pull request and update the
corresponding JavaDoc and protocol/data-model documentation in the same change.

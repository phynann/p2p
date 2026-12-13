# Architecture

## Responsibilities and data flow

- The **tracker** handles peer registration, liveness, and discovery only. It
  does not carry file data.
- **Peers** exchange file pieces directly over TCP. Every peer can upload pieces
  it has and download pieces it needs.
- The **downloader** manages piece state and scheduling, verifies/retries through
  the security contracts, and reconstructs the requested file.
- **Security** verifies downloaded piece data and signed metadata using
  `java.security.MessageDigest` for SHA-256 and `java.security.Signature` for
  signatures; no custom cryptographic algorithms are permitted.
- **Integration tests** validate interactions across the complete system.

```mermaid
flowchart LR
    DownloaderA[Peer A: downloader/uploader] <-->|TCP pieces| PeerB[Peer B: downloader/uploader]
    DownloaderA <-->|TCP pieces| PeerC[Peer C: downloader/uploader]
    PeerB <-->|TCP pieces| PeerC
    DownloaderA -->|announce / discovery / heartbeat| Tracker[Tracker: discovery only]
    PeerB -->|announce / discovery / heartbeat| Tracker
    PeerC -->|announce / discovery / heartbeat| Tracker
    DownloaderA --> Security[Hash and signature checks]
    Security --> DownloaderA
```

## Contracts and boundaries

`common/` holds shared immutable DTOs and small client interfaces. `protocol/`
defines message types and JSON envelopes. Tracker and peer transport use TCP
with length-prefixed UTF-8 JSON frames, described in [PROTOCOL.md](PROTOCOL.md).
`metadata/` is the metadata generation boundary; `security/` owns digest and
signature operations. Modules must not create parallel versions of shared DTOs.

## Requirements for implementation

These are project requirements, not implemented features in this foundation:

- Support one seed and multiple downloaders.
- Download from at least three simultaneous sources.
- Upload while downloading.
- Support configurable 256 KB or 1 MB pieces.
- Verify pieces with SHA-256.
- Sign and verify metadata with digital signatures.
- Send heartbeats every 15 seconds and remove peers after three missed heartbeats.
- Compare P2P and client-server performance.
- Exercise failures, including unavailable peers and corrupted pieces.

Member 5 owns multi-peer/failure scenarios, performance measurement, CSV output,
graphs, and demonstration preparation. Do not treat placeholder tests as evidence
that these requirements are met.

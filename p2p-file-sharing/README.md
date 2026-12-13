# P2P File Sharing

A Java 21/Maven foundation for a five-person university project. This repository
contains shared contracts, protocol documentation, and implementation placeholders;
it does **not** yet implement tracker, peer, download, or security features.

## Requirements

- JDK 21
- Maven 3.9+

## Build and tests

```bash
./scripts/build.sh
```

The test classes are disabled placeholders until their modules are implemented.
Passing the initial Maven build only verifies that this foundation compiles; it
does not validate P2P functionality.

## CLI status

```bash
./p2p.sh
./p2p.sh tracker --port 5000
./p2p.sh seed --file video.mp4 --tracker localhost:5000 --port 6001
./p2p.sh download --file-id FILE_ID --tracker localhost:5000 --port 6002
```

The launcher currently prints usage or a clear “not implemented” message. These
examples are target command shapes, not working tracker/seed/download commands.

## Project map

- `src/main/java/edu/itc/p2p/common` — immutable shared data models and client contracts
- `src/main/java/edu/itc/p2p/protocol` — message envelope and message types
- `src/main/java/edu/itc/p2p/{tracker,peer,downloader,security,metadata}` — member-owned placeholders
- `src/test/java/edu/itc/p2p` — disabled test skeletons, including benchmark/integration
- `docs/` — architecture, data model, protocol, roles, and development workflow

See [Team roles](docs/TEAM_ROLES.md) before starting implementation. Shared DTO,
interface, and wire-format changes require agreement from affected members before
they are merged.

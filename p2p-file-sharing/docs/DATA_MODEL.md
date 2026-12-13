# Shared data model

DTOs and protocol envelopes in `common/` and `protocol/` are shared contracts.
Use these types rather than creating duplicate representations in member modules.

| Type | Fields | Meaning |
|---|---|---|
| `PeerInfo` | `peerId: String`, `host: String`, `port: int`, `fileIds: Set<String>` | Peer identity, advertised TCP endpoint, and currently shared file IDs |
| `FileMetadata` | `fileId: String`, `fileName: String`, `fileSize: long`, `pieceSize: int`, `pieceCount: int`, `sha256: String`, `publicKey: String`, `signature: String` | File identity/layout and optional encoded signature material |
| `PieceInfo` | `index: int`, `offset: long`, `length: int`, `sha256: String`, `status: PieceStatus` | Piece location, expected digest, and local lifecycle |
| `DownloadStatus` | `QUEUED`, `IN_PROGRESS`, `PAUSED`, `COMPLETED`, `FAILED` | Download lifecycle |
| `PieceStatus` | `MISSING`, `REQUESTED`, `DOWNLOADED`, `VERIFIED`, `REJECTED` | Piece lifecycle |
| `TrackerMessage` / `PeerMessage` | `type: MessageType`, `requestId: String`, `payload: JsonNode`, `error: ProtocolError` | Typed JSON envelope |
| `ProtocolError` | `code: String`, `message: String` | Machine-readable and human-readable failure |

Empty-file piece-count behavior, file-ID derivation, canonical metadata encoding,
piece hash scope, and nullability rules must be agreed before implementations
depend on them. Records are used for immutable-by-default DTO shape; collection
defensive copying and input validation remain implementation work and must not be
silently assumed from the record declaration.

## Shared operations

- `TrackerClientInterface.announcePeer(PeerInfo) -> PeerInfo`
- `TrackerClientInterface.getPeers(String fileId) -> List<PeerInfo>`
- `TrackerClientInterface.leave(String peerId) -> void`
- `PeerClientInterface.requestPiece(PeerInfo, String fileId, int pieceIndex) -> byte[]`
- `PeerClientInterface.sendPiece(PeerInfo, String fileId, int pieceIndex, byte[]) -> void`
- `HashVerifier.verifyPiece(PieceInfo, byte[]) -> boolean`
- `PieceManager.registerPiece(PieceInfo) -> void`
- `DownloadManager.downloadFile(String fileId, Path destination) -> Path`

I/O operations declare `IOException` where present in their contracts. Implement
the actual behavior only in the owning module, with tests.

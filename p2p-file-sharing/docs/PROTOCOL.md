# TCP/JSON Protocol (contract draft)

This document defines the initial shared wire contract. All messages are JSON
objects encoded as UTF-8 and framed as a **four-byte unsigned big-endian payload
length**, followed by exactly that many payload bytes. The length excludes the
four-byte prefix. The JSON root is one `TrackerMessage` or `PeerMessage` envelope:

```json
{
  "type": "MESSAGE_TYPE",
  "requestId": "unique-correlation-id",
  "payload": {},
  "error": null
}
```

For errors, `type` is `ERROR`, `payload` is null, and `error` is
`{"code":"ERROR_CODE","message":"explanation"}`. Successful responses use the
request's `requestId`, the corresponding response type, and `error: null`.

TCP is a byte stream: a read may return fewer bytes than requested or bytes from
multiple frames. Implementations **must read the full four-byte prefix and then
the complete declared payload** (and validate a configured maximum frame size);
they must never assume one read equals one message.

All required payload fields below are in addition to the envelope fields.
`String` fields are JSON strings, integer types are JSON numbers, arrays are JSON
arrays, and byte arrays are Base64-encoded JSON strings. Examples omit no required
fields for that message. Each request receives its corresponding response unless
an error response is returned.

## Tracker messages

| Type | Required payload fields | Expected response |
|---|---|---|
| `ANNOUNCE` | `peer` (`PeerInfo`: `peerId`, `host`, `port`, `fileIds`) | `ANNOUNCE` with `peer` (`PeerInfo`) accepted by tracker |
| `GET_PEERS` | `fileId` (string), `peerId` (string) | `GET_PEERS` with `peers` (array of `PeerInfo`) |
| `LEAVE` | `peerId` (string) | `LEAVE` with `accepted` (boolean) |
| `HEARTBEAT` | `peerId` (string) | `HEARTBEAT` with `accepted` (boolean) |

### ANNOUNCE

```json
{"type":"ANNOUNCE","requestId":"t-1","payload":{"peer":{"peerId":"peer-a","host":"192.0.2.10","port":6001,"fileIds":["file-1"]}},"error":null}
```

Response: `ANNOUNCE`, payload `{"peer":{"peerId":"peer-a","host":"192.0.2.10","port":6001,"fileIds":["file-1"]}}`.

### GET_PEERS

```json
{"type":"GET_PEERS","requestId":"t-2","payload":{"fileId":"file-1","peerId":"peer-b"},"error":null}
```

Response: `GET_PEERS`, payload `{"peers":[{"peerId":"peer-a","host":"192.0.2.10","port":6001,"fileIds":["file-1"]}]}`.

### LEAVE

```json
{"type":"LEAVE","requestId":"t-3","payload":{"peerId":"peer-a"},"error":null}
```

Response: `LEAVE`, payload `{"accepted":true}`.

### HEARTBEAT

```json
{"type":"HEARTBEAT","requestId":"t-4","payload":{"peerId":"peer-a"},"error":null}
```

Response: `HEARTBEAT`, payload `{"accepted":true}`.

## Peer messages

| Type | Required payload fields | Expected response |
|---|---|---|
| `HANDSHAKE` | `peerId` (string), `protocolVersion` (string) | `HANDSHAKE` with `peerId` (string), `accepted` (boolean) |
| `BITFIELD` | `fileId` (string), `bitfield` (Base64 string) | `BITFIELD` with `accepted` (boolean) |
| `REQUEST` | `fileId` (string), `pieceIndex` (integer) | `PIECE` with `fileId`, `pieceIndex`, `data` (Base64 string) |
| `PIECE` | `fileId` (string), `pieceIndex` (integer), `data` (Base64 string) | `PIECE` with `accepted` (boolean) when used as a peer-initiated transfer; request/response correlation remains mandatory |
| `HAVE` | `fileId` (string), `pieceIndex` (integer) | `HAVE` with `accepted` (boolean) |

### HANDSHAKE

```json
{"type":"HANDSHAKE","requestId":"p-1","payload":{"peerId":"peer-a","protocolVersion":"1"},"error":null}
```

Response: `HANDSHAKE`, payload `{"peerId":"peer-b","accepted":true}`.

### BITFIELD

```json
{"type":"BITFIELD","requestId":"p-2","payload":{"fileId":"file-1","bitfield":"AQI="},"error":null}
```

Response: `BITFIELD`, payload `{"accepted":true}`.

### REQUEST

```json
{"type":"REQUEST","requestId":"p-3","payload":{"fileId":"file-1","pieceIndex":2},"error":null}
```

Response: `PIECE`, payload `{"fileId":"file-1","pieceIndex":2,"data":"AAECAw=="}`.

### PIECE

```json
{"type":"PIECE","requestId":"p-3","payload":{"fileId":"file-1","pieceIndex":2,"data":"AAECAw=="},"error":null}
```

Expected response: `PIECE`, payload `{"accepted":true}` when sent without a matching
outstanding request. For a response to `REQUEST`, the receiver correlates by the
same `requestId`; it does not send an additional success response.

### HAVE

```json
{"type":"HAVE","requestId":"p-4","payload":{"fileId":"file-1","pieceIndex":2},"error":null}
```

Response: `HAVE`, payload `{"accepted":true}`.

## Error response

Any invalid message, unsupported type, unavailable piece, rejected handshake, or
internal request failure returns:

```json
{"type":"ERROR","requestId":"p-3","payload":null,"error":{"code":"PIECE_UNAVAILABLE","message":"Requested piece is not available"}}
```

Implementations should agree on stable error codes before adding new ones. These
examples specify contracts only; no handlers or socket framing are implemented here.

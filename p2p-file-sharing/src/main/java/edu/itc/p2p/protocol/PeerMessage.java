package edu.itc.p2p.protocol;

import com.fasterxml.jackson.databind.JsonNode;

/**
 * JSON envelope for peer messages; handlers and framing are not implemented.
 *
 * @param type peer message type
 * @param requestId request/response correlation identifier
 * @param payload message-specific JSON object
 * @param error populated for an error response, otherwise null
 */
public record PeerMessage(MessageType type, String requestId, JsonNode payload, ProtocolError error) {
}

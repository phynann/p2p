package edu.itc.p2p.protocol;

import com.fasterxml.jackson.databind.JsonNode;

/**
 * JSON envelope for tracker messages; handlers and framing are not implemented.
 *
 * @param type tracker message type
 * @param requestId request/response correlation identifier
 * @param payload message-specific JSON object
 * @param error populated for an error response, otherwise null
 */
public record TrackerMessage(MessageType type, String requestId, JsonNode payload, ProtocolError error) {
}

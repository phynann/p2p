package edu.itc.p2p.protocol;

/**
 * Structured protocol error returned when a message cannot be processed.
 *
 * @param code stable machine-readable error code
 * @param message human-readable explanation
 */
public record ProtocolError(String code, String message) {
}

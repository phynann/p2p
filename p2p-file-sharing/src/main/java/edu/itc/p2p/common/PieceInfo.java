package edu.itc.p2p.common;

/**
 * Immutable location and integrity metadata for one file piece.
 *
 * @param index zero-based piece index
 * @param offset byte offset in the original file
 * @param length piece length in bytes
 * @param sha256 expected SHA-256 digest, represented as hexadecimal text
 * @param status local lifecycle status for this piece
 */
public record PieceInfo(int index, long offset, int length, String sha256, PieceStatus status) {
}

package edu.itc.p2p.common;

/**
 * Immutable description of a shared file and its piece layout.
 *
 * @param fileId stable identifier for this file
 * @param fileName display name
 * @param fileSize total file size in bytes
 * @param pieceSize configured piece size in bytes
 * @param pieceCount number of pieces
 * @param sha256 whole-file SHA-256 digest, represented as hexadecimal text
 * @param publicKey encoded signer public key; null until signed
 * @param signature encoded digital signature; null until signed
 */
public record FileMetadata(
        String fileId,
        String fileName,
        long fileSize,
        int pieceSize,
        int pieceCount,
        String sha256,
        String publicKey,
        String signature) {
}

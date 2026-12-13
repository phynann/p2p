package edu.itc.p2p.security;

import edu.itc.p2p.common.PieceInfo;

/**
 * SHA-256 verification placeholder; Member 4 owns digest computation using
 * {@code java.security.MessageDigest}.
 */
public class HashVerifier {
    /**
     * Checks piece bytes against the digest declared in the piece descriptor.
     *
     * @param piece expected piece metadata
     * @param pieceData downloaded bytes
     * @return true only when the bytes match the expected digest
     */
    public boolean verifyPiece(PieceInfo piece, byte[] pieceData) {
        // TODO(Member 4): Verify the piece with SHA-256 via MessageDigest.
        throw new UnsupportedOperationException("TODO: implement SHA-256 verification");
    }
}

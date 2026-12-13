package edu.itc.p2p.common;

import java.io.IOException;

/**
 * Client contract for requesting and serving peer file pieces.
 */
public interface PeerClientInterface {
    /**
     * Requests a specific piece from a remote peer.
     *
     * @param peer remote peer endpoint
     * @param fileId identifier of the file being transferred
     * @param pieceIndex zero-based piece index
     * @return raw piece bytes, whose size must match its metadata
     * @throws IOException if the peer exchange fails
     */
    byte[] requestPiece(PeerInfo peer, String fileId, int pieceIndex) throws IOException;

    /**
     * Sends a piece to a requesting peer.
     *
     * @param peer destination peer endpoint
     * @param fileId identifier of the file being transferred
     * @param pieceIndex zero-based piece index
     * @param pieceData bytes for exactly the requested piece
     * @throws IOException if the peer exchange fails
     */
    void sendPiece(PeerInfo peer, String fileId, int pieceIndex, byte[] pieceData) throws IOException;
}

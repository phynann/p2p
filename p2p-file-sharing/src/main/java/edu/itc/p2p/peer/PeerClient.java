package edu.itc.p2p.peer;

import edu.itc.p2p.common.PeerClientInterface;
import edu.itc.p2p.common.PeerInfo;

import java.io.IOException;

/**
 * Peer TCP client placeholder; Member 2 owns connection and message handling.
 */
public class PeerClient implements PeerClientInterface {
    /** {@inheritDoc} */
    @Override
    public byte[] requestPiece(PeerInfo peer, String fileId, int pieceIndex) throws IOException {
        // TODO(Member 2): Implement peer handshake and REQUEST/PIECE exchange.
        throw new UnsupportedOperationException("TODO: request a piece from a peer");
    }

    /** {@inheritDoc} */
    @Override
    public void sendPiece(PeerInfo peer, String fileId, int pieceIndex, byte[] pieceData)
            throws IOException {
        throw new UnsupportedOperationException("TODO: send a piece to a peer");
    }
}

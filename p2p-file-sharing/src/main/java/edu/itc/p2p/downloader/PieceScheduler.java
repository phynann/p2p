package edu.itc.p2p.downloader;

import edu.itc.p2p.common.PeerInfo;
import edu.itc.p2p.common.PieceInfo;

import java.util.List;

/**
 * Piece selection placeholder; Member 3 owns scheduling policy.
 */
public class PieceScheduler {
    /**
     * Selects an available piece and source peer.
     *
     * @param missingPieces pieces not yet completed locally
     * @param peers candidate peers advertising the file
     * @return selected piece/source pair once scheduling is implemented
     */
    public PieceAssignment select(List<PieceInfo> missingPieces, List<PeerInfo> peers) {
        // TODO(Member 3): Implement rarest-first selection across available peers.
        throw new UnsupportedOperationException("TODO: implement piece scheduling");
    }

    /** A piece and peer selected for one download request. */
    public record PieceAssignment(PieceInfo piece, PeerInfo peer) {
    }
}

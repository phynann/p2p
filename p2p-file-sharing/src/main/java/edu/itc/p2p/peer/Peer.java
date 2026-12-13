package edu.itc.p2p.peer;

import edu.itc.p2p.common.PeerInfo;

/**
 * Peer process configuration placeholder. A peer is both a downloader and uploader.
 */
public class Peer {
    private final PeerInfo peerInfo;

    /** Creates a peer from its shared network descriptor. */
    public Peer(PeerInfo peerInfo) {
        this.peerInfo = peerInfo;
    }

    /** @return this peer's configured identity and endpoint */
    public PeerInfo getPeerInfo() {
        return peerInfo;
    }
}

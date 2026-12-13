package edu.itc.p2p.tracker;

import edu.itc.p2p.common.PeerInfo;

import java.util.List;

/**
 * Tracker-owned registry placeholder for active peers and shared files.
 */
public class PeerRegistry {
    /** Registers or refreshes the peer's tracker entry. */
    public void registerPeer(PeerInfo peer) {
        // TODO(Member 1): Implement registration, discovery, and peer expiration state.
        throw new UnsupportedOperationException("TODO: implement peer registration");
    }

    /** Finds active peers advertising a file. */
    public List<PeerInfo> getPeers(String fileId) {
        throw new UnsupportedOperationException("TODO: implement peer discovery");
    }

    /** Removes a peer from tracker availability. */
    public void removePeer(String peerId) {
        throw new UnsupportedOperationException("TODO: implement peer removal");
    }
}

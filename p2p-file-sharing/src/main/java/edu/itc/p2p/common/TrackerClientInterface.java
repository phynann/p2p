package edu.itc.p2p.common;

import java.io.IOException;
import java.util.List;

/**
 * Client contract for tracker discovery operations; transport is member-owned.
 */
public interface TrackerClientInterface {
    /**
     * Announces this peer and its current shared-file availability.
     *
     * @param peer peer endpoint and shared file identifiers
     * @return the tracker-accepted peer descriptor
     * @throws IOException if the request cannot be exchanged with the tracker
     */
    PeerInfo announcePeer(PeerInfo peer) throws IOException;

    /**
     * Requests currently active peers that advertise the given file.
     *
     * @param fileId identifier returned in file metadata
     * @return discovered peers, excluding the requesting peer
     * @throws IOException if the request cannot be exchanged with the tracker
     */
    List<PeerInfo> getPeers(String fileId) throws IOException;

    /**
     * Announces that this peer is leaving the tracker.
     *
     * @param peerId identifier of the departing peer
     * @throws IOException if the request cannot be exchanged with the tracker
     */
    void leave(String peerId) throws IOException;
}

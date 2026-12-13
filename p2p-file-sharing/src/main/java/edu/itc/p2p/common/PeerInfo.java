package edu.itc.p2p.common;

import java.util.Set;

/**
 * Immutable network and availability details used to identify a peer.
 *
 * @param peerId stable identifier assigned to this peer
 * @param host advertised hostname or IP address
 * @param port TCP listening port
 * @param fileIds identifiers of files currently shared by the peer
 */
public record PeerInfo(String peerId, String host, int port, Set<String> fileIds) {
    /** Copies the supplied file identifiers so the DTO remains immutable. */
    public PeerInfo {
        fileIds = Set.copyOf(fileIds);
    }
}

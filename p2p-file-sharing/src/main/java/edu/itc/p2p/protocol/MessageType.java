package edu.itc.p2p.protocol;

/** Message types shared by tracker and peer TCP exchanges. */
public enum MessageType {
    ANNOUNCE,
    GET_PEERS,
    LEAVE,
    HEARTBEAT,
    HANDSHAKE,
    BITFIELD,
    REQUEST,
    PIECE,
    HAVE,
    ERROR
}

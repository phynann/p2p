package edu.itc.p2p.common;

/** Lifecycle states for an individual file piece. */
public enum PieceStatus {
    MISSING,
    REQUESTED,
    DOWNLOADED,
    VERIFIED,
    REJECTED
}

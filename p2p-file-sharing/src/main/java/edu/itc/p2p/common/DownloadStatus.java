package edu.itc.p2p.common;

/** Lifecycle states for a file download. */
public enum DownloadStatus {
    QUEUED,
    IN_PROGRESS,
    PAUSED,
    COMPLETED,
    FAILED
}

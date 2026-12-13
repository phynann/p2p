package edu.itc.p2p.peer;

/**
 * Peer-side TCP server placeholder, owned by Member 2.
 */
public class PeerServer implements AutoCloseable {
    private final int port;

    /** Configures the listening port; no socket is opened by this placeholder. */
    public PeerServer(int port) {
        this.port = port;
    }

    /** Starts serving peer requests. */
    public void start() {
        // TODO(Member 2): Implement TCP acceptance and concurrent upload handling.
        throw new UnsupportedOperationException("TODO: implement peer server");
    }

    /** @return configured listening port */
    public int getPort() {
        return port;
    }

    /** {@inheritDoc} */
    @Override
    public void close() {
        throw new UnsupportedOperationException("TODO: stop peer server");
    }
}

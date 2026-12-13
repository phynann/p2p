package edu.itc.p2p.tracker;

/**
 * Tracker TCP server placeholder. Member 1 owns lifecycle and request handling.
 */
public class TrackerServer implements AutoCloseable {
    private final int port;

    /**
     * Creates a tracker server configuration.
     *
     * @param port TCP port to bind when the server is implemented
     */
    public TrackerServer(int port) {
        this.port = port;
    }

    /** Starts accepting tracker connections. */
    public void start() {
        // TODO(Member 1): Implement TCP lifecycle, tracker handlers, and rate limiting.
        throw new UnsupportedOperationException("TODO: implement tracker server");
    }

    /** {@inheritDoc} */
    @Override
    public void close() {
        throw new UnsupportedOperationException("TODO: stop tracker resources");
    }

    /** @return configured listening port */
    public int getPort() {
        return port;
    }
}

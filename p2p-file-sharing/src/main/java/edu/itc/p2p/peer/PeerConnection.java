package edu.itc.p2p.peer;

import java.net.Socket;

/**
 * Placeholder for one peer TCP connection; framing and I/O belong to Member 2.
 */
public class PeerConnection implements AutoCloseable {
    private final Socket socket;

    /** Wraps an accepted or connected socket without performing protocol I/O. */
    public PeerConnection(Socket socket) {
        this.socket = socket;
    }

    /** @return the socket owned by this connection */
    public Socket getSocket() {
        return socket;
    }

    /** {@inheritDoc} */
    @Override
    public void close() {
        throw new UnsupportedOperationException("TODO: close peer connection");
    }
}

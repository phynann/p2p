package edu.itc.p2p.security;

import edu.itc.p2p.common.FileMetadata;

/**
 * Digital-signature verification placeholder; Member 4 owns verification using
 * {@code java.security.Signature}.
 */
public class MetadataVerifier {
    /**
     * Verifies metadata against its declared public key and signature.
     *
     * @param metadata signed metadata to verify
     * @return true only when the signature is valid
     */
    public boolean verify(FileMetadata metadata) {
        throw new UnsupportedOperationException("TODO: implement metadata verification");
    }
}

package edu.itc.p2p.security;

import edu.itc.p2p.common.FileMetadata;

import java.security.PrivateKey;

/**
 * Digital-signature creation placeholder; Member 4 owns signing behavior using
 * {@code java.security.Signature}.
 */
public class MetadataSigner {
    /**
     * Signs the canonical representation of metadata.
     *
     * @param metadata metadata to sign
     * @param privateKey signing key
     * @return signed metadata
     */
    public FileMetadata sign(FileMetadata metadata, PrivateKey privateKey) {
        // TODO(Member 4): Sign canonical metadata with java.security.Signature.
        throw new UnsupportedOperationException("TODO: implement metadata signing");
    }
}

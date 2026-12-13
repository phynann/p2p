package edu.itc.p2p.metadata;

import edu.itc.p2p.common.FileMetadata;

import java.io.IOException;
import java.nio.file.Path;

/**
 * Shared-file metadata generation placeholder, owned by Member 3.
 */
public class MetadataGenerator {
    /**
     * Creates metadata for a file to be shared.
     *
     * @param file path to the shared file
     * @return generated metadata
     * @throws IOException if the file cannot be inspected
     */
    public FileMetadata generate(Path file) throws IOException {
        throw new UnsupportedOperationException("TODO: implement metadata generation");
    }
}

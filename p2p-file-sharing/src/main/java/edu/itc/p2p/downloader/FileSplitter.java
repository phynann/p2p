package edu.itc.p2p.downloader;

import edu.itc.p2p.common.PieceInfo;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

/**
 * File-piece layout placeholder, owned by Member 3.
 */
public class FileSplitter {
    /**
     * Describes a file as ordered pieces without performing work yet.
     *
     * @param file path to the input file
     * @param pieceSize target piece size in bytes
     * @return piece layout for the file
     * @throws IOException if the file cannot be read
     */
    public List<PieceInfo> split(Path file, int pieceSize) throws IOException {
        throw new UnsupportedOperationException("TODO: implement file splitting");
    }
}

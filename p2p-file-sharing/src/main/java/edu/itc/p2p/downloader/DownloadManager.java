package edu.itc.p2p.downloader;

import java.io.IOException;
import java.nio.file.Path;

/**
 * Download orchestration placeholder, owned by Member 3.
 */
public class DownloadManager {
    /**
     * Downloads and reconstructs the requested file.
     *
     * @param fileId identifier of the requested file
     * @param destination output file path
     * @return path of the completed file
     * @throws IOException if the download cannot be completed
     */
    public Path downloadFile(String fileId, Path destination) throws IOException {
        // TODO(Member 3): Implement parallel downloading, progress/resume, and reconstruction.
        throw new UnsupportedOperationException("TODO: implement file download");
    }
}

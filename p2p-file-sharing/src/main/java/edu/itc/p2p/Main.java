package edu.itc.p2p;

/**
 * Entry point for the project CLI. Feature commands remain unavailable until
 * their owning modules are implemented.
 */
public final class Main {
    private Main() {
    }

    /**
     * Prints usage or reports that the requested module is not implemented.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        if (args.length == 0) {
            printUsage();
            return;
        }

        switch (args[0]) {
            case "tracker", "seed", "download" ->
                    System.out.println("The " + args[0] + " module is not implemented yet.");
            default -> printUsage();
        }
    }

    private static void printUsage() {
        System.out.println("""
                Usage:
                  ./p2p.sh tracker --port 5000
                  ./p2p.sh seed --file video.mp4 --tracker localhost:5000 --port 6001
                  ./p2p.sh download --file-id FILE_ID --tracker localhost:5000 --port 6002

                These commands are planned; their modules are not implemented yet.
                """);
    }
}

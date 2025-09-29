package ch.martinelli.demo;

import java.io.File;
import java.lang.reflect.Method;
import java.util.Arrays;

/**
 * Main class that makes the Liberty JAR executable.
 * This class serves as the entry point for the application when run as an executable JAR.
 */
public class LibertyApplication {

    public static void main(String[] args) {
        try {
            // Find the JAR file
            String jarPath = LibertyApplication.class.getProtectionDomain()
                    .getCodeSource()
                    .getLocation()
                    .getPath();
            File jarFile = new File(jarPath);
            
            // Build the command to run the Liberty server
            String[] command = new String[] {
                "java",
                "-jar",
                jarFile.getAbsolutePath(),
                "--include=runnable"
            };
            
            // Add any additional arguments passed to this main method
            if (args.length > 0) {
                String[] newCommand = Arrays.copyOf(command, command.length + args.length);
                System.arraycopy(args, 0, newCommand, command.length, args.length);
                command = newCommand;
            }
            
            // Print the command being executed
            System.out.println("Starting Liberty server with command: " + String.join(" ", command));
            
            // Execute the Liberty server
            ProcessBuilder pb = new ProcessBuilder(command);
            pb.inheritIO();
            Process process = pb.start();
            
            // Wait for the process to complete
            int exitCode = process.waitFor();
            System.exit(exitCode);
        } catch (Exception e) {
            System.err.println("Error starting Liberty server: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
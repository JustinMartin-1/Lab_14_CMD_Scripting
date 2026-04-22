import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;
import static java.nio.file.StandardOpenOption.READ;

public class FileScan {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        File selectedFile = null;

        // 1. Check for Command Line Argument
        if (args.length > 0) {
            selectedFile = new File(args[0]);
            if (!selectedFile.exists()) {
                System.out.println("Error: File '" + args[0] + "' not found.");
                return;
            }
        }
        // 2. No argument provided, use JFileChooser
        else {
            SafeInput.prettyHeader("Java File Scanner");
            JFileChooser chooser = new JFileChooser();
            File workingDirectory = new File(System.getProperty("user.dir"));
            chooser.setCurrentDirectory(workingDirectory);

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
            } else {
                System.out.println("No file selected.");
                // Using SafeInput to confirm exit
                if (SafeInput.getYNConfirm(console, "Do you want to exit the program?")) {
                    return;
                }
            }
        }

        // 3. Process the file
        if (selectedFile != null) {
            processFile(selectedFile);
        }
    }

    private static void processFile(File selectedFile) {
        try {
            Path file = selectedFile.toPath();
            InputStream in = new BufferedInputStream(Files.newInputStream(file, READ));
            BufferedReader reader = new BufferedReader(new InputStreamReader(in));

            String line;
            int lineCount = 0;
            int wordCount = 0;
            int charCount = 0;

            System.out.println("\nProcessing: " + selectedFile.getName());
            System.out.println("==========================================");

            while ((line = reader.readLine()) != null) {
                lineCount++;
                charCount += line.length();

                if (!line.trim().isEmpty()) {
                    String[] words = line.trim().split("\\s+");
                    wordCount += words.length;
                }
                // Echo line to screen per Lab 12 requirements
                System.out.println(line);
            }
            reader.close();

            // Use prettyHeader for the summary
            SafeInput.prettyHeader("Summary Report");
            System.out.printf("%-15s %s\n", "File Name:", selectedFile.getName());
            System.out.printf("%-15s %d\n", "Lines:", lineCount);
            System.out.printf("%-15s %d\n", "Words:", wordCount);
            System.out.printf("%-15s %d\n", "Characters:", charCount);

        } catch (IOException e) {
            System.out.println("Error reading the file.");
            e.printStackTrace();
        }
    }
}
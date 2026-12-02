package org.texttest.tutorial.searchreplace;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/**
 * Replaces some text with other text in a file. Shows the changes with 'diff', and asks before
 * changing the file.
 */
public class SearchReplace {

    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("ddMMMHH:mm:ss", Locale.ENGLISH);
    private static final List<String> YES_ANSWERS = List.of("y", "yes", "Y", "Yes", "YES");

    public static void main(String[] args) throws IOException, InterruptedException {
        if (args.length < 3 || Arrays.asList(args).contains("____")) {
            System.out.println("Usage : SearchReplace <toFind> <toReplace> <file>");
            return;
        }
        String toFind = args[0];
        String toReplace = args[1].replace("\\n", "\n");
        searchAndReplace(toFind, toReplace, args[2]);
    }

    private static void searchAndReplace(String toFind, String toReplace, String fileName)
            throws IOException, InterruptedException {
        Path filePath = Path.of(fileName).toAbsolutePath().normalize();
        System.out.println("SearchReplace running at " + LocalDateTime.now().format(TIME_FORMAT));
        System.out.println("Replacing '" + toFind + "' with '" + toReplace + "'");
        if (!Files.isRegularFile(filePath)) {
            System.out.println("ERROR: there were no files present matching '" + filePath + "'");
            return;
        }
        System.out.println("Replacing in " + filePath);
        String oldText = Files.readString(filePath);
        String newText = oldText.replace(toFind, toReplace);
        if (newText.equals(oldText)) {
            return;
        }
        Path newFilePath = filePath.resolveSibling(filePath.getFileName() + ".new");
        Files.writeString(newFilePath, newText);
        showDifferences(filePath, newFilePath);
        System.out.println("OK to commit?");
        if (YES_ANSWERS.contains(readAnswer())) {
            Files.move(newFilePath, filePath, StandardCopyOption.REPLACE_EXISTING);
        } else {
            Files.delete(newFilePath);
            System.out.println("Not editing the file.");
        }
    }

    private static void showDifferences(Path oldFile, Path newFile) throws IOException, InterruptedException {
        System.out.flush();
        new ProcessBuilder("diff", oldFile.toString(), newFile.toString())
                .inheritIO()
                .start()
                .waitFor();
    }

    private static String readAnswer() throws IOException {
        String answer = new BufferedReader(new InputStreamReader(System.in)).readLine();
        return answer == null ? "" : answer.strip();
    }
}

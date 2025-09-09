package com.poligran.project;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Utilidades de fichero simples.
 */
public final class FileUtils {
    private FileUtils(){}

    public static List<String> readAllLines(File file) throws IOException {
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) lines.add(line);
        }
        return lines;
    }

    public static void writeLines(File file, List<String> lines) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for (String l : lines) {
                bw.write(l);
                bw.newLine();
            }
        }
    }

    public static void appendLine(File file, String line) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, true))) {
            bw.write(line);
            bw.newLine();
        }
    }
}

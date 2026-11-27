package com.smartcity.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * Packaging utility to create the submission ZIP archive for Part F requirements.
 * Packages the entire SmartCity360 project excluding target/ build caches.
 */
public class ProjectPackager {

    public static void main(String[] args) {
        File projectRoot = new File(".");
        File zipOutputFile = new File(projectRoot, "SmartCity360_OODP_II_Project.zip");

        System.out.println("Starting SmartCity360 Project Packaging...");
        System.out.println("Source Directory : " + projectRoot.getAbsolutePath());
        System.out.println("Output ZIP File  : " + zipOutputFile.getAbsolutePath());

        try (FileOutputStream fos = new FileOutputStream(zipOutputFile);
             ZipOutputStream zos = new ZipOutputStream(fos)) {

            packageDirectory(projectRoot, projectRoot.toPath(), zos);
            System.out.println("Packaging successful! Archive generated at: " + zipOutputFile.getAbsolutePath());
            System.out.println("File size: " + (zipOutputFile.length() / 1024) + " KB");

        } catch (IOException e) {
            System.err.println("Packaging failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void packageDirectory(File currentFile, Path rootPath, ZipOutputStream zos) throws IOException {
        String fileName = currentFile.getName();

        // Exclude build caches, temporary files, and version control directories
        if (fileName.equalsIgnoreCase("target") ||
            fileName.equalsIgnoreCase(".git") ||
            fileName.equalsIgnoreCase(".idea") ||
            fileName.equalsIgnoreCase(".nb-cache") ||
            fileName.equalsIgnoreCase(".settings") ||
            fileName.equalsIgnoreCase(".vscode") ||
            fileName.endsWith(".zip") ||
            fileName.endsWith(".log") ||
            fileName.equalsIgnoreCase("powershell") ||
            fileName.equalsIgnoreCase("build")) {
            return;
        }

        if (currentFile.isDirectory()) {
            File[] children = currentFile.listFiles();
            if (children != null) {
                for (File child : children) {
                    packageDirectory(child, rootPath, zos);
                }
            }
        } else {
            // Compute relative entry name using forward slashes
            String relativePath = rootPath.relativize(currentFile.toPath()).toString().replace('\\', '/');
            ZipEntry zipEntry = new ZipEntry(relativePath);
            zipEntry.setTime(currentFile.lastModified());
            zos.putNextEntry(zipEntry);

            byte[] buffer = new byte[8192];
            int length;
            try (FileInputStream fis = new FileInputStream(currentFile)) {
                while ((length = fis.read(buffer)) >= 0) {
                    zos.write(buffer, 0, length);
                }
            }
            zos.closeEntry();
            System.out.println("Packed: " + relativePath);
        }
    }
}

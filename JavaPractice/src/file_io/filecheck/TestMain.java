package filecheck;

import java.io.File;
import java.util.Date;

public class TestMain {
    public static void main(String[] args) {
        System.out.println("Taegyun Kim");

        // create file obj
        File f = new File("C:\\\\Users\\\\kimte\\\\Downloads\\\\15. file IO.pdf");

        // print file information
        printAbsolutePath(f);
        printFileExists(f);
        printFileSize(f);
        printCanRead(f);
        printCanWrite(f);
        printIsDirectory(f);
        printLastModified(f);
    }

    // print absolute path
    public static void printAbsolutePath(File f) {
        System.out.println("Absolute path of the file: " + f.getAbsolutePath());
    }

    // check if file exists
    public static void printFileExists(File f) {
        System.out.println("Existence of the file: " + f.exists());
    }

    // print file size
    public static void printFileSize(File f) {
        System.out.println("File size: " + f.length() + " bytes");
    }

    // check if we can read the file
    public static void printCanRead(File f) {
        System.out.println("Can read: " + f.canRead());
    }

    // check if we can write the file
    public static void printCanWrite(File f) {
        System.out.println("Can write: " + f.canWrite());
    }

    // check if it is directory
    public static void printIsDirectory(File f) {
        System.out.println("Is a directory: " + f.isDirectory());
    }

    // print last modified date
    public static void printLastModified(File f) {
        System.out.println("Last modified on: " + new Date(f.lastModified()));
    }
}
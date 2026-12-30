package GprintTest;

import java.io.File;
import java.io.PrintWriter;
import java.util.Scanner;

class ProductCategory<T> {
    private int id;
    private T category;

    public ProductCategory(int id, T category) {
        this.id = id;
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public T getCategory() {
        return category;
    }
}

public class TestMain {
    public static void main(String[] args) {
        System.out.println("Taegyun Kim");

        String filePathIn = "C:\\Users\\kimte\\Downloads\\prodcats.txt";
        String filePathOut = "C:\\Users\\kimte\\Downloads\\prodcats_result.txt";

        try {
            File f = new File(filePathIn);
            Scanner sc = new Scanner(f);

            ProductCategory<String>[] cats = new ProductCategory[6];
            int i = 0;

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split("\\.\\s*", 2);

                int id = Integer.parseInt(parts[0].trim());
                String name = parts[1].trim();

                cats[i] = new ProductCategory<>(id, name);
                i++;
            }

            File f2 = new File(filePathOut);
            PrintWriter pw = new PrintWriter(f2);

            pw.printf("%-5s %-10s%n", "ID", "Name");

            for (int j = 0; j < i; j++) {
                pw.printf("%-5d %-10s%n", cats[j].getId(), cats[j].getCategory());
            }

            pw.close();
            sc.close();

        } catch (java.io.FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }
}
package application;

import entities.Product;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Product> produtos = new ArrayList<>();
        System.out.println("Enter file path: ");
        String sourceFileStr = sc.nextLine();

        File sourceFile = new File(sourceFileStr);
        String sourceFolderStr =  sourceFile.getParent();

        boolean success = new  File(sourceFolderStr + "/output").mkdir();

        String targetFileStr = sourceFolderStr + "/out/summary.csv";

        try (BufferedReader br = new BufferedReader(new FileReader(sourceFileStr))) {
            String itemCsv = br.readLine();
            while (itemCsv != null) {
                System.out.println(itemCsv);
                itemCsv = br.readLine();
            }
        }catch (IOException e) {
            System.out.println("Error writing file: " +  e.getMessage());
        }
        sc.close();
    }
}
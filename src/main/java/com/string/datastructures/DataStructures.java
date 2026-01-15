/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.string.datastructures;

/**
 *
 * @author Hanna
 */

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class DataStructures {
    
     // Multidimensional array to store CSV data
    private static String[][] csvData = new String[1000][5];
    private static int rowCount = 0;

    // Method to read CSV and store into 2D array
    public static void readAndStoreCSV(Path filePath) {
        String line;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath.toFile()))) {

            while ((line = br.readLine()) != null && rowCount < 1000) {

                String[] values = line.split(",");

                // Store each column value
                for (int col = 0; col < values.length && col < 5; col++) {
                    csvData[rowCount][col] = values[col];
                }

                rowCount++;
            }

        } catch (IOException e) {
            System.out.println("Error reading the CSV file: " + e.getMessage());
        }
    }

    // Add stocks
    
    public static void addStock(Path filePath) {

    if (rowCount >= 1000) {
        System.out.println("Array is full. Cannot add more records.");
        return;
    }

    Scanner scanner = new Scanner(System.in);
    String[] newRecord = new String[5];

    System.out.print("Enter date: ");
    newRecord[0] = scanner.nextLine();

    System.out.print("Enter stock status: ");
    newRecord[1] = scanner.nextLine();

    System.out.print("Enter brand: ");
    newRecord[2] = scanner.nextLine();

    System.out.print("Enter engine number: ");
    newRecord[3] = scanner.nextLine();

    System.out.print("Enter purchase status: ");
    newRecord[4] = scanner.nextLine();

    // 1️⃣ Add to array
    for (int col = 0; col < 5; col++) {
        csvData[rowCount][col] = newRecord[col];
    }
    rowCount++;

    // 2️⃣ Append to CSV
    try (BufferedWriter bw = new BufferedWriter(
            new FileWriter(filePath.toFile(), true))) {

        bw.newLine(); // ensure new record is on new line
        bw.write(String.join(",", newRecord));

    } catch (IOException e) {
        System.out.println("Error writing to CSV: " + e.getMessage());
    }

    System.out.println("New record added to array and CSV successfully.");
}
    
    // Method to print contents of the 2D array
    public static void printArrayContents() {

    if (rowCount == 0) {
        System.out.println("No data to display.");
        return;
    }

    System.out.println("Date\t\tStock Status\tBrand\tEngine No\tPurchase Status");

    for (int i = 0; i < rowCount; i++) {
        for (int j = 0; j < 5; j++) {
            System.out.print(csvData[i][j] + "\t");
        }
        System.out.println();
    }
}
    // Initialization of CSV file
    public static void main(String[] args) {
        
     Path csvFilePath = Paths.get("src/csv/MPHInventoryData.csv"); // Path to your CSV file
        readAndStoreCSV(csvFilePath); 
        
    addStock(csvFilePath ); 
    
    printArrayContents();
       
    }
}

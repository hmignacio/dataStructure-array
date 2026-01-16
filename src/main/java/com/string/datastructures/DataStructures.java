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
import java.util.Arrays;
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

    //Add to array
    for (int col = 0; col < 5; col++) {
        csvData[rowCount][col] = newRecord[col];
    }
    rowCount++;

    // Append to CSV
    try (BufferedWriter bw = new BufferedWriter(
            new FileWriter(filePath.toFile(), true))) {

        bw.newLine(); // ensure new record is on new line
        bw.write(String.join(",", newRecord));

    } catch (IOException e) {
        System.out.println("Error writing to CSV: " + e.getMessage());
    }

    System.out.println("New record added to array and CSV successfully.");
}
    
        public static void deleteStock(Path filePath, String engineNumber) {

        int index = -1;

        // Find the stock
        for (int i = 0; i < rowCount; i++) {
            if (csvData[i][3].equals(engineNumber)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Stock not found.");
            return;
        }

        // Shift rows up to overwrite deleted row
        for (int i = index; i < rowCount - 1; i++) {
            for (int j = 0; j < 5; j++) {
                csvData[i][j] = csvData[i + 1][j];
            }
        }

        // Clear last row
        for (int j = 0; j < 5; j++) {
            csvData[rowCount - 1][j] = null;
        }

        rowCount--;
        
        rewriteCSV(filePath);
        System.out.println("Stock deleted successfully.");
    }
        
    public static void editStock(Path filePath, String engineNumber) {

        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < rowCount; i++) {
            if (csvData[i][3].equals(engineNumber)) {

                System.out.print("New Date: ");
                csvData[i][0] = scanner.nextLine();

                System.out.print("New Stock Status: ");
                csvData[i][1] = scanner.nextLine();

                System.out.print("New Brand: ");
                csvData[i][2] = scanner.nextLine();

                System.out.print("New Purchase Status: ");
                csvData[i][4] = scanner.nextLine();

                System.out.println("Stock updated successfully.");
                return;
                }
            }

        rewriteCSV(filePath);
        System.out.println("Stock not found.");
    }
    
    public static void sortByBrand() {

        for (int i = 0; i < rowCount - 1; i++) {
            for (int j = 0; j < rowCount - i - 1; j++) {

                if (csvData[j][2].compareToIgnoreCase(csvData[j + 1][2]) > 0) {

                    // Swap entire rows
                    String[] temp = csvData[j];
                    csvData[j] = csvData[j + 1];
                    csvData[j + 1] = temp;
                }
            }
        }

        System.out.println("Inventory sorted by brand.");
    }
    
    public static void hashStock(String engineNumber) {

        int hashSize = 100;
        String[][] hashTable = new String[hashSize][5];

        // Insert data into hash table
        for (int i = 0; i < rowCount; i++) {
            int hashIndex = Math.abs(csvData[i][3].hashCode()) % hashSize;
            hashTable[hashIndex] = csvData[i];
        }

        int searchIndex = Math.abs(engineNumber.hashCode()) % hashSize;

        if (hashTable[searchIndex] != null &&
            hashTable[searchIndex][3].equals(engineNumber)) {

            System.out.println("Stock found via hashing:");
            for (String value : hashTable[searchIndex]) {
                System.out.print(value + "\t");
            }
            System.out.println();

        } else {
            System.out.println("Stock not found in hash table.");
        }
    }
    
    public static void rewriteCSV(Path filePath) {

        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(filePath.toFile()))) {

            for (int i = 0; i < rowCount; i++) {

                String line = String.join(",",
                        csvData[i][0],
                        csvData[i][1],
                        csvData[i][2],
                        csvData[i][3],
                        csvData[i][4]
                );

                bw.write(line);
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error rewriting CSV: " + e.getMessage());
        }
    }
    
    public static void showMergeArray() {

        int[] array1 = {1, 2, 3};
        int[] array2 = {4, 5, 6};

        // Create a new array with size = sum of both arrays
        int[] mergedArray = new int[array1.length + array2.length];

        // Copy elements of array1
        for (int i = 0; i < array1.length; i++) {
            mergedArray[i] = array1[i];
        }

        // Copy elements of array2
        for (int i = 0; i < array2.length; i++) {
            mergedArray[array1.length + i] = array2[i];
        }

        System.out.println("Merged Array: " + Arrays.toString(mergedArray));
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
    
    
    public static void chooseOption(Path csvFilePath){
        
        boolean cont = true;
        
        while(cont){
            System.out.println("\nWelcome! Choose from the options below: \n");
            System.out.println("[1] PRINT Inventory \n");
            System.out.println("[2] ADD stock \n");
            System.out.println("[3] DELETE stock \n");
            System.out.println("[4] EDIT stock \n");
            System.out.println("[5] SORT stock \n");
            System.out.println("[6] HASH stock \n");
            System.out.println("[7] Show MERGE \n");
            System.out.println("[8] Exit");
        
            Scanner scanner = new Scanner(System.in);
            String option;

            System.out.print("\nOption: ");
            option = scanner.nextLine();
        
            if(option.equals("1")){
                printArrayContents();
            }
            if(option.equals("2")){
                addStock(csvFilePath);
            }
            if (option.equals("3")) {
                System.out.print("Enter Engine Number to delete: ");
                deleteStock(csvFilePath, scanner.nextLine());
            }

            if (option.equals("4")) {
                System.out.print("Enter Engine Number to edit: ");
                editStock(csvFilePath, scanner.nextLine());
            }

            if (option.equals("5")) {
                sortByBrand();
            }

            if (option.equals("6")) {
                System.out.print("Enter Engine Number to search: ");
                hashStock(scanner.nextLine());
            }
            if(option.equals("7")){
                showMergeArray();
            }
            if(option.equals("8")){
                cont = false;
            }

        }
            
    }
    
    // Initialization of CSV file
    public static void main(String[] args) {
        
    Path csvFilePath = Paths.get("src/csv/MPHInventoryData.csv"); // Path to your CSV file
    readAndStoreCSV(csvFilePath); 
        
    chooseOption(csvFilePath);
      
    }
}

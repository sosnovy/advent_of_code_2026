package helper;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InputFileReaderHelper {

    public static List<Integer> readIntegersFromFile(String file){
        var numbers = new ArrayList<Integer>();
        try(Scanner scanner = new Scanner(new File(file))){
            while(scanner.hasNextInt()){
                numbers.add(scanner.nextInt());
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        }
        return numbers;
    }


    public static String readStringFromFile(String file){
        var string = new StringBuilder();
        try(Scanner scanner = new Scanner(new File(file))){
            while(scanner.hasNextLine()){
                string.append(scanner.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        }
        return string.toString();
    }
}

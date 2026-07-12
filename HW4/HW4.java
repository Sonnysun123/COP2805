/**
 * Class: COP2805C Advanced Java Programming
 * Instructor: Brian Williamson
 * Description: read from a file, sort the data, and write to a file
 * Due Date: June 20, 2026
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Hexuan Sun
 */
import java.util.*;
import java.io.*;
import java.nio.charset.Charset;
import java.nio.file.*;
package cop2805;
public class HW4 {
    public static List<Double> readFile(String fileName) {
        Path textFile = Paths.get(fileName);
        List<Double> data = new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(textFile, Charset.defaultCharset())) {
            String line;
            double num;
            while ((line = br.readLine()) != null) {
                num = Double.parseDouble(line);
                data.add(num);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return data;
    } //end of readFile method
    
    public static void writeFile(List<Double> data, String fileName) {
        Path textFile = Paths.get(fileName);
        try (BufferedWriter bw = Files.newBufferedWriter(textFile, Charset.defaultCharset())) {
            for (Double num : data) {
                bw.write(num.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    } //end of writeFile method
    
    public static void main(String[] args) {
        String fileName = "data.txt";
        List<Double> data = readFile(fileName);
        Collections.sort(data);
        fileName = "output.txt";
        writeFile(data, fileName);
    } //end of main method
} //end of HW4 class

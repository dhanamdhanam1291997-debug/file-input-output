import java.io.*;
import java.util.*;

public class FileIOAssignment {

    public static void main(String[] args) {

        try {
            File file = new File("input.txt");
            Scanner sc = new Scanner(file);

            HashMap<String, Integer> map = new HashMap<>();

            while (sc.hasNext()) {
                String word = sc.next().toLowerCase();

                map.put(word, map.getOrDefault(word, 0) + 1);
            }

            sc.close();

            FileWriter writer = new FileWriter("output.txt");

            for (String word : map.keySet()) {
                writer.write(word + " : " + map.get(word) + "\n");
            }

            writer.close();

            System.out.println("Word frequency written successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

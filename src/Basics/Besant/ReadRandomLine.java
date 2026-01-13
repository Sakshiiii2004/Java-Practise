package Basics.Besant;

import java.io.File;
import java.util.*;

    public class ReadRandomLine {
        public static void main(String[] args) {
            try {
                File file = new File("sample.txt");
                Scanner sc = new Scanner(file);

                // Store all lines in a list
                List<String> lines = new ArrayList<>();
                while (sc.hasNextLine()) {
                    lines.add(sc.nextLine());
                }
                sc.close();

                // Generate random index
                Random rand = new Random();
                int randomIndex = rand.nextInt(lines.size());

                // Print random line
                System.out.println("Random Line:");
                System.out.println(lines.get(randomIndex));

            } catch (Exception e) {
                System.out.println("Error: " + e);
            }
        }
    }



package Basics.Besant;
import java.util.Random;

    public class RandomStringExample {
        public static void main(String[] args) {
            int length = 7;  // desired length
            String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
            Random random = new Random();

            StringBuilder sb = new StringBuilder();

            for (int i = 0; i < length; i++) {
                int index = random.nextInt(characters.length());
                sb.append(characters.charAt(index));
            }

            String randomString = sb.toString();
            System.out.println("Random String: " + randomString);
        }
    }



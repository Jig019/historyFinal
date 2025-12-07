package historyFinal;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome! Type 'quit' at ANY prompt to end the program.\n");

        while (true) {

            String group = "";
            String century = "";

            // ---------- GROUP SELECTION ----------
            while (true) {
                System.out.println("Select a group (or type 'quit' to exit):");
                System.out.println("1) African Americans");
                System.out.println("2) Native Americans");
                System.out.println("3) Women");
                System.out.print("Enter 1, 2, or 3: ");

                String input = scanner.nextLine().trim();

                if (input.equalsIgnoreCase("quit")) {
                    System.out.println("Goodbye!");
                    scanner.close();
                    return; // END PROGRAM
                }

                switch (input) {
                    case "1":
                        group = "African Americans";
                        break;
                    case "2":
                        group = "Native Americans";
                        break;
                    case "3":
                        group = "Women";
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.\n");
                        continue;
                }
                break;
            }

            // ---------- CENTURY SELECTION ----------
            while (true) {
                System.out.println("\nSelect a century (or type 'quit' to exit):");
                System.out.println("1) 18th century");
                System.out.println("2) 19th century");
                System.out.println("3) 20th century");
                System.out.print("Enter 1, 2, or 3: ");

                String input = scanner.nextLine().trim();

                if (input.equalsIgnoreCase("quit")) {
                    System.out.println("Goodbye!");
                    scanner.close();
                    return; // END PROGRAM
                }

                switch (input) {
                    case "1":
                        century = "18th";
                        break;
                    case "2":
                        century = "19th";
                        break;
                    case "3":
                        century = "20th";
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.\n");
                        continue;
                }
                break;
            }

            // ---------- SHOW IMAGE + PARAGRAPH ----------
            String imageFile = ImageSelector.getImageFilename(group, century);
            String paragraph = ImageSelector.getParagraph(group, century);

            ImageDisplay.showImageAndText(
                imageFile,
                group + " - " + century + " Century",
                paragraph
            );

            System.out.println("\nSelection displayed! You may choose another group and century.\n");
        }
    }
}
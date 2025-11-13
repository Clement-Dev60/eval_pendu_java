import java.util.Scanner;

public class Pendu {

    public static String[] words = {
            "Avion", "Voiture", "Bateau", "Locomotive", "Velo", "Moto"
    };

    public static String alphabet = "abcdefghijklmnopqrstuvwxyz";
    public static char[] alphabet_array = alphabet.toCharArray();
    public static Scanner scan = new Scanner(System.in);
    public static int error = 0;

    public static void main(String[] params) {

        boolean rejouer = true;

        while (rejouer) {
            error = 0;
            int randomNum = (int) (Math.random() * words.length);
            String word = words[randomNum].toLowerCase();
            int length = word.length();

            char[] hidden_word = new char[length];

            for (int i = 0; i < hidden_word.length; i++) {
                hidden_word[i] = '_';
            }

            System.out.println("\n--- Nouvelle partie du pendu ---");
            System.out.println("Le mot contient " + length + " lettres.");
            display(hidden_word);

            while (true) {
                int errorCount = 7 - error;

                if (error >= 1) {
                    System.out.println("Il vous reste " + errorCount + " essais.");
                }

                System.out.print("Choisissez une lettre : ");
                String input = scan.nextLine().toLowerCase();

                if (input.length() != 1) {
                    System.out.println("Veuillez entrer UNE seule lettre.");
                    continue;
                }

                boolean inArray = false;
                for (int x = 0; x < alphabet.length(); x++) {
                    if (input.equals(String.valueOf(alphabet_array[x]))) {
                        inArray = true;
                    }
                }

                if (inArray) {

                    char letter = input.charAt(0);
                    boolean found = false;

                    for (int y = 0; y < length; y++) {
                        if (word.charAt(y) == letter) {
                            hidden_word[y] = letter;
                            found = true;
                        }
                    }

                    if (!found) {
                        error++;
                        System.out.println("Lettre incorrecte !");
                    }

                    display(hidden_word);

                    if (error == 7) {
                        System.out.println("Vous avez perdu !");
                        System.out.println("Le mot était : " + word);
                        break;
                    }

                    if (checkWin(hidden_word)) {
                        System.out.println("Bravo ! Vous avez trouvé le mot : " + word);
                        break;
                    }
                } else {
                    System.out.println("Veuillez saisir une lettre de l'alphabet.");
                }

            }

            System.out.print("Souhaitez-vous rejouer ? (Y/N) : ");
            String input2 = scan.nextLine().trim().toUpperCase();

            if (!input2.equals("Y")) {
                rejouer = false;
                System.out.println("Merci d'avoir joué et à bientôt !");
            }
        }

        scan.close();
    }

    public static boolean checkWin(char[] hidden_word) {
        for (char c : hidden_word) {
            if (c == '_')
                return false;
        }
        return true;
    }

    public static void display(char[] hidden_word) {
        System.out.print("Mot actuel : ");
        for (char c : hidden_word) {
            System.out.print(c + " ");
        }
        System.out.println();
        display_hangman(error);
        ;
    }

    public static void display_hangman(int error) {
        if (error == 1) {
            System.out.println(" ==========Y= ");
        }
        if (error == 2) {
            System.out.println(" ==========Y= ");
            System.out.println(" ||/       |  ");
        }
        if (error == 3) {
            System.out.println(" ==========Y= ");
            System.out.println(" ||/       |  ");
            System.out.println(" ||        0  ");
        }
        if (error == 4) {
            System.out.println(" ==========Y= ");
            System.out.println(" ||/       |  ");
            System.out.println(" ||        0  ");
            System.out.println(" ||       /| ");
        }
        if (error == 5) {
            System.out.println(" ==========Y= ");
            System.out.println(" ||/       |  ");
            System.out.println(" ||        0  ");
            System.out.println(" ||       /| ");
            System.out.println(" ||       /|  ");
        }
        if (error == 6) {
            System.out.println(" ==========Y= ");
            System.out.println(" ||/       |  ");
            System.out.println(" ||        0  ");
            System.out.println(" ||       /| ");
            System.out.println(" ||       /|  ");
            System.out.println("/||           ");
        }
        if (error == 7) {
            System.out.println(" ==========Y= ");
            System.out.println(" ||/       |  ");
            System.out.println(" ||        0  ");
            System.out.println(" ||       /| ");
            System.out.println(" ||       /|  ");
            System.out.println("/||           ");
            System.out.println("==============\n");
        }
    }
}

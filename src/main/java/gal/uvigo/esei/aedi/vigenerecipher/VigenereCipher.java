package gal.uvigo.esei.aedi.vigenerecipher;

import java.util.Scanner; // Import Scanner class to read user input

public class VigenereCipher { // Main class definition
    
    // ==============================
    // CONSTANTS
    // ==============================
    
    // Alphabet definition
    private static final char[] ALPHABET = {
        'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M',
        'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'
    };

    // Define the starting ASCII value for advanced mode (space character)
    private static final int ASCII_START = 32;

    // Define the ending ASCII value for advanced mode (~ character)
    private static final int ASCII_END = 126;

    // Calculate total number of printable ASCII characters
    private static final int ASCII_RANGE = ASCII_END - ASCII_START + 1;
    
    
    
    

    // ==============================
    // MAIN METHOD
    // ==============================
    public static void main(String[] args) { 

        Scanner scanner = new Scanner(System.in); // Create Scanner object

        // Show the program title
        System.out.println("=== Vigenere Cipher System ===");

        // Show available modes
        System.out.println("1 - Basic mode (letters only)");
        System.out.println("2 - Advanced ASCII mode");

        // Ask user to select mode
        System.out.print("Choose mode (1 or 2): ");
        String mode = scanner.nextLine(); // Read selected mode and store it in "mode"

        // Ask user for plaintext
        System.out.print("Enter plaintext (message): ");
        String plaintext = scanner.nextLine(); // Read plaintext and store it in "plaintext"

        // Ask user for encryption key
        System.out.print("Enter encryption key: ");
        String key = scanner.nextLine(); // Read key and store it in "key"

        // Validate that key is not empty
        if (key.isEmpty()) {
            System.out.println("Key cannot be empty!"); // Show error message
            return; // Stop program execution
        }

        String encrypted = ""; // Variable to store encrypted text
        String decrypted = ""; // Variable to store decrypted text

        // Check which mode the user selected
        if (mode.equals("1")) { // If basic mode selected
            encrypted = encryptBasic(plaintext, key); // Encrypt using basic mode
            decrypted = decryptBasic(encrypted, key); // Decrypt back
        } else if (mode.equals("2")) { // If ASCII mode selected
            encrypted = encryptASCII(plaintext, key); // Encrypt using ASCII mode
            decrypted = decryptASCII(encrypted, key); // Decrypt back
        } else { // If invalid mode entered
            System.out.println("Invalid mode selected."); // Show error
            return; // Stop program
        }
        
        //***** SI SE METE UN MODO DE ENCRIPTACION INVALIDO, AVISAR ANTES

        // Display encrypted result
        System.out.println("Encrypted text: " + encrypted);

        // Display decrypted result
        System.out.println("Decrypted text: " + decrypted);

        scanner.close();
    }

    // ==============================
    // BASIC MODE ENCRYPTION
    // ==============================
    public static String encryptBasic(String plaintext, String key) {

        plaintext = plaintext.toUpperCase(); // Convert plaintext to uppercase
        key = key.toUpperCase(); // Convert key to uppercase

        StringBuilder result = new StringBuilder(); // Store encrypted result
        int keyIndex = 0; // Tracks current position in key

        // Loop through each character of plaintext
        for (int i = 0; i < plaintext.length(); i++) {

            char currentChar = plaintext.charAt(i); // Get current character

            // Check if character is a letter
            if (Character.isLetter(currentChar)) {

                int p = getAlphabetIndex(currentChar); // Get index of plaintext letter
                int k = getAlphabetIndex(key.charAt(keyIndex % key.length())); // Get index of key letter

                // Apply Vigenere encryption formula: C = (P + K) mod 26
                int encryptedIndex = (p + k) % ALPHABET.length;

                result.append(ALPHABET[encryptedIndex]); // Add encrypted letter to result

                keyIndex++; // Move to next key character
            } else {
                result.append(currentChar); // Keep non-letter characters unchanged
            }
        }

        return result.toString(); // Return encrypted text
    }

    // ==============================
    // BASIC MODE DECRYPTION
    // ==============================
    public static String decryptBasic(String ciphertext, String key) {

        ciphertext = ciphertext.toUpperCase(); // Convert ciphertext to uppercase
        key = key.toUpperCase(); // Convert key to uppercase

        StringBuilder result = new StringBuilder(); // Store decrypted result
        int keyIndex = 0; // Tracks current key position

        // Loop through each character of ciphertext
        for (int i = 0; i < ciphertext.length(); i++) {

            char currentChar = ciphertext.charAt(i); // Get current character

            // Check if character is a letter
            if (Character.isLetter(currentChar)) {

                int c = getAlphabetIndex(currentChar); // Get ciphertext index
                int k = getAlphabetIndex(key.charAt(keyIndex % key.length())); // Get key index

                // Apply Vigenere decryption formula: P = (C - K) mod 26
                int decryptedIndex = (c - k + ALPHABET.length) % ALPHABET.length;

                result.append(ALPHABET[decryptedIndex]); // Add decrypted letter

                keyIndex++; // Move to next key character
            } else {
                result.append(currentChar); // Keep non-letter characters unchanged
            }
        }

        return result.toString(); // Return decrypted text
    }

    // ==============================
    // ADVANCED ASCII ENCRYPTION
    // ==============================
    public static String encryptASCII(String plaintext, String key) {

        StringBuilder result = new StringBuilder(); // Store encrypted text
        int keyIndex = 0; // Track key position

        // Loop through plaintext characters
        for (int i = 0; i < plaintext.length(); i++) {

            char currentChar = plaintext.charAt(i); // Get current character

            // Check if character is inside ASCII printable range
            if (currentChar >= ASCII_START && currentChar <= ASCII_END) {

                int p = currentChar - ASCII_START; // Normalize plaintext value
                int k = key.charAt(keyIndex % key.length()) - ASCII_START; // Normalize key value

                // Apply ASCII encryption formula
                int encryptedValue = (p + k) % ASCII_RANGE;

                result.append((char) (encryptedValue + ASCII_START)); // Convert back to character

                keyIndex++; // Move to next key character
            } else {
                result.append(currentChar); // Keep character unchanged
            }
        }

        return result.toString(); // Return encrypted text
    }

    // ==============================
    // ADVANCED ASCII DECRYPTION
    // ==============================
    public static String decryptASCII(String ciphertext, String key) {

        StringBuilder result = new StringBuilder(); // Store decrypted text
        int keyIndex = 0; // Track key position

        // Loop through ciphertext characters
        for (int i = 0; i < ciphertext.length(); i++) {

            char currentChar = ciphertext.charAt(i); // Get current character

            // Check if character is inside ASCII printable range
            if (currentChar >= ASCII_START && currentChar <= ASCII_END) {

                int c = currentChar - ASCII_START; // Normalize ciphertext value
                int k = key.charAt(keyIndex % key.length()) - ASCII_START; // Normalize key value

                // Apply ASCII decryption formula
                int decryptedValue = (c - k + ASCII_RANGE) % ASCII_RANGE;

                result.append((char) (decryptedValue + ASCII_START)); // Convert back to character

                keyIndex++; // Move to next key character
            } else {
                result.append(currentChar); // Keep unchanged
            }
        }

        return result.toString(); // Return decrypted text
    }

    // ==============================
    // HELPER METHOD
    // ==============================
    // This method returns the index of a letter inside the ALPHABET array
    private static int getAlphabetIndex(char character) {

        // Loop through alphabet array
        for (int i = 0; i < ALPHABET.length; i++) {

            // If character matches array element
            if (ALPHABET[i] == character) {

                return i; // Return index position
            }
        }

        return -1; // Return -1 if not found (should not happen for valid letters)
    }
}

import java.util.Base64;
import java.util.Scanner;

/**
 * CryptoApp 
 * Author: Youssef Mohamed Salah
 * ID  : 20230508
 */
public class CryptoApp {
    private static Scanner scanner = new Scanner(System.in);
    private static RSAEncryption rsaSession;
    
    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("         Encryption & Decryption System              ");
        System.out.println("=".repeat(60));
        
        boolean running = true;
        
        while (running) {
            displayMenu();
            int choice = getChoice();
            
            switch (choice) {
                case 1:
                    handleCaesarCipher();
                    break;
                case 2:
                    handleVigenereCipher();
                    break;
                case 3:
                    handleAESEncryption();
                    break;
                case 4:
                    handleRSAEncryption();
                    break;
                case 5:
                    handleBase64();
                    break;
                case 0:
                    System.out.println("\nThank you for using the program!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
            
            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("Choose Encryption Method:");
        System.out.println("=".repeat(60));
        System.out.println("1. Caesar Cipher");
        System.out.println("2. Vigenere Cipher");
        System.out.println("3. AES Encryption");
        System.out.println("4. RSA Encryption");
        System.out.println("5. Base64 Encoding");
        System.out.println("0. Exit");
        System.out.println("=".repeat(60));
        System.out.print("Your choice: ");
    }
    
    private static int getChoice() {
        try {
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            return choice;
        } catch (Exception e) {
            scanner.nextLine(); // consume invalid input
            return -1;
        }
    }
    
    private static void handleCaesarCipher() {
        System.out.println("\n--- Caesar Cipher ---");
        System.out.print("1. Encrypt | 2. Decrypt: ");
        int operation = getChoice();
        
        System.out.print("Enter text: ");
        String text = scanner.nextLine();
        
        System.out.print("Enter shift key (1-25): ");
        int shift = scanner.nextInt();
        scanner.nextLine();
        
        if (operation == 1) {
            String encrypted = CaesarCipher.encrypt(text, shift);
            System.out.println("\nEncrypted: " + encrypted);
        } else if (operation == 2) {
            String decrypted = CaesarCipher.decrypt(text, shift);
            System.out.println("\nDecrypted: " + decrypted);
        }
    }
    
    private static void handleVigenereCipher() {
        System.out.println("\n--- Vigenere Cipher ---");
        System.out.print("1. Encrypt | 2. Decrypt: ");
        int operation = getChoice();
        
        System.out.print("Enter text: ");
        String text = scanner.nextLine();
        
        System.out.print("Enter key: ");
        String key = scanner.nextLine();

        try {
            if (operation == 1) {
                String encrypted = VigenereCipher.encrypt(text, key);
                System.out.println("\nEncrypted: " + encrypted);
            } else if (operation == 2) {
                String decrypted = VigenereCipher.decrypt(text, key);
                System.out.println("\nDecrypted: " + decrypted);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void handleAESEncryption() {
        System.out.println("\n--- AES Encryption ---");
        System.out.print("1. Encrypt | 2. Decrypt: ");
        int operation = getChoice();
        
        System.out.print("Enter text: ");
        String text = scanner.nextLine();
        
        System.out.print("Enter secret key (16 chars): ");
        String key = scanner.nextLine();
        
        try {
            if (operation == 1) {
                String encrypted = AESEncryption.encrypt(text, key);
                System.out.println("\nEncrypted: " + encrypted);
            } else if (operation == 2) {
                String decrypted = AESEncryption.decrypt(text, key);
                System.out.println("\nDecrypted: " + decrypted);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void handleRSAEncryption() {
        System.out.println("\n--- RSA Encryption ---");
        System.out.print("1. Encrypt | 2. Decrypt: ");
        int operation = getChoice();
        
        try {
            if (operation == 1) {
                System.out.println("\nRSA Key Options:");
                System.out.println("1. Generate new keys");
                System.out.println("2. Enter existing keys");
                System.out.print("Your choice: ");
                int keyChoice = getChoice();

                if (keyChoice == 1) {
                    System.out.println("\nGenerating keys...");
                    rsaSession = new RSAEncryption();
                    System.out.println("Public Key (Base64):\n" + rsaSession.getPublicKeyBase64());
                    System.out.println("\nPrivate Key (Base64):\n" + rsaSession.getPrivateKeyBase64());
                } else if (keyChoice == 2) {
                    String publicKey = promptBase64Key("Enter public key (Base64): ", false);
                    String privateKey = promptBase64Key("Enter private key (Base64, optional for encryption): ", true);
                    rsaSession = new RSAEncryption(publicKey, privateKey);
                } else {
                    System.out.println("Invalid choice!");
                    return;
                }

                System.out.print("Enter text: ");
                String text = scanner.nextLine();

                String encrypted = rsaSession.encrypt(text);
                System.out.println("\nEncrypted: " + encrypted);
                System.out.println("\nNote: Keep the program running to decrypt using the same keys");
            } else if (operation == 2) {
                System.out.print("Enter encrypted text: ");
                String encrypted = scanner.nextLine();

                if (rsaSession == null) {
                    String privateKey = promptBase64Key("Enter private key (Base64): ", false);
                    rsaSession = new RSAEncryption(null, privateKey);
                }

                String decrypted = rsaSession.decrypt(encrypted);
                System.out.println("\nDecrypted: " + decrypted);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static String promptBase64Key(String prompt, boolean allowEmpty) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            if (allowEmpty && input.isEmpty()) {
                return "";
            }

            if (isValidBase64(input)) {
                return input;
            }

            System.out.println("Invalid Base64 key. Please try again.");
        }
    }

    private static boolean isValidBase64(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }
        try {
            byte[] decoded = Base64.getDecoder().decode(input);
            return decoded.length > 0;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
    
    private static void handleBase64() {
        System.out.println("\n--- Base64 Encoding ---");
        System.out.print("1. Encode | 2. Decode: ");
        int operation = getChoice();
        
        System.out.print("Enter text: ");
        String text = scanner.nextLine();
        
        if (operation == 1) {
            String encoded = Base64Handler.encode(text);
            System.out.println("\nEncoded: " + encoded);
        } else if (operation == 2) {
            String decoded = Base64Handler.decode(text);
            System.out.println("\nDecoded: " + decoded);
        }
    }
}

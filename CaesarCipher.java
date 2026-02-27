/**
 * CaesarCipher - Caesar Cipher Implementation
 * One of the oldest encryption methods, based on shifting letters
 * 
 * Caesar Cipher Implementation
 * One of the oldest encryption methods, based on shifting letters
 */
public class CaesarCipher {
    
    /**
     * Encrypt text using Caesar Cipher
     * Encrypt text using Caesar Cipher
     * 
     * @param text Text to encrypt - Text to encrypt
     * @param shift Shift amount - Shift amount
     * @return Encrypted text - Encrypted text
     */
    public static String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();
        shift = shift % 26; // Ensure shift is within range
        
        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            
            // Encrypt uppercase letters
            if (Character.isUpperCase(character)) {
                char encrypted = (char) ((character - 'A' + shift) % 26 + 'A');
                result.append(encrypted);
            }
            // Encrypt lowercase letters
            else if (Character.isLowerCase(character)) {
                char encrypted = (char) ((character - 'a' + shift) % 26 + 'a');
                result.append(encrypted);
            }
            // Other characters remain unchanged
            else {
                result.append(character);
            }
        }
        
        return result.toString();
    }
    
    /**
     * Decrypt text using Caesar Cipher
     * Decrypt text using Caesar Cipher
     * 
     * @param text Encrypted text
     * @param shift Shift amount
     * @return Original text
     */
    public static String decrypt(String text, int shift) {
        // Decryption is reverse encryption
        return encrypt(text, 26 - (shift % 26));
    }
    
    /**
     * Demo program
     */
    public static void main(String[] args) {
        System.out.println("=== Caesar Cipher Demo ===\n");
        
        String originalText = "Hello World!";
        int shift = 3;
        
        System.out.println("Original: " + originalText);
        System.out.println("Shift: " + shift);
        
        String encrypted = encrypt(originalText, shift);
        System.out.println("Encrypted: " + encrypted);
        
        String decrypted = decrypt(encrypted, shift);
        System.out.println("Decrypted: " + decrypted);
        
        // Another example
        System.out.println("\n--- Another Example ---");
        String text2 = "Programming is fun!";
        int shift2 = 7;
        
        System.out.println("Original: " + text2);
        System.out.println("Shift: " + shift2);
        
        String enc2 = encrypt(text2, shift2);
        System.out.println("Encrypted: " + enc2);
        
        String dec2 = decrypt(enc2, shift2);
        System.out.println("Decrypted: " + dec2);
    }
}

/**
 * VigenereCipher - Vigenere Cipher Implementation
 * More complex than Caesar Cipher, uses a keyword
 * 
 * Vigenere Cipher Implementation
 * More complex than Caesar Cipher, uses a keyword
 */
public class VigenereCipher {
    
    /**
     * Encrypt text using Vigenere Cipher
     * Encrypt text using Vigenere Cipher
     * 
     * @param text Text to encrypt
     * @param key Keyword
     * @return Encrypted text
     */
    public static String encrypt(String text, String key) {
        StringBuilder result = new StringBuilder();
        String normalizedKey = normalizeKey(key);
        if (normalizedKey.isEmpty()) {
            throw new IllegalArgumentException("Key must contain letters (A-Z) or be a number.");
        }
        int keyIndex = 0;
        
        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            
            if (Character.isLetter(character)) {
                // Get key character
                char keyChar = normalizedKey.charAt(keyIndex % normalizedKey.length());
                int shift = keyChar - 'A';
                
                // Encrypt character
                if (Character.isUpperCase(character)) {
                    char encrypted = (char) ((character - 'A' + shift) % 26 + 'A');
                    result.append(encrypted);
                } else {
                    char encrypted = (char) ((character - 'a' + shift) % 26 + 'a');
                    result.append(encrypted);
                }
                
                keyIndex++;
            } else {
                // Non-alphabetic characters remain unchanged
                result.append(character);
            }
        }
        
        return result.toString();
    }
    
    /**
     * Decrypt text using Vigenere Cipher
     * Decrypt text using Vigenere Cipher
     * 
     * @param text Encrypted text
     * @param key Keyword
     * @return Original text
     */
    public static String decrypt(String text, String key) {
        StringBuilder result = new StringBuilder();
        String normalizedKey = normalizeKey(key);
        if (normalizedKey.isEmpty()) {
            throw new IllegalArgumentException("Key must contain letters (A-Z) or be a number.");
        }
        int keyIndex = 0;
        
        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            
            if (Character.isLetter(character)) {
                // Get key character
                char keyChar = normalizedKey.charAt(keyIndex % normalizedKey.length());
                int shift = keyChar - 'A';
                
                // Decrypt character
                if (Character.isUpperCase(character)) {
                    char decrypted = (char) ((character - 'A' - shift + 26) % 26 + 'A');
                    result.append(decrypted);
                } else {
                    char decrypted = (char) ((character - 'a' - shift + 26) % 26 + 'a');
                    result.append(decrypted);
                }
                
                keyIndex++;
            } else {
                // Non-alphabetic characters remain unchanged
                result.append(character);
            }
        }
        
        return result.toString();
    }

    private static String normalizeKey(String key) {
        if (key == null) {
            return "";
        }

        StringBuilder lettersOnly = new StringBuilder();
        for (int i = 0; i < key.length(); i++) {
            char ch = key.charAt(i);
            if (Character.isLetter(ch)) {
                lettersOnly.append(Character.toUpperCase(ch));
            }
        }

        if (lettersOnly.length() > 0) {
            return lettersOnly.toString();
        }

        String trimmed = key.trim();
        if (trimmed.matches("\\d+")) {
            int shift = Integer.parseInt(trimmed) % 26;
            char keyChar = (char) ('A' + shift);
            return String.valueOf(keyChar);
        }

        return "";
    }
    
    /**
     * Demo program
     */
    public static void main(String[] args) {
        System.out.println("=== Vigenere Cipher Demo ===\n");
        
        String originalText = "Hello World!";
        String key = "KEY";
        
        System.out.println("Original: " + originalText);
        System.out.println("Key: " + key);
        
        String encrypted = encrypt(originalText, key);
        System.out.println("Encrypted: " + encrypted);
        
        String decrypted = decrypt(encrypted, key);
        System.out.println("Decrypted: " + decrypted);
        
        // Another example
        System.out.println("\n--- Another Example ---");
        String text2 = "Attack at dawn!";
        String key2 = "SECRET";
        
        System.out.println("Original: " + text2);
        System.out.println("Key: " + key2);
        
        String enc2 = encrypt(text2, key2);
        System.out.println("Encrypted: " + enc2);
        
        String dec2 = decrypt(enc2, key2);
        System.out.println("Decrypted: " + dec2);
    }
}

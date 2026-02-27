import java.util.Base64;

/**
 * Base64Handler - Base64 Encoding/Decoding Implementation
 * Base64 is a binary-to-text encoding scheme used to represent binary data
 * 
 * Base64 Encoding/Decoding Implementation
 * Base64 is a binary-to-text encoding scheme used to represent binary data
 */
public class Base64Handler {
    
    /**
     * Encode text to Base64
     * Encode text to Base64
     * 
     * @param text Text to encode
     * @return Encoded text
     */
    public static String encode(String text) {
        try {
            byte[] bytes = text.getBytes("UTF-8");
            return Base64.getEncoder().encodeToString(bytes);
        } catch (Exception e) {
            System.out.println("Encoding error: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Decode text from Base64
     * Decode text from Base64
     * 
     * @param encodedText Encoded text
     * @return Original text
     */
    public static String decode(String encodedText) {
        try {
            byte[] decodedBytes = Base64.getDecoder().decode(encodedText);
            return new String(decodedBytes, "UTF-8");
        } catch (Exception e) {
            System.out.println("Decoding error: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Encode text to URL-safe Base64
     * Encode text to URL-safe Base64
     * 
     * @param text Text to encode
     * @return Encoded text
     */
    public static String encodeUrlSafe(String text) {
        try {
            byte[] bytes = text.getBytes("UTF-8");
            return Base64.getUrlEncoder().encodeToString(bytes);
        } catch (Exception e) {
            System.out.println("Encoding error: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Decode text from URL-safe Base64
     * Decode text from URL-safe Base64
     * 
     * @param encodedText Encoded text
     * @return Original text
     */
    public static String decodeUrlSafe(String encodedText) {
        try {
            byte[] decodedBytes = Base64.getUrlDecoder().decode(encodedText);
            return new String(decodedBytes, "UTF-8");
        } catch (Exception e) {
            System.out.println("Decoding error: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Encode binary data to Base64
     * Encode binary data to Base64
     * 
     * @param data Binary data
     * @return Encoded text
     */
    public static String encodeBytes(byte[] data) {
        return Base64.getEncoder().encodeToString(data);
    }
    
    /**
     * Decode Base64 to binary data
     * Decode Base64 to binary data
     * 
     * @param encodedText Encoded text
     * @return Binary data
     */
    public static byte[] decodeToBytes(String encodedText) {
        return Base64.getDecoder().decode(encodedText);
    }
    
    /**
     * Demo program
     */
    public static void main(String[] args) {
        System.out.println("=== Base64 Encoding Demo ===\n");
        
        String originalText = "Hello World!";
        System.out.println("Original: " + originalText);
        
        String encoded = encode(originalText);
        System.out.println("Encoded: " + encoded);
        
        String decoded = decode(encoded);
        System.out.println("Decoded: " + decoded);
        
        // Another example
        System.out.println("\n--- Another Example ---");
        String text2 = "Java Programming 2026!";
        System.out.println("Original: " + text2);
        
        String enc2 = encode(text2);
        System.out.println("Encoded: " + enc2);
        
        String dec2 = decode(enc2);
        System.out.println("Decoded: " + dec2);
        
        // URL-safe Base64 example
        System.out.println("\n--- URL-Safe Encoding ---");
        String urlText = "https://example.com/api?key=value&data=test";
        System.out.println("Original: " + urlText);
        
        String urlEncoded = encodeUrlSafe(urlText);
        System.out.println("Encoded: " + urlEncoded);
        
        String urlDecoded = decodeUrlSafe(urlEncoded);
        System.out.println("Decoded: " + urlDecoded);
        
        // Binary data example
        System.out.println("\n--- Binary Data Example ---");
        byte[] binaryData = {72, 101, 108, 108, 111}; // "Hello" in ASCII
        String binaryEncoded = encodeBytes(binaryData);
        System.out.println("Encoded: " + binaryEncoded);
        
        byte[] binaryDecoded = decodeToBytes(binaryEncoded);
        String binaryText = new String(binaryDecoded);
        System.out.println("Decoded: " + binaryText);
    }
}

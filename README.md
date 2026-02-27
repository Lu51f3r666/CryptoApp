# Encryption & Decryption Program

## Project Description

This is a comprehensive Java program implementing the **5 most famous encryption and decryption methods**:

1. **Caesar Cipher** - Classic substitution cipher
2. **Vigenere Cipher** - Polyalphabetic substitution cipher
3. **AES Encryption** - Advanced Encryption Standard
4. **RSA Encryption** - Asymmetric encryption
5. **Base64 Encoding** - Binary-to-text encoding

---

## How to Run

### Method 1: Run the Main Program

```bash
# Compile all files
javac *.java

# Run main program
java CryptoApp
```

### Method 2: Run Each Class Separately

```bash
# Caesar Cipher
javac CaesarCipher.java
java CaesarCipher

# Vigenere Cipher
javac VigenereCipher.java
java VigenereCipher

# AES Encryption
javac AESEncryption.java
java AESEncryption

# RSA Encryption
javac RSAEncryption.java
java RSAEncryption

# Base64 Handler
javac Base64Handler.java
java Base64Handler
```

---

## Project Structure

```
java app/
├── CryptoApp.java          # Main application
├── CaesarCipher.java       # Caesar Cipher
├── VigenereCipher.java     # Vigenere Cipher
├── AESEncryption.java      # AES Encryption
├── RSAEncryption.java      # RSA Encryption
├── Base64Handler.java      # Base64 Encoding
└── README.md               # This file
```

---

## Encryption Methods Explained

### 1. Caesar Cipher
- **Type:** Substitution cipher
- **How it works:** Shifts letters by a fixed amount
- **Example:** Hello → Khoor (shift = 3)
- **Usage:** Educational

### 2. Vigenere Cipher
- **Type:** Polyalphabetic cipher
- **How it works:** Uses a keyword for encryption
- **Example:** Hello + KEY → Rijvs
- **Usage:** More secure than Caesar

### 3. AES Encryption
- **Type:** Symmetric encryption
- **How it works:** Uses one secret key for encryption and decryption
- **Key size:** 128-bit (16 characters)
- **Usage:** Strong encryption for sensitive data

### 4. RSA Encryption
- **Type:** Asymmetric encryption
- **How it works:** Uses public key for encryption and private key for decryption
- **Key size:** 2048-bit
- **Usage:** Secure communications

### 5. Base64 Encoding
- **Type:** Binary-to-text encoding
- **How it works:** Converts binary data to text
- **Example:** Hello → SGVsbG8=
- **Usage:** Data transfer over internet

---

## Usage Examples

### From Main Program

```
1. Choose encryption method from menu
2. Choose encrypt or decrypt
3. Enter text and key (if required)
4. Get the result
```

### Code Examples

```java
// Caesar Cipher
String encrypted = CaesarCipher.encrypt("Hello", 3);
String decrypted = CaesarCipher.decrypt(encrypted, 3);

// Vigenere Cipher
String encrypted = VigenereCipher.encrypt("Hello", "KEY");
String decrypted = VigenereCipher.decrypt(encrypted, "KEY");

// AES Encryption
String encrypted = AESEncryption.encrypt("Hello", "MySecretKey12345");
String decrypted = AESEncryption.decrypt(encrypted, "MySecretKey12345");

// RSA Encryption
RSAEncryption rsa = new RSAEncryption();
String encrypted = rsa.encrypt("Hello");
String decrypted = rsa.decrypt(encrypted);

// Base64
String encoded = Base64Handler.encode("Hello");
String decoded = Base64Handler.decode(encoded);
```

---

## Encryption Methods Comparison

| Method | Security | Speed | Use Case |
|--------|----------|-------|----------|
| Caesar | Weak | Very Fast | Educational |
| Vigenere | Medium | Fast | Educational |
| AES | Very Strong | Fast | Sensitive data |
| RSA | Very Strong | Slow | Keys & short messages |
| Base64 | None | Very Fast | Data encoding |

---

## Project Information

**Language:** Java

**Requirements:**
- Java JDK 8 or higher
- Any text editor or IDE

**Features:**
- ✅ 5 different encryption methods
- ✅ Interactive user-friendly interface
- ✅ Demo examples for each method
- ✅ Fully documented code
- ✅ English support

---

## Important Notes

1. **AES Encryption:**
   - Key must be 16 characters
   - Program auto-pads shorter keys
   - ⚠️ Save the key for decryption later!

2. **RSA Encryption:**
   - New keys are generated each time
   - Not suitable for very long texts
   - ⚠️ Can only decrypt with same keys

3. **Base64:**
   - Not real encryption, just encoding
   - Can be easily decoded
   - Used for data transfer

---

## Learning Objectives

✅ Learn encryption basics
✅ Understand symmetric vs asymmetric encryption
✅ Implement encryption algorithms in Java
✅ Use Java security libraries

---

## Author

**Name:** Your Name Here
**Date:** February 2026
**Course:** Software Engineering Assignment

---

## Security Warnings

⚠️ This program is for educational purposes only
⚠️ Don't use Caesar or Vigenere for sensitive data
⚠️ Use certified security libraries in production

---

## Support

If you encounter any issues, please:

1. Check Java version
2. Ensure all files are compiled
3. Read error messages carefully

---

**Happy Learning!** 🎉

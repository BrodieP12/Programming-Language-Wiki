package org.example.shared;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

public class NotSus {

    private static final String AES_ALGORITHM = "AES";
    private static final String AES_TRANSFORMATION = "AES/GCM/NoPadding"; // GCM provides Authenticated Encryption
    private static final int AES_KEY_SIZE_BITS = 256; // Or 128, 192
    private static final int GCM_IV_LENGTH_BYTES = 12; // Recommended for GCM
    private static final int GCM_TAG_LENGTH_BITS = 128; // Authentication tag length in bits

    private SecretKey secretKey;

    /**
     * Constructor to initialize with an existing Base64 encoded key.
     * In a real application, this key would be loaded from a secure source.
     *
     * @param base64EncodedKey The Base64 encoded AES key.
     */
    public NotSus(String base64EncodedKey) {
        byte[] decodedKey = Base64.getDecoder().decode(base64EncodedKey);
        // Create SecretKeySpec for the AES key
        this.secretKey = new SecretKeySpec(decodedKey, 0, decodedKey.length, AES_ALGORITHM);
    }

    /**
     * Generates a new AES key and returns it as a Base64 encoded string.
     * This should be done once, and the key stored securely.
     *
     * @return Base64 encoded string of the new AES key.
     * @throws NoSuchAlgorithmException If AES algorithm is not available.
     */
    public static String generateNewKeyBase64() throws NoSuchAlgorithmException {
        KeyGenerator keyGen = KeyGenerator.getInstance(AES_ALGORITHM);
        keyGen.init(AES_KEY_SIZE_BITS, SecureRandom.getInstanceStrong()); // Use a strong RNG
        SecretKey newKey = keyGen.generateKey();
        return Base64.getEncoder().encodeToString(newKey.getEncoded());
    }

    /**
     * Encrypts the given plaintext.
     *
     * @param plainText The text to encrypt.
     * @return An EncryptedPayload containing the Base64 encoded ciphertext and IV.
     * @throws Exception If encryption fails.
     */
    public EncryptedPayload encrypt(String plainText) throws Exception {
        // 1. Generate a new IV for each encryption. IV must be unique.
        byte[] iv = new byte[GCM_IV_LENGTH_BYTES];
        SecureRandom random = SecureRandom.getInstanceStrong();
        random.nextBytes(iv);

        // 2. Get Cipher instance
        Cipher cipher = Cipher.getInstance(AES_TRANSFORMATION);

        // 3. Create GCMParameterSpec
        GCMParameterSpec gcmParameterSpec = new GCMParameterSpec(GCM_TAG_LENGTH_BITS, iv);

        // 4. Initialize Cipher for ENCRYPT_MODE
        //    This is where you "set up AES with the key" and IV for encryption.
        cipher.init(Cipher.ENCRYPT_MODE, this.secretKey, gcmParameterSpec);

        // 5. Perform encryption
        byte[] cipherTextBytes = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));

        // Return Base64 encoded IV and ciphertext
        return new EncryptedPayload(
                Base64.getEncoder().encodeToString(cipherTextBytes),
                Base64.getEncoder().encodeToString(iv)
        );
    }

    /**
     * Decrypts the given ciphertext.
     *
     * @param base64CipherText The Base64 encoded ciphertext.
     * @param base64Iv         The Base64 encoded IV used for encryption.
     * @return The decrypted plaintext.
     * @throws Exception If decryption fails (e.g., wrong key, tampered ciphertext, wrong IV).
     */
    public String decrypt(String base64CipherText, String base64Iv) throws Exception {
        System.out.println(base64CipherText);
        System.out.println(base64Iv);
        byte[] cipherTextBytes = Base64.getDecoder().decode(base64CipherText);
        byte[] iv = Base64.getDecoder().decode(base64Iv);

        // 1. Get Cipher instance
        Cipher cipher = Cipher.getInstance(AES_TRANSFORMATION);

        // 2. Create GCMParameterSpec
        GCMParameterSpec gcmParameterSpec = new GCMParameterSpec(GCM_TAG_LENGTH_BITS, iv);

        // 3. Initialize Cipher for DECRYPT_MODE
        //    This is where you "set up AES with the key" and IV for decryption.
        cipher.init(Cipher.DECRYPT_MODE, this.secretKey, gcmParameterSpec);

        // 4. Perform decryption
        byte[] decryptedBytes = cipher.doFinal(cipherTextBytes);

        return new String(decryptedBytes, StandardCharsets.UTF_8);
    }

    /**
     * Helper class to hold encrypted data (ciphertext and IV).
     */
    public static class EncryptedPayload {
        public final String cipherTextBase64;
        public final String ivBase64;

        public EncryptedPayload(String cipherTextBase64, String ivBase64) {
            this.cipherTextBase64 = cipherTextBase64;
            this.ivBase64 = ivBase64;
        }
    }

    public static void main(String[] args) {
        try {
            // --- STEP 1: Key Management (Crucial!) ---
            // Option A: Generate a new key (do this once and store it securely!)
            //String myNewKeyBase64 = NotSus.generateNewKeyBase64();
            //System.out.println("Generated AES Key (Store this securely!): " + myNewKeyBase64);

            // Option B: Use an existing key (e.g., loaded from a secure configuration/secrets manager)
            // For this demo, we'll use a placeholder key.
            // ** REPLACE THIS WITH YOUR ACTUAL SECURELY STORED KEY IN A REAL APP **
            // A 256-bit key is 32 bytes, which is 44 characters in Base64 (including padding if any).
            // Example key generated by generateNewKeyBase64(): "your_generated_base64_key_here"
            // Let's generate one for the purpose of this runnable example if you don't have one.
            String keyToUseBase64;
            // keyToUseBase64 = AesGcmEncryptionSetup.generateNewKeyBase64(); // Uncomment to generate a fresh key
            // System.out.println("Using generated key for this run: " + keyToUseBase64);
            // For a consistent demo run if you don't want to generate each time:
            keyToUseBase64 = "CBiSiaTRCicj51J1fb7Jbsolhjp1z2b5G7jvhs+4wj0="; // Example 256-bit key

            // --- STEP 2: Initialize the Encryption Service with the Key ---
            NotSus aesEncryptor = new NotSus(keyToUseBase64);

            // --- STEP 3: Encrypt Data ---
            //String originalPlaintext = "This is a secret message! Timestamp: " + System.currentTimeMillis();
            //System.out.println("Original Plaintext: " + originalPlaintext);

            //EncryptedPayload encryptedData = aesEncryptor.encrypt(originalPlaintext);
            //System.out.println("Encrypted Ciphertext (Base64): " + encryptedData.cipherTextBase64);
            //System.out.println("IV (Base64): " + encryptedData.ivBase64);

            // (At this point, you would typically store encryptedData.cipherTextBase64 and encryptedData.ivBase64)

            // --- STEP 4: Decrypt Data (e.g., when you need to retrieve it) ---
            // Assume you've retrieved the ciphertext and IV from storage
            //String retrievedCipherText = encryptedData.cipherTextBase64;
            //String retrievedIv = encryptedData.ivBase64;

            String decryptedPlaintext = aesEncryptor.decrypt("HfLureOQMStshmp7A/tKugJDO1/0NQVsavoJ", "1qTOzhgMA67o2E3");
            System.out.println("Decrypted Plaintext: " + decryptedPlaintext);

            // --- STEP 5: Verify ---
//            if (originalPlaintext.equals(decryptedPlaintext)) {
//                System.out.println("SUCCESS: Original and decrypted texts match!");
//            } else {
//                System.err.println("ERROR: Decryption failed or texts do not match!");
//            }

        } catch (Exception e) {
            System.err.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

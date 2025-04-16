package org.example.shared;

import java.nio.charset.StandardCharsets;

public class ImageUtils {

    /**
     * Detects the MIME type of an image based on its byte signature (magic number).
     * Supports PNG, JPEG, GIF, WebP, and SVG.
     *
     * @param data The image data as byte array.
     * @return The appropriate MIME type string.
     */
    public static String detectMimeType(byte[] data) {
        if (data == null || data.length < 4) {
            return "application/octet-stream"; // fallback
        }

        // PNG
        if (data[0] == (byte) 0x89 && data[1] == 0x50 && data[2] == 0x4E && data[3] == 0x47) {
            return "image/png";
        }

        // JPEG
        if ((data[0] & 0xFF) == 0xFF && (data[1] & 0xFF) == 0xD8) {
            return "image/jpeg";
        }

        // GIF
        if (data[0] == 0x47 && data[1] == 0x49 && data[2] == 0x46) {
            return "image/gif";
        }

        // WebP (RIFF....WEBP)
        if (data.length >= 12 &&
                data[0] == 'R' && data[1] == 'I' && data[2] == 'F' && data[3] == 'F' &&
                data[8] == 'W' && data[9] == 'E' && data[10] == 'B' && data[11] == 'P') {
            return "image/webp";
        }

        // SVG (starts with <svg)
        String text = new String(data, StandardCharsets.UTF_8).trim();
        if (text.startsWith("<svg")) {
            return "image/svg+xml";
        }

        // TODO: Add more formats like BMP, TIFF if needed

        return "application/octet-stream";
    }
}
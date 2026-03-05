package com.coding.vehicle.Constants;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

public class TokenUtil {
    private static final Map<String, TokenInfo> TOKEN_STORE = new HashMap<>(); // In-memory token store
    private static final int TOKEN_LENGTH = 32; // Bytes for token
    private static final long EXPIRATION_TIME = 600000; // 30 minutes in milliseconds

    private static class TokenInfo {
        String username;
        long expirationTime;

        TokenInfo(String username, long expirationTime) {
            this.username = username;
            this.expirationTime = expirationTime;
        }
    }
    public static String generateToken(String userName){


        SecureRandom random = new SecureRandom();
        byte[] bytes = new byte[TOKEN_LENGTH];
        random.nextBytes(bytes);
        String token = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
        TOKEN_STORE.put(token, new TokenInfo(userName, System.currentTimeMillis() + EXPIRATION_TIME));
        return token;
    }

    public static String validateToken(String token) {
        TokenInfo tokenInfo = TOKEN_STORE.get(token);
        if (tokenInfo == null) {
            return null; // Token doesn't exist
        }
        if (System.currentTimeMillis() > tokenInfo.expirationTime) {
            TOKEN_STORE.remove(token); // Remove expired token
            return null; // Token expired
        }
        return tokenInfo.username; // Return associated username
    }
}

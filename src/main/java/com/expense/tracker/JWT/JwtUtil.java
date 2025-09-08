
package com.expense.tracker.JWT;

import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Date;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    private static final Logger logger = LoggerFactory.getLogger(JwtUtil.class);
    private String secretKey = "";

    public JwtUtil() {
        logger.info("Initializing JwtUtil...");
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("HmacSHA256");
            SecretKey key = keyGenerator.generateKey();
            secretKey = Base64.getEncoder().encodeToString(key.getEncoded());
            logger.info("Generated secret key: {}", secretKey);
        } catch (NoSuchAlgorithmException e) {
            logger.error("Error initializing JwtUtil: {}", e.getMessage(), e);
        }
    }

    public String generateToken(String username) {
        logger.info("Generating token for username: {}", username);
        try {
            String genToken = Jwts.builder()
                    .setSubject(username)
                    .setIssuedAt(new Date())
                    .setExpiration(new Date(System.currentTimeMillis() + 86400000)) // 1 day expiration
                    .signWith(getKey(), io.jsonwebtoken.SignatureAlgorithm.HS256)
                    .compact();
            logger.info("Generated token: {}", genToken);
            return genToken;
        } catch (Exception e) {
            logger.error("Error generating token for username {}: {}", username, e.getMessage(), e);
            throw new RuntimeException("Token generation failed", e);
        }
    }

    public boolean validateToken(String token, UserDetails userDetails) {
        logger.info("Validating token: {}", token);
        try {
            String extractedUsername = extractUserName(token);
            boolean isValid = extractedUsername.equals(userDetails.getUsername());
            logger.info("Token validation result for username {}: {}", userDetails.getUsername(), isValid);
            return isValid;
        } catch (Exception e) {
            logger.error("Error validating token: {}", e.getMessage(), e);
            return false;
        }
    }

    public String extractUserName(String token) {
        logger.info("Extracting username from token: {}", token);
        try {
            String username = Jwts.parserBuilder()
                    .setSigningKey(getKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody()
                    .getSubject();
            logger.info("Extracted username: {}", username);
            return username;
        } catch (io.jsonwebtoken.io.DecodingException e) {
            logger.error("Error decoding token: {}", token, e);
            throw new IllegalArgumentException("Invalid token format", e);
        } catch (Exception e) {
            logger.error("Error parsing token: {}", token, e);
            throw new IllegalArgumentException("Token validation failed", e);
        }
    }

    private Key getKey() {
        logger.info("Retrieving signing key...");
        try {
            byte[] keyBytes = Base64.getDecoder().decode(secretKey);
            Key key = Keys.hmacShaKeyFor(keyBytes);
            logger.info("Signing key retrieved successfully");
            return key;
        } catch (Exception e) {
            logger.error("Error retrieving signing key: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to retrieve signing key", e);
        }
    }
}

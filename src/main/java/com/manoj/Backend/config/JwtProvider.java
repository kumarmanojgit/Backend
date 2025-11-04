
package com.manoj.Backend.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.Authentication;

import javax.crypto.SecretKey;
import java.util.Date;

public class JwtProvider {

    static SecretKey key = Keys.hmacShaKeyFor(JwtConstant.SECRET_KEY.getBytes());

    // Creates a signed JWT containing the user’s email and expiry.
    public static String generateToken(Authentication auth) {
        return Jwts.builder()
                .setIssuedAt(new Date()) // when the token was created
                .setExpiration(new Date(new Date().getTime() + 864000000)) // expires after 10 days
                .claim("email", auth.getName()) // store user's email inside the token
                .signWith(key) // sign token with secret key
                .compact(); // convert to string (the final JWT)
    }

    // Takes a JWT string, verifies it, extracts email, and returns as string.
    // When client calls a protected API (e.g., /api/projects), it sends the token in the header.
    //getEmailFromToken(String jwt):
    //Verifies the token is valid and not expired.
    //Extracts the user’s email from the token.
    //With the email, backend can fetch the user from DB and confirm their identity.
    public static String getEmailFromToken(String jwt) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(jwt)
                .getBody();

        return String.valueOf(claims.get("email"));
    }
}

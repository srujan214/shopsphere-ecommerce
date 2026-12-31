package com.shopsphere.service;//this class for jwt token generation

import java.util.Date;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Value;//Value allow spring to inject value from application.properties
import org.springframework.stereotype.Service;
import io.jsonwebtoken.security.Keys;//provide the methods to create cryptographic keys
import io.jsonwebtoken.io.Decoders;//Decodes our base64 secret into bytes
import javax.crypto.SecretKey;//java type representing a secret cryptographic keys
/* remember application.properties is base64 text*/

@Service//tells spring that this is service component : - have logic

public class JwtService {//JwtService is our class name

    @Value("${jwt.secret}")//tells spring go fetch jwt.secret form application.properties and inject value here
    private String secret;//only this class can access this directly

    @Value("${jwt.expiration}")//spring fetch value from application.properties
    private long expiration;//Stores how long out JWT remain valid (900000 milisec)


    //creating a method
    private SecretKey getSigningKey(){//secretKey is return type and getsigningkey is our method name (no parameter require )
        byte[] keyBytes=Decoders.BASE64.decode(secret);//an array of bytes
        return Keys.hmacShaKeyFor(keyBytes);/*this create a cryptographic signing key from bytes using the HMAC algorithm
               JJWT will use this key to sign and varify the token */
    }

    public String generateToken(String email){
        return Jwts.builder()
                .subject(email)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+expiration))
                .signWith(getSigningKey())
                .compact();
    }

    public String extractEmail(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    public boolean isTokenValid(String token, String email) {
        String extractedEmail = extractEmail(token);
        return extractedEmail.equals(email);
    }
}
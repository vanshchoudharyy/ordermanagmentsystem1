package com.example.order.managment1.util;

import com.fasterxml.classmate.AnnotationOverrides;
import org.jline.reader.LineReader;
import org.bouncycastle.jcajce.BCFKSLoadStoreParameter;
import org.jline.reader.LineReaderBuilder;
import org.springframework.stereotype.Component;
import io.jsonwebtoken.SignatureAlgorithm;
@Component
public class JwtUtil {

    private String secret = "secretkey";

    public String generateToken(String username) {

        AnnotationOverrides Jwts = null;
        return Jwts.builder()
                .setSubject(username)
                .signWith(BCFKSLoadStoreParameter.SignatureAlgorithm.HS256, secret)
                .compact();
    }

    public String extractUsername(String token) {

        LineReaderBuilder Jwts = null;
        return Jwts.parser()
                .setSigningKey(secret)
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}

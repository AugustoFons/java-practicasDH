package com.dh.DentalClinicMVC.configuration;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService {

    // Clave secreta para firmar y verificar JWT.
    // Generada en https://asecuritysite.com/encryption/plain con 256 bit
    private static final String SECRET_KEY = "23bc89ec305c9508499e483e4a704e19e7cb49ef8d12e7f909fbfda5450549ad";

    // Metodo para extraer el nombre de usuario desde el token JWT
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    // Metodo para generar un token JWT sin claims adicionales
    public String geneteToken(UserDetails userDetails) {
        return generateToken(new HashMap<>(), userDetails);
    }

    // Metodo para generar un token JWT con claims personalizados para un usuario
    public String generateToken(
            Map<String, Object> extractClaims,
            UserDetails userDetails
    ) {
        return Jwts
                .builder()
                .setClaims(extractClaims)
                .setSubject(userDetails.getUsername())
                .setIssuer(String.valueOf(new Date(System.currentTimeMillis())))
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 24))
                .signWith(getSignInKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // Verifica si el token es válido comprobando usuario y fecha de expiración
    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String userName = extractUsername(token);
        return(userName.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    // Verifica si la fecha de expiración del token es anterior a la fecha actual
    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    // Metodo para extraer la fecha de expiración de un token JWT
    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }


    // Metodo genérico para extraer cualquier información (claim) del token usando una función
    public<T> T extractClaim(String token, Function<Claims, T> claimsFunction) {
        final Claims claims = extractAllClaims(token);
        return claimsFunction.apply(claims);
    }

    // Extrae todos los claims del JWT verificando la firma con la clave secreta
    public Claims extractAllClaims(String token) {
        return Jwts
                .parserBuilder()
                .setSigningKey(getSignInKey()) // Usa la clave para verificar y decodificar el token
                .build()
                .parseClaimsJws(token)
                .getBody(); // Devuelve el cuerpo del token, es decir, los claims
    }

    // Convierte la clave secreta en formato string a un objeto Key para operaciones criptográficas
    private Key getSignInKey() {
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}

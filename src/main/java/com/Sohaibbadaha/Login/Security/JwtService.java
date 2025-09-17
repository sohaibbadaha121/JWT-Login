package com.Sohaibbadaha.Login.Security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.websocket.Decoder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.*;
import java.util.function.Function;

@Service
public class JwtService {
    @Value("${application.security.jwt.expriation}")
    private long jwtEX;
    @Value("${application.security.jwt.secret-key}")
    private String key;

    public String extractUserName(String token){
        return extractClaims(token , Claims::getSubject);

    }
    public <T> T extractClaims(String token, Function<Claims, T> claimsTFunction){
        final Claims claims =extractAllClaims(token);
        return claimsTFunction.apply(claims);
    }
    private Claims extractAllClaims(String token){
        return Jwts
                .parserBuilder()
                .setSigningKey(getSingInKey())
                .build()
                .parseClaimsJws(token)
                .getBody();

    }

    public String generateToken(UserDetails userDetails){
        return generate(new HashMap<>(),userDetails);
    }

    public String generate(Map<String,Object> claims, UserDetails userDetails){
        return bulidToken(claims , userDetails ,jwtEX);
    }

    public String bulidToken(Map<String, Object> claims, UserDetails userDetails ,long jwtEX ){
        var authorities = userDetails.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList();
        return Jwts.builder().setClaims(claims).setSubject(userDetails.getUsername())
                .setIssuedAt( new Date(System.currentTimeMillis()))
                .setExpiration( new Date(System.currentTimeMillis()+ jwtEX))
                .claim("authorities" ,authorities)
                .signWith(getSingInKey())
                .compact();

    }
    public boolean valid(String token ,UserDetails userDetails){
        final String username= extractUserName(token);
        return (username.equals(userDetails.getUsername())) && isTokenExpired(token);
    }
    private boolean isTokenExpired(String token){
        return extractExpiration(token).before(new Date());

    }
    private Date extractExpiration(String token){
        return extractClaims(token,Claims::getExpiration);
    }
    private Key getSingInKey(){
        byte [] keyBytes = Decoders.BASE64.decode(key);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}

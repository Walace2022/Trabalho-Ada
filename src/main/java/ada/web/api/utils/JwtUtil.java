package ada.web.api.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.function.Function;

public class JwtUtil {

    public String generateToken(String username) {

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 86400000))
                .signWith(getSecretKey())
                .compact();
    }

    public String refreshToken(String oldToken) {
        var username = getParser()
                .parseClaimsJws(removeBearer(oldToken))
                .getBody()
                .getSubject();

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 86400000))
                .signWith(getSecretKey())
                .compact();
    }

    public String generateTokenWithPermissions(String username, List<String> permissions) {
        return Jwts.builder()
                .setSubject(username)
                .claim("roles", permissions)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 86400000))
                .signWith(getSecretKey())
                .compact();
    }

    @SuppressWarnings("unchecked")
    public List<String> getPermissionsForToken(String token) {
        var claims = getParser()
                .parseClaimsJws(token)
                .getBody();
        return claims.get("roles", List.class);
    }

    private JwtParser getParser(){
        return Jwts.parserBuilder()
                .setSigningKey(getSecretKey())
                .build();
    }

    private SecretKey getSecretKey(){
        String SECRET_KEY = "41+ZA9nTW3g1nFycuNP18Ej79/1izGfe6leQq2dAM1rxYdggHT3vIjFbBmHm2GEZWi4Nj2ydhVlGlkjjbT3Kbfy2tlWAvZXY/MS7qe8p6RBHC0ZyGqWl7ZkqIHAc/Zvm6Ou7jOEMPs5ja2zDNJdhkB17M3uGeqr3ef6jqhpWw++XKYxSmicbOqmkF42ABJch74ETFby0phkXyFHxP9LMl4bUZRubv6fwx8fwiIQP4HdsvjY3kyGsF5nrEcCv3dNOJKE4yXpaByScYvv7TZpwTpxW4tzEyLwVwSC+SvUOxXdQ4qr3u3QehkKerndA5QJxxRE8sCCmkBVkbwCbhVbfWA==";
        return Keys.hmacShaKeyFor(Base64.getDecoder().decode(SECRET_KEY));
    }

    private String removeBearer(String token){
        return token.replaceFirst("^Bearer ", "");
    }

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public <T> T extractClaim(String token, Function<Claims, T> resolver) {
        final Claims claims = extractAllClaims(token);
        return resolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSecretKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean isTokenValid(String token, UserDetails userDetails) {
        return userDetails.getUsername().equals(extractUsername(token))
                && !isExpired(token);
    }

    private boolean isExpired(String token) {
        return extractClaim(token, Claims::getExpiration).before(new Date());
    }

}

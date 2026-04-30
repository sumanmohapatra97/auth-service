package com.ecommerce.authService.security;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	@Value("${jwt.secret}")
	private String secretKey;

	@Value("${jwt.expiration}")
	private long expirationTime;

	/**
	 * JWT consists of HEADER.PAYLOAD.SIGNATURE
	 * Here SIGNATURE - 3rd part is created using HMAC algorithm
	 * By default HS256 -> HMAC + SHA-256 is used
	 * @param username
	 * @return
	 */
	public String generateToken(String username) {
		return Jwts.builder().setSubject(username).setIssuedAt(new Date(System.currentTimeMillis()))
				.setExpiration(new Date(System.currentTimeMillis() + expirationTime))
				.signWith(Keys.hmacShaKeyFor(secretKey.getBytes())).compact();
	}

	/**
	 * Not required as of now as it is used in JWT Auth filter
	 * @param token
	 * @return
	 */
	public String extractUsername(String token) {
		return Jwts.parserBuilder().setSigningKey(secretKey.getBytes()).build().parseClaimsJws(token).getBody()
				.getSubject();
	}
}

package com.college.server_2027_year_b.utils;

import org.springframework.stereotype.Component;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.security.SecureRandom;
import java.util.Base64;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class TokenService {

    private final SecureRandom random = new SecureRandom();

    private final Map<String, Session> sessions =
            new ConcurrentHashMap<>();

    private record Session(int userId, Instant expiresAt) {}

    public String createToken(int userId) {

        sessions.entrySet().removeIf(entry ->
                !Instant.now().isBefore(entry.getValue().expiresAt()));

        byte[] bytes = new byte[32];
        String token;

        do {
            random.nextBytes(bytes);

            token = Base64.getUrlEncoder()
                    .withoutPadding()
                    .encodeToString(bytes);

        } while (sessions.putIfAbsent(
                token,
                new Session(
                        userId,
                        Instant.now().plusSeconds(7200)
                )
        ) != null);

        return token;
    }

    public int requireUserId(String authorization) {

        if (authorization == null ||
                !authorization.startsWith("Bearer ")) {

            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Missing token"
            );
        }

        String token = authorization.substring(7);

        Session session = sessions.get(token);

        if (session == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Invalid token"
            );
        }

        if (!Instant.now().isBefore(session.expiresAt())) {

            sessions.remove(token, session);

            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Expired token"
            );
        }

        return session.userId();
    }

    public void logout(String authorization) {

        requireUserId(authorization);

        String token = authorization.substring(7);

        sessions.remove(token);
    }
}
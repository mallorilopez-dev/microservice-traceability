package co.com.pragma.domain.spi;

import io.jsonwebtoken.Claims;

public interface IJwtProviderPort {
    Claims validateAndGetClaims(String token);
}

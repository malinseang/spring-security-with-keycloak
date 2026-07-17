package co.istad.productapisimpledemo.dto.auth;

public record RegisterResponse(
        String id,
        String username,
        String email,
        String firstname,
        String lastname,
        String gender,
        String biography
) {
}

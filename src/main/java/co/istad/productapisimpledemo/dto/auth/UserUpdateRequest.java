package co.istad.productapisimpledemo.dto.auth;

import lombok.Builder;
//note: use validation(@NotNull,...)
@Builder
public record UserUpdateRequest(

        String firstName,
        String lastName,
        String gender,
        String biography,
        String profileUrl
) {
}

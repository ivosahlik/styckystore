package cz.ivosahlik.stickers_store.dto;

public record LoginResponseDto(String message, UserDto user, String jwtToken) {
}

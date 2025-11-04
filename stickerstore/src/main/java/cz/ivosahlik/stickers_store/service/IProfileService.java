package cz.ivosahlik.stickers_store.service;

import cz.ivosahlik.stickers_store.dto.ProfileRequestDto;
import cz.ivosahlik.stickers_store.dto.ProfileResponseDto;

public interface IProfileService {

    ProfileResponseDto getProfile();

    ProfileResponseDto updateProfile(ProfileRequestDto profileRequestDto);
}

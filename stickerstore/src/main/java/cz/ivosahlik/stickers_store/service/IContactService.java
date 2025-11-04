package cz.ivosahlik.stickers_store.service;

import cz.ivosahlik.stickers_store.dto.ContactRequestDto;
import cz.ivosahlik.stickers_store.dto.ContactResponseDto;

import java.util.List;

public interface IContactService {

    boolean saveContact(ContactRequestDto contactRequestDto);

    List<ContactResponseDto> getAllOpenMessages();

    void updateMessageStatus(Long contactId, String status);
}

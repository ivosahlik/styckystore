package cz.ivosahlik.stickers_store.service;

import cz.ivosahlik.stickers_store.dto.PaymentIntentRequestDto;
import cz.ivosahlik.stickers_store.dto.PaymentIntentResponseDto;

public interface IPaymentService {

    PaymentIntentResponseDto createPaymentIntent(PaymentIntentRequestDto requestDto);
}

package cz.ivosahlik.stickers_store.service;

import cz.ivosahlik.stickers_store.dto.ProductDto;

import java.util.List;

public interface IProductService {

    List<ProductDto> getProducts();
}

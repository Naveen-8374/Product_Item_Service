package com.akhm.item.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.akhm.item.exception.ApplicationException;
import com.akhm.item.exception.DuplicateItemCodeException;
import com.akhm.item.repository.ProductItemEntityRepository;
import com.akhm.item.repository.entity.ProductItemEntity;
import com.akhm.item.service.ProductItemService;
import com.akhm.item.service.dto.ProductItemDTO;
import com.akhm.item.service.dto.SaveProductItemDTO;
import com.akhm.item.service.mapper.ProductItemMapper;
import com.sun.jdi.request.InvalidRequestStateException;

import lombok.extern.slf4j.Slf4j;

@Service
@Transactional
@Slf4j
public class ProductItemServiceImpl implements ProductItemService {

	@Autowired
	private final ProductItemEntityRepository productItemEntityRepository;
	@Autowired
	private final ProductItemMapper productItemMapper;

	public ProductItemServiceImpl(ProductItemEntityRepository productItemEntityRepository,
			ProductItemMapper productItemMapper) {
		super();
		this.productItemEntityRepository = productItemEntityRepository;
		this.productItemMapper = productItemMapper;
	}

	@Transactional
	@Override
	public ProductItemDTO saveProductItems(SaveProductItemDTO saveProductItemDTO) {

		log.info("saveProductItems() started");
		if (saveProductItemDTO == null) {

			log.error("saveProductItemDTO is null");
			throw new InvalidRequestStateException("Request body must be entered");
		}
		if (productItemEntityRepository.existsByItemCode(saveProductItemDTO.getItemCode())) {

			log.warn("duplicate item code found : {}", saveProductItemDTO.getItemCode());
			throw new DuplicateItemCodeException("item code must be unique");
		}
		try {
			ProductItemEntity productItemEntity = productItemMapper.toEntity(saveProductItemDTO);
			log.debug("mapped productItemEntity :{}", productItemEntity);

			if (productItemEntity != null) {
				
				ProductItemEntity savedProductItemEntity = productItemEntityRepository.save(productItemEntity);

				if (savedProductItemEntity != null) {
					
					log.info("productitem saved successfully with id :{}", savedProductItemEntity.getProductItemId());
					return productItemMapper.toDTO(savedProductItemEntity);
				}
			}

		} catch (Exception e) {

			log.error("Unknown error occured by while saving productitemdetails :{}", e.getMessage());
			throw new ApplicationException("fail to save product item", e);
		}
		log.info("saveProductItem() ended");
		return null;
	}

}

package com.akhm.item.repository.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "PRODUCT_ITEM_TL")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductItemEntity implements Serializable {
		
	private static final long serialVersionUID = 7497481857222711392L;
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	@Column(name = "PRODUCT_ITEM_ID")
	private UUID productItemId;
	@Column(name = "N_CATEGORY_ID", nullable = false, length = 50, unique = true)
	private Long categoryId;
	@Column(name = "N_PRODUCT_ID",nullable = false, length = 50, unique = true)
	private Long productId;
	@Column(name = "C_ITEM_NAME",nullable = false, length = 50, unique = false)
	private String itemName;
	@Column(name = "C_ITEM_DESCRIPTION",nullable = false, length = 500, unique = true)
	private String itemDescription;
	@Column(name = "C_ITEM_CODE",nullable = false, length = 500, unique = true)
	private String itemCode;
	@Column(name = "C_ITEM_IMAGE")
	private String itemImage;
	@Column(name = "N_ITEM_QUANTITY",nullable = false, length = 50, unique = false)
	private Integer itemQuantity;
	@Column(name = "N_PRICE",nullable = false, length = 50, unique = false)
	private Double price;
	@Column(name = "C_STATUS",nullable = false, length = 50)
	private String status;
	@Column(name = "N_CREATED_BY")
	private Long createdBy;
	@Column(name = "N_UPDATED_BY")
	private Long updatedBy;
	@Column(name = "D_CREATED_AT")
	private LocalDateTime createdAt;
	@Column(name = "D_UPDATED_AT")
	private LocalDateTime updatedAt;

	@PrePersist
	public void prePersist() {
		this.createdAt = LocalDateTime.now();
	}

	@PreUpdate
	public void preUpdate() {
		this.updatedAt = LocalDateTime.now();
	}

}

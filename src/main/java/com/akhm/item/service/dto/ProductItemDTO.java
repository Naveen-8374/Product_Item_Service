package com.akhm.item.service.dto;

import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class ProductItemDTO extends SaveProductItemDTO{
	
	private static final long serialVersionUID = 6251554715552801928L;
	private UUID productItemId;
	private String status;
	private Long createdBy;
	private Long updatedBy;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;

}

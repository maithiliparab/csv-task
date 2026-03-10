package com.jsp.client.mapper;

import java.util.List;
import org.springframework.stereotype.Component;
import com.jsp.client.dto.MasterProductCsvDTO;
import com.kibocommerce.sdk.catalogadministration.models.ProductType;
@Component
public class ProductTypeMapper {
	public ProductType map(MasterProductCsvDTO csv) {

	    ProductType productType = new ProductType();

	    productType.setName(csv.getProductTypeName());

	    // ProductType must support BOTH Standard and Configurable
	    productType.setProductUsages(List.of("Standard", "Configurable"));

	    return productType;
	}

}
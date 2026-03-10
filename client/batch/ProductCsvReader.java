package com.jsp.client.batch;

import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

import com.jsp.client.dto.MasterProductCsvDTO;

@Configuration
public class ProductCsvReader {

	@Bean
	public FlatFileItemReader<MasterProductCsvDTO> reader() {

		FlatFileItemReader<MasterProductCsvDTO> reader = new FlatFileItemReader<>();

		reader.setResource(new ClassPathResource("PRODUCT.csv"));
		reader.setLinesToSkip(1);
		DelimitedLineTokenizer tokenizer = new DelimitedLineTokenizer();
		tokenizer.setDelimiter(",");
		tokenizer.setNames("operation", "attributeLabel", "administrationName", "attributeCode", "inputType",
				"dataType", "isOption", "isProperty", "values", "SearchableInStorefront", "productTypeName",
				"supportedUsageTypes", "productCode", "parentProductCode", "productName", "UPC",
				"productShortDescription", "productFullDescription", "localeCode", "isActive", "price", "salePrice",
				"isoCurrencyCode", "productUsage", "masterCatalogId", "catalogId", "categoryId", "manageStock",
				"outOfStockBehavior", "size_1", "color_1", "cost", "packageWidth", "packageLength", "packageHeight",
				"packageWeight", "heightUnit", "widthUnit", "lengthUnit", "weightUnit", "hasConfigurableOptions",
				"hasStandAloneOptions", "fulfillmentTypes", "rating", "seoUrl", "metaTitle", "metaDescription",
				"publishedState"

		);

		BeanWrapperFieldSetMapper<MasterProductCsvDTO> mapper = new BeanWrapperFieldSetMapper<>();
		mapper.setTargetType(MasterProductCsvDTO.class);
		DefaultLineMapper<MasterProductCsvDTO> lineMapper = new DefaultLineMapper<>();
		lineMapper.setLineTokenizer(tokenizer);
		lineMapper.setFieldSetMapper(mapper);

		reader.setLineMapper(lineMapper);

		return reader;
	}
}
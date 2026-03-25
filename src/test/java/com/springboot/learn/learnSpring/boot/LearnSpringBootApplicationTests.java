package com.springboot.learn.learnSpring.boot;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class LearnSpringBootApplicationTests {

	@Autowired
	ProductRepository productRepository;

	@Test
	void contextLoads() {
	}

	@Test
	void testRepository(){
        ProductEntity productEntity =  ProductEntity.builder().sku("Test123")
		 .title("TestTitle")
		 .price(BigDecimal.valueOf(123.45))
		 .quantity(12)
		 .build();
		 productRepository.save(productEntity);
	}


	@Test
	void getResponse(){
		List<ProductEntity> entities = productRepository.findAll();
		System.out.println(entities);
	}


	@Test
	void getResponseById(){
		Optional<ProductEntity> entities = productRepository.findById(2L);
		System.out.println(entities);
	}

	@Test
	void getResponseByTitle(){
		Optional<ProductEntity> titles = productRepository.findByTitle("TestTitle");
		System.out.println(titles);
	}


	@Test
	void getResponseByPrice(){
		Optional<ProductEntity> prices = productRepository.findByPrice(123.45);
		System.out.println(prices);
	}

	@Test
	void getResponseByPriceandTitle(){
		Optional<ProductEntity> prices = productRepository.getByPriceAndTitle(123.45,"TestTitle");
		System.out.println(prices);
	}

	@Test
	void getResponseByPriceorTitle(){
		Optional<ProductEntity> prices = productRepository.queryByPriceOrTitle(123.45,"TestTitle11");
		System.out.println(prices);
	}

	@Test
	void getResponseByLikeTitle(){
		Optional<ProductEntity> prices = productRepository.readByTitleLike("%Test%");
		System.out.println(prices);
	}


	@Test
	void getResponseTopTen(){
		Optional<ProductEntity> prices = productRepository.findTop10ByTitle("TestTitle");
		System.out.println(prices);
	}

	@Test
	void getResponseDistrict(){
		Optional<ProductEntity> prices = productRepository.findDistinctByTitle("TestTitle");
		System.out.println(prices);
	}

	@Test
	void getSingleRepository(){
		Optional<ProductEntity> res = productRepository.findByTitleAndSku("TestTitle","Test123");
		System.out.println(res);
	}

}

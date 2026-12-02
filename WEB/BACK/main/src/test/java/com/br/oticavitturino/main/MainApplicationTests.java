package com.br.oticavitturino.main;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import com.br.oticavitturino.main.config.TestContainersConfiguration;

@SpringBootTest
@Import(TestContainersConfiguration.class)
class MainApplicationTests {

	@Test
	void contextLoads() {
	}

}

package dev.farhan.movieist;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.context.annotation.Import;

@SpringBootTest
@Import(TestMongoConfig.class)
@ActiveProfiles("test")
public class MovieistApplicationTests {

	@Test
	void contextLoads() {
	}

}

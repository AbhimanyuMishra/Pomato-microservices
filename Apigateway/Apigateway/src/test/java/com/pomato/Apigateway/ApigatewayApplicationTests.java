package com.pomato.Apigateway;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.gateway.route.RouteDefinition;
import org.springframework.cloud.gateway.route.RouteDefinitionLocator;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@TestPropertySource(properties = {
		"spring.cloud.config.enabled=false",
		"spring.cloud.config.import-check.enabled=false",
		"eureka.client.enabled=false",
		"eureka.client.register-with-eureka=false",
		"eureka.client.fetch-registry=false"
})
class ApigatewayApplicationTests {

	@Autowired
	private RouteDefinitionLocator routeDefinitionLocator;

	@Test
	void contextLoads() {
	}

	@Test
	void routesEveryService() {
		List<String> routeIds = routeDefinitionLocator.getRouteDefinitions()
				.map(RouteDefinition::getId)
				.collectList()
				.block();

		assertThat(routeIds).containsExactlyInAnyOrder(
				"addressservice",
				"cart",
				"catalog",
				"deliveryservice",
				"notification",
				"orderservice",
				"identity",
				"paymentservice",
				"promotion",
				"restaurant",
				"review",
				"userservice");
	}
}

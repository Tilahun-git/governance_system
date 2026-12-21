package com.internship.governanceservice;

import com.internship.governanceservice.publisher.KafkaPolicyEventPublisher;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.kafka.KafkaAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest
@EnableAutoConfiguration(exclude = KafkaAutoConfiguration.class)
class GovernanceServiceApplicationTest {

    @MockitoBean                       // Spring Boot 3.4+ (replaces @MockBean)
    private KafkaPolicyEventPublisher kafkaPolicyEventPublisher;

    @Test
    void contextLoads() { }
}

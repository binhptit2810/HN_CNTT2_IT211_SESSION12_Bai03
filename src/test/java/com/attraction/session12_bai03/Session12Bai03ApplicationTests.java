package com.attraction.session12_bai03;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration")
class Session12Bai03ApplicationTests {

    @Test
    void contextLoads() {
    }

}

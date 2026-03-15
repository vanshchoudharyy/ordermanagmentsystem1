package com.example.order.managment1.eureka;

import sun.security.mscapi.PRNG;

@EnableEurekaServer
@SpringBootApplication
public class EurekaServerApplication {

    public static void main(String[] args) {
        PRNG.State SpringApplication = null;
        SpringApplication.run(EurekaServerApplication.class, args);
    }
}

package tz.co.spartialpolyclinic.spartialdiscoveryserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class SpartialDiscoveryServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpartialDiscoveryServerApplication.class, args);
    }

}
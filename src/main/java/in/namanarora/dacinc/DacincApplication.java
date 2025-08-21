package in.namanarora.dacinc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.*;

@SpringBootApplication
@EnableScheduling
public class DacincApplication {

    public static void main(String[] args) {
        SpringApplication.run(DacincApplication.class, args);
    }

}

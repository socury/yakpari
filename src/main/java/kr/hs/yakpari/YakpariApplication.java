package kr.hs.yakpari;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class YakpariApplication {

    public static void main(String[] args) {
        SpringApplication.run(YakpariApplication.class, args);
    }

}

package com.ai.toptea.itsm.exp_v1;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;


@SpringBootApplication
public class ExpV1Application {
    private static final Logger LOGGER = LogManager.getLogger(ExpV1Application.class);
    public static void main(String[] args) throws InterruptedException {
        ConfigurableApplicationContext run = SpringApplication.run(ExpV1Application.class, args);
    }

    @Test
    public void test() {
        System.out.println("test");
        final Logger LOGGER = LogManager.getLogger(ExpV1Application.class);
        LOGGER.info("开始打印日志");
        //等待10分钟
        try {
            Thread.sleep(10 * 60 * 1000);
            LOGGER.info("打印结束");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

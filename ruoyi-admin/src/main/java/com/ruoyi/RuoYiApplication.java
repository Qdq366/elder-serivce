package com.ruoyi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

/**
 * 启动程序
 * 
 * @author ruoyi
 */
@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
public class RuoYiApplication {
    public static void main(String[] args) {
        // System.setProperty("spring.devtools.restart.enabled", "false");
        SpringApplication.run(RuoYiApplication.class, args);
        System.out.println("(♥◠‿◠)ﾉﾞ  DJZ启动成功   ლ(´ڡ`ლ)ﾞ  \n" +
                " .---.        .---.        .---.       \n" +
                "|     |      |     |      |     |      \n" +
                "|  D  |      |  J  |      |  Z  |      \n" +
                "|     |      |     |      |     |      \n" +
                " '---'        '---'        '---'       \n" +
                "    |            |            |        \n" +
                "    |            |            |        \n" +
                " .---.        .---.        .---.       \n" +
                "| 丁  |      |  家  |      |  政 |      \n" +
                "|     |      |     |      |     |      \n" +
                " '---'        '---'        '---'       ");

    }
}

package com.ai.toptea.itsm.exp_v1;

import com.ai.toptea.itsm.exp_v1.core.entity.pojo.PodamFillProperties;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DeBugTest {

    private static final Logger LOGGER = LogManager.getLogger(DeBugTest.class);

    @Autowired
    private PodamFillProperties podamFillProperties;

    @GetMapping("/debug")
    public void debug() {
        String entityPackagePrefix = podamFillProperties.getEntityPackagePrefix();
        System.out.println(entityPackagePrefix);
        LOGGER.info("测试:{}",entityPackagePrefix);



    }



}

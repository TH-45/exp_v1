package com.ai.toptea.itsm.exp_v1;

import com.ai.toptea.itsm.exp_v1.core.entity.po.EngineeringProject;
import com.ai.toptea.itsm.exp_v1.core.inter.ProjectManager;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.stereotype.Component;
@RunWith(org.springframework.test.context.junit4.SpringRunner.class)
@SpringBootTest
public class ExpTest {
    @Autowired
    private ProjectManager projectManager;

    @Test
    public void test() {
        System.out.println(projectManager.toString());
        EngineeringProject engineeringProject = projectManager.findByProjectCode("123");
        System.out.println(engineeringProject);
    }
}

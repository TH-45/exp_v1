package com.ai.toptea.itsm.exp_v1.service;

import com.ai.toptea.itsm.exp_v1.core.entity.po.EngineeringProject;
import com.ai.toptea.itsm.exp_v1.core.inter.ProjectManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProjectService {
    @Autowired
    private ProjectManager projectManager;

    public EngineeringProject findByProjectCode(String projectCode) {
            return projectManager.findByProjectCode(projectCode);
    }

}

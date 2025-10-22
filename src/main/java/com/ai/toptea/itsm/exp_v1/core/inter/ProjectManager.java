package com.ai.toptea.itsm.exp_v1.core.inter;

import com.ai.toptea.itsm.exp_v1.core.entity.po.EngineeringProject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface ProjectManager extends JpaRepository<EngineeringProject, Long>, JpaSpecificationExecutor<EngineeringProject> {
    EngineeringProject findByProjectCode(String projectCode);

    List<EngineeringProject> findAll();
}

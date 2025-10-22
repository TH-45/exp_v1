package com.ai.toptea.itsm.exp_v1.core.entity.po;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 工程建设项目实体类
 */
@Entity
@Table(name = "engineering_project")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class EngineeringProject {
    // ==================== 基础标识信息 ====================
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;                    // 项目唯一标识
    @Column(name = "project_code")
    private String projectCode;         // 项目编号/代码
    @Column(name = "project_name")
    private String projectName;         // 项目名称
    @Column(name = "project_type")
    private String projectType;         // 项目类型（新建/改建/扩建等）

    // ==================== 时间信息 ====================
    @Column(name = "create_time")
    @CreatedDate
    private Date createTime;           // 创建时间

    @Column(name = "update_time")
    @LastModifiedDate
    private Date updateTime;           // 更新时间

    @Column(name = "plan_start_date")
    private Date planStartDate;        // 计划开始日期
    @Column(name = "plan_end_date")
    private Date planEndDate;          // 计划结束日期
    @Column(name = "actual_start_date")
    private Date actualStartDate;      // 实际开始日期
    @Column(name = "actual_end_date")
    private Date actualEndDate;        // 实际结束日期

    // ==================== 参与方信息 ====================
    @Column(name = "client_party")
    private String clientParty;        // 甲方（建设单位）
    @Column(name = "contractor_party")
    private String contractorParty;    // 乙方（施工单位）
    @Column(name = "third_party")
    private String thirdParty;         // 第三方（监理单位等）
    @Column(name = "design_unit")
    private String designUnit;         // 设计单位
    @Column(name = "supervision_unit")
    private String supervisionUnit;    // 监理单位
    @Column(name = "project_manager")
    private String projectManager;     // 项目经理

    // ==================== 项目状态信息 ====================
    @Column(name = "project_status")
    private String projectStatus;      // 项目状态（立项/设计/施工/竣工/验收等）
    @Column(name = "progress")
    private Integer progress;          // 项目进度百分比
    @Column(name = "priority")
    private String priority;           // 优先级（高/中/低）

    // ==================== 地点与规模信息 ====================
    @Column(name = "project_location")
    private String projectLocation;    // 项目地点
    @Column(name = "project_scale")
    private String projectScale;       // 项目规模
    @Column(name = "total_area")
    private BigDecimal totalArea;      // 总建筑面积
    @Column(name = "investment")
    private BigDecimal investment;     // 总投资额

    // ==================== 合同信息 ====================
    @Column(name = "contract_number")
    private String contractNumber;     // 合同编号
    @Column(name = "contract_amount")
    private BigDecimal contractAmount; // 合同金额
    @Column(name = "contract_sign_date")
    private Date contractSignDate;     // 合同签订日期

    // ==================== 其他信息 ====================
    @Column(name = "description")
    private String description;        // 项目描述
    @Column(name = "remark")
    private String remark;             // 备注
    @Column(name = "created_by")
    private String createdBy;          // 创建人
    @Column(name = "updated_by")
    private String updatedBy;          // 更新人

    // ==================== 扩建信息列表 ===================
//    public List<String> extendInfo;    // 扩建信息列表



}
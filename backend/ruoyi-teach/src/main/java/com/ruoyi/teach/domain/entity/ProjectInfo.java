package com.ruoyi.teach.domain.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class ProjectInfo {

    @JsonProperty("Id")
    private Long id;

    @JsonProperty("prjName")
    private String prjName;

    @JsonProperty("prjCode")
    private String prjCode;

    @JsonProperty("prjType")
    private Integer prjType;

    @JsonProperty("prjStatus")
    private String prjStatus;

    @JsonProperty("prjDesc")
    private String prjDesc;

    @JsonProperty("startDate")
    private Date startDate;

    @JsonProperty("endDate")
    private Date endDate;

    @JsonProperty("manager")
    private String manager;

    @JsonProperty("money")
    private BigDecimal money;

    @JsonProperty("remark")
    private String remark;

    @JsonProperty("createBy")
    private String createBy;

    @JsonProperty("updateBy")
    private String updateBy;

    @JsonProperty("createTime")
    private Date createTime;

    @JsonProperty("updateTime")
    private Date updateTime;

    @JsonProperty("deleteTime")
    private Date deleteTime;
}

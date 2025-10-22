package com.ai.toptea.itsm.exp_v1.core.entity.pojo;

import lombok.Data;

import lombok.Getter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.util.List;

@Configuration
@ConfigurationProperties(prefix = "podam.fill")
//@Data
public class PodamFillProperties {

    private String flag;

    private List<TableFill> value;

    private String entityPackagePrefix;

    public void setEntityPackagePrefix(String entityPackagePrefix) {
        this.entityPackagePrefix = entityPackagePrefix;
    }

    public String getEntityPackagePrefix() {
        return entityPackagePrefix;
    }

    public List<TableFill> getValue() {
        return value;
    }
    public void setValue(List<TableFill> value) {
        this.value = value;
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    //    @Data
    public static class TableFill {
        private String name;
        private int size;

        public void setName(String name) {
            this.name = name;
        }
        public String getName() {
            return name;
        }

        public void setSize(int size) {
            this.size = size;
        }
        public int getSize() {
            return size;
        }
    }
}
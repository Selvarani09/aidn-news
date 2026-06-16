package com.healthcare.aidn_news.dto;

import com.healthcare.aidn_news.model.MeasurementType;

public class MeasurementDto {
    private MeasurementType type;
    private Integer value;

    public MeasurementType getType() {
        return type;
    }

    public void setType(MeasurementType type) {
        this.type = type;
    }

    public Integer getValue() {
        return value;
    }

    public void setValue(Integer value) {
        this.value = value;
    }
}

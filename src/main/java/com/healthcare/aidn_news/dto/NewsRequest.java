package com.healthcare.aidn_news.dto;

import java.util.List;

public class NewsRequest {
    private List<MeasurementDto> measurements;

    public List<MeasurementDto> getMeasurements() {
        return measurements;
    }

    public void setMeasurements(List<MeasurementDto> measurements) {
        this.measurements = measurements;
    }
}

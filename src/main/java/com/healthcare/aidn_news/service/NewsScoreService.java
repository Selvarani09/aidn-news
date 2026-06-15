package com.healthcare.aidn_news.service;

import com.healthcare.aidn_news.dto.MeasurementDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NewsScoreService {

 public int calculate(List<MeasurementDto> measurements) {

  int total = 0;

  for (MeasurementDto measurement : measurements) {

   switch (measurement.getType()) {

    case TEMP -> total += calculateTempScore(measurement.getValue());
    case HR -> total += calculateHrScore(measurement.getValue());
    case RR -> total += calculateRrScore(measurement.getValue());
   }
  }

  return total;
 }

 private int calculateTempScore(int value) {

  if (value > 31 && value <= 35) return 3;
  if (value > 35 && value <= 36) return 1;
  if (value > 36 && value <= 38) return 0;
  if (value > 38 && value <= 39) return 1;
  if (value > 39 && value <= 42) return 2;

  throw new IllegalArgumentException("Invalid TEMP value");
 }

 private int calculateHrScore(int value) {

  if (value > 25 && value <= 40) return 3;
  if (value > 40 && value <= 50) return 1;
  if (value > 50 && value <= 90) return 0;
  if (value > 90 && value <= 110) return 1;
  if (value > 110 && value <= 130) return 2;
  if (value > 130 && value <= 220) return 3;

  throw new IllegalArgumentException("Invalid HR value");
 }

 private int calculateRrScore(int value) {

  if (value > 3 && value <= 8) return 3;
  if (value > 8 && value <= 11) return 1;
  if (value > 11 && value <= 20) return 0;
  if (value > 20 && value <= 24) return 2;
  if (value > 24 && value <= 60) return 3;

  throw new IllegalArgumentException("Invalid RR value");
 }
}
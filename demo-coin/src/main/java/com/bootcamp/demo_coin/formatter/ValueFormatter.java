package com.bootcamp.demo_coin.formatter;

import org.springframework.stereotype.Component;

@Component(value = "valueFormatter")
public class ValueFormatter {
  public String formatDouble(double value) {
    if(value >= 1_000_000_000) {
      return String.format("%.2fB", value / 1_000_000_000); // Billions , like 1,500,000,000 -> 1.50B
    } else if (value >= 1_000_000) {
      return String.format("%.2fM", value / 1_000_000); // Millions , like 1,500,000 -> 1.50M
    } else if (value >= 1_000) {
      return String.format("%.2fK", value / 1_000); // Thousands , like 1,500 -> 1.50K
    } else {
      return String.format("%.2f", value); // Less than a thousand, show two decimal places
    }
  }


  public String formatPercentage(double value){
    return String.format("%.2f%%", value); // Format as percentage with two decimal places, e.g., 12.3456 -> 12.35%
  }
  
}

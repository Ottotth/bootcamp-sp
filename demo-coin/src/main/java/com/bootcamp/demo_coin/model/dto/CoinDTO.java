package com.bootcamp.demo_coin.model.dto;

import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class CoinDTO {
  private String id;
  private String symbol;
  private String name;
  private String image;
  
  @JsonProperty("current_price")
  private Double currentPrice;
  
  @JsonProperty("market_cap")
  private Long marketCap;
  
  @JsonProperty("market_cap_rank")
  private int marketCapRank;
  
  @JsonProperty("fully_diluted_valuation")
  private Long fullyDilutedValuation;
  
  @JsonProperty("total_volume")
  private Long totalVolume;
  
  @JsonProperty("high_24h")
  private double high24h;
  
  @JsonProperty("low_24h")
  private double low24h;
  
  @JsonProperty("price_change_24h")
  private double priceChange24h;
  
  @JsonProperty("price_change_percentage_24h")
  private double priceChangePercentage24h;
  
  @JsonProperty("market_cap_change_24h")
  private double marketCapChange24h;
  
  @JsonProperty("market_cap_change_percentage_24h")
  private double marketCapChangePercentage24h;
  
  @JsonProperty("circulating_supply")
  private double circulatingSupply;
  
  @JsonProperty("total_supply")
  private Long totalSupply;
  
  @JsonProperty("max_supply")
  private Long maxSupply;
  
  private double ath;
  
  @JsonProperty("ath_change_percentage")
  private double athChangePercentage;
  
  @JsonProperty("ath_date")
  @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
  private LocalDateTime athDate;
  
  private double atl;
  
  @JsonProperty("atl_change_percentage")
  private double atlChangePercentage;
  
  @JsonProperty("atl_date")
  @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
  private LocalDateTime atlDate;
  
  @JsonProperty("last_updated")
  @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
  private LocalDateTime lastUpdated;
}

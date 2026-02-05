package com.bootcamp.demo_coin.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Builder
public class VueAppDto {

  private String id;
  private String image;
  private String name;
  private String symbol;
  @JsonProperty("current_price")
  private Double currentPrice;
  @JsonProperty("market_cap")
  private Double marketCap;
  @JsonProperty("price_change_percentage_24h")
  private Double priceChangePercentage24h;
  @JsonProperty("total_volume")
  private Double totalVolume;
  @JsonProperty("market_cap_rank")
  private Integer marketCapRank;

  
}

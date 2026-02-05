package com.bootcamp.demo_coin.mapper;

import org.springframework.stereotype.Component;
import com.bootcamp.demo_coin.dto.VueAppDto;
import com.bootcamp.demo_coin.model.dto.CoinDTO;

@Component
public class DtoMapper {

  public VueAppDto toDtoMapper(CoinDTO Coin) {
    {
      return VueAppDto.builder().id(Coin.getId()).image(Coin.getImage())
          .name(Coin.getName()).symbol(Coin.getSymbol())
          .currentPrice(Coin.getCurrentPrice())
          .marketCap(Double.valueOf(Coin.getMarketCap()))
          .priceChangePercentage24h(Coin.getPriceChangePercentage24h())
          .totalVolume(Double.valueOf(Coin.getTotalVolume()))
          .marketCapRank(Integer.valueOf(Coin.getMarketCapRank())).build();

    }
  }
}

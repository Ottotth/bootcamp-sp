package com.bootcamp.demo_coin.controller.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;
import com.bootcamp.demo_coin.controller.CoinOperation;
import com.bootcamp.demo_coin.dto.VueAppDto;
import com.bootcamp.demo_coin.mapper.DtoMapper;
import com.bootcamp.demo_coin.model.dto.CoinDTO;
import com.bootcamp.demo_coin.service.CoinService;

@RestController

public class CoinController implements CoinOperation {

  @Autowired
  private CoinService coinService;

  @Autowired
  private DtoMapper dtoMapper;

  @Override
  @CrossOrigin
  public List<VueAppDto> getCoins() {
    return this.getCoin().stream()
        .map(coin -> dtoMapper.toDtoMapper(coin))
        .collect(Collectors.toList());
  }

  @Override
  public List<CoinDTO> reloadCoinsPage() {
    return this.getCoin();
  }

  private List<CoinDTO> getCoin(){
    return this.coinService.getCoinInfo().stream()
        .sorted((c1, c2) -> Double.valueOf(c2.getMarketCap())
            .compareTo(Double.valueOf(c1.getMarketCap())) >0 ? 1 : -1)
        .collect(Collectors.toList());
  }
}


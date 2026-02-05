package com.bootcamp.demo_coin.controller;

import com.bootcamp.demo_coin.dto.VueAppDto;
import com.bootcamp.demo_coin.model.dto.CoinDTO;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;





public interface CoinOperation {


  @GetMapping("/crypto/api/v1/coin/market")
  public List<VueAppDto> getCoins();

  @GetMapping("/refresh")
  public List<CoinDTO> reloadCoinsPage();
}

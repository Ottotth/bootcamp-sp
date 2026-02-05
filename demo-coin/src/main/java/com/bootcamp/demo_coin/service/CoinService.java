package com.bootcamp.demo_coin.service;

import java.util.List;
import com.bootcamp.demo_coin.model.dto.CoinDTO;

public interface CoinService {
  
  List<CoinDTO> getCoinInfo();
  
}

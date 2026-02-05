package com.bootcamp.demo_coin.service.impl;

import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.bootcamp.demo_coin.model.dto.CoinDTO;
import com.bootcamp.demo_coin.service.CoinService;

@Service
public class CoinServiceImpl implements CoinService {
  
  @Autowired
  private RestTemplate restTemplate;

  String coinApiUrl = "https://api.coingecko.com/api/v3/coins/markets?vs_currency=usd";

  @Value(value = "${external-api.coin.domain}")
  private String domain;
  @Value(value = "${external-api.coin.markets.path}")
  private String path;
  

  @Override
  public List<CoinDTO> getCoinInfo() {
    // MultiValueMap<String, String> paramMap = new LinkedMultiValueMap<>();
    // paramMap.put("ids", List.of(String.join(",", coinIds)));
    // paramMap.put("vs_currency", List.of(vsCurrency));
    // String url = org.springframework.web.util.UriComponentsBuilder.newInstance() //
    //     .scheme("https") //
    //     .host(this.domain) //
    //     .path(this.path) //
    //     .queryParams(paramMap) //
    //     .build() //
    //     .toUriString();
    List<CoinDTO> coins = Arrays.asList(restTemplate.getForObject(coinApiUrl, CoinDTO[].class));
    return coins; // Placeholder return statement
  }
  
}

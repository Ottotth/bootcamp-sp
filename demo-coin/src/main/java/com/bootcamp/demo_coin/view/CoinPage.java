package com.bootcamp.demo_coin.view;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import com.bootcamp.demo_coin.model.dto.CoinDTO;
import com.bootcamp.demo_coin.service.CoinService;
import org.springframework.web.bind.annotation.GetMapping;



@Controller
public class CoinPage {
  
  @Autowired
  private CoinService coinService;

  @GetMapping("/coinspage")
  public String getCoinPage(Model model) {
    List<CoinDTO> coins = coinService.getCoinInfo();
    model.addAttribute("coins", coins);
      return "CoinsPage";
  }
  
}

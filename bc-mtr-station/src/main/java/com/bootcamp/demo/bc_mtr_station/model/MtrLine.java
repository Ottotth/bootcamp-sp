package com.bootcamp.demo.bc_mtr_station.model;

import lombok.Getter;
import java.util.Arrays;

@Getter
public enum MtrLine {
  AEL("Airport Express" ,"AEL"),
  TCL("Tung Chung Line", "TCL"),
  TML("Tuen Ma Line", "TML"),
  TKL("Tsuen Kwan O Line", "TKL"),
  EAL("East Rail Line", "EAL"),
  SIL("South Island Line", "SIL"),
  TWL("Tseung Kwan O Line", "TWL"),
  ISL("Island Line", "ISL"),
  KTL("Kwun Tong Line", "KTL"),
  DRL("Disney Resort Line", "DRL"),
  ;

  private final String name;
  private final String code;

  MtrLine(String name, String code) {
    this.name = name;
    this.code = code;
  }

  public static MtrLine of(String code){
    return Arrays.asList(MtrLine.values()).stream()
        .filter(e -> code.equals(e.getCode()))
        .findAny()
        .orElseThrow(() -> new IllegalArgumentException("Invalid MTR Line code: " + code));
  }

}
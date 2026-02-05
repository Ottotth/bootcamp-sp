package com.bootcamp.demo.bc_mtr_station.model;

import java.util.Arrays;
import lombok.Getter;

@Getter
public enum MtrStation {
  // AEL - Airport Express Line
  HOK_AEL(MtrLine.AEL, "Hong Kong", "HOK", null, "KOW"),
  KOW_AEL(MtrLine.AEL, "Kowloon", "KOW", "HOK", "TSY"),
  TSY_AEL(MtrLine.AEL, "Tsing Yi", "TSY", "KOW", "AIR"),
  AIR_AEL(MtrLine.AEL, "Airport", "AIR", "TSY", "AWE"),
  AWE_AEL(MtrLine.AEL, "AsiaWorld Expo", "AWE", "AIR", null),

  // TCL - Tung Chung Line
  HOK_TCL(MtrLine.TCL, "Hong Kong", "HOK", null, "KOW"),
  KOW_TCL(MtrLine.TCL, "Kowloon", "KOW", "HOK", "OLY"),
  OLY_TCL(MtrLine.TCL, "Olympic", "OLY", "KOW", "NAC"),
  NAC_TCL(MtrLine.TCL, "Nam Cheong", "NAC", "OLY", "LAK"),
  LAK_TCL(MtrLine.TCL, "Lai King", "LAK", "NAC", "TSY"),
  TSY_TCL(MtrLine.TCL, "Tsing Yi", "TSY", "LAK", "SUN"),
  SUN_TCL(MtrLine.TCL, "Sunny Bay", "SUN", "TSY", "TUC"),
  TUC_TCL(MtrLine.TCL, "Tung Chung", "TUC", "SUN", null),

  // TML - Tuen Ma Line
  WKS_TML(MtrLine.TML, "Wu Kai Sha", "WKS", null, "MOS"),
  MOS_TML(MtrLine.TML, "Ma On Shan", "MOS", "WKS", "HEO"),
  HEO_TML(MtrLine.TML, "Heng On", "HEO", "MOS", "TSH"),
  TSH_TML(MtrLine.TML, "Tai Shui Hang", "TSH", "HEO", "SHM"),
  SHM_TML(MtrLine.TML, "Shek Mun", "SHM", "TSH", "CIO"),
  CIO_TML(MtrLine.TML, "City One", "CIO", "SHM", "STW"),
  STW_TML(MtrLine.TML, "Sha Tin Wai", "STW", "CIO", "CKT"),
  CKT_TML(MtrLine.TML, "Che Kung Temple", "CKT", "STW", "TAW"),
  TAW_TML(MtrLine.TML, "Tai Wai", "TAW", "CKT", "HIK"),
  HIK_TML(MtrLine.TML, "Hin Keng", "HIK", "TAW", "DIH"),
  DIH_TML(MtrLine.TML, "Diamond Hill", "DIH", "HIK", "KAT"),
  KAT_TML(MtrLine.TML, "Kai Tak", "KAT", "DIH", "SUW"),
  SUW_TML(MtrLine.TML, "Sung Wong Toi", "SUW", "KAT", "TKW"),
  TKW_TML(MtrLine.TML, "To Kwa Wan", "TKW", "SUW", "HOM"),
  HOM_TML(MtrLine.TML, "Ho Man Tin", "HOM", "TKW", "HUH"),
  HUH_TML(MtrLine.TML, "Hung Hom", "HUH", "HOM", "ETS"),
  ETS_TML(MtrLine.TML, "East Tsim Sha Tsui", "ETS", "HUH", "AUS"),
  AUS_TML(MtrLine.TML, "Austin", "AUS", "ETS", "NAC"),
  NAC_TML(MtrLine.TML, "Nam Cheong", "NAC", "AUS", "MEF"),
  MEF_TML(MtrLine.TML, "Mei Foo", "MEF", "NAC", "TWW"),
  TWW_TML(MtrLine.TML, "Tsuen Wan West", "TWW", "MEF", "KSR"),
  KSR_TML(MtrLine.TML, "Kam Sheung Road", "KSR", "TWW", "YUL"),
  YUL_TML(MtrLine.TML, "Yuen Long", "YUL", "KSR", "LOP"),
  LOP_TML(MtrLine.TML, "Long Ping", "LOP", "YUL", "TIS"),
  TIS_TML(MtrLine.TML, "Tin Shui Wai", "TIS", "LOP", "SIH"),
  SIH_TML(MtrLine.TML, "Siu Hong", "SIH", "TIS", "TUM"),
  TUM_TML(MtrLine.TML, "Tuen Mun", "TUM", "SIH", null),

  // TKL - Tseung Kwan O Line
  NOP_TKL(MtrLine.TKL, "North Point", "NOP", null, "QUB"),
  QUB_TKL(MtrLine.TKL, "Quarry Bay", "QUB", "NOP", "YAT"),
  YAT_TKL(MtrLine.TKL, "Yau Tong", "YAT", "QUB", "TIK"),
  TIK_TKL(MtrLine.TKL, "Tiu Keng Leng", "TIK", "YAT", "TKO"),
  TKO_TKL(MtrLine.TKL, "Tseung Kwan O", "TKO", "TIK", "LHP"),
  LHP_TKL(MtrLine.TKL, "LOHAS Park", "LHP", "TKO", "HAH"),
  HAH_TKL(MtrLine.TKL, "Hang Hau", "HAH", "LHP", "POA"),
  POA_TKL(MtrLine.TKL, "Po Lam", "POA", "HAH", null),

  // EAL - East Rail Line
  ADM_EAL(MtrLine.EAL, "Admiralty", "ADM", null, "EXC"),
  EXC_EAL(MtrLine.EAL, "Exhibition Centre", "EXC", "ADM", "HUH"),
  HUH_EAL(MtrLine.EAL, "Hung Hom", "HUH", "EXC", "MKK"),
  MKK_EAL(MtrLine.EAL, "Mong Kok East", "MKK", "HUH", "KOT"),
  KOT_EAL(MtrLine.EAL, "Kowloon Tong", "KOT", "MKK", "TAW"),
  TAW_EAL(MtrLine.EAL, "Tai Wai", "TAW", "KOT", "SHT"),
  SHT_EAL(MtrLine.EAL, "Sha Tin", "SHT", "TAW", "FOT"),
  FOT_EAL(MtrLine.EAL, "Fo Tan", "FOT", "SHT", "RAC"),
  RAC_EAL(MtrLine.EAL, "Racecourse", "RAC", "FOT", "UNI"),
  UNI_EAL(MtrLine.EAL, "University", "UNI", "RAC", "TAP"),
  TAP_EAL(MtrLine.EAL, "Tai Po Market", "TAP", "UNI", "TWO"),
  TWO_EAL(MtrLine.EAL, "Tai Wo", "TWO", "TAP", "FAN"),
  FAN_EAL(MtrLine.EAL, "Fanling", "FAN", "TWO", "SHS"),
  SHS_EAL(MtrLine.EAL, "Sheung Shui", "SHS", "FAN", "LOW"),
  LOW_EAL(MtrLine.EAL, "Lo Wu", "LOW", "SHS", "LMC"),
  LMC_EAL(MtrLine.EAL, "Lok Ma Chau", "LMC", "LOW", null),

  // SIL - South Island Line
  ADM_SIL(MtrLine.SIL, "Admiralty", "ADM", null, "OCP"),
  OCP_SIL(MtrLine.SIL, "Ocean Park", "OCP", "ADM", "WCH"),
  WCH_SIL(MtrLine.SIL, "Wong Chuk Hang", "WCH", "OCP", "LET"),
  LET_SIL(MtrLine.SIL, "Lei Tung", "LET", "WCH", "SOH"),
  SOH_SIL(MtrLine.SIL, "South Horizons", "SOH", "LET", null),

  // TWL - Tsuen Wan Line
  CEN_TWL(MtrLine.TWL, "Central", "CEN", null, "ADM"),
  ADM_TWL(MtrLine.TWL, "Admiralty", "ADM", "CEN", "TST"),
  TST_TWL(MtrLine.TWL, "Tsim Sha Tsui", "TST", "ADM", "JOR"),
  JOR_TWL(MtrLine.TWL, "Jordan", "JOR", "TST", "YMT"),
  YMT_TWL(MtrLine.TWL, "Yau Ma Tei", "YMT", "JOR", "MOK"),
  MOK_TWL(MtrLine.TWL, "Mong Kok", "MOK", "YMT", "PRE"),
  PRE_TWL(MtrLine.TWL, "Price Edward", "PRE", "MOK", "SSP"),
  SSP_TWL(MtrLine.TWL, "Sham Shui Po", "SSP", "PRE", "CSW"),
  CSW_TWL(MtrLine.TWL, "Cheung Sha Wan", "CSW", "SSP", "LCK"),
  LCK_TWL(MtrLine.TWL, "Lai Chi Kok", "LCK", "CSW", "MEF"),
  MEF_TWL(MtrLine.TWL, "Mei Foo", "MEF", "LCK", "LAK"),
  LAK_TWL(MtrLine.TWL, "Lai King", "LAK", "MEF", "KWF"),
  KWF_TWL(MtrLine.TWL, "Kwai Fong", "KWF", "LAK", null),

  // ISL - Island Line
  KET_ISL(MtrLine.ISL, "Kennedy Town", "KET", null, "HKU"),
  HKU_ISL(MtrLine.ISL, "HKU", "HKU", "KET", "SYP"),
  SYP_ISL(MtrLine.ISL, "Sai Ying Pun", "SYP", "HKU", "SHW"),
  SHW_ISL(MtrLine.ISL, "Sheung Wan", "SHW", "SYP", "CEN"),
  CEN_ISL(MtrLine.ISL, "Central", "CEN", "SHW", "ADM"),
  ADM_ISL(MtrLine.ISL, "Admiralty", "ADM", "CEN", "WAC"),
  WAC_ISL(MtrLine.ISL, "Wan Chai", "WAC", "ADM", "CAB"),
  CAB_ISL(MtrLine.ISL, "Causeway Bay", "CAB", "WAC", "TIH"),
  TIH_ISL(MtrLine.ISL, "Tin Hau", "TIH", "CAB", "FOH"),
  FOH_ISL(MtrLine.ISL, "Fortress Hill", "FOH", "TIH", "NOP"),
  NOP_ISL(MtrLine.ISL, "North Point", "NOP", "FOH", "QUB"),
  QUB_ISL(MtrLine.ISL, "Quarry Bay", "QUB", "NOP", "TAK"),
  TAK_ISL(MtrLine.ISL, "Tai Koo", "TAK", "QUB", "SWH"),
  SWH_ISL(MtrLine.ISL, "Sai Wan Ho", "SWH", "TAK", "SKW"),
  SKW_ISL(MtrLine.ISL, "Shau Kei Wan", "SKW", "SWH", "HFC"),
  HFC_ISL(MtrLine.ISL, "Heng Fa Chuen", "HFC", "SKW", "CHW"),
  CHW_ISL(MtrLine.ISL, "Chai Wan", "CHW", "HFC", null),

  // KTL - Kwun Tong Line
  WHA_KTL(MtrLine.KTL, "Whampoa", "WHA", null, "HOM"),
  HOM_KTL(MtrLine.KTL, "Ho Man Tin", "HOM", "WHA", "YMT"),
  YMT_KTL(MtrLine.KTL, "Yau Ma Tei", "YMT", "HOM", "MOK"),
  MOK_KTL(MtrLine.KTL, "Mong Kok", "MOK", "YMT", "PRE"),
  PRE_KTL(MtrLine.KTL, "Prince Edward", "PRE", "MOK", "SKM"),
  SKM_KTL(MtrLine.KTL, "Shek Kip Mei", "SKM", "PRE", "KOT"),
  KOT_KTL(MtrLine.KTL, "Kowloon Tong", "KOT", "SKM", "LOF"),
  LOF_KTL(MtrLine.KTL, "Lok Fu", "LOF", "KOT", "WTS"),
  WTS_KTL(MtrLine.KTL, "Wong Tai Sin", "WTS", "LOF", "DIH"),
  DIH_KTL(MtrLine.KTL, "Diamond Hill", "DIH", "WTS", "CHH"),
  CHH_KTL(MtrLine.KTL, "Choi Hung", "CHH", "DIH", "KOB"),
  KOB_KTL(MtrLine.KTL, "Kowloon Bay", "KOB", "CHH", "NTK"),
  NTK_KTL(MtrLine.KTL, "Ngau Tau Kok", "NTK", "KOB", "KWT"),
  KWT_KTL(MtrLine.KTL, "Kwun Tong", "KWT", "NTK", "LAT"),
  LAT_KTL(MtrLine.KTL, "Lam Tin", "LAT", "KWT", "YAT"),
  YAT_KTL(MtrLine.KTL, "Yau Tong", "YAT", "LAT", "TIK"),
  TIK_KTL(MtrLine.KTL, "Tiu Keng Leng", "TIK", "YAT", null),

  // DRL - Disneyland Resort Line
  SUN_DRL(MtrLine.DRL, "Sunny Bay", "SUN", null, "DIS"),
  DIS_DRL(MtrLine.DRL, "Disneyland Resort", "DIS", "SUN", null);

  private MtrLine line;
  private String name;
  private String code;
  private String prevCode;
  private String nextCode;

  MtrStation(MtrLine line, String name, String code, String prevCode, String nextCode) {
    this.line = line;
    this.name = name;
    this.code = code;
    this.prevCode = prevCode;
    this.nextCode = nextCode;
  }

  public MtrStation getPrev() {
    if (this.prevCode == null) {
      return null;
    }
    return Arrays.asList(MtrStation.values()).stream()
        .filter(e -> this.prevCode.equals(e.getCode()) && this.line.equals(e.getLine()))
        .findAny()
        .orElse(null);
  }

  public MtrStation getNext() {
    if (this.nextCode == null) {
      return null;
    }
    return Arrays.asList(MtrStation.values()).stream()
        .filter(e -> this.nextCode.equals(e.getCode()) && this.line.equals(e.getLine()))
        .findAny()
        .orElse(null);
  }

  public static MtrStation of(String code) {
    return Arrays.asList(MtrStation.values()).stream()
        .filter(e -> code.equals(e.getCode()))
        .findAny()
        .orElseThrow(() -> new IllegalArgumentException("Invalid MTR Station code: " + code));
  }
}


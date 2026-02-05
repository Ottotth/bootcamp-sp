package com.bootcamp.demo.demo_external_api.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.ToString;


@Getter
public class UserDTO {
  private Long id;
  private String name;
  private String username;
  private String email;
  private AddressDTO address;
  private String phone;
  private String website;
  @JsonProperty(value ="company")
  private CompanyDTO companyDto;

  @Getter
  public static class AddressDTO {
    private String street;
    private String suite;
    private String city;
    private String zipcode;
    private GeoDTO geo;

    @Getter
    @ToString
    public static class GeoDTO {
      @JsonProperty("lat")
      private double latitube;
      @JsonProperty("lng")
      private double longitube;

    }

    @Override
    public String toString() {
      return street + ", " + suite + ", " + city + ", " + zipcode + ", " + geo.toString();
    }
    
  }

  @Getter
  public static class CompanyDTO {
    private String name;
    private String catchPhrase;
    private String bs;

    @Override
    public String toString() {
      return name + ", " + catchPhrase + ", " + bs;
    }
  }
}

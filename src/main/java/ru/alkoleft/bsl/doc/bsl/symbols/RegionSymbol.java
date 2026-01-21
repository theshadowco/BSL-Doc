package ru.alkoleft.bsl.doc.bsl.symbols;

public record RegionSymbol(String name, RegionSymbol parent) {
  public static final String PUBLIC_REGION_RU = "ПрограммныйИнтерфейс";
  public static final String PUBLIC_REGION_EN = "Public";
  public static final String INTERNAL_REGION_RU = "СлужебныйПрограммныйИнтерфейс";
  public static final String INTERNAL_REGION_EN = "Internal";
  public static final String PRIVATE_REGION_RU = "СлужебныеПроцедурыИФункции";
  public static final String PRIVATE_REGION_EN = "Private";
}

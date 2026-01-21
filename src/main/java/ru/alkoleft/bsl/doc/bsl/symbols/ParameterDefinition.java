package ru.alkoleft.bsl.doc.bsl.symbols;

import com.github._1c_syntax.bsl.parser.description.ParameterDescription;
import com.github._1c_syntax.bsl.parser.description.TypeDescription;
import lombok.Builder;
import lombok.Value;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Value
@Builder
public class ParameterDefinition {
  String name;
  Optional<ParameterDescription> description;
  String type;
  DefaultValue defaultValue;
  boolean byValue;

  public String getDescription() {
    return description.map(parameterDescription -> parameterDescription.types()
      .stream()
      .findFirst()
      .map(TypeDescription::description).orElse("")).orElse("");
  }

  public List<TypeDescription> getTypes() {
    return description.map(ParameterDescription::types).orElse(Collections.emptyList());
  }

  public boolean isRequired() {
    return defaultValue.type == ParameterType.EMPTY;
  }

  public enum ParameterType {
    DATETIME,
    BOOLEAN,
    UNDEFINED,
    NULL,
    STRING,
    NUMERIC,
    EMPTY
  }

  public record DefaultValue(ParameterType type, String value) {
      public static final DefaultValue EMPTY = new DefaultValue(ParameterType.EMPTY, "");
  }
}

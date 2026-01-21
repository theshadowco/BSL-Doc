package ru.alkoleft.bsl.doc.bsl.symbols;

import com.github._1c_syntax.bsl.parser.description.HyperlinkTypeDescription;
import com.github._1c_syntax.bsl.parser.description.MethodDescription;
import com.github._1c_syntax.bsl.parser.description.TypeDescription;
import com.github._1c_syntax.bsl.parser.description.support.SimpleRange;
import lombok.Builder;
import lombok.Setter;
import lombok.Value;
import lombok.experimental.NonFinal;
import lombok.extern.slf4j.Slf4j;
import ru.alkoleft.bsl.doc.bsl.BslContext;
import ru.alkoleft.bsl.doc.bsl.helpers.Strings;
import ru.alkoleft.bsl.doc.render.UsedInHandlebars;

import java.util.List;
import java.util.Optional;

@Builder
@Value
@Slf4j
public class MethodSymbol {
  boolean deprecated;
  boolean function;
  boolean export;
  String name;
  Optional<MethodDescription> fullDescription;

  List<ParameterDefinition> parameters;
  SimpleRange range;
  @Setter
  @NonFinal
  RegionSymbol region;

  public String getDescription() {
    return fullDescription.map(MethodDescription::getPurposeDescription).orElse("");
  }

  @UsedInHandlebars("module.hbs")
  public String getExamples() {
    return fullDescription.map(MethodDescription::getExamples).orElse("");
  }

  public TypeDescription getReturnedValue() {
    var result = fullDescription
      .map(MethodDescription::getReturnedValue)
      .filter(it -> !it.isEmpty())
      .map(it -> it.get(0))
      .orElse(null);

    if (result != null) {
      return createTypeDescription(result);
    } else {
      return null;
    }
  }

  private TypeDescription createTypeDescription(TypeDescription baseDescription) {
    TypeDescription result = null;
    HyperlinkTypeDescription hyperlinkTypeDescription = null;
    if (baseDescription instanceof HyperlinkTypeDescription typeDescription) {
      hyperlinkTypeDescription = typeDescription;
    }
    if (hyperlinkTypeDescription != null && !Strings.isNullOrEmpty(hyperlinkTypeDescription.hyperlink().link())) {
      var methodInfo = BslContext.getCurrent().getMethodInfo(hyperlinkTypeDescription.hyperlink().link());

      if (methodInfo != null && methodInfo.getMethod() != null) {
        result = methodInfo.getMethod().getReturnedValue();
      } else {
        log.warn("Bad link: {}", hyperlinkTypeDescription.hyperlink().link());
      }
    }
    if (result == null) {
      result = baseDescription;
    }
    return result;
  }

  @UsedInHandlebars("module.hbs")
  public String callExample() {
    var builder = new StringBuilder();
    if (function) {
      builder.append("Функция");
    } else {
      builder.append("Процедура");
    }
    builder.append(" ").append(name).append("(");
    boolean firstParameter = true;
    for (var parameter : parameters) {
      if (firstParameter) {
        firstParameter = false;
      } else {
        builder.append(", ");
      }
      if (parameter.isByValue()) {
        builder.append("Знач ");
      }
      builder.append(parameter.getName());
      if (parameter.getDefaultValue().type() != ParameterDefinition.ParameterType.EMPTY) {
        builder.append(" = ").append(parameter.getDefaultValue().value());
      }
    }
    builder.append(")");
    if (isExport()) {
      builder.append(" Экспорт");
    }

    return builder.toString();
  }
}

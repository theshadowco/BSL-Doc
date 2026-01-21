package ru.alkoleft.bsl.doc.bsl.helpers;

import com.github._1c_syntax.bsl.mdo.MD;
import com.github._1c_syntax.bsl.mdo.Module;
import com.github._1c_syntax.bsl.types.ModuleType;
import lombok.experimental.UtilityClass;
import ru.alkoleft.bsl.doc.bsl.BslContext;

@UtilityClass
public class MDOHelper {

  public MD getOwner(Module module) {
    return BslContext.getCurrent().getConfiguration().findChild(module.getOwner()).orElse(null);
  }

  public String getPresent(MD object) {
    return object.getDescription();
  }

  public String getPresent(ModuleType moduleType) {
    return switch (moduleType) {
      case ManagerModule -> "Модуль менеджера";
      case BotModule, ObjectModule -> "Модуль объекта";
      case HTTPServiceModule -> "Модуль http-сервиса";
      case WEBServiceModule -> "Модуль web-сервиса";
      case CommonModule -> "Модуль";
      case CommandModule -> "Модуль команды";
      case RecordSetModule -> "Модуль набора записей";
      case ValueManagerModule -> "Модуль менеджера значений";
      default -> moduleType.name();
    };
  }
}

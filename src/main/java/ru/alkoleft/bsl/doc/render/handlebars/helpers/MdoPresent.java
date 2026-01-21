package ru.alkoleft.bsl.doc.render.handlebars.helpers;

import com.github._1c_syntax.bsl.mdo.MD;
import com.github.jknack.handlebars.Helper;
import com.github.jknack.handlebars.Options;
import ru.alkoleft.bsl.doc.bsl.helpers.MDOHelper;
import ru.alkoleft.bsl.doc.render.contexts.SubsystemContext;

public class MdoPresent implements Helper<Object> {
  @Override
  public Object apply(Object context, Options options) {
    if (context instanceof MD md) {
      return MDOHelper.getPresent(md);
    } else if (context instanceof SubsystemContext subsystemContext) {
      return MDOHelper.getPresent(subsystemContext.getSubsystem());
    } else {
      return context.toString();
    }
  }
}

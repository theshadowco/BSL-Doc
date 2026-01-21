package ru.alkoleft.bsl.doc.model;

import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FilenameUtils;
import ru.alkoleft.bsl.doc.content.processor.TitleProcessor;
import ru.alkoleft.bsl.doc.options.OutputFormat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Slf4j
@UtilityClass
public class ContentModelBuilder {
  public ContentModel build(Path location, OutputFormat format) {
    var model = new ContentModel();

    try (var stream = Files.walk(location)) {
      stream.filter(path -> path.toFile().isFile())
        .filter(path -> matchFileExtension(path, format.getExtension()))
        .map(it -> new Page(it, it.getFileName().getName(0).toString(), PageType.MANUAL))
        .peek(it -> it.setTitle(TitleProcessor.getInstance().getTitle(it.getPath())))
        .forEach(model.getPages()::add);
    } catch (IOException e) {
      log.error("Error cleaning", e);
    }

    return model;
  }

  private boolean matchFileExtension(Path path, String fileExtension) {
    return FilenameUtils.getExtension(path.toString()).equals(fileExtension);
  }
}

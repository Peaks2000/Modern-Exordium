import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

// Gradle Compose generates the table before Gradle runs. Remove this step
// once ProcessedModTemplate ships the Java 26.4.1 resource pack format.
class PackFormats {
    public static void main(String[] args) throws IOException {
        Path file = Path.of(args[0], "buildSrc/src/main/groovy/dev/tr7zw/TemplateBuildLogic.groovy");
        String source = Files.readString(file);
        if (source.contains("'26.4.1'")) return;
        String anchor = "'26.4'    : 104,";
        if (!source.contains(anchor)) throw new IOException("Check the generated pack formats table");
        Files.writeString(file, source.replace(anchor, anchor + "\n            '26.4.1'  : 104,"));
    }
}

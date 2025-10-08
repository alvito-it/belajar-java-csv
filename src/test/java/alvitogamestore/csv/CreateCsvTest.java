package alvitogamestore.csv;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public class CreateCsvTest {
    @Test
    void create() {
        Path path = Path.of("persons.txt");
        try (Writer writer = Files.newBufferedWriter(path);
             CSVPrinter printer = new CSVPrinter(writer, CSVFormat.DEFAULT)) {
            printer.printRecord(1, "Muhammad Alvito Madisyahputra", 22);
            printer.printRecord(2, "Muhammad Rizky Putramadiansayh", 25);
            printer.flush();
        } catch (IOException e) {
            Assertions.fail(e);
        }
    }
}

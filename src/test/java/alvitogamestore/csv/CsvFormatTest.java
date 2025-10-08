package alvitogamestore.csv;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.FileWriter;
import java.io.IOException;

public class CsvFormatTest {
    @Test
    void example() {
        CSVFormat format = CSVFormat.TDF.builder().setHeader("ID", "Full Name", "Age").get();

        try (FileWriter writer = new FileWriter("sample3.csv");
             CSVPrinter printer = new CSVPrinter(writer, format)) {
            printer.printRecord(1, "Muhammad Alvito Madisyahputra", 22);
            printer.printRecord(2, "Muhammad Rizky Putramadiansyah", 25);
            printer.flush();
        } catch (IOException e) {
            Assertions.fail(e);
        }
    }
}

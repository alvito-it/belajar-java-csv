package alvitogamestore.csv;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.FileReader;
import java.io.IOException;

public class ReadCsvTest {
    @Test
    void read() {
        try (FileReader reader = new FileReader("sample.csv");
             CSVParser parser = CSVParser.parse(reader, CSVFormat.DEFAULT)) {
            parser.forEach(record -> {
                System.out.println("ID: " + record.get(0));
                System.out.println("Full Name: " + record.get(1));
                System.out.println("Age: " + record.get(2));
                System.out.println();
            });
        } catch (IOException e) {
            Assertions.fail(e);
        }
    }
}

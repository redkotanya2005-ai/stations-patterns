package by.bch.stations;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;

/** ???? ??? ?????? ??????? XML (??????? 5). */
class XmlReportPrinterTest {
    private final List<Station> stations = List.of(
            new Station("????????", StationType.FREIGHT, 8),
            new Station("?????-????????????", StationType.PASSENGER, 4)
    );

    @Test
    void xmlFormat() {
        String expected = "<stations>\n"
                + "  <station name=\"????????\" type=\"FREIGHT\" tracks=\"8\"/>\n"
                + "  <station name=\"?????-????????????\" type=\"PASSENGER\" tracks=\"4\"/>\n"
                + "</stations>\n";
        assertEquals(expected, new ReportPrinter().print(stations, "xml"));
    }
}

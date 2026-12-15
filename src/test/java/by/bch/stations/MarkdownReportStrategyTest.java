
package by.bch.stations;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MarkdownReportStrategyTest {

    @Test
    void shouldFormatStationsAsMarkdownList() {
        List<Station> stations = List.of(
                new Station("Речица", StationType.PASSENGER, 8),
                new Station("Гомель", StationType.FREIGHT, 12)
        );

        MarkdownReportStrategy strategy = new MarkdownReportStrategy();

        String result = strategy.format(stations);

        String expected =
                "- Речица (8 путей)\n" +
                        "- Гомель (12 путей)\n";

        assertEquals(expected, result);
    }

    @Test
    void shouldReturnEmptyStringForEmptyList() {
        MarkdownReportStrategy strategy = new MarkdownReportStrategy();

        String result = strategy.format(List.of());

        assertEquals("", result);
    }
}

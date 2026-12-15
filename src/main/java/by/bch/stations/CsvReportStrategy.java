package by.bch.stations;

import java.util.List;

public class CsvReportStrategy implements ReportFormatStrategy {

    @Override
    public String format(List<Station> stations) {
        StringBuilder result = new StringBuilder("name;type;tracks\n");

        for (Station station : stations) {
            result.append(station.getName()).append(";")
                    .append(station.getType()).append(";")
                    .append(station.getTracks()).append("\n");
        }

        return result.toString();
    }
}

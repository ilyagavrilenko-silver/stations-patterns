package by.bch.stations;

import java.util.List;

public interface ReportFormatStrategy {
    String format(List<Station> stations);
}

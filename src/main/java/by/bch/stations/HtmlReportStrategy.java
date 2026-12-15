package by.bch.stations;

import java.util.List;

public class HtmlReportStrategy implements ReportFormatStrategy {

    @Override
    public String format(List<Station> stations) {
        StringBuilder result = new StringBuilder("<ul>\n");

        for (Station station : stations) {
            result.append("<li>")
                    .append(station.getName())
                    .append(" (")
                    .append(station.getTracks())
                    .append(")</li>\n");
        }

        result.append("</ul>\n");

        return result.toString();
    }
}

package org.example.entities;

import java.util.List;
import java.util.Map;
import java.time.LocalTime;

public class Train {
    private String trainID;
    private String trainName;
    private String trainNumber;
    private List<List<Boolean>> seats;
    private Map<String, LocalTime> stationsToTime;
    private List<String> stations;

}

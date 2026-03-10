package ticket.booking.entities;

import java.util.List;
import java.util.Map;

public class Train {
    private String trainId;

    private String trainNo;

    private List<List<Integer>> seats;

    private Map<String, String> stationTimes;

    private List<String> stations;
    private Object stationTime;

    //Default Constructor

    public Train() {
    }
    //Parameterized Constructor

    public Train(String trainId, String trainNo, List<List<Integer>> seats, Map<String, String> stationTimes, List<String> stations) {
        this.trainId = trainId;
        this.trainNo = trainNo;
        this.seats = seats;
        this.stationTimes = stationTimes;
        this.stations = stations;
    }

    //Getters

    public String getTrainId() {
        return trainId;
    }

    public String getTrainNo() {
        return trainNo;
    }

    public List<List<Integer>> getSeats() {
        return seats;
    }

    public Map<String, String> getStationTimes() {
        return this.stationTimes;
    }

    public List<String> getStations() {
        return stations;
    }

    //Setters


    public void setTrainId() {
        this.trainId = trainId;
    }

    public void setTrainNo() {
        this.trainNo = trainNo;
    }

    public void setSeats(List<List<Integer>> seats) {
        this.seats = this.seats;
    }

    public void setStationTime() {
        this.stationTime = stationTime;
    }

    public void setStations() {
        this.stations = stations;
    }


    public void setStationTimes(Map<String, String> stationTimes) {
        this.stationTimes = stationTimes;
    }

//    public String getTrainInfo()
//    {
//        return String.format("Train ID: %s Train No: %s", trainId, trainNo);
//    }


}

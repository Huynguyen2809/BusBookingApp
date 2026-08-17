package service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import model.Trip;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class TripService {
    private List<Trip> availableTrips;

    public TripService() {
        this.availableTrips = loadTripsFromJson();
    }

    private List<Trip> loadTripsFromJson() {
        ObjectMapper mapper = new ObjectMapper();
        try (InputStream is = getClass().getResourceAsStream("/resources/trips.json")) {
            if (is == null) {
                System.err.println("Could not find trips.json");
                return new ArrayList<>();
            }
            return mapper.readValue(is, new TypeReference<List<Trip>>(){});
        } catch (Exception e) {
            System.err.println("Error loading trips: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Trip> getAvailableTrips() {
        return availableTrips;
    }
}

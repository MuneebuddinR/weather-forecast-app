import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.util.JSONPObject;
import weather.Period;
import weather.Root;
import weather.WeatherAPI;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.text.DecimalFormat;
import java.util.ArrayList;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper; // version 2.11.1

public class MyWeatherAPI extends WeatherAPI {
    public static ArrayList<Period> getForecastHourly(String region, int gridx, int gridy) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.weather.gov/gridpoints/"+region+"/"+String.valueOf(gridx)+","+String.valueOf(gridy)+"/forecast/hourly"))
                //.method("GET", HttpRequest.BodyPublishers.noBody())
                .build();
        HttpResponse<String> response = null;
        try {
            response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            e.printStackTrace();
        }
//        System.out.println("Raw JSON Response: " + response.body());
        Root r = getObject(response.body());
        if(r == null){
            System.err.println("Failed to parse JSon");
            return null;
        }
        return r.properties.periods;
    }
    public static LocationData getLocation(double latitude, double longitude) {
        DecimalFormat df = new DecimalFormat("#.####");
        String lat = df.format(latitude);
        String log = df.format(longitude);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.weather.gov/points/"+lat+","+log))
                //.method("GET", HttpRequest.BodyPublishers.noBody())
                .build();
        HttpResponse<String> response = null;
        try {
            response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            e.printStackTrace();
        }
//        System.out.println("Raw JSON Response: " + response.body());
        LocationData r = null;
        ObjectMapper om = new ObjectMapper();
        try {
            JsonNode fullObject = om.readTree(response.body());
            if(fullObject == null ){
                System.err.println("Failed to parse JSon");
                return r;
            }
            if(fullObject.get("type").asText().contains("InvalidPoint")){
                System.err.println("Invalid Location");
                return r;
            }
            String gridID = fullObject.get("properties").get("gridId").asText();
            int gridX = fullObject.get("properties").get("gridX").asInt();
            int gridY = fullObject.get("properties").get("gridY").asInt();
            String city = fullObject.get("properties").get("relativeLocation").get("properties").get("city").asText();
            String state = fullObject.get("properties").get("relativeLocation").get("properties").get("state").asText();
            r = new LocationData(gridID, gridX, gridY, city, state);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        if(r == null){
            System.err.println("Failed to parse JSon");
            return null;
        }
        return r;
    }
}

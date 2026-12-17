import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.DisplayName;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import weather.Period;

import java.util.ArrayList;
import java.util.Scanner;

class MyTest {

	@Test
	void test() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Latitude: ");
//		double latitude = scanner.nextFloat();
		System.out.println("Enter Longitude: ");
//		double longitude = scanner.nextFloat();
		LocationData locData = MyWeatherAPI.getLocation(41.867939, -87.647463);
		if (locData == null){
			throw new RuntimeException("Forecast did not load");
		}
		System.out.println(locData.toString());

		ArrayList<Period> forecast = MyWeatherAPI.getForecast(locData.gridID, locData.gridX, locData.gridY);

	}

	@Test
	void test1() {
		LocationData locDataMaster = MyWeatherAPI.getLocation(41.871665, -87.647787);
		ArrayList<Period> dailyForecastMaster = MyWeatherAPI.getForecast(locDataMaster.gridID, locDataMaster.gridX, locDataMaster.gridY);
		ArrayList<Period> hourlyForecastMaster = MyWeatherAPI.getForecastHourly(locDataMaster.gridID, locDataMaster.gridX, locDataMaster.gridY);

		for (Period forecast : hourlyForecastMaster) {
			System.out.println("Start time: " + forecast.startTime + "\tEnd time: " + forecast.endTime);
		}
	}

}

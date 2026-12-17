import javafx.application.Application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import weather.Period;
import weather.ProbabilityOfPrecipitation;
import weather.WeatherAPI;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javafx.scene.image.Image;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class JavaFX extends Application {
//	ArrayList<Period> dailyForecastMaster = MyWeatherAPI.getForecast("LOT",77,70);
//	ArrayList<Period> hourlyForecastMaster = MyWeatherAPI.getForecastHourly("LOT",77,70);
	LocationData locDataMaster = MyWeatherAPI.getLocation(41.871665, -87.647787);
	ArrayList<Period> dailyForecastMaster = MyWeatherAPI.getForecast(locDataMaster.gridID, locDataMaster.gridX, locDataMaster.gridY);
	ArrayList<Period> hourlyForecastMaster = MyWeatherAPI.getForecastHourly(locDataMaster.gridID, locDataMaster.gridX, locDataMaster.gridY);


	Button todayButton = new Button("Today");
	Button tomorrowButton = new Button("Tomorrow");
	Button weeklyForecastButton = new Button("Weekly Forecast");

	Button changeLocationButton = new Button("Change Location");
	TextField latitudeField = new TextField();
	TextField longitudeField = new TextField();

	SimpleDateFormat sdf = new SimpleDateFormat("ha");

	public static void main(String[] args) {

		launch(args);
	}

	public String returnBackgroundFilename(Period forecast){
		String iconComparison = forecast.icon.toLowerCase();
		String shortDescriptionComparison = forecast.shortForecast.toLowerCase();
//		String longDescriptionComparison = forecast.detailedForecast.toLowerCase();
		String filename = "";
		if(iconComparison.contains("snow") || iconComparison.contains("blizzard") ||
				shortDescriptionComparison.contains("snow") || shortDescriptionComparison.contains("snow_showers") || shortDescriptionComparison.contains("blizzard")){
//			longDescriptionComparison.contains("snow") || longDescriptionComparison.contains("snow_showers") || longDescriptionComparison.contains("blizzard")
			if(forecast.isDaytime){
				filename = "Snow_Day.png";
			} else {
				filename = "Snow_Night.png";
			}
		} else if(
				shortDescriptionComparison.contains("storm") || shortDescriptionComparison.contains("thunder") || shortDescriptionComparison.contains("light")) {
//			longDescriptionComparison.contains("showers") || longDescriptionComparison.contains("rain") || longDescriptionComparison.contains("drizzle")
			if(forecast.isDaytime){
				filename = "Storm_Day.png";
			} else {
				filename = "Storm_Night.png";
			}
		} else if(iconComparison.contains("rain") ||
				shortDescriptionComparison.contains("showers") || shortDescriptionComparison.contains("rain") || shortDescriptionComparison.contains("drizzle")){
//			longDescriptionComparison.contains("showers") || longDescriptionComparison.contains("rain") || longDescriptionComparison.contains("drizzle")
			if(forecast.isDaytime){
				filename = "Rain_Day.png";
			} else {
				filename = "Rain_Night.png";
			}
		} else if(iconComparison.contains("wind") ||
				shortDescriptionComparison.contains("wind") || shortDescriptionComparison.contains("breeze") || shortDescriptionComparison.contains("breezy") || shortDescriptionComparison.contains("tornado")) {
//			longDescriptionComparison.contains("wind") || longDescriptionComparison.contains("breeze") || longDescriptionComparison.contains("breezy") || longDescriptionComparison.contains("tornado")
			if (forecast.isDaytime) {
				filename = "Wind_Day.png";
			} else {
				filename = "Wind_Night.png";
			}
		} else if(iconComparison.contains("cloud") || iconComparison.contains("fog") ||
				shortDescriptionComparison.contains("cloud") || shortDescriptionComparison.contains("fog") || shortDescriptionComparison.contains("overcast") || shortDescriptionComparison.contains("mist")) {
//			longDescriptionComparison.contains("cloud") || longDescriptionComparison.contains("fog") || longDescriptionComparison.contains("overcast") || longDescriptionComparison.contains("mist")
			if (forecast.isDaytime) {
				filename = "Cloud_Day.png";
			} else {
				filename = "Cloud_Night.png";
			}
		} else {
			if (forecast.isDaytime) {
				filename = "Clear_Day.png";
			} else {
				filename = "Clear_Night.png";
			}
		}
//		System.out.println(filename);
//		System.out.println(shortDescriptionComparison);
//		System.out.println(iconComparison);
		return filename;
	}

	public String returnWindDirectionFilename(Period forecast){
		String windComparison = forecast.windDirection.toUpperCase();
		String filename = "";

		if(windComparison.contains("NE")){
			filename = "NE.png";
		} else if (windComparison.contains("NW")) {
			filename = "NW.png";
		} else if (windComparison.contains("SW")) {
			filename = "SW.png";
		} else if (windComparison.contains("SE")) {
			filename = "SE.png";
		} else if (windComparison.equals("N")) {
			filename = "N.png";
		} else if (windComparison.equals("S")) {
			filename = "S.png";
		} else if (windComparison.equals("W")) {
			filename = "W.png";
		} else {
			filename = "E.png";
		}

		return filename;
	}

	public Background changeBackground(Period forecast) {
		String filename = returnBackgroundFilename(forecast);

		Image background = new Image(filename);
		BackgroundImage backgroundImage = new BackgroundImage(background, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER,new BackgroundSize(100, 100, true, true, true, false));
		return new Background(backgroundImage);
	}

	public String returnIconFilename(Period forecast){
		String iconComparison = forecast.icon.toLowerCase();
		String shortDescriptionComparison = forecast.shortForecast.toLowerCase();
//		String longDescriptionComparison = forecast.detailedForecast.toLowerCase();
		String filename = "";
		if(iconComparison.contains("snow") || iconComparison.contains("blizzard") ||
				shortDescriptionComparison.contains("snow") || shortDescriptionComparison.contains("snow_showers") || shortDescriptionComparison.contains("blizzard")){
//			longDescriptionComparison.contains("snow") || longDescriptionComparison.contains("snow_showers") || longDescriptionComparison.contains("blizzard")
			filename = "Snow_Icon.png";
		} else if(
				shortDescriptionComparison.contains("storm") || shortDescriptionComparison.contains("thunder") || shortDescriptionComparison.contains("light")) {
//			longDescriptionComparison.contains("showers") || longDescriptionComparison.contains("rain") || longDescriptionComparison.contains("drizzle")
			filename = "Storm_Icon.png";
		} else if(iconComparison.contains("rain") ||
				shortDescriptionComparison.contains("showers") || shortDescriptionComparison.contains("rain") || shortDescriptionComparison.contains("drizzle")){
//			longDescriptionComparison.contains("showers") || longDescriptionComparison.contains("rain") || longDescriptionComparison.contains("drizzle")
			filename = "Rain_Icon.png";
		} else if(iconComparison.contains("wind") ||
				shortDescriptionComparison.contains("wind") || shortDescriptionComparison.contains("breeze") || shortDescriptionComparison.contains("breezy") || shortDescriptionComparison.contains("tornado")) {
//			longDescriptionComparison.contains("wind") || longDescriptionComparison.contains("breeze") || longDescriptionComparison.contains("breezy") || longDescriptionComparison.contains("tornado")
			filename = "Wind_Icon.png";
		} else if(iconComparison.contains("cloud") || iconComparison.contains("fog") ||
				shortDescriptionComparison.contains("cloud") || shortDescriptionComparison.contains("fog") || shortDescriptionComparison.contains("overcast") || shortDescriptionComparison.contains("mist")) {
//			longDescriptionComparison.contains("cloud") || longDescriptionComparison.contains("fog") || longDescriptionComparison.contains("overcast") || longDescriptionComparison.contains("mist")
			filename = "Wind_Icon.png";
		} else {
			if (forecast.isDaytime) {
				filename = "Day_Icon.png";
			} else {
				filename = "Night_Icon.png";
			}
		}
		return filename;
	}

	public HBox getImagesForHourlyForecast(int index){
		HBox hourlyForecast = new HBox(5);
		for(int i = 1; i < 9; i++){
			String filename = returnIconFilename(hourlyForecastMaster.get(i));
			Image image = new Image(filename, 50, 50, false, true);
			ImageView imageView = new ImageView(image);

			Text timeHourly = new Text(sdf.format(hourlyForecastMaster.get(i).endTime).toLowerCase());
			timeHourly.setFont(new Font("Arial", 15));

			Text tempHourly = new Text(dailyForecastMaster.get(i).temperature + "°");
			tempHourly.setFont(new Font("Arial", 15));


			VBox formattedHourlyForecast = new VBox(5, timeHourly, imageView, tempHourly);
			if(dailyForecastMaster.get(index).isDaytime){
//				timeHourly.setFill(Color.LIGHTGRAY);
//				tempHourly.setFill(Color.LIGHTGRAY);
				formattedHourlyForecast.setBackground(new Background(new BackgroundFill(Color.DARKGRAY, new CornerRadii(5), Insets.EMPTY)));
			} else {
				formattedHourlyForecast.setBackground(new Background(new BackgroundFill(Color.LIGHTGRAY, new CornerRadii(5), Insets.EMPTY)));
			}
//			System.out.println(dailyForecastMaster.get(index).isDaytime);
			formattedHourlyForecast.setPadding(new Insets(5, 0, 0, 0));
			formattedHourlyForecast.setAlignment(Pos.CENTER);
			formattedHourlyForecast.setOpacity(0.75);
			hourlyForecast.getChildren().add(formattedHourlyForecast);

		}
		hourlyForecast.setAlignment(Pos.CENTER);
		hourlyForecast.setPadding(new Insets(10, 0, 0, 0));

		return hourlyForecast;
	}

	public VBox getWeeklyForcast(int index){
		VBox weeklyForecast = new VBox(7);
		for(int i = index; i < 13; i += 2){
			String filename = returnIconFilename(dailyForecastMaster.get(i));
			Image weather = new Image(filename, 87, 87, false, true);
			ImageView weatherView = new ImageView(weather);

			filename = returnWindDirectionFilename(dailyForecastMaster.get(i));
			Text windText = new Text("Wind");
			windText.setFont(new Font("Arial", 15));
			Text windSpeed = new Text("Speed: " + dailyForecastMaster.get(i).windSpeed);
			windSpeed.setFont(new Font("Arial", 10));
			Text windDirection = new Text("Direction: ");
			windDirection.setFont(new Font("Arial", 10));
			Image wind = new Image(filename, 30, 30, false, true);
			ImageView windView = new ImageView(wind);
			HBox formattedWindDirection = new HBox(5, windDirection, windView);
			formattedWindDirection.setAlignment(Pos.CENTER);
			VBox formattedWindForecast = new VBox(windText, windSpeed, formattedWindDirection);
			formattedWindForecast.setAlignment(Pos.CENTER);
			formattedWindDirection.setPadding(new Insets(5, 5, 5, 5));

			Text day = new Text(dailyForecastMaster.get(i).name);
			day.setFont(new Font("Arial", 30));
			int high = Math.max(dailyForecastMaster.get(i).temperature, dailyForecastMaster.get(i + 1).temperature);
			int low = Math.min(dailyForecastMaster.get(i).temperature, dailyForecastMaster.get(i + 1).temperature);
			Text temps = new Text("H: " + high + "° L: " + low + "°");
			temps.setFont(new Font("Arial", 15));
			Text shortDescription = new Text(dailyForecastMaster.get(i).shortForecast);
			shortDescription.setFont(new Font("Arial", 10));
			shortDescription.setWrappingWidth(120);
			VBox formattedTemps = new VBox(5, day, temps, shortDescription);
			formattedTemps.setAlignment(Pos.CENTER_LEFT);
//			formattedTemps.setMaxWidth(120);
//			System.out.println(formattedTemps.getWidth());

			HBox tempsForecast = new HBox( formattedTemps, weatherView);
			tempsForecast.setAlignment(Pos.CENTER_LEFT);
//			System.out.println(tempsForecast.getWidth());

			Text precipitation = new Text("Chance of Rain: ");
			precipitation.setFont(new Font("Arial", 15));
			precipitation.setWrappingWidth(70);
			Text actualPrecipitation = new Text(dailyForecastMaster.get(i).probabilityOfPrecipitation.value + "%");
			actualPrecipitation.setFont(new Font("Arial", 25));
			VBox formattedPrecipitation = new VBox(5, precipitation, actualPrecipitation);
			formattedPrecipitation.setAlignment(Pos.CENTER_LEFT);
			formattedPrecipitation.setPadding(new Insets(5, 5, 5, 5));

			HBox formattedWeeklyForecastBox = new HBox(5, tempsForecast);
			Region spacer = new Region();
			HBox.setHgrow(spacer, Priority.ALWAYS);
			formattedWeeklyForecastBox.getChildren().addAll(spacer);
			formattedWeeklyForecastBox.getChildren().addAll(formattedWindForecast, formattedPrecipitation);
			formattedWeeklyForecastBox.setAlignment(Pos.CENTER);

			if(dailyForecastMaster.get(index).isDaytime){
//				timeHourly.setFill(Color.LIGHTGRAY);
//				tempHourly.setFill(Color.LIGHTGRAY);
				formattedWeeklyForecastBox.setBackground(new Background(new BackgroundFill(Color.DARKGRAY, new CornerRadii(5), Insets.EMPTY)));
				formattedPrecipitation.setBackground(new Background(new BackgroundFill(Color.LIGHTGRAY, new CornerRadii(5), Insets.EMPTY)));
				formattedWindForecast.setBackground(new Background(new BackgroundFill(Color.LIGHTGRAY, new CornerRadii(5), Insets.EMPTY)));
			} else {
				formattedWeeklyForecastBox.setBackground(new Background(new BackgroundFill(Color.LIGHTGRAY, new CornerRadii(5), Insets.EMPTY)));
				formattedPrecipitation.setBackground(new Background(new BackgroundFill(Color.DARKGRAY, new CornerRadii(5), Insets.EMPTY)));
				formattedWindForecast.setBackground(new Background(new BackgroundFill(Color.DARKGRAY, new CornerRadii(5), Insets.EMPTY)));
			}
			formattedWeeklyForecastBox.setPadding(new Insets(5, 5, 5, 5));
			formattedWeeklyForecastBox.setAlignment(Pos.CENTER);
			formattedWeeklyForecastBox.setOpacity(0.90);
			weeklyForecast.getChildren().add(formattedWeeklyForecastBox);
		}
		return weeklyForecast;
	}

	public Pane drawTodayOrTomorrowScreen(String day){
		int index = 0;
		if(day.equals("tomorrow") && dailyForecastMaster.get(0).isDaytime){
			index = 2;
		} else if (day.equals("tomorrow")) {
			index = 1;
		}
		Text temperatureLabel = new Text(dailyForecastMaster.get(index).temperature + "°");
		temperatureLabel.setFont(new Font("Arial", 125));
		Text cityAndStateLabel = new Text(locDataMaster.city + ", " + locDataMaster.state);
		cityAndStateLabel.setFont(new Font("Arial", 50));
		Text shortDescriptionLabel = new Text(dailyForecastMaster.get(index).shortForecast);
		shortDescriptionLabel.setFont(new Font("Arial", 25));
		shortDescriptionLabel.setWrappingWidth(400);
		Text longDescriptionLabel = new Text(dailyForecastMaster.get(index).detailedForecast);
		longDescriptionLabel.setFont(new Font("Arial", 15));
		longDescriptionLabel.setWrappingWidth(400);
		if(dailyForecastMaster.get(index).isDaytime){
			temperatureLabel.setFill(Color.BLACK);
			cityAndStateLabel.setFill(Color.BLACK);
			shortDescriptionLabel.setFill(Color.BLACK);
//			shortDescriptionLabel.setTextFill(Color.BLACK);
//			longDescriptionLabel.setTextFill(Color.BLACK);
			temperatureLabel.setStroke(Color.LIGHTGRAY);
			cityAndStateLabel.setStroke(Color.LIGHTGRAY);
			shortDescriptionLabel.setStroke(Color.LIGHTGRAY);
			temperatureLabel.setStrokeWidth(1);
			cityAndStateLabel.setStrokeWidth(1);
			shortDescriptionLabel.setStrokeWidth(1);
		}else {
			temperatureLabel.setFill(Color.LIGHTGRAY);
			cityAndStateLabel.setFill(Color.LIGHTGRAY);
			shortDescriptionLabel.setFill(Color.LIGHTGRAY);
//			shortDescriptionLabel.setTextFill(Color.WHITE);
//			longDescriptionLabel.setTextFill(Color.WHITE);
			temperatureLabel.setStroke(Color.BLACK);
			cityAndStateLabel.setStroke(Color.BLACK);
			shortDescriptionLabel.setStroke(Color.BLACK);
			temperatureLabel.setStrokeWidth(1);
			cityAndStateLabel.setStrokeWidth(1);
			shortDescriptionLabel.setStrokeWidth(1);
		}
//		shortDescriptionLabel.setFill(Color.BLACK);
		longDescriptionLabel.setFill(Color.BLACK);
		shortDescriptionLabel.setTextAlignment(TextAlignment.CENTER);

		todayButton.setPrefWidth(145);
//		todayButton.setOpacity(0.85);
		tomorrowButton.setPrefWidth(145);
//		tomorrowButton.setOpacity(0.85);
		weeklyForecastButton.setPrefWidth(145);
//		weeklyForecastButton.setOpacity(0.85);
		changeLocationButton.setPrefWidth(450);
		changeLocationButton.setOpacity(0.85);
//		changeLocationButton.setText("Change Location");

		latitudeField.setPrefWidth(150);
		latitudeField.setPromptText("Enter Latitude: 0.0");
		latitudeField.setOpacity(0.65);
		longitudeField.setPrefWidth(150);
		longitudeField.setPromptText("Enter Longitude: 0.0");
		longitudeField.setOpacity(0.65);

		HBox coordinatesBox = new HBox(5, latitudeField, longitudeField);
		coordinatesBox.setPadding(new Insets(5, 0, 0, 0));
		coordinatesBox.setAlignment(Pos.CENTER);

		HBox changeLocationButtonBox = new HBox(5, changeLocationButton);
		changeLocationButtonBox.setAlignment(Pos.CENTER);
		changeLocationButtonBox.setPadding(new Insets(5, 0, 0, 0));

		HBox screenChangeBox = new HBox(5, todayButton, tomorrowButton, weeklyForecastButton);
		screenChangeBox.setAlignment(Pos.CENTER);
		screenChangeBox.setPadding(new Insets(5, 0, 0, 0));

		HBox hourlyForecastBox = getImagesForHourlyForecast(index);

		HBox longDescriptionBox = new HBox(5, longDescriptionLabel);

		String filename = returnWindDirectionFilename(dailyForecastMaster.get(index));
		Text windText = new Text("Wind");
		windText.setFont(new Font("Arial", 25));
		Text windSpeed = new Text("Speed: " + dailyForecastMaster.get(index).windSpeed);
		windSpeed.setFont(new Font("Arial", 20));
		Text windDirection = new Text("Direction: ");
		windDirection.setFont(new Font("Arial", 20));
		Image wind = new Image(filename, 50, 50, false, true);
		ImageView windView = new ImageView(wind);
		HBox formattedWindDirection = new HBox(5, windDirection, windView);
		formattedWindDirection.setAlignment(Pos.CENTER);
		VBox formattedWindForecast = new VBox(windText, windSpeed, formattedWindDirection);
		formattedWindForecast.setAlignment(Pos.CENTER);
		formattedWindDirection.setPadding(new Insets(5, 5, 5, 5));

		Text precipitation = new Text("Chance of Rain: ");
		precipitation.setFont(new Font("Arial", 25));
		precipitation.setWrappingWidth(100);
		Text actualPrecipitation = new Text(dailyForecastMaster.get(index).probabilityOfPrecipitation.value + "%");
		actualPrecipitation.setFont(new Font("Arial", 35));
		VBox formattedPrecipitation = new VBox(5, precipitation, actualPrecipitation);
		formattedPrecipitation.setAlignment(Pos.CENTER_LEFT);
		formattedPrecipitation.setPadding(new Insets(5, 5, 5, 5));

		HBox additionalDetailsBox = new HBox(5, formattedWindForecast, formattedPrecipitation);
		additionalDetailsBox.setAlignment(Pos.CENTER);
		additionalDetailsBox.setPadding(new Insets(5, 5, 5, 5));

		if(dailyForecastMaster.get(index).isDaytime){
//				timeHourly.setFill(Color.LIGHTGRAY);
//				tempHourly.setFill(Color.LIGHTGRAY);
			longDescriptionBox.setBackground(new Background(new BackgroundFill(Color.DARKGRAY, new CornerRadii(5), Insets.EMPTY)));
			formattedPrecipitation.setBackground(new Background(new BackgroundFill(Color.DARKGRAY, new CornerRadii(5), Insets.EMPTY)));
			formattedWindForecast.setBackground(new Background(new BackgroundFill(Color.DARKGRAY, new CornerRadii(5), Insets.EMPTY)));
		} else {
			longDescriptionBox.setBackground(new Background(new BackgroundFill(Color.LIGHTGRAY, new CornerRadii(5), Insets.EMPTY)));
			formattedPrecipitation.setBackground(new Background(new BackgroundFill(Color.LIGHTGRAY, new CornerRadii(5), Insets.EMPTY)));
			formattedWindForecast.setBackground(new Background(new BackgroundFill(Color.LIGHTGRAY, new CornerRadii(5), Insets.EMPTY)));
		}
		longDescriptionBox.setPadding(new Insets(5, 5, 5, 5));
		longDescriptionBox.setAlignment(Pos.CENTER);
		longDescriptionBox.setOpacity(0.75);
		longDescriptionBox.setMaxWidth(390);
		formattedPrecipitation.setOpacity(0.75);
		formattedWindForecast.setOpacity(0.75);

		VBox temperatureBox = new VBox(cityAndStateLabel, temperatureLabel, shortDescriptionLabel, hourlyForecastBox);
		temperatureBox.setPadding(new Insets(0, 0, 0, 0));
		temperatureBox.setAlignment(Pos.CENTER);

		Region spacer = new Region();
		VBox.setVgrow(spacer, Priority.ALWAYS);

		VBox mainBox = new VBox(5, coordinatesBox, changeLocationButtonBox, screenChangeBox, temperatureBox);
		mainBox.getChildren().addAll(spacer);
		mainBox.getChildren().addAll(additionalDetailsBox, longDescriptionBox);
		mainBox.setAlignment(Pos.TOP_CENTER);
		mainBox.setPadding(new Insets(5, 5, 5, 5));

		BorderPane pane = new BorderPane(mainBox);
		pane.setPadding(new Insets(0, 0, 0, 0));

		pane.setBackground(changeBackground(dailyForecastMaster.get(index)));

//		System.out.println(index);
		return pane;
	}

	public Pane drawWeeklyForecastScreen(){
		Text cityAndStateLabel = new Text(locDataMaster.city + ", " + locDataMaster.state);
		cityAndStateLabel.setFont(new Font("Arial", 20));
		cityAndStateLabel.setTextAlignment(TextAlignment.LEFT);

		VBox cityAndStateBox = new VBox(5, cityAndStateLabel);
		cityAndStateBox.setPadding(new Insets(0, 0, 0, 0));
		cityAndStateBox.setAlignment(Pos.CENTER_LEFT);
		cityAndStateBox.setMaxWidth(440);

		todayButton.setPrefWidth(145);
//		todayButton.setOpacity(0.85);
		tomorrowButton.setPrefWidth(145);
//		tomorrowButton.setOpacity(0.85);
		weeklyForecastButton.setPrefWidth(145);
//		weeklyForecastButton.setOpacity(0.85);
		changeLocationButton.setPrefWidth(450);
		changeLocationButton.setOpacity(0.85);
//		changeLocationButton.setText("Change Location");

		latitudeField.setPrefWidth(150);
		latitudeField.setPromptText("Enter Latitude: 0.0");
		latitudeField.setOpacity(0.65);
		longitudeField.setPrefWidth(150);
		longitudeField.setPromptText("Enter Longitude: 0.0");
		longitudeField.setOpacity(0.65);

		HBox coordinatesBox = new HBox(5, latitudeField, longitudeField);
		coordinatesBox.setPadding(new Insets(5, 0, 0, 0));
		coordinatesBox.setAlignment(Pos.CENTER);

		HBox changeLocationButtonBox = new HBox(5, changeLocationButton);
		changeLocationButtonBox.setAlignment(Pos.CENTER);
		changeLocationButtonBox.setPadding(new Insets(5, 0, 0, 0));

		HBox screenChangeBox = new HBox(5, todayButton, tomorrowButton, weeklyForecastButton);
		screenChangeBox.setAlignment(Pos.CENTER);
		screenChangeBox.setPadding(new Insets(5, 0, 0, 0));

		int index = 0;
		VBox weeklyForecastBox;
		if(dailyForecastMaster.get(0).isDaytime){
			weeklyForecastBox = getWeeklyForcast(2);
		} else {
			weeklyForecastBox = getWeeklyForcast(1);
		}

		VBox mainBox = new VBox(5, coordinatesBox, changeLocationButtonBox, screenChangeBox, cityAndStateBox, weeklyForecastBox);
		mainBox.setAlignment(Pos.TOP_CENTER);

		BorderPane pane = new BorderPane(mainBox);
		pane.setPadding(new Insets(5));

		if(dailyForecastMaster.get(0).isDaytime){
			pane.setBackground(new Background(new BackgroundFill(Color.LIGHTSKYBLUE, CornerRadii.EMPTY, Insets.EMPTY)));
		} else{
			pane.setBackground(new Background(new BackgroundFill(Color.color(17/255.0,21/255.0,59/255.0), CornerRadii.EMPTY, Insets.EMPTY)));
			cityAndStateLabel.setFill(Color.LIGHTGRAY);
		}

		return pane;
	}

	//feel free to remove the starter code from this method
	@Override
	public void start(Stage primaryStage) throws Exception {
		primaryStage.setTitle("I'm a professional Weather App!");
		if (dailyForecastMaster == null || hourlyForecastMaster == null || locDataMaster == null) {
			throw new RuntimeException("Forecast did not load");
		}

		BorderPane masterPane = new BorderPane();
		Pane initialTodayScreen = drawTodayOrTomorrowScreen("today");
		masterPane.setCenter(initialTodayScreen);

		todayButton.setOnAction(event -> {
			changeLocationButton.setText("Change Location");
			Pane newTodayScreen = drawTodayOrTomorrowScreen("today");
			masterPane.setCenter(newTodayScreen);
			System.out.println("Entering today screen");
			todayButton.setDisable(true);
			tomorrowButton.setDisable(false);
			weeklyForecastButton.setDisable(false);
		});
		tomorrowButton.setOnAction(event -> {
			changeLocationButton.setText("Change Location");
			Pane newTomorrowScreen = drawTodayOrTomorrowScreen("tomorrow");
			masterPane.setCenter(newTomorrowScreen);
			System.out.println("Entering tomorrow screen");
			todayButton.setDisable(false);
			tomorrowButton.setDisable(true);
			weeklyForecastButton.setDisable(false);
		});
		weeklyForecastButton.setOnAction(event -> {
			changeLocationButton.setText("Change Location");

			Pane newWeeklyForecastScreen = drawWeeklyForecastScreen();
			masterPane.setCenter(newWeeklyForecastScreen);

			todayButton.setDisable(false);
			tomorrowButton.setDisable(false);
			weeklyForecastButton.setDisable(true);
		});
		changeLocationButton.setOnAction(event -> {
			changeLocationButton.setText("Change Location");

			todayButton.setDisable(false);
			tomorrowButton.setDisable(false);
			weeklyForecastButton.setDisable(false);

			boolean changeLocation = true;
			if(!latitudeField.getText().isEmpty() && !longitudeField.getText().isEmpty()){
				boolean result = true;
				for (int i = 0; i < latitudeField.getText().length(); i++) {
					if(Character.isAlphabetic(latitudeField.getText().charAt(i))){
						result = false;
						break;
					}
				}
				for (int i = 0; i < longitudeField.getText().length(); i++) {
					if(Character.isAlphabetic(longitudeField.getText().charAt(i))){
						result = false;
						break;
					}
				}
				if(result){
					double latitude = Double.parseDouble(latitudeField.getText());
					double longitude = Double.parseDouble(longitudeField.getText());
					LocationData test = MyWeatherAPI.getLocation(latitude, longitude);
					if (test == null) {
						System.out.println("No location found");
						changeLocation = false;
						changeLocationButton.setText("Invalid Location: Default Loaded. Press Again to Change Location");
					} else {
//						System.out.println(test.gridID);
						if(test.gridID != "null"){
							locDataMaster = test;
							dailyForecastMaster = MyWeatherAPI.getForecast(locDataMaster.gridID, locDataMaster.gridX, locDataMaster.gridY);
							hourlyForecastMaster = MyWeatherAPI.getForecastHourly(locDataMaster.gridID, locDataMaster.gridX, locDataMaster.gridY);
							if(dailyForecastMaster == null){
								changeLocation = false;
								changeLocationButton.setText("Invalid Location: Default Loaded. Press Again to Change Location");
							}
						} else{
							changeLocation  = false;
							changeLocationButton.setText("Invalid Location: Default Loaded. Press Again to Change Location");
						}
					}
				} else {
					System.out.println("Strings not allowed");
					changeLocationButton.setText("Invalid Location: Default Loaded. Press Again to Change Location");
				}
				if (!result) {
					changeLocation = false;
				}
			} else {
				System.out.println("Empty fields not allowed");
				changeLocationButton.setText("Invalid Location: Default Loaded. Press Again to Change Location");
				changeLocation = false;
			}

			latitudeField.clear();
			longitudeField.clear();

			if(!changeLocation){
				locDataMaster = MyWeatherAPI.getLocation(41.871665, -87.647787);
				dailyForecastMaster = MyWeatherAPI.getForecast(locDataMaster.gridID, locDataMaster.gridX, locDataMaster.gridY);
				hourlyForecastMaster = MyWeatherAPI.getForecastHourly(locDataMaster.gridID, locDataMaster.gridX, locDataMaster.gridY);
			}
			Pane newTodayScreen = drawTodayOrTomorrowScreen("today");
			masterPane.setCenter(newTodayScreen);
		});

		Scene scene = new Scene(masterPane, 700, 700);
		primaryStage.setWidth(480);
		primaryStage.setHeight(800);
		primaryStage.setResizable(false);
		primaryStage.setScene(scene);
		primaryStage.show();
	}

}

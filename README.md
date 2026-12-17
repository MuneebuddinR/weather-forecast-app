# Weather Forecast App

A JavaFX desktop weather app that shows live forecasts from the US National Weather Service (api.weather.gov). It opens on Chicago and lets you look up any US location by latitude and longitude. Built as a CS342 (Software Design) course project.

## Features

- **Today** and **Tomorrow** views: current temperature, short forecast, the next eight hours, wind speed and direction, chance of rain, and the detailed forecast text
- **Weekly Forecast** view: highs and lows, conditions, wind and chance of rain for each day
- Background and icons change with the weather (clear, cloud, rain, snow, storm, wind) and with day or night
- **Change Location**: enter a latitude and longitude. Invalid input (letters, empty fields, or a place the Weather Service does not cover) falls back to Chicago with a message on the button

## Run it

Requires JDK 17+, Maven and an internet connection.

```bash
mvn javafx:run
```

## Tests

```bash
mvn test
```

The two tests call the live Weather Service API (location lookup, daily forecast and hourly forecast), so they need internet access.

## Notes

- Data comes from the free, public api.weather.gov service, which only covers US locations.
- Forecast JSON is read with Jackson into the classes in `src/main/java/weather/`.

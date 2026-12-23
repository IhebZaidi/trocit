package Utilities;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

import org.json.JSONObject;

public class MeteoController {

    @FXML
    private TextField cityInput;

    @FXML
    private Text weatherText;

    private final String apiKey = System.getenv("WEATHER_API_KEY");

    private final String apiURL = "https://api.openweathermap.org/data/2.5/weather?q=";

    @FXML
    void getWeatherData(ActionEvent event) {
        JSONObject todaysWeather = GetTodaysWeatherInformation();

        System.out.println(todaysWeather);

        weatherText.setText(
                "Min temperature: " + todaysWeather.getJSONObject("main").getDouble("temp_min") +
                        "\nCurrent temperature: " + todaysWeather.getJSONObject("main").getDouble("temp") +
                        "\nMax temperature: " + todaysWeather.getJSONObject("main").getDouble("temp_max")
        );
    }

    public JSONObject GetTodaysWeatherInformation() {
        String city = cityInput.getText();
        String urlString = apiURL + city + "&appid=" + apiKey + "&units=metric";
        JSONObject weatherData = new JSONObject();
        try {
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.connect();
            int responseCode = conn.getResponseCode();
            if (responseCode != 200) {
                throw new RuntimeException("HTTP error code : " + responseCode);
            } else {
                Scanner scanner = new Scanner(url.openStream());
                String inline = "";
                while (scanner.hasNext()) {
                    inline += scanner.nextLine();
                }
                scanner.close();
                weatherData = new JSONObject(inline);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return weatherData;
    }
}

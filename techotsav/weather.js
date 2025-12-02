// Replace with your OpenWeatherMap API Key
const API_KEY = "YOUR_API_KEY";

// Default city (can be set dynamically)
const city = "Paris";

async function getWeather() {
  try {
    const response = await fetch(
      `https://api.openweathermap.org/data/2.5/weather?q=${city}&appid=${API_KEY}&units=metric`
    );

    if (!response.ok) throw new Error("API error");

    const data = await response.json();

    document.getElementById("city").textContent = data.name;
    document.getElementById("temp").textContent = `🌡️ ${data.main.temp} °C`;
    document.getElementById("condition").textContent =
      `☁️ ${data.weather[0].description}`;
  } catch (error) {
    // Dummy fallback data if API fails
    document.getElementById("city").textContent = "Paris";
    document.getElementById("temp").textContent = "🌡️ 22 °C";
    document.getElementById("condition").textContent = "☀️ Clear Sky";
  }
}

getWeather();

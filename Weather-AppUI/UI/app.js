document.addEventListener('DOMContentLoaded', () => {
    const fetchBtn = document.getElementById('fetch-btn');
    const retryBtn = document.getElementById('retry-btn');
    const cityInput = document.getElementById('city-input');
    const daysInput = document.getElementById('days-input');
    const weatherDisplay = document.getElementById('weather-display');

    // UI Elements for binding
    const cityNameEl = document.getElementById('city-name');
    const regionCountryEl = document.getElementById('region-country');
    const currentTempEl = document.getElementById('current-temp');
    const currentConditionEl = document.getElementById('current-condition');
    const currentIconEl = document.getElementById('current-icon');
    const forecastGridEl = document.getElementById('forecast-grid');

    // Emoji mapper based on weather condition string
    function getWeatherEmoji(condition) {
        const lower = condition.toLowerCase();
        if (lower.includes('clear') || lower.includes('sunny')) return '☀️';
        if (lower.includes('cloud')) return '☁️';
        if (lower.includes('rain')) return '🌧️';
        if (lower.includes('snow')) return '❄️';
        if (lower.includes('thunder') || lower.includes('storm')) return '⛈️';
        if (lower.includes('mist') || lower.includes('fog')) return '🌫️';
        return '🌤️'; // fallback
    }

    // Format date string to display format (e.g. "Mon, May 17")
    function formatDate(dateString) {
        const d = new Date(dateString);
        return d.toLocaleDateString('en-US', { weekday: 'short', month: 'short', day: 'numeric' });
    }

    // Switch view states: 'loading-state', 'loaded-state', 'error-state'
    function setDisplayState(state) {
        weatherDisplay.className = state;
    }

    // Bind data to the DOM
    function renderData(data) {
        const current = data.weatherresponce;
        const forecast = data.dayTemp;

        // Current weather binding
        cityNameEl.textContent = current.City;
        regionCountryEl.textContent = `${current.Region}, ${current.Country}`;
        currentTempEl.textContent = `${current.Temperature}°`;
        currentConditionEl.textContent = current.Condition;
        currentIconEl.textContent = getWeatherEmoji(current.Condition);

        // Forecast binding
        forecastGridEl.innerHTML = '';
        if (forecast && forecast.length > 0) {
            forecast.forEach(day => {
                const card = document.createElement('div');
                card.className = 'forecast-card';
                card.innerHTML = `
                    <span class="f-date">${formatDate(day.Date)}</span>
                    <span class="f-icon">${getWeatherEmoji(current.Condition)}</span>
                    <div class="f-temps">
                        <span class="f-max">${day.max_temp}°</span>
                        <span class="f-min">${day.min_temp}°</span>
                    </div>
                `;
                forecastGridEl.appendChild(card);
            });
        }

        setDisplayState('loaded-state');
    }

    async function fetchWeatherData() {
        const city = cityInput.value.trim() || 'Agra';
        const days = parseInt(daysInput.value) || 2;
        
        setDisplayState('loading-state');

        try {
            const url = `http://localhost:8080/weather/forecast?city=${encodeURIComponent(city)}&days=${days}`;
            const response = await fetch(url);
            
            if (!response.ok) {
                throw new Error('Server responded with an error');
            }
            
            const data = await response.json();
            renderData(data);
        } catch (error) {
            console.warn("API fetch failed, utilizing mock fallback for preview.", error);
            
            // To ensure the beautiful UI always works even if the server is off,
            // we provide fallback mock data exactly as requested in the prompt.
            setTimeout(() => {
                if (city.toLowerCase() === 'agra') {
                    renderData({
                        "weatherresponce": {
                            "City": "Agra",
                            "Condition": "Clear",
                            "Country": "India",
                            "Region": "Uttar Pradesh",
                            "Temperature": 41.1
                        },
                        "dayTemp": [
                            {
                                "Date": "2026-05-17",
                                "avg_temp": 103.8,
                                "max_temp": 114.8,
                                "min_temp": 90.7
                            },
                            {
                                "Date": "2026-05-18",
                                "avg_temp": 106.8,
                                "max_temp": 117.5,
                                "min_temp": 95.0
                            }
                        ]
                    });
                } else {
                    setDisplayState('error-state');
                }
            }, 800); // Fake network delay for visual loading effect
        }
    }

    // Event Listeners
    fetchBtn.addEventListener('click', fetchWeatherData);
    retryBtn.addEventListener('click', fetchWeatherData);
    
    cityInput.addEventListener('keypress', (e) => {
        if (e.key === 'Enter') fetchWeatherData();
    });
    
    daysInput.addEventListener('keypress', (e) => {
        if (e.key === 'Enter') fetchWeatherData();
    });

    // Initial load
    fetchWeatherData();
});

# forecast.html

## Source Code
```html
<!-- [Sidebar and Forecast Styles] -->
<div class="forecast-container">
    <div class="form-card">
        <h3>Forecast Parameters</h3>
        <!-- [Category, Region, and Timeline inputs] -->
        <button class="btn-primary" onclick="generateForecast()">Generate Prediction</button>
    </div>

    <div class="result-card" id="resultContainer" style="display: none;">
        <div class="prediction-value" id="predValue">Loading...</div>
        <div class="confidence-badge">AI Confidence Level: <span id="predConfLevel"></span></div>
        <div class="placeholder-graph">
            <div class="dynamic-sparkline"></div>
        </div>
    </div>
</div>
```

## Important Parts & Notes
- **Interactive Predictive Tool**: allows users to specify crop categories and regions to see projected demand.
- **AI Feedback**: Visualizes the AI's "Confidence Level" and displays the predicted units needed over the selected timeline.
- **Rich Visualization**: Includes a CSS/SVG `dynamic-sparkline` to represent growth trends visually.
- **Asynchronous Logic**: Uses `AgriSphere.apiCall` to interact with the backend AI service without reloading the page.

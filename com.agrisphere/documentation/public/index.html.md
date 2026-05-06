# index.html

## Source Code
```html
<!DOCTYPE html>
<html lang="en">
<head>
    <!-- [Standard head with Inter font and style.css] -->
</head>
<body>
    <div class="dashboard-layout">
        <aside class="sidebar">
            <!-- [Navigation menu with Dashboard, Marketplace, Logistics, etc.] -->
        </aside>
        
        <main class="main-content">
            <header class="header-top">
                <h2 id="welcomeUser">Welcome Back!</h2>
                <div class="ai-badge">AI Optimized</div>
            </header>
            
            <section class="stats-grid">
                <!-- [Stat cards for Active Orders, Inventory, Market Value, Forecast Accuracy] -->
            </section>
            
            <section class="content-row">
                <div class="data-card">
                    <h3 class="card-title">AI Demand Forecast (Next 30 Days)</h3>
                    <div id="forecastContent">Loading AI predictions...</div>
                </div>
                <!-- [Recent Shipments list] -->
            </section>
        </main>
    </div>

    <script src="js/app.js"></script>
    <script>
        // [Auth check and dashboard initialization logic...]
    </script>
</body>
</html>
```

## Important Parts & Notes
- **User Personalization**: Uses `localStorage` to greet the user by name and initialize the dashboard with their specific data.
- **AI Integration**: Displays a dedicated forecast section that fetches recommendations and growth predictions from the AI services.
- **Data Aggregation**: calls the SME dashboard API to populate high-level KPIs like total inventory value and pending orders.
- **Layout**: Uses a modern `dashboard-layout` with a persistent sidebar and responsive main content area.

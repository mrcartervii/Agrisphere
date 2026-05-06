# style.css

## Source Code
```css
:root {
    --primary-color: #064e3b; /* Deep Emerald */
    --secondary-color: #f59e0b; /* Golden Harvest */
    --accent-color: #10b981; /* Fresh Green */
    --bg-color: #f9fafb;
    --text-color: #111827;
}

/* Glassmorphism Auth Card */
.auth-card {
    background: rgba(255, 255, 255, 0.7);
    backdrop-filter: blur(10px);
    border: 1px solid rgba(255, 255, 255, 0.3);
}

/* Dashboard Sidebar */
.sidebar {
    width: 260px;
    background-color: var(--primary-color);
}

/* Stat Cards & AI Highlights */
.stat-card {
    border-radius: 20px;
    box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.1);
}
```

## Important Parts & Notes
- **Design Tokens**: Centralizes the AgriSphere theme (Emerald, Golden Harvest, Fresh Green) in `:root` variables for consistency across all pages.
- **Modern Effects**: Uses `backdrop-filter: blur` for a premium, translucent UI feel in the authentication and dashboard cards.
- **Typography**: Optimized for the **Inter** font, focusing on high readability for data-heavy agricultural reports.
- **Reusable Utilities**: Provides standard classes like `btn-primary`, `stat-card`, and `ai-badge` that maintain a cohesive visual identity.

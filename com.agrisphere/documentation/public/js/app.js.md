# app.js

## Source Code
```javascript
const AgriSphere = {
    // API Utility
    async apiCall(endpoint, method = 'GET', body = null) {
        // [Universal fetch wrapper with error handling...]
    },

    // UI Helpers
    formatCurrency(amount, currency = 'USD') {
        // [Intl.NumberFormat implementation...]
    }
};

const AppState = {
    user: JSON.parse(localStorage.getItem('user')) || null,
    applyRoleAccess() {
        if (!this.user || !this.user.role) return;
        // [Role-based sidebar filtering logic...]
    }
};

document.addEventListener('DOMContentLoaded', () => {
    AppState.applyRoleAccess();
});
```

## Important Parts & Notes
- **API Wrapper**: Centralizes all communication with the Java backend via the `AgriSphere.apiCall` method, handling headers, JSON serialization, and standardized error logging.
- **Role-Based Access Control (RBAC)**: The `applyRoleAccess` method is the core of the platform's security logic. It hides sidebar navigation items that are irrelevant to the current user's role:
    - **Farmers**: Can't see Logistics or Forecasts.
    - **Logistics Providers**: Can't see Marketplace or SME Portal.
    - **Buyers**: Can't see SME Portal or Forecasts.
    - **Admins**: See everything.
- **Localization**: `formatCurrency` uses `Intl.NumberFormat` to ensure financial data is displayed correctly for global trading contexts.
- **State management**: Persists user session data across page reloads using `localStorage`.

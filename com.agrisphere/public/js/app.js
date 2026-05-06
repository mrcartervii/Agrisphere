/**
 * AgriSphere Global Platform - Core JS Logic
 */

const AgriSphere = {
    // API Utility
    async apiCall(endpoint, method = 'GET', body = null) {
        const options = {
            method,
            headers: {
                'Content-Type': 'application/json',
            }
        };
        
        if (body) {
            options.body = JSON.stringify(body);
        }
        
        try {
            const response = await fetch(endpoint, options);
            if (!response.ok) {
                const errorData = await response.json();
                throw new Error(errorData.error || 'API Error');
            }
            return await response.json();
        } catch (error) {
            console.error(`AgriSphere API Error [${endpoint}]:`, error);
            throw error;
        }
    },

    // UI Helpers
    formatCurrency(amount, currency = 'USD') {
        return new Intl.NumberFormat('en-US', {
            style: 'currency',
            currency: currency,
        }).format(amount);
    },

    formatDate(dateString) {
        return new Date(dateString).toLocaleDateString('en-US', {
            month: 'short',
            day: 'numeric',
            year: 'numeric'
        });
    }
};

// Global App State
const AppState = {
    user: JSON.parse(localStorage.getItem('user')) || null,
    isLoggedIn() {
        return !!this.user;
    },
    applyRoleAccess() {
        if (!this.user || !this.user.role) return;
        const role = this.user.role;
        const navItems = document.querySelectorAll('.nav-item');
        
        navItems.forEach(item => {
            const linkText = item.innerText || '';
            let isAllowed = true;
            
            if (role === 'FARMER') {
                if (linkText.includes('Logistics') || linkText.includes('Forecasts')) isAllowed = false;
            } else if (role === 'LOGISTICS_PROVIDER') {
                if (linkText.includes('Marketplace') || linkText.includes('SME')) isAllowed = false;
            } else if (role === 'BUYER' || role === 'WHOLESALER') {
                if (linkText.includes('SME') || linkText.includes('Forecasts')) isAllowed = false;
            } else if (role === 'SME_BUSINESS') {
                if (linkText.includes('Logistics')) isAllowed = false;
            }
            
            // ADMIN sees everything
            
            if (!isAllowed) {
                item.style.display = 'none';
            }
        });
    }
};

// Apply UI rules on page load
document.addEventListener('DOMContentLoaded', () => {
    AppState.applyRoleAccess();
});

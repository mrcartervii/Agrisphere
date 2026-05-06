# login.html

## Source Code
```html
<!-- [Head and Styles] -->
<body>
    <div class="auth-container">
        <div class="auth-card">
            <div class="auth-header">
                <h1>AgriSphere</h1>
                <p>Global Agricultural Intelligence</p>
            </div>
            
            <form id="loginForm">
                <div class="form-group" id="roleGroup" style="display: none;">
                    <label for="role">Account Type (Role)</label>
                    <select id="role" class="form-input">
                        <!-- [Farmer, Logistics, Buyer, etc.] -->
                    </select>
                </div>
                <!-- [Email and Password inputs] -->
                <button type="submit" class="btn-primary" id="loginBtn">Secure Sign In</button>
            </form>
        </div>
    </div>

    <script src="js/app.js"></script>
    <script>
        // [Form submission, role-based login/register, and local storage management...]
    </script>
</body>
```

## Important Parts & Notes
- **Dual Mode**: Features a "Create a New Account" checkbox that dynamically toggles the form between Login and Registration modes.
- **Role Selection**: allows new users to choose their persona (Farmer, Logistics, etc.), which dictates their platform experience.
- **Secure Persistence**: Upon successful authentication, user data (including role and ID) is stored in `localStorage` for session management.
- **Visuals**: Employs a premium glassmorphic `auth-card` over a deep emerald gradient background.

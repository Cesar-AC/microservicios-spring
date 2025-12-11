const USERS_API = 'http://localhost:8080/api/users';

// Login
if (document.getElementById('loginForm')) {
    document.getElementById('loginForm').addEventListener('submit', async (e) => {
        e.preventDefault();
        const username = document.getElementById('username').value;
        const password = document.getElementById('password').value;

        try {
            const res = await fetch(`${USERS_API}/login`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ username, password })
            });

            if (res.ok) {
                const user = await res.json();
                localStorage.setItem('currentUser', JSON.stringify(user));
                window.location.href = 'index.html';
            } else {
                alert('Credenciales inválidas');
            }
        } catch (err) {
            console.error(err);
            alert('Error al conectar con el servidor');
        }
    });
}

// Register
if (document.getElementById('registerForm')) {
    document.getElementById('registerForm').addEventListener('submit', async (e) => {
        e.preventDefault();
        const username = document.getElementById('reg-username').value;
        const email = document.getElementById('reg-email').value;
        const password = document.getElementById('reg-password').value;

        try {
            const res = await fetch(`${USERS_API}/register`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ username, email, password })
            });

            if (res.ok) {
                alert('Registro exitoso. Ahora inicia sesión.');
                window.location.href = 'login.html';
            } else {
                const msg = await res.text();
                alert('Error: ' + msg);
            }
        } catch (err) {
            console.error(err);
            alert('Error al registrar');
        }
    });
}

function getCurrentUser() {
    const userStr = localStorage.getItem('currentUser');
    return userStr ? JSON.parse(userStr) : null;
}

function logout() {
    localStorage.removeItem('currentUser');
    window.location.href = 'index.html';
}

// Update UI based on auth state (for index.html)
function updateAuthUI() {
    const user = getCurrentUser();
    const navLinks = document.querySelector('.nav-links');

    if (user && navLinks) {
        // Remove existing login/register links if any
        // Add User Menu
        const userMenu = `
            <a href="index.html">Inicio</a>
            <a href="orders.html">Mis Pedidos</a>
            ${user.role === 'ADMIN' ? '<a href="admin.html" style="color:var(--primary)">ADMIN PANEL</a>' : ''}
            <span style="color:white; opacity:0.7; font-size:0.9rem;">Hola, ${user.username}</span>
            <a href="#" onclick="logout()">Salir</a>
        `;
        navLinks.innerHTML = userMenu;
    } else if (navLinks) {
        navLinks.innerHTML += `
            <a href="login.html">Iniciar Sesión</a>
        `;
    }
}

// Run updateAuthUI on load if on index page (has nav-links)
if (document.querySelector('.nav-links')) {
    updateAuthUI();
}

const API_URL = 'http://localhost:8080/api/products';
let cart = [];
let products = [];

// Initialize
document.addEventListener('DOMContentLoaded', () => {
    fetchProducts();
    loadCart();
});

// Fetch Products from API (Gateway)
async function fetchProducts() {
    const container = document.getElementById('products-container');

    try {
        const response = await fetch(API_URL);
        if (!response.ok) throw new Error('Error de red');

        products = await response.json();
        renderProducts(products);
    } catch (error) {
        console.error('Error fetching products:', error);

        // Fallback for demo if backend is down - uses local data but warns user
        // OR simply show error
        container.innerHTML = `
            <div style="grid-column: 1/-1; text-align: center; color: #ff4757;">
                <h3>No se pudo conectar con el servidor</h3>
                <p>Verifique que los microservicios estén corriendo.</p>
                <p style="font-size:0.8rem; margin-top:10px;">Intente ejecutar: start-all.ps1</p>
                <!-- Fallback Data for UI Demo (optional) -->
            </div>
        `;
    }
}

// Render Products
function renderProducts(productsToRender) {
    const container = document.getElementById('products-container');
    container.innerHTML = '';

    productsToRender.forEach(product => {
        // Use image from DB or fallback
        const imagePath = product.imageUrl || 'images/laptop.png';

        const card = document.createElement('div');
        card.className = 'product-card';
        card.innerHTML = `
            <img src="${imagePath}" alt="${product.name}" class="product-image" onerror="this.src='images/laptop.png'"
                 onclick="openProductModal(${product.id})">
            <div class="product-info">
                <h3 class="product-title" onclick="openProductModal(${product.id})">${product.name}</h3>
                <p class="product-desc">${product.description}</p>
                <div class="product-footer">
                    <span class="product-price">$${product.price.toFixed(2)}</span>
                    <button class="btn-add" onclick="addToCart(${product.id})">Agregar</button>
                </div>
            </div>
        `;
        container.appendChild(card);
    });
}

// Modal Logic
function openProductModal(productId) {
    const product = products.find(p => p.id === productId);
    if (!product) return;

    document.getElementById('modal-img').src = product.imageUrl || 'images/laptop.png';
    document.getElementById('modal-title').textContent = product.name;
    document.getElementById('modal-price').textContent = `$${product.price.toFixed(2)}`;
    document.getElementById('modal-desc').textContent = product.description + " - Este producto cuenta con garantía oficial de Cesar AC Tech.";

    // Setup generic add button
    const btn = document.getElementById('modal-add-btn');
    btn.onclick = () => {
        addToCart(product.id);
        closeProductModal();
    };

    document.getElementById('product-modal-bg').classList.add('active');
    document.getElementById('product-modal').classList.add('active');
}

function closeProductModal() {
    document.getElementById('product-modal-bg').classList.remove('active');
    document.getElementById('product-modal').classList.remove('active');
}

// Add to Cart
function addToCart(productId) {
    const product = products.find(p => p.id === productId);
    if (!product) return;

    const existingItem = cart.find(item => item.id === productId);
    if (existingItem) {
        existingItem.quantity += 1;
    } else {
        cart.push({ ...product, quantity: 1 });
    }

    updateCartUI();
    showToast(`Se agregó ${product.name} al carrito`);
    saveCart();
}

// Remove from Cart
function removeFromCart(productId) {
    cart = cart.filter(item => item.id !== productId);
    updateCartUI();
    saveCart();
}

// Change Quantity
function changeQuantity(productId, delta) {
    const item = cart.find(item => item.id === productId);
    if (item) {
        item.quantity += delta;
        if (item.quantity <= 0) {
            removeFromCart(productId);
        } else {
            updateCartUI();
            saveCart();
        }
    }
}

// Update Cart UI
function updateCartUI() {
    const cartItemsContainer = document.getElementById('cart-items');
    const cartCount = document.getElementById('cart-count');
    const cartTotal = document.getElementById('cart-total-price');

    // Update badge
    const totalItems = cart.reduce((sum, item) => sum + item.quantity, 0);
    cartCount.textContent = totalItems;

    // List items
    if (cart.length === 0) {
        cartItemsContainer.innerHTML = '<p style="text-align:center; color:#999; margin-top:2rem;">Tu carrito está vacío</p>';
        cartTotal.textContent = '$0.00';
        return;
    }

    cartItemsContainer.innerHTML = cart.map(item => `
        <div class="cart-item">
            <img src="${item.imageUrl || 'images/laptop.png'}" alt="${item.name}" onerror="this.src='images/laptop.png'">
            <div class="cart-item-details">
                <div class="cart-item-title">${item.name}</div>
                <div class="cart-item-price">$${item.price.toFixed(2)}</div>
                <div class="cart-item-controls">
                    <button class="btn-qty" onclick="changeQuantity(${item.id}, -1)">-</button>
                    <span>${item.quantity}</span>
                    <button class="btn-qty" onclick="changeQuantity(${item.id}, 1)">+</button>
                    <span class="cart-item-remove" onclick="removeFromCart(${item.id})">Eliminar</span>
                </div>
            </div>
        </div>
    `).join('');

    // Update Total
    const total = cart.reduce((sum, item) => sum + (item.price * item.quantity), 0);
    cartTotal.textContent = `$${total.toFixed(2)}`;
}

// Toggle Cart Modal
function toggleCart() {
    document.getElementById('cart-overlay').classList.toggle('open');
    document.getElementById('cart-modal').classList.toggle('open');
}

// Show Toast
function showToast(message) {
    const toast = document.getElementById('toast');
    toast.textContent = message;
    toast.classList.add('show');
    setTimeout(() => {
        toast.classList.remove('show');
    }, 3000);
}

// Checkout
async function checkout() {
    if (cart.length === 0) return;

    const user = getCurrentUser();
    if (!user) {
        alert('Debes iniciar sesión para comprar');
        window.location.href = 'login.html';
        return;
    }

    const totalAmount = cart.reduce((sum, item) => sum + (item.price * item.quantity), 0);

    const orderData = {
        userId: user.id,
        username: user.username,
        totalAmount: totalAmount,
        status: "COMPLETED" // Demo auto-complete
    };

    try {
        const response = await fetch('http://localhost:8080/api/orders', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(orderData)
        });

        if (response.ok) {
            alert('¡Compra realizada con éxito! Revisa tus pedidos.');
            cart = [];
            updateCartUI();
            saveCart();
            toggleCart();
            window.location.href = 'orders.html';
        } else {
            alert('Error al procesar el pedido');
        }
    } catch (error) {
        console.error('Checkout error:', error);
        alert('Error de conexión con el servicio de pedidos');
    }
}

// Local Storage
function saveCart() {
    localStorage.setItem('Cesar AC_cart', JSON.stringify(cart));
}

function loadCart() {
    const saved = localStorage.getItem('Cesar AC_cart');
    if (saved) {
        cart = JSON.parse(saved);
        updateCartUI();
    }
}

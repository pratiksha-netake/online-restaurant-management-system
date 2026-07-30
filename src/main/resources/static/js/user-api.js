console.log("user-api.js loaded");

// ==========================================
// PAGE LOAD
// ==========================================

document.addEventListener("DOMContentLoaded", () => {

    if (document.getElementById("categoryContainer")) {
        loadCategories();
    }

    if (document.getElementById("restaurantContainer")) {
        loadRestaurants();
    }

});

// ==========================================
// CATEGORY API
// ==========================================

async function getCategories() {
    return await getData("/menu/categories");
}

async function loadCategories() {

    try {

        const categories = await getCategories();

        const container = document.getElementById("categoryContainer");

        if (!container) return;

        container.innerHTML = "";

        // Remove duplicate categories
        const seen = new Set();

        categories.forEach(category => {

            if (seen.has(category.category)) return;

            seen.add(category.category);

            container.innerHTML += `
                <div class="category-card"
                    onclick="openCategory('${category.category}')">

                    <img src="${BASE_URL}${category.imageUrl}"
                    onerror="this.src='${BASE_URL}/images/default-food.jpg'">

                    <h3>${category.category}</h3>

                </div>
            `;

        });

    }
    catch (error) {
        console.error(error);
    }

}

// ==========================================
// RESTAURANTS
// ==========================================

async function loadRestaurants() {

    try {

        const restaurants =
            await getData("/restaurants/getAllRestaurant");

        displayRestaurants(restaurants);

    }
    catch (error) {

        console.error(error);

    }

}

function displayRestaurants(restaurants) {

    const container =
        document.getElementById("restaurantContainer");

    if (!container) return;

    container.innerHTML = "";

    restaurants.forEach(restaurant => {

        container.innerHTML += `

        <div class="restaurant-card"
             onclick="openRestaurant(${restaurant.id})">

            <img src="${BASE_URL}${restaurant.imageUrl}"
            onerror="this.src='${BASE_URL}/images/default-food.jpg'">

            <div class="restaurant-info">

                <h3>${restaurant.name}</h3>

                <p>${restaurant.cuisine}</p>

                <p>${restaurant.address}</p>

                <p>🚚 ${restaurant.deliveryTime} mins</p>

            </div>

        </div>

        `;

    });

}

// ==========================================
// SEARCH
// ==========================================

async function searchRestaurants() {

    const keyword =
        document.getElementById("keyword").value.trim();

    if (keyword === "") {

        loadRestaurants();
        return;

    }

    const restaurants = await getData(
        `/restaurants/searchAll?keyword=${encodeURIComponent(keyword)}`
    );

    displayRestaurants(restaurants);

}

// ==========================================
// SINGLE RESTAURANT
// ==========================================

async function getRestaurant(id) {

    return await getData(`/restaurants/${id}`);

}

function openRestaurant(id) {

    window.location.href =
        `restaurant-details.html?id=${id}`;

}

function openCategory(category) {

    window.location.href =
        `category-food.html?category=${encodeURIComponent(category)}`;

}

// ==========================================
// MENU
// ==========================================

async function getRestaurantMenu(id) {

    return await getData(`/menu/restaurant/${id}`);

}

async function getVegMenu(id) {

    return await getData(`/menu/restaurant/${id}/veg`);

}

// ==========================================
// CART
// ==========================================

async function addToCart(userId, cartItem) {

    return await postData(`/cart/${userId}/add`, cartItem);

}

async function getCart(userId) {

    return await getData(`/cart/${userId}`);

}

async function updateCart(userId, cartItemId, quantity) {

    return await putData(
        `/cart/${userId}/item/${cartItemId}?quantity=${quantity}`,
        {}
    );

}

async function removeCartItem(userId, cartItemId) {

    return await deleteData(
        `/cart/${userId}/item/${cartItemId}`
    );

}

async function clearCart(userId) {

    return await deleteData(
        `/cart/${userId}/clear`
    );

}


async function getAllRestaurants() {
    return await getData("/restaurants/getAllRestaurant");
}
// ==========================================
// ORDERS
// ==========================================

async function getMyOrders(userId) {

    return await getData(`/orders/user/${userId}`);

}
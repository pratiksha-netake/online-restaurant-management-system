// ==========================================
// restaurant-details.js
// ==========================================

console.log("restaurant-details.js loaded");

// Get restaurant id from URL
const params = new URLSearchParams(window.location.search);
const id = params.get("id");

console.log("Restaurant ID:", id);

// Load details when page opens
document.addEventListener("DOMContentLoaded", () => {

    if (!id) {

        document.getElementById("restaurantDetails").innerHTML = `
            <h2 style="text-align:center;color:red;margin-top:50px;">
                Restaurant ID not found.
            </h2>
        `;
        return;
    }

    loadRestaurant();

});


// ==========================================
// Load Restaurant Details
// ==========================================

async function loadRestaurant() {

    try {

        const restaurant = await getRestaurant(id);

        console.log("Restaurant :", restaurant);

        const container = document.getElementById("restaurantDetails");

        container.innerHTML = `

        <div class="restaurant-full-card">

            <img
                src="${BASE_URL}${restaurant.imageUrl}"
                alt="${restaurant.name}">

            <div class="restaurant-content">

                <h1>${restaurant.name}</h1>

                <span class="${restaurant.open ? 'open' : 'closed'} status">

                    ${restaurant.open ? '🟢 Open Now' : '🔴 Closed'}

                </span>

                <div class="info-row">

                    <div class="info-box">
                        <h4>Cuisine</h4>
                        <p>${restaurant.cuisine}</p>
                    </div>

                    <div class="info-box">
                        <h4>Address</h4>
                        <p>${restaurant.address}</p>
                    </div>

                    <div class="info-box">
                        <h4>Phone</h4>
                        <p>${restaurant.phone}</p>
                    </div>

                    <div class="info-box">
                        <h4>Delivery Time</h4>
                        <p>${restaurant.deliveryTime} mins</p>
                    </div>

                    <div class="info-box">
                        <h4>Delivery Fee</h4>
                        <p>₹ ${restaurant.deliveryFee}</p>
                    </div>

                    <div class="info-box">
                        <h4>Restaurant Timing</h4>
                        <p>
                            ${restaurant.openingTime}
                            -
                            ${restaurant.closingTime}
                        </p>
                    </div>

                </div>

                <div class="description">

                    <h3>Description</h3>

                    <p>${restaurant.description}</p>

                </div>

                <div class="button-group">

                    <button
                        class="menu-btn"
                        onclick="viewMenu(${restaurant.id})">

                        🍽 View Menu

                    </button>

                    <button
                        class="back-button"
                        onclick="history.back()">

                        ← Back

                    </button>

                </div>

            </div>

        </div>

        `;

    }
    catch (error) {

        console.error(error);

        document.getElementById("restaurantDetails").innerHTML = `
            <h2 style="text-align:center;color:red;margin-top:50px;">
                Failed to load restaurant details.
            </h2>
        `;

    }

}


// ==========================================
// View Menu
// ==========================================

function viewMenu(id){

    window.location.href =
    `restaurant-menu.html?restaurantId=${id}`;

}
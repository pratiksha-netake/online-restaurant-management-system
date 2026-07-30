console.log("food-menu.js loaded");

const USER_ID = 1;

const params = new URLSearchParams(window.location.search);
const restaurantId = params.get("restaurantId");

const menuContainer = document.getElementById("menuContainer");

document.addEventListener("DOMContentLoaded", () => {

    if (!restaurantId) {

        alert("Restaurant not found.");

        window.location.href = "restaurants-list.html";

        return;

    }

    loadRestaurant();

    loadAllMenu();

});


/* ===========================
   LOAD RESTAURANT
=========================== */

async function loadRestaurant() {

    try {

        const restaurant = await getRestaurant(restaurantId);

        document.getElementById("restaurantName").innerText =
            restaurant.name;

        document.getElementById("restaurantCuisine").innerText =
            "Cuisine : " + restaurant.cuisine;

        document.getElementById("restaurantAddress").innerText =
            "Address : " + restaurant.address;

    }
    catch (error) {

        console.error(error);

    }

}



/* ===========================
   LOAD COMPLETE MENU
=========================== */

async function loadAllMenu() {

    try {

        const menu =
            await getRestaurantMenu(restaurantId);

        displayMenu(menu);

    }
    catch (error) {

        console.error(error);

    }

}



/* ===========================
   LOAD VEG MENU
=========================== */

async function loadVegMenu() {

    try {

        const menu =
            await getVegMenu(restaurantId);

        displayMenu(menu);

    }
    catch (error) {

        console.error(error);

    }

}



/* ===========================
   DISPLAY MENU
=========================== */

function displayMenu(menu) {

    menuContainer.innerHTML = "";

    if (menu.length === 0) {

        menuContainer.innerHTML =

            `
            <h2 class="empty">
                No Menu Items Available
            </h2>
            `;

        return;

    }

    menu.forEach(item => {

        menuContainer.innerHTML +=

            `
            <div class="food-card">

                <img
                src="${BASE_URL}${item.imageUrl}"
                onerror="this.src='https://via.placeholder.com/400x250'">

                <div class="food-details">

                    <h3>${item.name}</h3>

                    <p>${item.description}</p>

                    <div class="price">

                        ₹${item.price}

                    </div>

                    <div class="badges">

                        <span class="${item.isVeg ? 'veg' : 'nonveg'}">

                            ${item.isVeg ? "VEG" : "NON VEG"}

                        </span>

                        <span class="${item.available ? 'available' : 'unavailable'}">

                            ${item.available ? "Available" : "Out Of Stock"}

                        </span>

                    </div>

                    <button

                        ${item.available ? "" : "disabled"}

                        onclick="addItem(
                        ${item.id},
                        '${item.name}',
                        ${item.price}
                        )">

                        Add To Cart

                    </button>

                </div>

            </div>

            `;

    });

}



/* ===========================
   ADD TO CART
=========================== */



async function addItem(id, name, price) {

    const cartItem = {

        menuItemId: id,

        itemName: name,

        quantity: 1,

        price: price,
		
		restaurantId:restaurantId

    };

    try {

        await addToCart(USER_ID, cartItem);

        const openCart = confirm(

            name +
            " added to cart successfully.\n\nClick OK to View Cart.\nClick Cancel to Continue Shopping."

        );

        if (openCart) {

            window.location.href =
                "shopping-cart.html";

        }

    }
    catch (error) {

        console.error(error);

        alert("Unable to add item.");

    }

}
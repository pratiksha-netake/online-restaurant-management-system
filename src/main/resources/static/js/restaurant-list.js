console.log("restaurant-list.js loaded");

const container =
document.getElementById("restaurantContainer");

window.onload = () => {

    loadRestaurants();

};

async function loadRestaurants(){

    try{

        const restaurants =
        await getAllRestaurants();

        displayRestaurants(restaurants);

    }

    catch(error){

        console.error(error);

    }

}

async function searchRestaurants(){

    const keyword =
    document.getElementById("keyword").value.trim();

    if(keyword===""){

        loadRestaurants();

        return;

    }

    const restaurants =
    await searchRestaurant(keyword);

    displayRestaurants(restaurants);

}

function displayRestaurants(restaurants){

    container.innerHTML="";

    if(restaurants.length===0){

        container.innerHTML=
        "<h2>No Restaurants Found</h2>";

        return;

    }

    restaurants.forEach(r=>{

        container.innerHTML+=`

        <div class="restaurant-card">

            <img
            src="${BASE_URL}${r.imageUrl}">

            <div class="restaurant-details">

                <h3>${r.name}</h3>

                <p>${r.description}</p>

                <p><b>Cuisine :</b> ${r.cuisine}</p>

                <p><b>Address :</b> ${r.address}</p>

                <div class="info">

                    <span>🚚 ${r.deliveryTime} mins</span>

                    <span>₹${r.deliveryFee}</span>

                </div>

                <p class="${r.open?'open':'closed'}">

                    ${r.open?"Open":"Closed"}

                </p>

                <button onclick="viewRestaurant(${r.id})">

                    View Details

                </button>

            </div>

        </div>

        `;

    });

}

function viewRestaurant(id){

    window.location.href=
    `restaurant-details.html?id=${id}`;

}
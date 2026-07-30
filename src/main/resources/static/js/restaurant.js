window.onload = loadRestaurants;
/* ===============================
   Load Restaurants
================================= */

async function loadRestaurants() {

    const restaurants = await getData("/restaurants/getAllRestaurant");

    let rows = "";

    restaurants.forEach(r => {

        rows += `

        <tr>

            <td>${r.id}</td>

            <td>

                <img

                    src="${r.imageUrl}"

                    width="80"

                    height="60"

                    style="border-radius:8px;object-fit:cover;"

                    onerror="this.src='https://via.placeholder.com/80x60?text=Image'">

            </td>

            <td>${r.name}</td>

            <td>${r.cuisine}</td>

            <td>${r.phone}</td>

            <td>

                ₹${r.deliveryFee}<br>

          

                ${r.open ? "🟢 Open" : "🔴 Closed"}

            </td>

            <td>      ${r.deliveryTime} mins

            </td>

            <td>${r.status}</td>

            <td>

                <button

                    class="edit"

                    onclick="editRestaurant(${r.id})">

                    Edit

                </button>

                <button

                    class="delete"

                    onclick="deleteRestaurant(${r.id})">

                    Delete

                </button>

                <button

                    class="status"

                    onclick="changeStatus(${r.id},${!r.open})">

                    ${r.open ? "Close" : "Open"}

                </button>

            </td>

        </tr>

        `;

    });

    document.getElementById("restaurantTable").innerHTML = rows;

}


/* ===============================
   Save Restaurant
================================= */

async function saveRestaurant() {
	
	
	
	if (document.getElementById("name").value.trim() === "") {
	        alert("Restaurant Name is required");
	        return;
	    }

	    if (document.getElementById("description").value.trim() === "") {
	        alert("Description is required");
	        return;
	    }

	    if (document.getElementById("phone").value.trim() === "") {
	        alert("Phone Number is required");
	        return;
	    }

	    if (document.getElementById("cuisine").value.trim() === "") {
	        alert("Cuisine is required");
	        return;
	    }

	    if (document.getElementById("address").value.trim() === "") {
	        alert("Address is required");
	        return;
	    }

	    if (document.getElementById("deliveryFee").value.trim() === "") {
	        alert("Delivery Fee is required");
	        return;
	    }

	    if (document.getElementById("deliveryTime").value.trim() === "") {
	        alert("Delivery Time is required");
	        return;
	    }

	    if (document.getElementById("imageUrl").value.trim() === "") {
	        alert("Image URL is required");
	        return;
	    }

	    if (document.getElementById("openingTime").value.trim() === "") {
	        alert("Opening Time is required");
	        return;
	    }

	    if (document.getElementById("closingTime").value.trim() === "") {
	        alert("Closing Time is required");
	        return;
	    }

	    if (document.getElementById("latitude").value.trim() === "") {
	        alert("Latitude is required");
	        return;
	    }

	    if (document.getElementById("longitude").value.trim() === "") {
	        alert("Longitude is required");
	        return;
	    }

    let restaurant = {

        name: document.getElementById("name").value,

        description: document.getElementById("description").value,

        phone: document.getElementById("phone").value,

        cuisine: document.getElementById("cuisine").value,

        address: document.getElementById("address").value,

        deliveryFee: Number(document.getElementById("deliveryFee").value),

        deliveryTime: Number(document.getElementById("deliveryTime").value),

        imageUrl: document.getElementById("imageUrl").value,

        openingTime: document.getElementById("openingTime").value,

        closingTime: document.getElementById("closingTime").value,

        latitude: Number(document.getElementById("latitude").value),

        longitude: Number(document.getElementById("longitude").value),

        status: document.getElementById("status").value

    };

    const id = document.getElementById("id").value;

    if (id == "") {

        await postData("/restaurants/add", restaurant);

        alert("Restaurant Added Successfully");

    }

    else {

        await putData("/restaurants/" + id, restaurant);

        alert("Restaurant Updated Successfully");

    }

    clearForm();

    loadRestaurants();

}


/* ===============================
   Edit Restaurant
================================= */

async function editRestaurant(id) {

    const r = await getData("/restaurants/" + id);

    document.getElementById("id").value = r.id;

    document.getElementById("name").value = r.name;

    document.getElementById("description").value = r.description;

    document.getElementById("phone").value = r.phone;

    document.getElementById("cuisine").value = r.cuisine;

    document.getElementById("address").value = r.address;

    document.getElementById("deliveryFee").value = r.deliveryFee;

    document.getElementById("deliveryTime").value = r.deliveryTime;

    document.getElementById("imageUrl").value = r.imageUrl;

    document.getElementById("openingTime").value = r.openingTime;

    document.getElementById("closingTime").value = r.closingTime;

    document.getElementById("latitude").value = r.latitude;

    document.getElementById("longitude").value = r.longitude;

    document.getElementById("status").value = r.status;

    document.getElementById("previewImage").src = r.imageUrl;

}


/* ===============================
   Delete Restaurant
================================= */

async function deleteRestaurant(id) {

    if (confirm("Delete Restaurant?")) {

        await deleteData("/restaurants/" + id);

        loadRestaurants();

    }

}


/* ===============================
   Open / Close Restaurant
================================= */

async function changeStatus(id, status) {

    await patchData(
        "/restaurants/" +
        id +
        "/status?isOpen=" +
        status
    );

    loadRestaurants();
}


/* ===============================
   Search Restaurant
================================= */

async function searchRestaurant() {

    const keyword = document.getElementById("search").value;

    if (keyword == "") {

        loadRestaurants();

        return;

    }

    const restaurants = await getData(

        "/restaurants/searchAll?keyword=" + keyword

    );

    let rows = "";

    restaurants.forEach(r => {

        rows += `

        <tr>

            <td>${r.id}</td>

            <td>

                <img

                    src="${r.imageUrl}"

                    width="80"

                    height="60"

                    style="border-radius:8px;object-fit:cover;"

                    onerror="this.src='https://via.placeholder.com/80x60?text=Image'">

            </td>

            <td>${r.name}</td>

            <td>${r.cuisine}</td>

            <td>${r.phone}</td>

            <td>

                ₹${r.deliveryFee}<br>

                ${r.deliveryTime} mins

            </td>

            <td>${r.status}</td>

            <td>

                ${r.open ? "🟢 Open" : "🔴 Closed"}

            </td>

            <td>

                <button

                    class="edit"

                    onclick="editRestaurant(${r.id})">

                    Edit

                </button>

                <button

                    class="delete"

                    onclick="deleteRestaurant(${r.id})">

                    Delete

                </button>

            </td>

        </tr>

        `;

    });

    document.getElementById("restaurantTable").innerHTML = rows;

}


/* ===============================
   Clear Form
================================= */

function clearForm() {

    document.getElementById("id").value = "";

    document.getElementById("name").value = "";

    document.getElementById("description").value = "";

    document.getElementById("phone").value = "";
	
    document.getElementById("cuisine").value = "";

    document.getElementById("address").value = "";

    document.getElementById("deliveryFee").value = "";

    document.getElementById("deliveryTime").value = "";

    document.getElementById("imageUrl").value = "";

    document.getElementById("openingTime").value = "";

    document.getElementById("closingTime").value = "";

    document.getElementById("latitude").value = "";

    document.getElementById("longitude").value = "";

    document.getElementById("status").value = "ACTIVE";

    document.getElementById("previewImage").src =
        "https://via.placeholder.com/350x220?text=Restaurant+Image";

}
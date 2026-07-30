window.onload = loadMenu;

document.getElementById("imageUrl").addEventListener("keyup", function () {

    if (this.value.trim() !== "") {
        document.getElementById("previewImage").src = this.value;
    }

});

async function loadMenu() {

    const menu = await getData("/menu/getAllMenuItems");

    let rows = "";

    menu.forEach(item => {

        rows += `
        <tr>

            <td>${item.id}</td>

            <td>
                <img
                    src="${item.imageUrl || 'https://via.placeholder.com/70x60?text=Food'}"
                    width="70"
                    height="60"
                    style="border-radius:8px;object-fit:cover;">
            </td>

            <td>${item.name}</td>

            <td>${item.category ?? ""}</td>

            <td>₹${item.price ?? ""}</td>

            <td>${item.restaurantId ?? ""}</td>

            <td>${item.isVeg ? "Veg" : "Non Veg"}</td>

            <td>${item.available ? "Yes" : "No"}</td>

            <td>

                <button
                    class="edit"
                    onclick="editMenu(${item.id})">
                    Edit
                </button>

                <button
                    class="delete"
                    onclick="deleteMenu(${item.id})">
                    Delete
                </button>

                <button
                    class="available"
                    onclick="changeAvailability(${item.id},${!item.available})">

                    ${item.available ? "Disable" : "Enable"}

                </button>

            </td>

        </tr>
        `;

    });

    document.getElementById("menuTable").innerHTML = rows;

}

async function saveMenu() {
	
	
	console.log(document.getElementById("name"));
	    console.log(document.getElementById("description"));
	    console.log(document.getElementById("price"));
	    console.log(document.getElementById("category"));
	    console.log(document.getElementById("imageUrl"));
	    console.log(document.getElementById("restaurantId"));
	    console.log(document.getElementById("isVeg"));
	    console.log(document.getElementById("isAvailable"));
	    console.log(document.getElementById("id"));

    const menu = {
		

        name: document.getElementById("name").value,

        description: document.getElementById("description").value,

        price: Number(document.getElementById("price").value),

        category: document.getElementById("category").value,

        imageUrl: document.getElementById("imageUrl").value,

        restaurantId: Number(document.getElementById("restaurantId").value),

        isVeg: document.getElementById("isVeg").value === "true",

		available: document.getElementById("isAvailable").value === "true"

    };

    const id = document.getElementById("id").value;

    if (id === "") {

        await postData("/menu/add", menu);

        alert("Menu Item Added Successfully");

    } else {

        await putData("/menu/" + id, menu);

        alert("Menu Item Updated Successfully");

    }

    clearForm();

    loadMenu();

}

async function editMenu(id) {

    const item = await getData("/menu/" + id);

    document.getElementById("id").value = item.id;

    document.getElementById("name").value = item.name || "";

    document.getElementById("description").value = item.description || "";

    document.getElementById("price").value = item.price || "";

    document.getElementById("category").value = item.category || "";

    document.getElementById("imageUrl").value = item.imageUrl || "";

    document.getElementById("restaurantId").value = item.restaurantId || "";

    document.getElementById("isVeg").value = item.isVeg.toString();

    document.getElementById("isAvailable").value = item.available.toString();

    document.getElementById("previewImage").src =
        item.imageUrl || "https://via.placeholder.com/350x220?text=Food+Image";

}

async function deleteMenu(id) {

    if (confirm("Delete Menu Item?")) {

        await deleteData("/menu/" + id);

        loadMenu();

    }

}

async function changeAvailability(id, status) {

    await patchData(
        "/menu/" + id + "/availability?isAvailable=" + status
    );

    loadMenu();
}

function clearForm() {

    document.getElementById("id").value = "";

    document.getElementById("name").value = "";

    document.getElementById("description").value = "";

    document.getElementById("price").value = "";

    document.getElementById("category").value = "";

    document.getElementById("imageUrl").value = "";

    document.getElementById("restaurantId").value = "";

    document.getElementById("isVeg").value = "true";

    document.getElementById("isAvailable").value = "true";

    document.getElementById("previewImage").src =
        "https://via.placeholder.com/350x220?text=Food+Image";

}
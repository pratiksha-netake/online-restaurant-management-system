window.onload = loadAllReviews;

// ===============================
// LOAD ALL REVIEWS
// ===============================

async function loadAllReviews() {

    try {

        const reviews = await getData("/reviews");

        displayReviews(reviews);

    }
    catch (error) {

        console.error(error);

        alert("Unable to load reviews.");

    }

}

// ===============================
// LOAD RESTAURANT REVIEWS
// ===============================

async function loadRestaurantReviews() {

    const restaurantId =
        document.getElementById("restaurantId").value.trim();

    if (restaurantId === "") {

        loadAllReviews();

        return;

    }

    try {

        const reviews = await getData(
            "/reviews/restaurant/" + restaurantId
        );

        displayReviews(reviews);

    }
    catch (error) {

        console.error(error);

        alert("Unable to load restaurant reviews.");

    }

}

// ===============================
// DISPLAY REVIEWS
// ===============================

function displayReviews(reviews) {

    const table =
        document.getElementById("reviewTable");

    table.innerHTML = "";

    if (!reviews || reviews.length === 0) {

        table.innerHTML = `

        <tr>

            <td colspan="6">

                No Reviews Found

            </td>

        </tr>

        `;

        return;

    }

    reviews.forEach(review => {

        table.innerHTML += `

        <tr>

            <td>${review.id}</td>

            <td>${review.userId}</td>

            <td>${review.restaurantId}</td>

            <td>

                ⭐ ${review.rating}/5

            </td>

            <td>

                ${review.comment}

            </td>

            <td>

                ${formatDate(review.createdAt)}

            </td>

        </tr>

        `;

    });

}



function formatDate(date) {

    if (!date) {

        return "-";

    }

    return new Date(date).toLocaleString();

}
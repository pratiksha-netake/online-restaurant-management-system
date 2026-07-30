const params = new URLSearchParams(window.location.search);

const orderId = params.get("orderId");

/* ===========================
   Show Order ID
=========================== */

window.onload = function () {

    if (orderId) {

        document.getElementById("orderId").innerText = "#" + orderId;

    } else {

        document.getElementById("orderId").innerText = "Not Available";

    }

};

/* ===========================
   Continue Shopping
=========================== */

function continueShopping() {

    window.location.href = "restaurants-list.html";

}

/* ===========================
   View My Orders
=========================== */

function viewOrders() {

    window.location.href = "my-orders.html";

}
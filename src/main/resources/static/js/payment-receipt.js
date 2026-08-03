window.onload = loadReceipt;

// ======================================
// LOAD RECEIPT
// ======================================

function loadReceipt() {

    document.getElementById("paymentId").innerText =
        localStorage.getItem("paymentId") || "-";

    document.getElementById("orderId").innerText =
        localStorage.getItem("orderId") || "-";

    document.getElementById("userId").innerText =
        localStorage.getItem("userId") || "-";

    document.getElementById("paymentMethod").innerText =
        localStorage.getItem("paymentMethod") || "-";

    document.getElementById("amount").innerText =
        localStorage.getItem("amount") || "-";

    document.getElementById("paymentStatus").innerText =
        "SUCCESS";

    document.getElementById("paymentTime").innerText =
        new Date().toLocaleString();

}

// ======================================
// DOWNLOAD RECEIPT
// ======================================

function downloadReceipt() {

    window.print();

}

// ======================================
// BACK TO ORDERS
// ======================================

function backOrders() {

    window.location.href = "my-orders.html";

}
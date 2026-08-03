window.onload = loadPaymentSuccess;

// =====================================
// LOAD PAYMENT DETAILS
// =====================================

function loadPaymentSuccess() {

    document.getElementById("paymentId").innerText =
        localStorage.getItem("paymentId") || "-";

    document.getElementById("orderId").innerText =
        localStorage.getItem("orderId") || "-";

    document.getElementById("amount").innerText =
        localStorage.getItem("amount") || "-";

    document.getElementById("method").innerText =
        localStorage.getItem("paymentMethod") || "-";

}

// =====================================
// VIEW RECEIPT
// =====================================

function viewReceipt() {

    window.location.href = "payment-receipt.html";

}

// =====================================
// GO TO MY ORDERS
// =====================================

function goOrders() {

    localStorage.removeItem("paymentId");
    localStorage.removeItem("paymentMethod");
    localStorage.removeItem("orderId");
    localStorage.removeItem("amount");

    window.location.href = "my-orders.html";

}
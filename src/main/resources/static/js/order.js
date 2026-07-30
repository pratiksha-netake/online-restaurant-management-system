window.onload = loadAllOrders;

// ============================
// LOAD ALL ORDERS
// ============================

async function loadAllOrders() {

    try {

        const orders = await getData("/orders");

        displayOrders(orders);

    } catch (error) {

        console.error(error);

        alert("Unable to load orders.");

    }

}

// ============================
// SEARCH ORDERS BY USER ID
// ============================

async function loadOrders() {

    const userId = document.getElementById("userId").value.trim();

    if (userId === "") {

        loadAllOrders();
        return;

    }

    try {

        const orders = await getData("/orders/user/" + userId);

        displayOrders(orders);

    } catch (error) {

        console.error(error);

        alert("Orders not found.");

    }

}

// ============================
// DISPLAY ORDERS
// ============================

function displayOrders(orders) {

    const table = document.getElementById("orderTable");

    table.innerHTML = "";

    if (!orders || orders.length === 0) {

        table.innerHTML = `
            <tr>
                <td colspan="9">No Orders Found</td>
            </tr>
        `;

        return;

    }

    orders.forEach(order => {

        table.innerHTML += `

            <tr>

                <td>${order.id}</td>

                <td>${order.userId}</td>

                <td>${order.restaurantId}</td>

                <td>₹${order.totalAmount}</td>

                <td>

                    <select onchange="changeStatus(${order.id}, this.value)">

                        <option value="PENDING"
                            ${order.status === "PENDING" ? "selected" : ""}>
                            PENDING
                        </option>

                        <option value="CONFIRMED"
                            ${order.status === "CONFIRMED" ? "selected" : ""}>
                            CONFIRMED
                        </option>

                        <option value="PREPARING"
                            ${order.status === "PREPARING" ? "selected" : ""}>
                            PREPARING
                        </option>

                        <option value="OUT_FOR_DELIVERY"
                            ${order.status === "OUT_FOR_DELIVERY" ? "selected" : ""}>
                            OUT FOR DELIVERY
                        </option>

                        <option value="DELIVERED"
                            ${order.status === "DELIVERED" ? "selected" : ""}>
                            DELIVERED
                        </option>

                        <option value="CANCELLED"
                            ${order.status === "CANCELLED" ? "selected" : ""}>
                            CANCELLED
                        </option>

                    </select>

                </td>

                <td>${order.deliveryAddress}</td>

                <td>${formatDate(order.createdAt)}</td>

                <td>

                    <button
                        class="cancel-btn"
                        onclick="cancelOrder(${order.id})">

                        Cancel

                    </button>

                </td>

            </tr>

        `;

    });

}

// ============================
// CHANGE ORDER STATUS
// ============================

async function changeStatus(orderId, status) {

    try {

        await patchData(
            "/orders/" + orderId + "/status?status=" + status
        );

        alert("Order status updated successfully.");

        loadAllOrders();

    } catch (error) {

        console.error(error);

        alert("Unable to update order status.");

    }

}

// ============================
// CANCEL ORDER
// ============================

async function cancelOrder(orderId) {

    if (!confirm("Cancel this order?")) {

        return;

    }

    try {

        await deleteData("/orders/" + orderId);

        alert("Order cancelled successfully.");

        loadAllOrders();

    } catch (error) {

        console.error(error);

        alert("Unable to cancel order.");

    }

}

// ============================
// FORMAT DATE
// ============================

function formatDate(date) {

    if (!date) {

        return "-";

    }

    return new Date(date).toLocaleString();

}
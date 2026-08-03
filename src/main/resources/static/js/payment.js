window.onload = loadPayments;

// ===============================
// LOAD ALL PAYMENTS
// ===============================

async function loadPayments() {

    try {

        const payments = await getData("/payments");

        let html = "";

        payments.forEach(payment => {

            let statusClass = "";

            if (payment.status === "SUCCESS") {

                statusClass = "status-success";

            } else if (payment.status === "FAILED") {

                statusClass = "status-failed";

            } else {

                statusClass = "status-pending";

            }

            html += `

            <tr>

                <td>${payment.id}</td>

                <td>${payment.orderId}</td>

                <td>${payment.userId}</td>

                <td>₹${payment.amount}</td>

                <td>${payment.paymentMethod}</td>

                <td class="${statusClass}">

                    ${payment.status}

                </td>

                <td>

                    ${formatDate(payment.paymentTime)}

                </td>

                <td>

                    <button
                        class="view-btn"
                        onclick="viewReceipt('${payment.id}',
                                             '${payment.orderId}',
                                             '${payment.userId}',
                                             '${payment.amount}',
                                             '${payment.paymentMethod}',
                                             '${payment.status}',
                                             '${payment.paymentTime}')">

                        View

                    </button>

                </td>

            </tr>

            `;

        });

        document.getElementById("paymentTable").innerHTML = html;

    }

    catch (error) {

        console.error(error);

        alert("Unable to load payments.");

    }

}

// ===============================
// VIEW RECEIPT
// ===============================

function viewReceipt(
    paymentId,
    orderId,
    userId,
    amount,
    method,
    status,
    paymentTime
) {

    localStorage.setItem("paymentId", paymentId);

    localStorage.setItem("orderId", orderId);

    localStorage.setItem("userId", userId);

    localStorage.setItem("amount", amount);

    localStorage.setItem("paymentMethod", method);

    localStorage.setItem("paymentStatus", status);

    localStorage.setItem("paymentTime", paymentTime);

    window.location.href = "admin-payment-receipt.html";

}

// ===============================
// FORMAT DATE
// ===============================

function formatDate(date) {

    if (!date) {

        return "-";

    }

    return new Date(date).toLocaleString();

}
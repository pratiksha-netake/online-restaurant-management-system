window.onload = loadPaymentDetails;

let paymentId = null;


function loadPaymentDetails() {

    const orderId = localStorage.getItem("orderId");
    const amount = localStorage.getItem("amount");

    if (!orderId || !amount) {

        alert("Order details not found");

        window.location.href = "my-orders.html";

        return;

    }

    document.getElementById("orderId").innerText = orderId;
    document.getElementById("amount").innerText = amount;

}

// ==============================
// Make Payment
// ==============================

async function makePayment() {

    const orderId = localStorage.getItem("orderId");
    const amount = localStorage.getItem("amount");
    const userId = localStorage.getItem("userId");

    const token = localStorage.getItem("accessToken");

    const method =
        document.querySelector(
            'input[name="method"]:checked'
        ).value;

    try {

        // Step 1 Create Payment

        const createResponse = await fetch(

            `${BASE_URL}/payments/create?orderId=${orderId}&userId=${userId}&amount=${amount}&method=${encodeURIComponent(method)}`,

            {

                method: "POST",

                headers: {

                    "Authorization":
                        "Bearer " + token

                }

            }

        );

        if (!createResponse.ok) {

            throw new Error("Unable to create payment");

        }

        const payment = await createResponse.json();

        paymentId = payment.id;

       

        const completeResponse = await fetch(

            `${BASE_URL}/payments/complete/${paymentId}?success=true`,

            {

                method: "POST",

                headers: {

                    "Authorization":
                        "Bearer " + token

                }

            }

        );	

		if (!createResponse.ok) {

		    const message = await createResponse.text();

		    alert(message);

		    return;
		}

      

        localStorage.setItem("paymentId", paymentId);
        localStorage.setItem("paymentMethod", method);

        

        window.location.href =
            "payment-success.html";

    }

    catch (error) {

        console.error(error);

        alert("Payment Failed");

    }

}
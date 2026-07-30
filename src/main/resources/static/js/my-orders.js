console.log("my-orders.js loaded");


// ===============================
// LOAD ORDERS
// ===============================

window.onload = loadMyOrders;



async function loadMyOrders(){


    try{


        const userId =
        localStorage.getItem("userId");


        if(!userId){

            console.error("User ID not found");

            return;

        }



        const orders =
        await getData(
            `/orders/user/${userId}`
        );



        displayOrders(orders);



    }
    catch(error){


        console.error(error);


        document.getElementById(
            "ordersList"
        ).innerHTML = `

        <h2>
        Unable to load orders
        </h2>

        `;


    }


}






// ===============================
// DISPLAY ORDERS
// ===============================


function displayOrders(orders){


    const container =
    document.getElementById(
        "ordersList"
    );



    if(!orders || orders.length===0){


        container.innerHTML = `

        <div class="empty-order">

            <h2>
            No Orders Found
            </h2>


            <a href="/restaurants-list.html">
                Order Food
            </a>

        </div>

        `;


        return;

    }



    let html="";



    orders.forEach(order=>{


        html += `


        <div class="order-card">


            <div class="order-header">


                <h2>
                Order #${order.id}
                </h2>



                <span class="status ${order.status.toLowerCase()}">

                    ${order.status}

                </span>


            </div>





            <div class="order-info">


                <p>
                <b>Restaurant ID:</b>
                ${order.restaurantId ?? "-"}
                </p>



                <p>
                <b>Delivery Address:</b>
                ${order.deliveryAddress}
                </p>



                <p>
                <b>Order Date:</b>
                ${formatDate(order.createdAt)}
                </p>



                <p class="amount">

                <b>Total Amount:</b>
                ₹${order.totalAmount}

                </p>



            </div>





            <h3>
            Items
            </h3>



            <div class="items">

                ${displayItems(order.orderItems)}

            </div>





            <div class="order-actions">




            ${
                order.status === "PENDING"

                ?

                `

                <p class="waiting">

                ⏳ Waiting for restaurant approval

                </p>

                `

                :

                ""

            }





            ${
                order.status === "ACCEPTED"

                ?

                `

                <button

                class="pay-btn"

                onclick="
                payOrder(
                    ${order.id},
                    ${order.totalAmount}
                )">

                💳 Pay Now

                </button>


                `

                :

                ""

            }






            ${
                order.status !== "DELIVERED" &&
                order.status !== "CANCELLED"

                ?

                `

                <button

                class="cancel-btn"

                onclick="
                cancelOrder(${order.id})">

                Cancel Order

                </button>


                `

                :

                ""

            }



            </div>



        </div>


        `;


    });



    container.innerHTML = html;


}







// ===============================
// DISPLAY ITEMS
// ===============================


function displayItems(items){


    if(!items || items.length===0){

        return `
        <p>
        No Items
        </p>
        `;

    }



    let html="";



    items.forEach(item=>{


        html += `


        <div class="item-row">


            <span>

            ${item.itemName}

            </span>



            <span>

            ${item.quantity}
            ×
            ₹${item.price}

            </span>


        </div>


        `;


    });



    return html;


}








// ===============================
// PAYMENT AFTER ACCEPT
// ===============================


async function payOrder(orderId,amount){



    try{


        const userId =
        localStorage.getItem("userId");



        const token =
        localStorage.getItem("accessToken");



        const method =
        "Cash On Delivery";




        const response =
        await fetch(

        `${BASE_URL}/payments/create?orderId=${orderId}&userId=${userId}&amount=${amount}&method=${method}`,

        {

            method:"POST",

            headers:{

                "Authorization":
                "Bearer "+token

            }

        }

        );





        if(!response.ok){


            const error =
            await response.text();


            alert(error);


            return;

        }





        const payment =
        await response.json();





        const completeResponse =
        await fetch(

        `${BASE_URL}/payments/complete/${payment.id}?success=true`,

        {

            method:"POST",

            headers:{

                "Authorization":
                "Bearer "+token

            }

        }

        );





        if(!completeResponse.ok){


            alert(
            "Payment failed"
            );


            return;

        }



        alert(
        "Payment successful"
        );



        loadMyOrders();



    }

    catch(error){


        console.error(error);


        alert(
        "Payment failed"
        );


    }


}









// ===============================
// CANCEL ORDER
// ===============================


async function cancelOrder(orderId){



    if(!confirm(
        "Cancel this order?"
    )){


        return;

    }





    try{


        await deleteData(
            `/orders/${orderId}`
        );



        alert(
        "Order cancelled successfully"
        );



        loadMyOrders();



    }

    catch(error){


        console.error(error);


        alert(
        "Unable to cancel order"
        );


    }


}








// ===============================
// DATE FORMAT
// ===============================


function formatDate(date){



    if(!date){

        return "-";

    }



    return new Date(date)
    .toLocaleString();


}
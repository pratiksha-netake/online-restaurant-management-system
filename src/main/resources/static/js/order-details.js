const BASE_URL = "http://localhost:8080";


// Get order id from URL

const params =
new URLSearchParams(window.location.search);


const orderId =
params.get("orderId");



window.onload =
loadOrderDetails;





// ============================
// LOAD ORDER DETAILS
// ============================


async function loadOrderDetails(){


    if(!orderId){


        document.getElementById(
            "orderDetails"
        ).innerHTML = `

        <h2>
        Order not found
        </h2>

        `;


        return;

    }





    try{


        const response =
        await fetch(

        `${BASE_URL}/orders/${orderId}`

        );



        const order =
        await response.json();




        displayOrder(order);



    }
    catch(error){


        console.error(error);


        document.getElementById(
            "orderDetails"
        ).innerHTML = `


        <h2>
        Unable to load order
        </h2>


        `;


    }


}





// ============================
// DISPLAY ORDER
// ============================


function displayOrder(order){



let items="";



order.orderItems.forEach(item=>{


items += `


<div class="item-box">


<div>

${item.itemName}

</div>



<div>

${item.quantity} x ₹${item.price}

</div>



<div>

₹${item.quantity * item.price}

</div>


</div>



`;



});







document.getElementById(
"orderDetails"
).innerHTML = `




<div class="details-card">



<div class="top-section">


<h2>

Order #${order.id}

</h2>



<span class="status ${order.status.toLowerCase()}">

${order.status}

</span>


</div>





<hr>





<h3>
Delivery Information
</h3>



<p>

Restaurant ID :
${order.restaurantId ?? "-"}

</p>



<p>

Address :

${order.deliveryAddress}

</p>



<p>

Order Date :

${new Date(order.createdAt)
.toLocaleString()}

</p>






<h3>

Food Items

</h3>



<div class="items-container">

${items}

</div>






<h2 class="total">


Total :

₹${order.totalAmount}


</h2>




</div>



`;



}
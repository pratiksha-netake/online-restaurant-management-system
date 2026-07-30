console.log("checkout loaded");


const USER_ID = 1;



// ============================
// LOAD CART SUMMARY
// ============================

async function loadSummary(){


    try{


        const cart =
        await getCart(USER_ID);



        let html="";


        cart.cartItems.forEach(item=>{


            html += `

            <div class="summary-item">


                <span>

                ${item.itemName}

                x ${item.quantity}

                </span>


                <span>

                ₹${item.price * item.quantity}

                </span>


            </div>


            `;


        });



        html += `


        <h3>

        Total :
        ₹${cart.totalAmount}

        </h3>


        `;



        document.getElementById(
            "orderSummary"
        ).innerHTML = html;



    }
    catch(error){


        console.log(error);


    }


}




// ============================
// PLACE ORDER
// ============================


async function placeOrder(){


const address =
document.getElementById(
"address"
).value.trim();



const paymentMethod =
document.getElementById(
"paymentMethod"
).value;




if(address===""){


alert(
"Enter delivery address"
);


return;


}



try{


// 1. CREATE ORDER


const token = localStorage.getItem("accessToken");

const orderResponse = await fetch(
    `${BASE_URL}/orders/place/${USER_ID}?deliveryAddress=${encodeURIComponent(address)}`,
    {
        method: "POST",
        headers: {
            "Authorization": "Bearer " + token
        }
    }
);



const order =
await orderResponse.json();








async function placeOrder(){


const address =
document.getElementById("address")
.value.trim();



if(address===""){

alert("Enter delivery address");

return;

}



try{


const token =
localStorage.getItem("accessToken");


const userId =
localStorage.getItem("userId");



const response = await fetch(

`${BASE_URL}/orders/place/${userId}?deliveryAddress=${encodeURIComponent(address)}`,

{

method:"POST",

headers:{

"Authorization":
"Bearer "+token

}

}

);



const order =
await response.json();



localStorage.setItem(
"orderId",
order.id
);



alert(
"Order sent. Waiting for restaurant approval."
);



window.location.href =
"my-orders.html";



}

catch(error){

console.error(error);

alert(
"Order failed"
);

}


}



// 4. CLEAR CART


await fetch(
    `${BASE_URL}/cart/${USER_ID}/clear`,
    {
        method: "DELETE",
        headers: {
            "Authorization": "Bearer " + token
        }
    }
);





alert(
"Order placed successfully"
);




// save order id for success page

localStorage.setItem(
"orderId",
order.id
);



window.location.href =
"checkout-success.html";



}

catch(error){


console.error(error);


alert(
"Order failed"
);


}


}





window.onload =
loadSummary;
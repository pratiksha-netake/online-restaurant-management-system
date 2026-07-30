async function loadDashboard(){


const restaurants =
await getData("/restaurants/getAllRestaurant");


document.getElementById(
"restaurantCount"
).innerHTML =
restaurants.length;



const menu =
await getData("/menu/getAllMenuItems");


document.getElementById(
"menuCount"
).innerHTML =
menu.length;



const orders =
await getData("/orders");


document.getElementById(
"orderCount"
).innerHTML =
orders.length;



const payments =
await getData("/payments");


document.getElementById(
"paymentCount"
).innerHTML =
payments.length;


}


window.onload = loadDashboard;
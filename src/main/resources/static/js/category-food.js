document.addEventListener(
"DOMContentLoaded",
()=>{


let params =
new URLSearchParams(
window.location.search
);



let category =
params.get("category");



document.getElementById(
"title"
).innerHTML=category;



loadFoods(category);


});





async function loadFoods(category){


let response =
await fetch(
`${BASE_URL}/menu/category/${category}`
);



let foods =
await response.json();



let container =
document.getElementById(
"foodContainer"
);



container.innerHTML="";



foods.forEach(food=>{


container.innerHTML += `


<div class="restaurant-card">


<img src="${BASE_URL}${food.imageUrl}">


<h3>${food.name}</h3>


<p>
₹ ${food.price}
</p>


<p>
${food.description}
</p>


</div>


`;


});


}
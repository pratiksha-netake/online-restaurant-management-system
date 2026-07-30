const BASE_URL = "http://localhost:8080";


const USER_ID = 1;
// Later replace with logged-in user id




// ============================
// SUBMIT REVIEW
// ============================


async function submitReview(){



const restaurantId =
document.getElementById(
"restaurantId"
).value;



const rating =
document.getElementById(
"rating"
).value;



const comment =
document.getElementById(
"comment"
).value.trim();






if(restaurantId===""){


alert(
"Enter restaurant id"
);


return;


}







const review = {


    userId : USER_ID,

    restaurantId : Number(restaurantId),

    rating : Number(rating),

    comment : comment,

    createdAt : new Date()



};






try{



const response =
await fetch(

`${BASE_URL}/reviews`,

{

method:"POST",


headers:{

"Content-Type":"application/json"

},


body:
JSON.stringify(review)


}

);





if(response.ok){



alert(
"Review submitted successfully"
);



window.location.href =
"my-orders.html";



}

else{


alert(
"Unable to submit review"
);


}





}
catch(error){



console.error(error);



alert(
"Server error"
);



}



}
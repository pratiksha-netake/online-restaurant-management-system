window.onload = function(){

    const restaurantId =
    localStorage.getItem("restaurantId");

    if(!restaurantId){

        alert("Restaurant not found");

        window.location.href =
        "my-orders.html";

    }

}


async function submitReview(){

    const restaurantId =
    localStorage.getItem("restaurantId");

    const userId =
    localStorage.getItem("userId");

    const rating =
    document.getElementById("rating").value;

    const comment =
    document.getElementById("comment").value;

    const token =
    localStorage.getItem("accessToken");


    const review={

        restaurantId:restaurantId,
        userId:userId,
        rating:rating,
        comment:comment

    };


    try{

        const response =
        await fetch(

            `${BASE_URL}/reviews`,

            {

                method:"POST",

                headers:{

                    "Content-Type":"application/json",

                    "Authorization":
                    "Bearer "+token

                },

                body:JSON.stringify(review)

            }

        );

        if(!response.ok){

            throw new Error();

        }

        alert("Review Added Successfully");

        window.location.href =
        "my-orders.html";

    }

    catch(error){

        alert("Unable to add review");

    }

}
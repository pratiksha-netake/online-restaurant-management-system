// ===============================
// SEND OTP
// ===============================

async function sendOtp() {

    const phone =
        document.getElementById("phone").value.trim();


    if (phone.length !== 10) {

        alert("Enter a valid 10-digit mobile number");

        return;

    }


    try {


        const response = await fetch(

            `${BASE_URL}/auth/send-otp?phone=${encodeURIComponent(phone)}`,

            {

                method: "POST"

            }

        );


        if (!response.ok) {

            throw new Error("Unable to send OTP");

        }


        localStorage.setItem(
            "phone",
            phone
        );


        window.location.href =
            "verify-otp.html";


    }
    catch(error) {


        console.error(error);

        alert("Failed to send OTP");

    }

}





// ===============================
// VERIFY OTP
// ===============================


async function verifyOtp() {


    const phone =
        localStorage.getItem("phone");


    const otp =
        document.getElementById("otp").value.trim();



    if (otp.length !== 6) {


        alert("Enter valid OTP");

        return;

    }



    try {


        const response = await fetch(

            `${BASE_URL}/auth/verify-otp?phone=${encodeURIComponent(phone)}&otp=${encodeURIComponent(otp)}`,

            {

                method:"POST"

            }

        );



        if (!response.ok) {


            throw new Error(
                "OTP Verification Failed"
            );

        }




        const data =
            await response.json();



        console.log(data);




        // SAVE LOGIN DATA


        localStorage.setItem(

            "accessToken",

            data.token

        );



        localStorage.setItem(

            "role",

            data.role

        );



        localStorage.setItem(

            "userId",

            data.userId

        );



        localStorage.setItem(

            "phone",

            phone

        );




        // only save refreshToken if backend sends it

        if(data.refreshToken){

            localStorage.setItem(

                "refreshToken",

                data.refreshToken

            );

        }




        alert("Login Successful");




        if(data.role === "ADMIN"){


            window.location.href =
                "index.html";


        }
        else{


            window.location.href =
                "user-home.html";


        }



    }

    catch(error){


        console.error(error);


        alert("Invalid OTP");


    }


}





// ===============================
// RESEND OTP
// ===============================


async function resendOtp() {


    const phone =
        localStorage.getItem("phone");



    try {


        await fetch(

            `${BASE_URL}/auth/send-otp?phone=${encodeURIComponent(phone)}`,

            {

                method:"POST"

            }

        );



        alert("OTP Sent Again");


    }

    catch(error){


        console.error(error);


        alert("Unable to resend OTP");


    }


}





// ===============================
// AUTH HEADER
// ===============================


function authHeader(){


    return {


        "Authorization":

            "Bearer " +
            localStorage.getItem("accessToken"),



        "Content-Type":

            "application/json"


    };


}





// ===============================
// REFRESH TOKEN
// ===============================


async function refreshAccessToken(){


    try {


        const refreshToken =
            localStorage.getItem("refreshToken");



        if(!refreshToken){

            logout();

            return false;

        }




        const response = await fetch(

            `${BASE_URL}/auth/refresh?refreshToken=${refreshToken}`,

            {

                method:"POST"

            }

        );



        if(!response.ok){


            logout();

            return false;


        }



        const data =
            await response.json();



        localStorage.setItem(

            "accessToken",

            data.token

        );



        return true;



    }

    catch(error){


        console.error(error);


        logout();


        return false;


    }


}





// ===============================
// LOGOUT
// ===============================


async function logout(){


    try {


        const refreshToken =
            localStorage.getItem("refreshToken");



        if(refreshToken){


            await fetch(

                `${BASE_URL}/auth/logout?refreshToken=${refreshToken}`,

                {

                    method:"POST"

                }

            );

        }


    }

    catch(error){


        console.error(error);


    }




    localStorage.removeItem(
        "accessToken"
    );


    localStorage.removeItem(
        "refreshToken"
    );


    localStorage.removeItem(
        "phone"
    );


    localStorage.removeItem(
        "role"
    );


    localStorage.removeItem(
        "userId"
    );



    window.location.href =
        "login.html";


}





function isLoggedIn(){


    return localStorage.getItem(
        "accessToken"
    ) != null;


}
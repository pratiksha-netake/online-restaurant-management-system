window.onload = loadPayments;


async function loadPayments(){

    try{

        const payments =
        await getData("/payments");


        let html="";


        payments.forEach(payment=>{


            html += `

            <tr>

            <td>${payment.id}</td>

            <td>${payment.orderId}</td>

            <td>${payment.userId}</td>

            <td>₹${payment.amount}</td>

            <td>${payment.paymentMethod}</td>

            <td>
            ${payment.status}
            </td>

            <td>
            ${payment.paymentTime ?? "-"}
            </td>

            </tr>

            `;


        });


        document.getElementById(
            "paymentTable"
        ).innerHTML=html;


    }
    catch(error){

        console.log(error);

    }

}
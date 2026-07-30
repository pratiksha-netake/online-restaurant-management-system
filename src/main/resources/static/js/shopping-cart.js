console.log("shopping-cart.js loaded");

const USER_ID = 1;

const cartTable = document.getElementById("cartTable");
const grandTotal = document.getElementById("grandTotal");

document.addEventListener("DOMContentLoaded", () => {
    loadCart();
});


/* ===========================
   LOAD CART
=========================== */

async function loadCart() {

    try {

        const cart = await getCart(USER_ID);

        displayCart(cart);

    } catch (error) {

        console.error(error);

        cartTable.innerHTML = `
            <tr>
                <td colspan="5" class="empty-cart">
                    Your cart is empty
                </td>
            </tr>
        `;

        grandTotal.innerText = "0";
    }

}


/* ===========================
   DISPLAY CART
=========================== */

function displayCart(cart) {

    if (!cart || !cart.cartItems || cart.cartItems.length === 0) {

        cartTable.innerHTML = `
            <tr>
                <td colspan="5" class="empty-cart">
                    Your cart is empty
                </td>
            </tr>
        `;

        grandTotal.innerText = "0";
        return;
    }

    let html = "";

    let total = 0;

    cart.cartItems.forEach(item => {

        const subTotal = item.price * item.quantity;

        total += subTotal;

        html += `

        <tr>

            <td>${item.itemName}</td>

            <td>₹${item.price}</td>

            <td>

                <div class="quantity">

                    <button onclick="changeQty(${item.id}, ${item.quantity-1})">-</button>

                    <span>${item.quantity}</span>

                    <button onclick="changeQty(${item.id}, ${item.quantity+1})">+</button>

                </div>

            </td>

            <td>₹${subTotal}</td>

            <td>

                <button
                    class="remove-btn"
                    onclick="removeItem(${item.id})">

                    Remove

                </button>

            </td>

        </tr>

        `;

    });

    cartTable.innerHTML = html;

    grandTotal.innerText = total.toFixed(2);

}


/* ===========================
   CHANGE QUANTITY
=========================== */

async function changeQty(cartItemId, qty) {

    if (qty <= 0) {

        removeItem(cartItemId);

        return;

    }

    try {

        await updateCart(USER_ID, cartItemId, qty);

        loadCart();

    } catch (error) {

        console.error(error);

        alert("Unable to update quantity.");

    }

}


/* ===========================
   REMOVE ITEM
=========================== */

async function removeItem(cartItemId) {

    if (!confirm("Remove this item?")) return;

    try {

        await removeCartItem(USER_ID, cartItemId);

        loadCart();

    } catch (error) {

        console.error(error);

        alert("Unable to remove item.");

    }

}


/* ===========================
   CLEAR CART
=========================== */

async function clearMyCart() {

    if (!confirm("Clear entire cart?")) return;

    try {

        await clearCart(USER_ID);

        loadCart();

    } catch (error) {

        console.error(error);

        alert("Unable to clear cart.");

    }

}


/* ===========================
   CHECKOUT
=========================== */

function checkout() {

    window.location.href = "checkout.html";

}
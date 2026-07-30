const BASE_URL = "http://localhost:8080";

// ==================== GET ====================

async function getData(url) {

    const token = localStorage.getItem("accessToken");

    const response = await fetch(BASE_URL + url, {
        headers: {
            "Authorization": "Bearer " + token
        }
    });

    if (!response.ok) {
        throw new Error("GET API Error : " + response.status);
    }

    return await response.json();
}

// ==================== POST ====================

async function postData(url, data) {

    const token = localStorage.getItem("accessToken");

    const response = await fetch(BASE_URL + url, {

        method: "POST",

        headers: {
            "Content-Type": "application/json",
            "Authorization": "Bearer " + token
        },

        body: JSON.stringify(data)

    });

    if (!response.ok) {
        throw new Error("POST API Error : " + response.status);
    }

    return await response.json();
}

// ==================== PUT ====================

async function putData(url, data) {

    const token = localStorage.getItem("accessToken");

    const response = await fetch(BASE_URL + url, {

        method: "PUT",

        headers: {
            "Content-Type": "application/json",
            "Authorization": "Bearer " + token
        },

        body: JSON.stringify(data)

    });

    if (!response.ok) {
        throw new Error("PUT API Error : " + response.status);
    }

    return await response.json();
}


async function deleteData(url) {

    const token = localStorage.getItem("accessToken");

    const response = await fetch(BASE_URL + url, {

        method: "DELETE",

        headers: {
            "Authorization": "Bearer " + token
        }

    });

    if (!response.ok) {
        throw new Error("DELETE API Error : " + response.status);
    }

    return true;
}


// ==================== PATCH ====================

async function patchData(url) {

    const token = localStorage.getItem("accessToken");

    const response = await fetch(BASE_URL + url, {
        method: "PATCH",
        headers: {
            "Authorization": "Bearer " + token
        }
    });

    if (!response.ok) {
        throw new Error("PATCH API Error : " + response.status);
    }

    if (response.status === 204) {
        return;
    }

    return await response.json();
}
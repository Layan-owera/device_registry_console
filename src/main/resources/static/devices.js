
const loadingMessage = document.getElementById("loadingMessage");
const emptyMessage = document.getElementById("emptyMessage");
const errorMessage = document.getElementById("errorMessage");
const refreshButton = document.getElementById("refreshButton");
const deviceList = document.getElementById("deviceList");

const deviceForm = document.getElementById("deviceForm");
const deviceName = document.getElementById("deviceName");
const deviceCode = document.getElementById("deviceCode");
const deviceType = document.getElementById("deviceType");

const nameError = document.getElementById("nameError");
const formMessage = document.getElementById("formMessage");

// قراءة CSRF Token من HTML
const csrfToken = document.querySelector('meta[name="_csrf"]')?.content;
const csrfHeaderName = document.querySelector('meta[name="_csrf_header"]')?.content;

console.log("devices.js loaded successfully");


async function loadDevices() {

    deviceList.innerHTML = "";
    emptyMessage.hidden = true;
    errorMessage.hidden = true;

    loadingMessage.hidden = false;

    try {

        const response = await fetch("/api/devices");

        if (!response.ok) {
            throw new Error("Failed to load devices. Status: " + response.status);
        }

        const devices = await response.json();

        if (devices.length === 0) {
            emptyMessage.hidden = false;
            return;
        }

        for (let i = 0; i < devices.length; i++) {

            const li = document.createElement("li");

            li.textContent =
                devices[i].deviceCode + " - " +
                devices[i].deviceName + " - " +
                devices[i].deviceType;

            deviceList.appendChild(li);
        }

    } catch (error) {

        errorMessage.textContent = error.message;
        errorMessage.hidden = false;

    } finally {

        loadingMessage.hidden = true;
    }
}


// تحميل الأجهزة عند فتح الصفحة
loadDevices();

// إعادة تحميل الأجهزة عند الضغط على الزر
refreshButton.addEventListener("click", loadDevices);


// معالجة الفورم فقط إذا كان موجودًا في الصفحة
if (deviceForm) {

    deviceForm.addEventListener("submit", async function(event) {

        event.preventDefault();

        nameError.hidden = true;
        formMessage.hidden = true;

        const device = {
            deviceName: deviceName.value,
            deviceCode: deviceCode.value,
            deviceType: deviceType.value
        };

        try {

            // التأكد من وجود CSRF Token
            if (!csrfToken || !csrfHeaderName) {
                throw new Error("CSRF Token is missing.");
            }

            const response = await fetch("/api/devices", {

                method: "POST",

                headers: {
                    "Content-Type": "application/json",

                    // إرسال CSRF Token في HTTP Header
                    [csrfHeaderName]: csrfToken
                },

                body: JSON.stringify(device)
            });


            // نجاح الإضافة
            if (response.status === 201) {

                deviceForm.reset();

                formMessage.textContent = "Device added successfully.";
                formMessage.hidden = false;

                await loadDevices();

            }

            // Validation Error

            else if (response.status === 400) {

                    const responseText = await response.text();

                    let errors;

                    try {
                        errors = JSON.parse(responseText);
                    } catch (error) {
                        errors = [responseText];
                    }

                    if (!Array.isArray(errors)) {
                        errors = [errors.message || responseText];
                    }

                    const nameValidationError = errors.find(error =>
                        String(error).includes("deviceName")
                    );

                    if (nameValidationError) {

                        nameError.textContent = nameValidationError;
                        nameError.hidden = false;

                    } else {

                        formMessage.textContent = errors
                            .map(error => typeof error === "string"
                                ? error
                                : error.message || JSON.stringify(error))
                            .join(" ");

                        formMessage.hidden = false;
                    }
                }

            // Duplicate Device Code
            else if (response.status === 409) {

                let message = await response.text();

                try {
                    const parsed = JSON.parse(message);

                    message = typeof parsed === "string"
                        ? parsed
                        : parsed.message || message;

                } catch (error) {
                    // الاستجابة نص عادي
                }

                formMessage.textContent =
                    message || "Device code already exists.";

                formMessage.hidden = false;
            }

            else {

                formMessage.textContent =
                    "Something went wrong. Status: " + response.status;

                formMessage.hidden = false;
            }

        } catch (error) {

            formMessage.textContent =
                error.message || "Could not connect to the server.";

            formMessage.hidden = false;
        }

    });

}

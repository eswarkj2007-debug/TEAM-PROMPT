// Getting HTML elements

const smsInput = document.getElementById("smsMessage");

const charCount = document.getElementById("charCount");

const checkButton = document.getElementById("checkButton");

const resultStatus = document.getElementById("resultStatus");

const resultMessage = document.getElementById("resultMessage");

const probabilityBar = document.getElementById("probabilityBar");

const probabilityValue = document.getElementById("probabilityValue");

const historyList = document.getElementById("historyList");

const resultSection = document.getElementById("resultSection");


// Store prediction history

let history = [];


// Character Counter

smsInput.addEventListener("input", function() {

    charCount.textContent = smsInput.value.length;

});


// Check Message Function
async function checkMessage() {

    const message = document.getElementById("smsMessage").value;

    if (message.trim() === "") {
        alert("Please enter an SMS message");
        return;
    }

    try {

        const response = await fetch("predict", {

            method: "POST",

            headers: {
                "Content-Type": "application/x-www-form-urlencoded"
            },

            body: new URLSearchParams({
                message: message
            })

        });

        const result = await response.json();

        if (!response.ok) {
            alert(result.error);
            return;
        }

		console.log("Servlet Response:", result);

		alert(result.message);

		displayResult("PENDING", 0);

		addHistory(message, "PENDING");

    }
    catch (error) {

        console.error("Error:", error);

        alert("Unable to connect to Java Servlet");

    }
}
// Display Prediction

function displayResult(prediction, probability) {

    resultStatus.textContent = prediction;

    resultStatus.className = "result-status " +
        (prediction === "SPAM" ? "spam" : "ham");


    resultMessage.textContent =
        prediction === "SPAM"
        ? "Warning! This message may be suspicious."
        : "This message appears to be normal.";


    probabilityBar.style.width = probability + "%";

    probabilityValue.textContent = probability + "%";

}


// Add History

function addHistory(message, prediction) {

    history.unshift({

        message: message,

        prediction: prediction

    });


    // Display only latest 5 predictions

    history = history.slice(0, 5);


    displayHistory();

}


// Display History

function displayHistory() {

    historyList.innerHTML = "";


    if (history.length === 0) {

        historyList.innerHTML =
            '<p class="empty-history">No prediction history available.</p>';

        return;

    }


    history.forEach(function(item) {

        const div = document.createElement("div");

        div.className = "history-item";


        const message = document.createElement("p");

        message.textContent = item.message;


        const status = document.createElement("span");

        status.textContent = "Prediction: " + item.prediction;

        status.className =
            item.prediction === "SPAM" ? "spam" : "ham";


        div.appendChild(message);

        div.appendChild(status);

        historyList.appendChild(div);

    });

}


// Clear History

function clearHistory() {

    history = [];

    displayHistory();

}
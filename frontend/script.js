// 🌐 Food Donation System Frontend Logic
// This JS file simulates the NGO ↔ Restaurant matching logic (like in Java backend).

// ===================== DATA STORAGE =====================
const ngos = [];
const restaurants = [];

// ===================== FORM HANDLERS =====================

// Add NGO
document.getElementById("ngoForm").addEventListener("submit", (e) => {
    e.preventDefault();

    const inputs = e.target.querySelectorAll("input");
    const ngo = {
        name: inputs[0].value,
        location: inputs[1].value,
        requiredQuantity: parseInt(inputs[2].value),
        focusArea: inputs[3].value
    };

    ngos.push(ngo);
    e.target.reset();

    alert(`✅ NGO added successfully: ${ngo.name}`);
    console.log("Current NGOs:", ngos);
});

// Add Restaurant
document.getElementById("restaurantForm").addEventListener("submit", (e) => {
    e.preventDefault();

    const inputs = e.target.querySelectorAll("input");
    const restaurant = {
        name: inputs[0].value,
        location: inputs[1].value,
        foodQuantity: parseInt(inputs[2].value),
        foodType: inputs[3].value
    };

    restaurants.push(restaurant);
    e.target.reset();

    alert(`✅ Restaurant added successfully: ${restaurant.name}`);
    console.log("Current Restaurants:", restaurants);
});

// ===================== MATCHING LOGIC =====================

document.getElementById("matchBtn").addEventListener("click", () => {
    if (ngos.length === 0 || restaurants.length === 0) {
        alert("⚠️ Please add both NGOs and Restaurants first!");
        return;
    }

    let report = "==== MATCH REPORT ====\n";
    report += "Generated on: " + new Date().toLocaleString() + "\n";
    report += "-----------------------------------------\n";

    let matched = false;

    // Greedy Matching (simplified version)
    restaurants.forEach((rest) => {
        let bestMatch = null;

        ngos.forEach((ngo) => {
            if (
                rest.foodType.toLowerCase() === ngo.focusArea.toLowerCase() &&
                rest.foodQuantity >= ngo.requiredQuantity
            ) {
                bestMatch = ngo;
            }
        });

        if (bestMatch) {
            matched = true;
            report += `🍴 Restaurant: ${rest.name} (${rest.location}) → NGO: ${bestMatch.name} (${bestMatch.location}) | Quantity Sent: ${bestMatch.requiredQuantity}\n`;
            rest.foodQuantity -= bestMatch.requiredQuantity;
        }
    });

    if (!matched) {
        report += "❌ No suitable matches found.\n";
    }

    // Display report on the page
    document.getElementById("matchOutput").textContent = report;

    // Save report in browser (localStorage)
    localStorage.setItem("matchReport", report);
});

// ===================== UTILITY FUNCTIONS =====================
function scrollToSection(id) {
    document.getElementById(id).scrollIntoView({ behavior: "smooth" });
}

// Load previous match report if available
window.addEventListener("load", () => {
    const savedReport = localStorage.getItem("matchReport");
    if (savedReport) {
        document.getElementById("matchOutput").textContent = savedReport;
    }
});

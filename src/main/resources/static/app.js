import{ getAllSeismicReadings} from "./api.js";
let readings = [];
document.addEventListener("DOMContentLoaded", init);

async function init(){

    await refreshSensorReadings();
}

async function refreshSensorReadings(){
    readings = await getAllSeismicReadings();
    renderReadings(readings); // test om man behøver at sende readings med her.
}

function renderReadings(readings){
    const tbody = document.querySelector("#sensor-data-table-body");
    tbody.textContent= "";
    for(const reading of readings){
        tbody.append(createReadingRow(reading));
    }
}


// Candidate for boilerplate: A different function to create header cells from a received list,
// and another function to be called in a loop with the data from another received list for every element.
function createReadingRow(reading){
    const row = document.createElement("tr");
    row.dataset.id = reading.id;

    const readingIdCell = document.createElement("td");
    readingIdCell.textContent = reading.readingId;

    const sensorIdCell = document.createElement("td");
    sensorIdCell.textContent = reading.sensorId;

    const sensorLocationCell = document.createElement("td");
    sensorLocationCell.textContent = reading.sensorLocation.latitude+", "+reading.sensorLocation.longitude;

    const estimatedDistanceToEpicenterKmCell = document.createElement("td");
    estimatedDistanceToEpicenterKmCell.textContent = reading.estimatedDistanceToEpicenterKm;

    const estimatedMagnitudeCell = document.createElement("td");
    estimatedMagnitudeCell.textContent = reading.estimatedMagnitude;

    const recordedAtCell = document.createElement("td");
    recordedAtCell.textContent = reading.recordedAt;

    row.append(readingIdCell, sensorIdCell, sensorLocationCell, estimatedDistanceToEpicenterKmCell, estimatedMagnitudeCell, recordedAtCell);
    return row;
}
import { getAllSeismicReadings, getAllSeismicAlarms} from "./api.js";
import {createReadingRow, createTable} from "./components.js";
const thSensorText = ["Reading id", "Sensor id", "Sensor Location",
    "Est epi distance", "Est magnitude", "Time of recording"];

const thAlarmText = ["Status", "Epicenter location", "Magnitude", "TBD: readings"];

let readings = [];
let alarms = [];
const tableDiv = document.querySelector("#table-div");
document.addEventListener("DOMContentLoaded", init);


async function init(){
    document.querySelector("#sensor-data-btn").addEventListener("click", await refreshSensorReadings);
    document.querySelector("#seismic-alarm-btn").addEventListener("click", await refreshSeismicAlarms);
    document.querySelector("")
}

async function refreshSensorReadings(){
    readings = await getAllSeismicReadings();
    renderReadings(readings); // test om man behøver at sende readings med her.
    document.querySelector("#sensor-data-btn").hidden = true;
}

/*function renderReadings(readings){
    tbody.textContent= "";
    for(const reading of readings){
        tbody.append(createReadingRow(reading));
    }
}*/

function renderReadings(readings){
    tableDiv.textContent= "";
    let rowDataSet = [];
    let rowData = [];
    let idList = [];
    const columnRowId = "sensor-data-table-header";
    for(const data of readings){
        idList.push(data.id);
        rowData = [data.readingId, data.sensorId, `${data.sensorLocation.latitude}, ${data.sensorLocation.longitude}`,
            data.estimatedDistanceToEpicenterKm, data.estimatedMagnitude, data.recordedAt];
        rowDataSet.push(rowData);
    }
    tableDiv.appendChild(createTable(columnRowId, idList, rowDataSet, thSensorText));
}

async function refreshSeismicAlarms(){
    alarms = await getAllSeismicAlarms();
    renderAlarms(alarms);
}

function renderAlarms(alarms){
    tableDiv.textContent= "";
    let rowDataSet = [];
    let rowData = [];
    const activeBtn = {text: "Confirm", class: "active-btn"};
    const falseAlarmBtn = {text: "False alarm", class: "false-btn"};
    const notActiveBtn = {text: "Close", class: "not-active-btn"};
    let rowBtnList = [activeBtn, falseAlarmBtn, notActiveBtn];
    let idList = [];
    const columnRowId = "seismic-alarm-table-header";
    for(const data of alarms){
        idList.push(data.id);
        rowData = [data.status, `${data.epicenter.latitude}, ${data.epicenter.longitude}`, data.averageMagnitude, "tbd"]
        rowDataSet.push(rowData);
    }
    tableDiv.appendChild(createTable(columnRowId, idList, rowDataSet, thAlarmText, rowBtnList));
}
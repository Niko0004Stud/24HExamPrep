document.addEventListener("DOMContentLoaded", initApp);
import { getAllAlarms} from "./api";

const alarmUl = document.querySelector('#alarm-list')

async function initApp(){
    await displayAllAlarms();
}

async function displayAllAlarms(){
    const alarmList = await getAllAlarms();

    alarmUl.textContent=""; // Virker muligvis ikke
    renderAlarms(alarmList);
}

// Kunne være fedt at lave med det der smarte lambda-agtige?
function renderAlarms(alarmList){

}

function createAlarmRow(alarm){
    const row = document.createElement("tr");

}
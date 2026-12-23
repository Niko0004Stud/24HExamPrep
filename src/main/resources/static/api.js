const BASE_URL = "/api";

export async function getAllSeismicReadings(){
    const response = await fetch(`${BASE_URL}/sensor-data`, {
        method: "GET"
    });
    if(!response.ok){
        console.log("Error");
    }
    return await response.json();
}

export async function getAllSeismicAlarms(){
    const response = await fetch(`${BASE_URL}/seismic-alarm`, {
        method: "GET"
    });
    if(!response.ok){
        console.log("Error");
    }
    return await response.json();
}
const BASE_URL = "/api/sensor-data";

export async function getAllSeismicReadings(){
    const response = await fetch(BASE_URL, {
        method: "GET"
    })
    if(!response.ok){
        console.log("Error");
    }
    return await response.json();

}
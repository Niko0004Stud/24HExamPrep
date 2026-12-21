const BASE_ALARM_URL = "/api/alarm"

export async function getAllAlarms(){
    const response = await fetch(`${BASE_ALARM_URL}/show-all`, {
        method: "GET"
    });
    return await response.json();
}
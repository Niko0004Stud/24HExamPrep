// Candidate for boilerplate: A different function to create header cells from a received list,
// and another function to be called in a loop with the data from another received list for every element.
export function createReadingRow(rowData){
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

export function createRow(rowId, rowData, rowBtnList){
    const row = document.createElement("tr");
    row.dataset.id = rowId;

    for(const rowText of rowData){
        const cell = document.createElement("td");
        cell.textContent = rowText;
        row.appendChild(cell);
    }

    if(rowBtnList !== undefined){
        for(const btn of rowBtnList){
            const actionCell = document.createElement("td");

            const rowBtn = document.createElement("button");
            rowBtn.textContent = btn.text;
            rowBtn.classList = btn.class;
            rowBtn.setAttribute("data-action", btn.class);
            rowBtn.addEventListener("click", async (event) =>{

            })
            actionCell.appendChild(rowBtn);
            row.append(actionCell);
        }
    }
    return row;
}

export function createTable(columnRowId, idList, rowDataSet, thText, rowBtnList){
    const table = document.createElement("table");
    table.classList = "sensor-data-table";

    const thead = document.createElement("thead");

    const tr = document.createElement("tr");
    tr.setAttribute("id", "sensor-data-table-header");

    for(const text of thText){
        const th = document.createElement("th");
        th.textContent = text;
        th.setAttribute("scope", "col");
        tr.appendChild(th);
    }

    thead.appendChild(tr);

    const tbody = document.createElement("tbody");
    tbody.setAttribute("id", "sensor-data-table-body");

    table.append(thead, tbody);

    for(const rowData of rowDataSet){
        for(const rowId of idList){
            tbody.append(createRow(rowId, rowData, rowBtnList));
        }
    }

    return table;
}
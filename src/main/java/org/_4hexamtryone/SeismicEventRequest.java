package org._4hexamtryone;

import java.util.List;

public record SeismicEventRequest(List<SeismicReadingRequest> seismicReadingRequests) {
}

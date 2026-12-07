package app.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record TodoRequest(
        @JsonProperty("text") String text
) {}

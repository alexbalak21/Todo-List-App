package app.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record TodoRequest(
        @JsonProperty("Text") String text
) {}

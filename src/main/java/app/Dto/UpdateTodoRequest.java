package app.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record UpdateTodoRequest (
    @JsonProperty("text") String text,
    @JsonProperty("completed") boolean completed
) {}


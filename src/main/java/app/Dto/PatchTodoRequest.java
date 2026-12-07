package app.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record PatchTodoRequest(
        @JsonProperty("completed") boolean completed
) {
}

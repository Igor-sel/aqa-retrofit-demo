package org.aqa.retrofit.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record PostDto(
    @JsonProperty("id") Integer id,
    @JsonProperty("userId") Integer userId,
    @JsonProperty("title") String title,
    @JsonProperty("body") String body
) {
    public PostDto(Integer userId, String title, String body) {
        this(null, userId, title, body);
    }
}
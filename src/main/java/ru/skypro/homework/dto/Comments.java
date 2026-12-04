package ru.skypro.homework.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;


public class Comments {
    @Nullable
    private Integer count;
    private List<@Valid Comment> results = new ArrayList<>();

    public Comments() {
    }

    public Comments count(@Nullable Integer count) {
        this.count = count;
        return this;
    }

    @JsonProperty("count")
    @Nullable
    public Integer getCount() {
        return this.count;
    }

    @JsonProperty("count")
    public void setCount(@Nullable Integer count) {
        this.count = count;
    }

    public Comments results(List<@Valid Comment> results) {
        this.results = results;
        return this;
    }

    public Comments addResultsItem(Comment resultsItem) {
        if (this.results == null) {
            this.results = new ArrayList();
        }

        this.results.add(resultsItem);
        return this;
    }

    @JsonProperty("results")
    public List<@Valid Comment> getResults() {
        return this.results;
    }

    @JsonProperty("results")
    public void setResults(List<@Valid Comment> results) {
        this.results = results;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        } else if (o != null && this.getClass() == o.getClass()) {
            Comments comments = (Comments)o;
            return Objects.equals(this.count, comments.count) && Objects.equals(this.results, comments.results);
        } else {
            return false;
        }
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.count, this.results});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Comments {\n");
        sb.append("    count: ").append(this.toIndentedString(this.count)).append("\n");
        sb.append("    results: ").append(this.toIndentedString(this.results)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    private String toIndentedString(@Nullable Object o) {
        return o == null ? "null" : o.toString().replace("\n", "\n    ");
    }
}


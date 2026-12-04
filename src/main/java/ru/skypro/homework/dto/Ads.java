package ru.skypro.homework.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;



public class Ads {
    @Nullable
    private Integer count;
    private List<@Valid Ad> results = new ArrayList();

    public Ads() {
    }

    public Ads count(@Nullable Integer count) {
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

    public Ads results(List<@Valid Ad> results) {
        this.results = results;
        return this;
    }

    public Ads addResultsItem(Ad resultsItem) {
        if (this.results == null) {
            this.results = new ArrayList();
        }

        this.results.add(resultsItem);
        return this;
    }

    @JsonProperty("results")
    public List<@Valid Ad> getResults() {
        return this.results;
    }

    @JsonProperty("results")
    public void setResults(List<@Valid Ad> results) {
        this.results = results;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        } else if (o != null && this.getClass() == o.getClass()) {
            Ads ads = (Ads)o;
            return Objects.equals(this.count, ads.count) && Objects.equals(this.results, ads.results);
        } else {
            return false;
        }
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.count, this.results});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Ads {\n");
        sb.append("    count: ").append(this.toIndentedString(this.count)).append("\n");
        sb.append("    results: ").append(this.toIndentedString(this.results)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    private String toIndentedString(@Nullable Object o) {
        return o == null ? "null" : o.toString().replace("\n", "\n    ");
    }
}

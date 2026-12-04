package ru.skypro.homework.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import java.util.Objects;
import org.jspecify.annotations.Nullable;


public class CreateOrUpdateAd {
    @Nullable
    private String title;
    @Nullable
    private Integer price;
    @Nullable
    private String description;

    public CreateOrUpdateAd() {
    }

    public CreateOrUpdateAd title(@Nullable String title) {
        this.title = title;
        return this;
    }

    @JsonProperty("title")
    @Nullable
    public @Size(
            min = 4,
            max = 32
    ) String getTitle() {
        return this.title;
    }

    @JsonProperty("title")
    public void setTitle(@Nullable String title) {
        this.title = title;
    }

    public CreateOrUpdateAd price(@Nullable Integer price) {
        this.price = price;
        return this;
    }

    @JsonProperty("price")
    @Nullable
    public @Min(0L) @Max(10000000L) Integer getPrice() {
        return this.price;
    }

    @JsonProperty("price")
    public void setPrice(@Nullable Integer price) {
        this.price = price;
    }

    public CreateOrUpdateAd description(@Nullable String description) {
        this.description = description;
        return this;
    }

    @JsonProperty("description")
    @Nullable
    public @Size(
            min = 8,
            max = 64
    ) String getDescription() {
        return this.description;
    }

    @JsonProperty("description")
    public void setDescription(@Nullable String description) {
        this.description = description;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        } else if (o != null && this.getClass() == o.getClass()) {
            CreateOrUpdateAd createOrUpdateAd = (CreateOrUpdateAd)o;
            return Objects.equals(this.title, createOrUpdateAd.title) && Objects.equals(this.price, createOrUpdateAd.price) && Objects.equals(this.description, createOrUpdateAd.description);
        } else {
            return false;
        }
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.title, this.price, this.description});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateOrUpdateAd {\n");
        sb.append("    title: ").append(this.toIndentedString(this.title)).append("\n");
        sb.append("    price: ").append(this.toIndentedString(this.price)).append("\n");
        sb.append("    description: ").append(this.toIndentedString(this.description)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    private String toIndentedString(@Nullable Object o) {
        return o == null ? "null" : o.toString().replace("\n", "\n    ");
    }
}

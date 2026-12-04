package ru.skypro.homework.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;
import org.jspecify.annotations.Nullable;


public class Ad {
    @Nullable
    private Integer author;
    @Nullable
    private String image;
    @Nullable
    private Integer pk;
    @Nullable
    private Integer price;
    @Nullable
    private String title;

    public Ad() {
    }

    public Ad author(@Nullable Integer author) {
        this.author = author;
        return this;
    }

    @JsonProperty("author")
    @Nullable
    public Integer getAuthor() {
        return this.author;
    }

    @JsonProperty("author")
    public void setAuthor(@Nullable Integer author) {
        this.author = author;
    }

    public Ad image(@Nullable String image) {
        this.image = image;
        return this;
    }

    @JsonProperty("image")
    @Nullable
    public String getImage() {
        return this.image;
    }

    @JsonProperty("image")
    public void setImage(@Nullable String image) {
        this.image = image;
    }

    public Ad pk(@Nullable Integer pk) {
        this.pk = pk;
        return this;
    }

    @JsonProperty("pk")
    @Nullable
    public Integer getPk() {
        return this.pk;
    }

    @JsonProperty("pk")
    public void setPk(@Nullable Integer pk) {
        this.pk = pk;
    }

    public Ad price(@Nullable Integer price) {
        this.price = price;
        return this;
    }

    @JsonProperty("price")
    @Nullable
    public Integer getPrice() {
        return this.price;
    }

    @JsonProperty("price")
    public void setPrice(@Nullable Integer price) {
        this.price = price;
    }

    public Ad title(@Nullable String title) {
        this.title = title;
        return this;
    }

    @JsonProperty("title")
    @Nullable
    public String getTitle() {
        return this.title;
    }

    @JsonProperty("title")
    public void setTitle(@Nullable String title) {
        this.title = title;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        } else if (o != null && this.getClass() == o.getClass()) {
            Ad ad = (Ad)o;
            return Objects.equals(this.author, ad.author) && Objects.equals(this.image, ad.image) && Objects.equals(this.pk, ad.pk) && Objects.equals(this.price, ad.price) && Objects.equals(this.title, ad.title);
        } else {
            return false;
        }
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.author, this.image, this.pk, this.price, this.title});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Ad {\n");
        sb.append("    author: ").append(this.toIndentedString(this.author)).append("\n");
        sb.append("    image: ").append(this.toIndentedString(this.image)).append("\n");
        sb.append("    pk: ").append(this.toIndentedString(this.pk)).append("\n");
        sb.append("    price: ").append(this.toIndentedString(this.price)).append("\n");
        sb.append("    title: ").append(this.toIndentedString(this.title)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    private String toIndentedString(@Nullable Object o) {
        return o == null ? "null" : o.toString().replace("\n", "\n    ");
    }
}
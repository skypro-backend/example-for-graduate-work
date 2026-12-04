package ru.skypro.homework.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;
import org.jspecify.annotations.Nullable;


public class ExtendedAd {
    @Nullable
    private Integer pk;
    @Nullable
    private String authorFirstName;
    @Nullable
    private String authorLastName;
    @Nullable
    private String description;
    @Nullable
    private String email;
    @Nullable
    private String image;
    @Nullable
    private String phone;
    @Nullable
    private Integer price;
    @Nullable
    private String title;

    public ExtendedAd() {
    }

    public ExtendedAd pk(@Nullable Integer pk) {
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

    public ExtendedAd authorFirstName(@Nullable String authorFirstName) {
        this.authorFirstName = authorFirstName;
        return this;
    }

    @JsonProperty("authorFirstName")
    @Nullable
    public String getAuthorFirstName() {
        return this.authorFirstName;
    }

    @JsonProperty("authorFirstName")
    public void setAuthorFirstName(@Nullable String authorFirstName) {
        this.authorFirstName = authorFirstName;
    }

    public ExtendedAd authorLastName(@Nullable String authorLastName) {
        this.authorLastName = authorLastName;
        return this;
    }

    @JsonProperty("authorLastName")
    @Nullable
    public String getAuthorLastName() {
        return this.authorLastName;
    }

    @JsonProperty("authorLastName")
    public void setAuthorLastName(@Nullable String authorLastName) {
        this.authorLastName = authorLastName;
    }

    public ExtendedAd description(@Nullable String description) {
        this.description = description;
        return this;
    }

    @JsonProperty("description")
    @Nullable
    public String getDescription() {
        return this.description;
    }

    @JsonProperty("description")
    public void setDescription(@Nullable String description) {
        this.description = description;
    }

    public ExtendedAd email(@Nullable String email) {
        this.email = email;
        return this;
    }

    @JsonProperty("email")
    @Nullable
    public String getEmail() {
        return this.email;
    }

    @JsonProperty("email")
    public void setEmail(@Nullable String email) {
        this.email = email;
    }

    public ExtendedAd image(@Nullable String image) {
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

    public ExtendedAd phone(@Nullable String phone) {
        this.phone = phone;
        return this;
    }

    @JsonProperty("phone")
    @Nullable
    public String getPhone() {
        return this.phone;
    }

    @JsonProperty("phone")
    public void setPhone(@Nullable String phone) {
        this.phone = phone;
    }

    public ExtendedAd price(@Nullable Integer price) {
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

    public ExtendedAd title(@Nullable String title) {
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
            ExtendedAd extendedAd = (ExtendedAd)o;
            return Objects.equals(this.pk, extendedAd.pk) && Objects.equals(this.authorFirstName, extendedAd.authorFirstName) && Objects.equals(this.authorLastName, extendedAd.authorLastName) && Objects.equals(this.description, extendedAd.description) && Objects.equals(this.email, extendedAd.email) && Objects.equals(this.image, extendedAd.image) && Objects.equals(this.phone, extendedAd.phone) && Objects.equals(this.price, extendedAd.price) && Objects.equals(this.title, extendedAd.title);
        } else {
            return false;
        }
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.pk, this.authorFirstName, this.authorLastName, this.description, this.email, this.image, this.phone, this.price, this.title});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ExtendedAd {\n");
        sb.append("    pk: ").append(this.toIndentedString(this.pk)).append("\n");
        sb.append("    authorFirstName: ").append(this.toIndentedString(this.authorFirstName)).append("\n");
        sb.append("    authorLastName: ").append(this.toIndentedString(this.authorLastName)).append("\n");
        sb.append("    description: ").append(this.toIndentedString(this.description)).append("\n");
        sb.append("    email: ").append(this.toIndentedString(this.email)).append("\n");
        sb.append("    image: ").append(this.toIndentedString(this.image)).append("\n");
        sb.append("    phone: ").append(this.toIndentedString(this.phone)).append("\n");
        sb.append("    price: ").append(this.toIndentedString(this.price)).append("\n");
        sb.append("    title: ").append(this.toIndentedString(this.title)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    private String toIndentedString(@Nullable Object o) {
        return o == null ? "null" : o.toString().replace("\n", "\n    ");
    }
}


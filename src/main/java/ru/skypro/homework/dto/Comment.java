package ru.skypro.homework.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;
import org.jspecify.annotations.Nullable;


public class Comment {
    @Nullable
    private Integer author;
    @Nullable
    private String authorImage;
    @Nullable
    private String authorFirstName;
    @Nullable
    private Long createdAt;
    @Nullable
    private Integer pk;
    @Nullable
    private String text;

    public Comment() {
    }

    public Comment author(@Nullable Integer author) {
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

    public Comment authorImage(@Nullable String authorImage) {
        this.authorImage = authorImage;
        return this;
    }

    @JsonProperty("authorImage")
    @Nullable
    public String getAuthorImage() {
        return this.authorImage;
    }

    @JsonProperty("authorImage")
    public void setAuthorImage(@Nullable String authorImage) {
        this.authorImage = authorImage;
    }

    public Comment authorFirstName(@Nullable String authorFirstName) {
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

    public Comment createdAt(@Nullable Long createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    @JsonProperty("createdAt")
    @Nullable
    public Long getCreatedAt() {
        return this.createdAt;
    }

    @JsonProperty("createdAt")
    public void setCreatedAt(@Nullable Long createdAt) {
        this.createdAt = createdAt;
    }

    public Comment pk(@Nullable Integer pk) {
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

    public Comment text(@Nullable String text) {
        this.text = text;
        return this;
    }

    @JsonProperty("text")
    @Nullable
    public String getText() {
        return this.text;
    }

    @JsonProperty("text")
    public void setText(@Nullable String text) {
        this.text = text;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        } else if (o != null && this.getClass() == o.getClass()) {
            Comment comment = (Comment)o;
            return Objects.equals(this.author, comment.author) && Objects.equals(this.authorImage, comment.authorImage) && Objects.equals(this.authorFirstName, comment.authorFirstName) && Objects.equals(this.createdAt, comment.createdAt) && Objects.equals(this.pk, comment.pk) && Objects.equals(this.text, comment.text);
        } else {
            return false;
        }
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.author, this.authorImage, this.authorFirstName, this.createdAt, this.pk, this.text});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Comment {\n");
        sb.append("    author: ").append(this.toIndentedString(this.author)).append("\n");
        sb.append("    authorImage: ").append(this.toIndentedString(this.authorImage)).append("\n");
        sb.append("    authorFirstName: ").append(this.toIndentedString(this.authorFirstName)).append("\n");
        sb.append("    createdAt: ").append(this.toIndentedString(this.createdAt)).append("\n");
        sb.append("    pk: ").append(this.toIndentedString(this.pk)).append("\n");
        sb.append("    text: ").append(this.toIndentedString(this.text)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    private String toIndentedString(@Nullable Object o) {
        return o == null ? "null" : o.toString().replace("\n", "\n    ");
    }
}


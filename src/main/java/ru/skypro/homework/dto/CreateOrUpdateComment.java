package ru.skypro.homework.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.Objects;
import org.jspecify.annotations.Nullable;


public class CreateOrUpdateComment {
    private String text;

    public CreateOrUpdateComment() {
    }

    public CreateOrUpdateComment(String text) {
        this.text = text;
    }

    public CreateOrUpdateComment text(String text) {
        this.text = text;
        return this;
    }

    @JsonProperty("text")
    public @NotNull @Size(
            min = 8,
            max = 64
    ) String getText() {
        return this.text;
    }

    @JsonProperty("text")
    public void setText(String text) {
        this.text = text;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        } else if (o != null && this.getClass() == o.getClass()) {
            CreateOrUpdateComment createOrUpdateComment = (CreateOrUpdateComment)o;
            return Objects.equals(this.text, createOrUpdateComment.text);
        } else {
            return false;
        }
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.text});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateOrUpdateComment {\n");
        sb.append("    text: ").append(this.toIndentedString(this.text)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    private String toIndentedString(@Nullable Object o) {
        return o == null ? "null" : o.toString().replace("\n", "\n    ");
    }
}


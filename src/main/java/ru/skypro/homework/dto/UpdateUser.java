package ru.skypro.homework.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.Objects;
import org.jspecify.annotations.Nullable;


public class UpdateUser {
    @Nullable
    private String firstName;
    @Nullable
    private String lastName;
    @Nullable
    private String phone;

    public UpdateUser() {
    }

    public UpdateUser firstName(@Nullable String firstName) {
        this.firstName = firstName;
        return this;
    }

    @JsonProperty("firstName")
    @Nullable
    public @Size(
            min = 3,
            max = 10
    ) String getFirstName() {
        return this.firstName;
    }

    @JsonProperty("firstName")
    public void setFirstName(@Nullable String firstName) {
        this.firstName = firstName;
    }

    public UpdateUser lastName(@Nullable String lastName) {
        this.lastName = lastName;
        return this;
    }

    @JsonProperty("lastName")
    @Nullable
    public @Size(
            min = 3,
            max = 10
    ) String getLastName() {
        return this.lastName;
    }

    @JsonProperty("lastName")
    public void setLastName(@Nullable String lastName) {
        this.lastName = lastName;
    }

    public UpdateUser phone(@Nullable String phone) {
        this.phone = phone;
        return this;
    }

    @JsonProperty("phone")
    @Nullable
    public @Pattern(
            regexp = "\\+7\\s?\\(?\\d{3}\\)?\\s?\\d{3}-?\\d{2}-?\\d{2}"
    ) String getPhone() {
        return this.phone;
    }

    @JsonProperty("phone")
    public void setPhone(@Nullable String phone) {
        this.phone = phone;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        } else if (o != null && this.getClass() == o.getClass()) {
            UpdateUser updateUser = (UpdateUser)o;
            return Objects.equals(this.firstName, updateUser.firstName) && Objects.equals(this.lastName, updateUser.lastName) && Objects.equals(this.phone, updateUser.phone);
        } else {
            return false;
        }
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.firstName, this.lastName, this.phone});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdateUser {\n");
        sb.append("    firstName: ").append(this.toIndentedString(this.firstName)).append("\n");
        sb.append("    lastName: ").append(this.toIndentedString(this.lastName)).append("\n");
        sb.append("    phone: ").append(this.toIndentedString(this.phone)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    private String toIndentedString(@Nullable Object o) {
        return o == null ? "null" : o.toString().replace("\n", "\n    ");
    }
}


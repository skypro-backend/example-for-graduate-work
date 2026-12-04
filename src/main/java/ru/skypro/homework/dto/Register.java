package ru.skypro.homework.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

public class Register {
    @Nullable
    private String username;
    @Nullable
    private String password;
    @Nullable
    private String firstName;
    @Nullable
    private String lastName;
    @Nullable
    private String phone;
    @Nullable
    private RoleEnum role;

    public Register() {
    }

    public Register username(@Nullable String username) {
        this.username = username;
        return this;
    }

    @JsonProperty("username")
    @Nullable
    public @Size(
            min = 4,
            max = 32
    ) String getUsername() {
        return this.username;
    }

    @JsonProperty("username")
    public void setUsername(@Nullable String username) {
        this.username = username;
    }

    public Register password(@Nullable String password) {
        this.password = password;
        return this;
    }

    @JsonProperty("password")
    @Nullable
    public @Size(
            min = 8,
            max = 16
    ) String getPassword() {
        return this.password;
    }

    @JsonProperty("password")
    public void setPassword(@Nullable String password) {
        this.password = password;
    }

    public Register firstName(@Nullable String firstName) {
        this.firstName = firstName;
        return this;
    }

    @JsonProperty("firstName")
    @Nullable
    public @Size(
            min = 2,
            max = 16
    ) String getFirstName() {
        return this.firstName;
    }

    @JsonProperty("firstName")
    public void setFirstName(@Nullable String firstName) {
        this.firstName = firstName;
    }

    public Register lastName(@Nullable String lastName) {
        this.lastName = lastName;
        return this;
    }

    @JsonProperty("lastName")
    @Nullable
    public @Size(
            min = 2,
            max = 16
    ) String getLastName() {
        return this.lastName;
    }

    @JsonProperty("lastName")
    public void setLastName(@Nullable String lastName) {
        this.lastName = lastName;
    }

    public Register phone(@Nullable String phone) {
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

    public Register role(@Nullable RoleEnum role) {
        this.role = role;
        return this;
    }

    @JsonProperty("role")
    @Nullable
    public RoleEnum getRole() {
        return this.role;
    }

    @JsonProperty("role")
    public void setRole(@Nullable RoleEnum role) {
        this.role = role;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        } else if (o != null && this.getClass() == o.getClass()) {
            Register register = (Register)o;
            return Objects.equals(this.username, register.username) && Objects.equals(this.password, register.password) && Objects.equals(this.firstName, register.firstName) && Objects.equals(this.lastName, register.lastName) && Objects.equals(this.phone, register.phone) && Objects.equals(this.role, register.role);
        } else {
            return false;
        }
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.username, this.password, this.firstName, this.lastName, this.phone, this.role});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Register {\n");
        sb.append("    username: ").append(this.toIndentedString(this.username)).append("\n");
        sb.append("    password: ").append(this.toIndentedString(this.password)).append("\n");
        sb.append("    firstName: ").append(this.toIndentedString(this.firstName)).append("\n");
        sb.append("    lastName: ").append(this.toIndentedString(this.lastName)).append("\n");
        sb.append("    phone: ").append(this.toIndentedString(this.phone)).append("\n");
        sb.append("    role: ").append(this.toIndentedString(this.role)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    private String toIndentedString(@Nullable Object o) {
        return o == null ? "null" : o.toString().replace("\n", "\n    ");
    }

    public static enum RoleEnum {
        USER("USER"),
        ADMIN("ADMIN");

        private final String value;

        private RoleEnum(String value) {
            this.value = value;
        }

        @JsonValue
        public String getValue() {
            return this.value;
        }

        public String toString() {
            return String.valueOf(this.value);
        }

        @JsonCreator
        public static RoleEnum fromValue(String value) {
            for(RoleEnum b : values()) {
                if (b.value.equals(value)) {
                    return b;
                }
            }

            throw new IllegalArgumentException("Unexpected value '" + value + "'");
        }
    }
}

package ru.skypro.homework.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

public class User {
    @Nullable
    private Integer id;
    @Nullable
    private String email;
    @Nullable
    private String firstName;
    @Nullable
    private String lastName;
    @Nullable
    private String phone;
    @Nullable
    private RoleEnum role;
    @Nullable
    private String image;

    public User() {
    }

    public User id(@Nullable Integer id) {
        this.id = id;
        return this;
    }

    @JsonProperty("id")
    @Nullable
    public Integer getId() {
        return this.id;
    }

    @JsonProperty("id")
    public void setId(@Nullable Integer id) {
        this.id = id;
    }

    public User email(@Nullable String email) {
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

    public User firstName(@Nullable String firstName) {
        this.firstName = firstName;
        return this;
    }

    @JsonProperty("firstName")
    @Nullable
    public String getFirstName() {
        return this.firstName;
    }

    @JsonProperty("firstName")
    public void setFirstName(@Nullable String firstName) {
        this.firstName = firstName;
    }

    public User lastName(@Nullable String lastName) {
        this.lastName = lastName;
        return this;
    }

    @JsonProperty("lastName")
    @Nullable
    public String getLastName() {
        return this.lastName;
    }

    @JsonProperty("lastName")
    public void setLastName(@Nullable String lastName) {
        this.lastName = lastName;
    }

    public User phone(@Nullable String phone) {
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

    public User role(@Nullable RoleEnum role) {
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

    public User image(@Nullable String image) {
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

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        } else if (o != null && this.getClass() == o.getClass()) {
            User user = (User)o;
            return Objects.equals(this.id, user.id) && Objects.equals(this.email, user.email) && Objects.equals(this.firstName, user.firstName) && Objects.equals(this.lastName, user.lastName) && Objects.equals(this.phone, user.phone) && Objects.equals(this.role, user.role) && Objects.equals(this.image, user.image);
        } else {
            return false;
        }
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.id, this.email, this.firstName, this.lastName, this.phone, this.role, this.image});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class User {\n");
        sb.append("    id: ").append(this.toIndentedString(this.id)).append("\n");
        sb.append("    email: ").append(this.toIndentedString(this.email)).append("\n");
        sb.append("    firstName: ").append(this.toIndentedString(this.firstName)).append("\n");
        sb.append("    lastName: ").append(this.toIndentedString(this.lastName)).append("\n");
        sb.append("    phone: ").append(this.toIndentedString(this.phone)).append("\n");
        sb.append("    role: ").append(this.toIndentedString(this.role)).append("\n");
        sb.append("    image: ").append(this.toIndentedString(this.image)).append("\n");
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

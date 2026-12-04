package ru.skypro.homework.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Size;
import java.util.Objects;
import org.jspecify.annotations.Nullable;


//@Data
public class Login {
    @Nullable
    private String password;
    @Nullable
    private String username;

    public Login() {
    }

    public Login password(@Nullable String password) {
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

    public Login username(@Nullable String username) {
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

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        } else if (o != null && this.getClass() == o.getClass()) {
            Login login = (Login)o;
            return Objects.equals(this.password, login.password) && Objects.equals(this.username, login.username);
        } else {
            return false;
        }
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.password, this.username});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Login {\n");
        sb.append("    password: ").append(this.toIndentedString(this.password)).append("\n");
        sb.append("    username: ").append(this.toIndentedString(this.username)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    private String toIndentedString(@Nullable Object o) {
        return o == null ? "null" : o.toString().replace("\n", "\n    ");
    }
}

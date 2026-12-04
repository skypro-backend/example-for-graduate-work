package ru.skypro.homework.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Size;
import java.util.Objects;
import org.jspecify.annotations.Nullable;


public class NewPassword {
    @Nullable
    private String currentPassword;
    @Nullable
    private String newPassword;

    public NewPassword() {
    }

    public NewPassword currentPassword(@Nullable String currentPassword) {
        this.currentPassword = currentPassword;
        return this;
    }

    @JsonProperty("currentPassword")
    @Nullable
    public @Size(
            min = 8,
            max = 16
    ) String getCurrentPassword() {
        return this.currentPassword;
    }

    @JsonProperty("currentPassword")
    public void setCurrentPassword(@Nullable String currentPassword) {
        this.currentPassword = currentPassword;
    }

    public NewPassword newPassword(@Nullable String newPassword) {
        this.newPassword = newPassword;
        return this;
    }

    @JsonProperty("newPassword")
    @Nullable
    public @Size(
            min = 8,
            max = 16
    ) String getNewPassword() {
        return this.newPassword;
    }

    @JsonProperty("newPassword")
    public void setNewPassword(@Nullable String newPassword) {
        this.newPassword = newPassword;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        } else if (o != null && this.getClass() == o.getClass()) {
            NewPassword newPassword = (NewPassword)o;
            return Objects.equals(this.currentPassword, newPassword.currentPassword) && Objects.equals(this.newPassword, newPassword.newPassword);
        } else {
            return false;
        }
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.currentPassword, this.newPassword});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NewPassword {\n");
        sb.append("    currentPassword: ").append(this.toIndentedString(this.currentPassword)).append("\n");
        sb.append("    newPassword: ").append(this.toIndentedString(this.newPassword)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    private String toIndentedString(@Nullable Object o) {
        return o == null ? "null" : o.toString().replace("\n", "\n    ");
    }
}


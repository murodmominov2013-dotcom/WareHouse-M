package com.mbs.api.dto.responce;

import lombok.*;
import lombok.experimental.FieldDefaults;

/**
 * @author 'Murodxo'ja Mo'minov' on 19.12.2025
 * @project WareHouse_murod
 * @contact @Murodxo'jaMo'minov
 */

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T> {
    String message;
    Boolean isError;
    T data;
    Integer code;

    public static ApiResponse<?> success() {
        return new ApiResponse<>("Success", false, null, 200);
    }

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>("Success", false, data, 200);
    }

    public static <T> ApiResponse<T> badRequest(String message) {
        return new ApiResponse<>(message, true, null, 400);
    }

    public static <T> ApiResponse<T> forbidden(String message) {
        return new ApiResponse<T>(message, true, null, 403);
    }
}

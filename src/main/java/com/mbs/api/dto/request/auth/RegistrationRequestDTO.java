package com.mbs.api.dto.request.auth;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

/**
 * @author 'Murodxo'ja Mo'minov' on 25.02.2025
 * @project WareHouse_murod
 * @contact @Murodxo'jaMo'minov
 */

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RegistrationRequestDTO {
    String name;
    String surname;
    String phone;
    String password;
}

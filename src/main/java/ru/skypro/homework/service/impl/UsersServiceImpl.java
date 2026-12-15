package ru.skypro.homework.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import ru.skypro.homework.dto.NewPassword;
import ru.skypro.homework.dto.UpdateUser;
import ru.skypro.homework.dto.User;
import ru.skypro.homework.model.UsersEntity;
import ru.skypro.homework.repositories.UsersRepository;
import ru.skypro.homework.service.ImageService;
import ru.skypro.homework.service.UsersService;

@Service
@RequiredArgsConstructor
public class UsersServiceImpl implements UsersService {

    private final UsersRepository usersRepository;
    private final PasswordEncoder encoder;
    private final ImageService imageService;

    @Override
    @Transactional(readOnly = true) // readOnly = true ограничение оптимизирует работу Hibernate
    public User getUser() {
        UsersEntity user = getCurrentUser();

        User userDto = new User(); // позже поковыряться с MapStruct
        userDto.setId(user.getId());
        userDto.setEmail(user.getEmail());
        userDto.setFirstName(user.getFirstName());
        userDto.setLastName(user.getLastName());
        userDto.setPhone(user.getPhone());
        userDto.setRole(user.getRole());
        userDto.setImage(user.getImage());

        return userDto;
    }

    @Override
    @Transactional
    public UpdateUser updateUser(UpdateUser updateUser) {
        UsersEntity userEntity = getCurrentUser();

        if (updateUser.getFirstName() != null) {
            userEntity.setFirstName(updateUser.getFirstName());
        }
        if (updateUser.getLastName() != null) {
            userEntity.setLastName(updateUser.getLastName());
        }
        if (updateUser.getPhone() != null) {
            userEntity.setPhone(updateUser.getPhone());
        }
        usersRepository.save(userEntity);
        return updateUser;
    }

    @Override
    @Transactional
    public void updateUserImage(MultipartFile image) {
        UsersEntity userEntity = getCurrentUser();
        userEntity.setImage(imageService.updateImage(image,userEntity.getImage()));
        usersRepository.save(userEntity);
    }

    @Override
    @Transactional
    public void setPassword(NewPassword newPassword) {
        UsersEntity userEntity = getCurrentUser();

        if (!encoder.matches(newPassword.getCurrentPassword(), userEntity.getPassword())) {
            //  403 Forbidden  401 Unauthorized
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Текущий пароль указан неверно");
        }

        userEntity.setPassword(encoder.encode(newPassword.getNewPassword()));

        usersRepository.save(userEntity);
    }

    private UsersEntity getCurrentUser() {

        String email = org.springframework.security.core.context
                .SecurityContextHolder //"хранилище" текущего запроса. Когда Spring Security успешно проверил логин/пароль (через UserDetailsService), он кладет данные пользователя сюда.
                .getContext()
                .getAuthentication()
                .getName();

        return usersRepository.findByEmail(email).orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Пользователь не найден"));
    }
}

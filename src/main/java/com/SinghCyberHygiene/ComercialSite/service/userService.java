package com.SinghCyberHygiene.ComercialSite.service;

import com.SinghCyberHygiene.ComercialSite.model.Users;
import com.SinghCyberHygiene.ComercialSite.repo.UsersRepository;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class userService {

    @Autowired
    private final UsersRepository userRepository;

    public void saveUser(Users users) throws SQLException, ClassNotFoundException {
        System.out.println("in service layer adding user = " + users);
        userRepository.save(users);

    }
    @SneakyThrows
    public List<Users> getUser() {
        System.out.println("Getting all users in service layer");
        List<Users> byId = userRepository.findAll();
        System.out.println("Getting all users in service layer byId"+byId);
        return byId;
    }

    public List<Users> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}

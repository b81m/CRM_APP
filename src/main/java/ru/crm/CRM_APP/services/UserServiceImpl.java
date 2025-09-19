package ru.crm.CRM_APP.services;

import org.springframework.stereotype.Service;
import ru.crm.CRM_APP.entities.User;
import ru.crm.CRM_APP.repositories.UserRepo;
import ru.crm.CRM_APP.services.interfaces.UserService;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepo userRepo;

    public UserServiceImpl(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public void addUser(User user) {
        userRepo.save(user);
    }
}

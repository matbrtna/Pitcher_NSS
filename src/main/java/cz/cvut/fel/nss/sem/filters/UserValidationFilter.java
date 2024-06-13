package cz.cvut.fel.nss.sem.filters;

import cz.cvut.fel.nss.sem.entities.users.User;

public class UserValidationFilter implements Filter<User> {

    @Override
    public User filter(User user) {

        boolean isPasswordValid = validatePassword(user.getPassword());
        boolean isEmailValid = validateEmail(user.getEmail());


    }
}

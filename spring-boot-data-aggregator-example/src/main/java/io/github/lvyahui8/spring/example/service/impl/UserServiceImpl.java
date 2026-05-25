package io.github.lvyahui8.spring.example.service.impl;

import io.github.lvyahui8.spring.annotation.DataProvider;
import io.github.lvyahui8.spring.annotation.InvokeParameter;
import io.github.lvyahui8.spring.example.context.ExampleAppContext;
import io.github.lvyahui8.spring.example.model.User;
import io.github.lvyahui8.spring.example.service.UserService;
import org.springframework.stereotype.Service;

/**
 * @author lvyahui (lvyahui8@gmail.com,lvyahui8@126.com)
 * @since 2019/6/2 16:36
 */
@Service
public class UserServiceImpl implements UserService {

    @DataProvider("user")
    @Override
    public User get(@InvokeParameter("userId") Long id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @DataProvider("loggedUsername")
    @Override
    public String getLoggedUsername() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

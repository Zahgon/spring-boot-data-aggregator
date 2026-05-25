package io.github.lvyahui8.spring.example.service.impl;

import io.github.lvyahui8.spring.annotation.DataProvider;
import io.github.lvyahui8.spring.annotation.InvokeParameter;
import io.github.lvyahui8.spring.example.context.ExampleAppContext;
import io.github.lvyahui8.spring.example.model.User;
import io.github.lvyahui8.spring.example.service.FollowService;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * @author lvyahui (lvyahui8@gmail.com,lvyahui8@126.com)
 * @since 2019/6/11 21:32
 */
@Service
public class FollowServiceImpl implements FollowService {

    @DataProvider("followers")
    @Override
    public List<User> getFollowers(@InvokeParameter("userId") Long userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @DataProvider("loggedUserFollowers")
    @Override
    public List<User> getLoggedUserFollowers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

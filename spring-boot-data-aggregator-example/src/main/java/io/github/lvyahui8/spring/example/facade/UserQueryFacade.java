package io.github.lvyahui8.spring.example.facade;

import io.github.lvyahui8.spring.aggregate.facade.DataBeanAggregateQueryFacade;
import io.github.lvyahui8.spring.example.model.Post;
import io.github.lvyahui8.spring.example.model.User;
import io.github.lvyahui8.spring.example.service.FollowService;
import io.github.lvyahui8.spring.example.service.PostService;
import io.github.lvyahui8.spring.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.*;

/**
 * @author lvyahui (lvyahui8@gmail.com,lvyahui8@126.com)
 * @since 2019/6/11 21:46
 */
@Component
public class UserQueryFacade {

    @Autowired
    private FollowService followService;

    @Autowired
    private PostService postService;

    @Autowired
    private UserService userService;

    @Autowired
    private DataBeanAggregateQueryFacade dataBeanAggregateQueryFacade;

    public User getUserData(Long userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public User getUserDataByParallel(Long userId) throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public User getUserFinal(Long userId) throws InterruptedException, IllegalAccessException, InvocationTargetException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

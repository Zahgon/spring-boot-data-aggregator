package io.github.lvyahui8.spring.example.wrapper;

import io.github.lvyahui8.spring.aggregate.service.AsyncQueryTaskWrapper;
import io.github.lvyahui8.spring.example.context.ExampleAppContext;
import io.github.lvyahui8.spring.example.context.RequestContext;
import io.github.lvyahui8.spring.example.model.User;
import lombok.extern.slf4j.Slf4j;

/**
 * @author lvyahui (lvyahui8@gmail.com,lvyahui8@126.com)
 * @since 2020/1/5 13:10
 */
@Slf4j
public class CustomAsyncQueryTaskWrapper implements AsyncQueryTaskWrapper {

    private Long tenantId;

    private User user;

    @Override
    public void beforeSubmit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void beforeExecute(Thread taskFrom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void afterExecute(Thread taskFrom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

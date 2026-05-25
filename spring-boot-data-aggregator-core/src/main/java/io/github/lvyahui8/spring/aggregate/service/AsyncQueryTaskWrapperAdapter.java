package io.github.lvyahui8.spring.aggregate.service;

/**
 * @author lvyahui (lvyahui8@gmail.com,lvyahui8@126.com)
 * @since 2019/12/25 22:57
 */
public class AsyncQueryTaskWrapperAdapter implements AsyncQueryTaskWrapper {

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

package io.github.lvyahui8.spring.aggregate.interceptor.impl;

import io.github.lvyahui8.spring.aggregate.context.AggregationContext;
import io.github.lvyahui8.spring.aggregate.interceptor.AggregateQueryInterceptor;
import io.github.lvyahui8.spring.aggregate.model.DataProvideDefinition;

/**
 * @author lvyahui (lvyahui8@gmail.com,lvyahui8@126.com)
 * @since 2019/8/4 15:16
 */
public class AggregateQueryInterceptorAdapter implements AggregateQueryInterceptor {

    @Override
    public boolean querySubmitted(AggregationContext aggregationContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void queryBefore(AggregationContext aggregationContext, DataProvideDefinition provideDefinition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object queryAfter(AggregationContext aggregationContext, DataProvideDefinition provideDefinition, Object result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void exceptionHandle(AggregationContext aggregationContext, DataProvideDefinition provideDefinition, Exception e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void queryFinished(AggregationContext aggregationContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

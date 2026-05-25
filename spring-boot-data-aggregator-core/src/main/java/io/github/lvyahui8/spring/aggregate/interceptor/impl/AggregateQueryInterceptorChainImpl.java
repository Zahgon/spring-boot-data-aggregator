package io.github.lvyahui8.spring.aggregate.interceptor.impl;

import io.github.lvyahui8.spring.aggregate.context.AggregationContext;
import io.github.lvyahui8.spring.aggregate.interceptor.AggregateQueryInterceptor;
import io.github.lvyahui8.spring.aggregate.interceptor.AggregateQueryInterceptorChain;
import io.github.lvyahui8.spring.aggregate.model.DataProvideDefinition;
import java.util.ArrayList;
import java.util.List;

/**
 * @author lvyahui (lvyahui8@gmail.com,lvyahui8@126.com)
 * @since 2019/8/4 15:22
 */
public class AggregateQueryInterceptorChainImpl implements AggregateQueryInterceptorChain {

    private List<AggregateQueryInterceptor> interceptors;

    private List<AggregateQueryInterceptor> initInterceptors() {
        if (this.interceptors == null) {
            synchronized (this) {
                if (this.interceptors == null) {
                    this.interceptors = new ArrayList<>(1);
                }
            }
        }
        return this.interceptors;
    }

    @Override
    public void addInterceptor(AggregateQueryInterceptor queryInterceptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean applyQuerySubmitted(AggregationContext aggregationContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void applyQueryBefore(AggregationContext aggregationContext, DataProvideDefinition provideDefinition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object applyQueryAfter(AggregationContext aggregationContext, DataProvideDefinition provideDefinition, Object result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void applyExceptionHandle(AggregationContext aggregationContext, DataProvideDefinition provideDefinition, Exception e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void applyQueryFinished(AggregationContext aggregationContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

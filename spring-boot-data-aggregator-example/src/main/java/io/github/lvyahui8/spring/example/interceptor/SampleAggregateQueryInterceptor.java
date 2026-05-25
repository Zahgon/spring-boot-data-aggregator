package io.github.lvyahui8.spring.example.interceptor;

import io.github.lvyahui8.spring.aggregate.context.AggregationContext;
import io.github.lvyahui8.spring.aggregate.interceptor.AggregateQueryInterceptor;
import io.github.lvyahui8.spring.aggregate.model.DataProvideDefinition;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * @author lvyahui (lvyahui8@gmail.com,lvyahui8@126.com)
 * @since 2019/8/4 17:24
 */
@Component
@Order(2)
@Slf4j
public class SampleAggregateQueryInterceptor implements AggregateQueryInterceptor {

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

package io.github.lvyahui8.spring.aggregate.model;

import lombok.Data;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Objects;

/**
 * @author lvyahui (lvyahui8@gmail.com,lvyahui8@126.com)
 * @since 2019/6/28 22:42
 */
@Data
public class InvokeSignature {

    private Method method;

    private Object[] args;

    public InvokeSignature(Method method, Object[] args) {
        this.method = method;
        this.args = args;
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

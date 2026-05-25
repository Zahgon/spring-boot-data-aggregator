package io.github.lvyahui8.spring.aggregate2;

import lombok.Data;
import java.lang.reflect.Method;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;

/**
 * @author feego lvyahui8@gmail.com
 * @date 2022/4/1
 */
@Data
public class ResourceNode {

    Object target;

    Method method;

    String key;

    Map<String, Dependent> dependents;

    @Data
    class Dependent {

        boolean strong;

        ResourceNode node;
    }

    public Object invoke(Context context) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

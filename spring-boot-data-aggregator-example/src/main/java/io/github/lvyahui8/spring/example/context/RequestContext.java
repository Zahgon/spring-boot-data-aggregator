package io.github.lvyahui8.spring.example.context;

/**
 * @author lvyahui (lvyahui8@gmail.com,lvyahui8@126.com)
 * @since 2019/7/22 23:11
 */
public class RequestContext {

    private static ThreadLocal<Long> TENANT_ID = new ThreadLocal<>();

    public static Long getTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setTenantId(Long tenantId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void removeTenantId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

package io.github.lvyahui8.spring.example.context;

import io.github.lvyahui8.spring.example.model.User;

/**
 * @author lvyahui (lvyahui8@gmail.com,lvyahui8@126.com)
 * @since 2019/7/18 22:19
 */
public class ExampleAppContext {

    /**
     * 这里必须使用, InheritableThreadLocal, 只有InheritableThreadLocal会向子线程传递.
     */
    private static ThreadLocal<User> LOGGED_USER = new InheritableThreadLocal<>();

    public static void setLoggedUser(User user) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isLogged() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Long getUserId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getUsername() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static User getUser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void remove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

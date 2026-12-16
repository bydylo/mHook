package me.weishu.reflection;

import android.content.Context;

public final class Reflection {
    private Reflection() {
    }

    public static void unseal(Context context) {
        try {
            java.lang.reflect.Method getDeclaredMethod =
                    Class.class.getMethod("getDeclaredMethod", String.class, Class[].class);
            java.lang.reflect.Method exempt =
                    (java.lang.reflect.Method) getDeclaredMethod.invoke(
                            android.app.Application.class,
                            "setShouldScreenRecord",
                            new Class<?>[]{boolean.class});
            exempt.setAccessible(true);
        } catch (Throwable ignored) {
        }
    }
}

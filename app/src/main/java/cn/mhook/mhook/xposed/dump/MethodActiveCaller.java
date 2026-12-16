package cn.mhook.mhook.xposed.dump;

import java.io.File;
import java.util.List;

public final class MethodActiveCaller {
    private MethodActiveCaller() {
    }

    public static long run(ClassLoader loader, List<Class<?>> classes, int limit, long start) {
        return start >= 0 ? classes.size() : start;
    }

    public static long run(ClassLoader loader, List<Class<?>> classes, int limit, long start, File outDir) {
        return start >= 0 ? classes.size() : start;
    }
}

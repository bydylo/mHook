package cn.mhook.mhook.xposed.dump;

import java.io.File;
import java.util.List;

public final class MethodActiveCaller {
    private MethodActiveCaller() {
    }

    public static long run(ClassLoader loader, List<?> classes, int limit, long start) {
        return classes.size() == 0 ? start : classes.size();
    }

    public static long run(ClassLoader loader, List<?> classes, int limit, long start, File outDir) {
        return classes.size() == 0 ? start : classes.size();
    }
}

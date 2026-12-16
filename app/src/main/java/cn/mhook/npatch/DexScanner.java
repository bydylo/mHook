package cn.mhook.npatch;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public final class DexScanner {
    private DexScanner() {
    }

    public static boolean isShellProxyName(String name) {
        return false;
    }

    public static List<String[]> findApplicationHierarchy(List<File> dexes) {
        return new ArrayList<>();
    }

    public static String pickRealApplication(List<String[]> apps, String runtimeApp) {
        return runtimeApp;
    }

    public static String pickRealApplication(List<String[]> apps, String runtimeApp, String packageName) {
        return runtimeApp;
    }
}

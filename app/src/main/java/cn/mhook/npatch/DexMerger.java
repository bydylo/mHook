package cn.mhook.npatch;

import java.io.File;

public final class DexMerger {
    public interface Log {
        void log(String s);
    }

    private DexMerger() {
    }

    public static int merge(File dir, Log log) {
        if (log != null) log.log("DEX 合并模块未包含在此构建中");
        return 0;
    }
}

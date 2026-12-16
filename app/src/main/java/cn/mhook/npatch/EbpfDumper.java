package cn.mhook.npatch;

import android.content.Context;

import java.io.File;

public final class EbpfDumper {
    public interface Log {
        void log(String s);
    }

    public interface Tick {
        void onTick(int remainSec);
    }

    private EbpfDumper() {
    }

    public static int dump(Context context, String packageName, File outDir, int seconds, Log log, Tick tick) {
        if (log != null) log.log("eBPF 抓取模块未包含在此构建中");
        return 0;
    }
}

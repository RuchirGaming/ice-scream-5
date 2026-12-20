package com.bytedance.sdk.openadsdk.preload.geckox.g;

import android.os.Process;
import android.util.Pair;
import com.bytedance.sdk.openadsdk.preload.geckox.utils.FileLock;
import com.bytedance.sdk.openadsdk.preload.geckox.utils.d;
import com.bytedance.sdk.openadsdk.preload.geckox.utils.f;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: UsingLock.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class c {
    private static final Map<String, Pair<FileLock, AtomicLong>> a = new HashMap();

    public static void a(String str) throws Exception {
        synchronized (a) {
            Pair<FileLock, AtomicLong> pair = a.get(str);
            if (pair == null) {
                Pair<FileLock, AtomicLong> pair2 = new Pair<>(FileLock.a(str, Process.myPid()), new AtomicLong(0L));
                a.put(str, pair2);
                pair = pair2;
            }
            ((AtomicLong) pair.second).incrementAndGet();
        }
    }

    public static void b(String str) throws Exception {
        synchronized (a) {
            Pair<FileLock, AtomicLong> pair = a.get(str);
            if (pair == null) {
                throw new RuntimeException("using.lock illegal state");
            }
            long jDecrementAndGet = ((AtomicLong) pair.second).decrementAndGet();
            if (jDecrementAndGet < 0) {
                throw new RuntimeException("using.lock count illegal");
            }
            if (jDecrementAndGet == 0) {
                ((FileLock) pair.first).a();
                a.remove(str);
            }
        }
    }

    public static void c(String str) throws Exception {
        synchronized (a) {
            FileLock fileLockB = FileLock.b(str);
            if (fileLockB == null) {
                return;
            }
            Pair<FileLock, AtomicLong> pair = a.get(str);
            if (pair != null && ((AtomicLong) pair.second).get() != 0) {
                fileLockB.a();
                FileLock.a(str, Process.myPid());
                return;
            }
            File parentFile = new File(str).getParentFile();
            final File file = new File(parentFile.getAbsolutePath() + "--pending-delete");
            if (parentFile.renameTo(file)) {
                fileLockB.a();
                fileLockB.b();
                f.a().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.preload.geckox.g.c.1
                    @Override // java.lang.Runnable
                    public void run() {
                        d.a(file);
                    }
                });
            }
        }
    }
}

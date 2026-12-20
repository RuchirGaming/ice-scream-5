package com.bytedance.sdk.openadsdk.preload.geckox.g;

import com.bytedance.sdk.openadsdk.preload.geckox.utils.FileLock;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: ChannelUpdateLock.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class a {
    private static final Map<String, Lock> a = new HashMap();
    private FileLock b;
    private String c;

    private a(String str, FileLock fileLock) {
        this.c = str;
        this.b = fileLock;
    }

    public static a a(String str) throws Exception {
        synchronized (a) {
            Lock reentrantLock = a.get(str);
            if (reentrantLock == null) {
                reentrantLock = new ReentrantLock();
                a.put(str, reentrantLock);
            }
            if (!reentrantLock.tryLock()) {
                return null;
            }
            try {
                FileLock fileLockC = FileLock.c(str);
                if (fileLockC == null) {
                    reentrantLock.unlock();
                    return null;
                }
                return new a(str, fileLockC);
            } catch (Exception e) {
                reentrantLock.lock();
                com.bytedance.sdk.openadsdk.preload.geckox.utils.c.a(new RuntimeException(e));
                return null;
            }
        }
    }

    public void a() {
        synchronized (a) {
            try {
                this.b.a();
                this.b.b();
                a.get(this.c).unlock();
            } catch (Throwable th) {
                a.get(this.c).unlock();
                throw th;
            }
        }
    }
}

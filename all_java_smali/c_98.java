package com.bytedance.sdk.openadsdk.k.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.openadsdk.k.d;
import com.bytedance.sdk.openadsdk.k.e;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: DiskLruCache.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class c extends com.bytedance.sdk.openadsdk.k.a.a {
    public final File a;
    private final LinkedHashMap<String, File> b = new LinkedHashMap<>(0, 0.75f, true);
    private final ReentrantReadWriteLock c;
    private final ReentrantReadWriteLock.ReadLock d;
    private final ReentrantReadWriteLock.WriteLock e;
    private final Set<a> f;
    private volatile long g;
    private volatile float h;
    private final b i;
    private final Executor j;
    private final Runnable k;
    private final Handler l;

    /* JADX INFO: compiled from: DiskLruCache.java */
    public interface a {
        void a(String str);

        void a(Set<String> set);
    }

    public void a(a aVar) {
        if (aVar != null) {
            this.f.add(aVar);
        }
    }

    public c(File file) throws IOException {
        String str;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.c = reentrantReadWriteLock;
        this.d = reentrantReadWriteLock.readLock();
        this.e = this.c.writeLock();
        this.f = Collections.newSetFromMap(new ConcurrentHashMap());
        this.g = 104857600L;
        this.h = 0.5f;
        this.i = new b();
        this.j = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new ArrayBlockingQueue(4), new ThreadFactory() { // from class: com.bytedance.sdk.openadsdk.k.a.c.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable);
                thread.setName("DiskLruCache-cleanup-" + thread.getId());
                thread.setDaemon(true);
                return thread;
            }
        }, new RejectedExecutionHandler() { // from class: com.bytedance.sdk.openadsdk.k.a.c.2
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                if (e.c) {
                    Log.w("TAG_PROXY_DiskLruCache", "clean up command rejected!");
                }
            }
        });
        this.k = new Runnable() { // from class: com.bytedance.sdk.openadsdk.k.a.c.3
            @Override // java.lang.Runnable
            public void run() {
                c.this.j.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.k.a.c.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        c.this.b(c.this.g);
                    }
                });
            }
        };
        this.l = new Handler(Looper.getMainLooper());
        if (file == null || !file.exists() || !file.isDirectory() || !file.canRead() || !file.canWrite()) {
            if (file == null) {
                str = " dir null";
            } else {
                str = "exists: " + file.exists() + ", isDirectory: " + file.isDirectory() + ", canRead: " + file.canRead() + ", canWrite: " + file.canWrite();
            }
            throw new IOException("dir error!  " + str);
        }
        this.a = file;
        this.j.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.k.a.c.4
            @Override // java.lang.Runnable
            public void run() {
                c.this.b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        this.e.lock();
        try {
            File[] fileArrListFiles = this.a.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                final HashMap map = new HashMap(fileArrListFiles.length);
                ArrayList<File> arrayList = new ArrayList(fileArrListFiles.length);
                for (File file : fileArrListFiles) {
                    if (file.isFile()) {
                        arrayList.add(file);
                        map.put(file, Long.valueOf(file.lastModified()));
                    }
                }
                Collections.sort(arrayList, new Comparator<File>() { // from class: com.bytedance.sdk.openadsdk.k.a.c.5
                    @Override // java.util.Comparator
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public int compare(File file2, File file3) {
                        long jLongValue = ((Long) map.get(file2)).longValue() - ((Long) map.get(file3)).longValue();
                        if (jLongValue < 0) {
                            return -1;
                        }
                        return jLongValue > 0 ? 1 : 0;
                    }
                });
                for (File file2 : arrayList) {
                    this.b.put(a(file2), file2);
                }
            }
            this.e.unlock();
            c();
        } catch (Throwable th) {
            this.e.unlock();
            throw th;
        }
    }

    public void a(long j) {
        this.g = j;
        c();
    }

    private void c() {
        this.l.removeCallbacks(this.k);
        this.l.postDelayed(this.k, 10000L);
    }

    public void a() {
        d.c().d();
        Context contextA = e.a();
        if (contextA != null) {
            com.bytedance.sdk.openadsdk.k.b.c.a(contextA).a(0);
        }
        this.l.removeCallbacks(this.k);
        this.j.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.k.a.c.6
            @Override // java.lang.Runnable
            public void run() {
                c.this.b(0L);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.k.a.a
    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.i.a(str);
    }

    @Override // com.bytedance.sdk.openadsdk.k.a.a
    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.i.b(str);
    }

    @Override // com.bytedance.sdk.openadsdk.k.a.a
    public File c(String str) {
        this.d.lock();
        File file = this.b.get(str);
        this.d.unlock();
        if (file != null) {
            return file;
        }
        File file2 = new File(this.a, str);
        this.e.lock();
        this.b.put(str, file2);
        this.e.unlock();
        Iterator<a> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().a(str);
        }
        c();
        return file2;
    }

    @Override // com.bytedance.sdk.openadsdk.k.a.a
    public File d(String str) {
        if (!this.d.tryLock()) {
            return null;
        }
        File file = this.b.get(str);
        this.d.unlock();
        return file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x00e4 A[LOOP:3: B:41:0x00de->B:43:0x00e4, LOOP_END] */
    public void b(long j) {
        HashSet hashSet;
        Iterator<a> it;
        final HashSet hashSet2 = new HashSet();
        this.e.lock();
        long length = 0;
        HashSet hashSet3 = null;
        try {
            try {
                Iterator<Map.Entry<String, File>> it2 = this.b.entrySet().iterator();
                while (it2.hasNext()) {
                    length += it2.next().getValue().length();
                }
                if (length <= j) {
                    this.e.unlock();
                    return;
                }
                long j2 = (long) (j * this.h);
                hashSet = new HashSet();
                try {
                    for (Map.Entry<String, File> entry : this.b.entrySet()) {
                        File value = entry.getValue();
                        if (value == null || !value.exists()) {
                            hashSet.add(entry.getKey());
                        } else if (!this.i.c(a(value))) {
                            long length2 = value.length();
                            File file = new File(value.getAbsolutePath() + "-tmp");
                            if (value.renameTo(file)) {
                                hashSet2.add(file);
                                length -= length2;
                                hashSet.add(entry.getKey());
                            }
                        }
                        if (length <= j2) {
                            break;
                        }
                    }
                    Iterator it3 = hashSet.iterator();
                    while (it3.hasNext()) {
                        this.b.remove((String) it3.next());
                    }
                    this.e.unlock();
                } catch (Throwable th) {
                    th = th;
                    hashSet3 = hashSet;
                    th.printStackTrace();
                    this.e.unlock();
                    hashSet = hashSet3;
                }
                it = this.f.iterator();
                while (it.hasNext()) {
                    it.next().a(hashSet);
                }
                this.j.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.k.a.c.7
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it4 = hashSet2.iterator();
                        while (it4.hasNext()) {
                            try {
                                ((File) it4.next()).delete();
                            } catch (Throwable unused) {
                            }
                        }
                    }
                });
            } catch (Throwable th2) {
                th = th2;
            }
            th.printStackTrace();
            this.e.unlock();
            hashSet = hashSet3;
            it = this.f.iterator();
            while (it.hasNext()) {
                it.next().a(hashSet);
            }
            this.j.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.k.a.c.7
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it4 = hashSet2.iterator();
                    while (it4.hasNext()) {
                        try {
                            ((File) it4.next()).delete();
                        } catch (Throwable unused) {
                        }
                    }
                }
            });
        } catch (Throwable th3) {
            this.e.unlock();
            throw th3;
        }
    }

    private String a(File file) {
        return file.getName();
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    private static final class b {
        private final Map<String, Integer> a;

        private b() {
            this.a = new HashMap();
        }

        synchronized void a(String str) {
            if (!TextUtils.isEmpty(str)) {
                Integer num = this.a.get(str);
                if (num == null) {
                    this.a.put(str, 1);
                } else {
                    this.a.put(str, Integer.valueOf(num.intValue() + 1));
                }
            }
        }

        synchronized void b(String str) {
            Integer num;
            if (!TextUtils.isEmpty(str) && (num = this.a.get(str)) != null) {
                if (num.intValue() == 1) {
                    this.a.remove(str);
                } else {
                    this.a.put(str, Integer.valueOf(num.intValue() - 1));
                }
            }
        }

        synchronized boolean c(String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return this.a.containsKey(str);
        }
    }
}

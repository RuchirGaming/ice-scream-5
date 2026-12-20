package com.bytedance.sdk.openadsdk.core.c;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.openadsdk.core.h.e;
import com.bytedance.sdk.openadsdk.core.n;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: compiled from: FrequentCallController.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class a {
    private static volatile a a;
    private static volatile boolean b;
    private static volatile long c;
    private Handler e;
    private final Queue<C0059a> d = new LinkedList();
    private final e f = n.h();

    private a() {
    }

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a();
                }
            }
        }
        return a;
    }

    private synchronized boolean b(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iH = this.f.h();
        long jG = this.f.g();
        if (this.d.size() > 0 && this.d.size() >= iH) {
            long jAbs = Math.abs(jCurrentTimeMillis - this.d.peek().a);
            if (jAbs <= jG) {
                b(jG - jAbs);
                return true;
            }
            this.d.poll();
            this.d.offer(new C0059a(jCurrentTimeMillis, str));
        } else {
            this.d.offer(new C0059a(jCurrentTimeMillis, str));
        }
        return false;
    }

    public synchronized boolean a(String str) {
        if (b(str)) {
            a(true);
            a(c);
        } else {
            a(false);
        }
        return b;
    }

    private synchronized void a(long j) {
        if (this.e == null) {
            this.e = new Handler(Looper.getMainLooper());
        }
        this.e.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.c.a.1
            @Override // java.lang.Runnable
            public void run() {
                a.this.a(false);
            }
        }, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(boolean z) {
        b = z;
    }

    public synchronized boolean b() {
        return b;
    }

    private synchronized void b(long j) {
        c = j;
    }

    public synchronized String c() {
        String str;
        HashMap map = new HashMap();
        for (C0059a c0059a : this.d) {
            if (map.containsKey(c0059a.b)) {
                map.put(c0059a.b, Integer.valueOf(((Integer) map.get(c0059a.b)).intValue() + 1));
            } else {
                map.put(c0059a.b, 1);
            }
        }
        int i = Integer.MIN_VALUE;
        str = "";
        for (String str2 : map.keySet()) {
            int iIntValue = ((Integer) map.get(str2)).intValue();
            if (i < iIntValue) {
                str = str2;
                i = iIntValue;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.c.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FrequentCallController.java */
    private static class C0059a {
        private final long a;
        private final String b;

        private C0059a(long j, String str) {
            this.a = j;
            this.b = str;
        }
    }
}

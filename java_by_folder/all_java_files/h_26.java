package com.bytedance.sdk.openadsdk.d;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.sdk.openadsdk.d.j;
import com.yodo1.nohttp.db.BasicSQLHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: AdEventThread.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class h<T extends j> extends HandlerThread implements Handler.Callback {
    public static String a = "AdEventThread";
    public static String b = "ttad_bk";
    public final f<T> c;
    public com.bytedance.sdk.openadsdk.core.o<T> d;
    public final List<T> e;
    public long f;
    public boolean g;
    public int h;
    public Handler i;
    public final a j;
    public final b k;
    private final h<T>.c l;

    /* JADX INFO: compiled from: AdEventThread.java */
    public interface a {
        boolean a();
    }

    public h(f<T> fVar, com.bytedance.sdk.openadsdk.core.o<T> oVar, b bVar, a aVar) {
        this(b, a, fVar, oVar, bVar, aVar);
    }

    public h(String str, String str2, f<T> fVar, com.bytedance.sdk.openadsdk.core.o<T> oVar, b bVar, a aVar) {
        super(str);
        this.l = new c();
        a = str2;
        this.k = bVar;
        this.j = aVar;
        this.c = fVar;
        this.d = oVar;
        this.e = Collections.synchronizedList(new LinkedList());
        if (com.bytedance.sdk.openadsdk.core.n.a() != null) {
            com.bytedance.sdk.openadsdk.core.n.a().registerReceiver(this.l, new IntentFilter(com.bytedance.sdk.openadsdk.utils.b.a));
        }
    }

    @Override // android.os.HandlerThread
    protected void onLooperPrepared() {
        this.f = System.currentTimeMillis();
        this.i = new Handler(getLooper(), this);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case 1:
                a((j) message.obj);
                break;
            case 2:
                e();
                break;
            case 3:
                d();
                break;
            case 4:
                c();
                break;
            case 5:
                a();
                break;
            case 6:
                b();
                break;
        }
        return true;
    }

    private void a() {
        this.c.a(this.k.d, this.k.e);
        this.g = this.c.a();
        this.h = this.c.b();
        if (this.g) {
            a("onHandleInitEvent serverBusy, retryCount = " + this.h);
            i();
            return;
        }
        b(this.c.a(50, BasicSQLHelper.ID));
        a("onHandleInitEvent cacheData count = " + this.e.size());
        f();
    }

    private void b() {
        this.c.a(this.k.d, this.k.e);
        this.g = this.c.a();
        this.h = this.c.b();
        if (this.g) {
            a("onHandleInitEvent serverBusy, retryCount = " + this.h);
            i();
            return;
        }
        b(this.c.a(50, BasicSQLHelper.ID));
        c(this.e);
        a("onHandleInitEvent cacheData count = " + this.e.size());
        f();
    }

    private void b(List<T> list) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    HashSet hashSet = new HashSet();
                    Iterator<T> it = this.e.iterator();
                    while (it.hasNext()) {
                        hashSet.add(it.next().b());
                    }
                    for (T t : list) {
                        if (!hashSet.contains(t.b())) {
                            this.e.add(t);
                        }
                    }
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        a("reloadCacheList adEventList is empty======");
    }

    private void c() {
        if (!this.j.a()) {
            a(4, this.k.c);
            a("onHandleServerBusyRetryEvent, no net");
            return;
        }
        List<T> listA = this.c.a(50, BasicSQLHelper.ID);
        if (com.bytedance.sdk.openadsdk.utils.o.a(listA)) {
            a("onHandleServerBusyRetryEvent, empty list start routine");
            o();
            k();
            return;
        }
        i iVarA = a(listA);
        if (iVarA != null) {
            if (iVarA.a) {
                a("onHandleServerBusyRetryEvent, success");
                h();
                g();
                return;
            }
            if (a(iVarA)) {
                int i = this.h + 1;
                this.h = i;
                this.c.a(i);
                this.c.a(listA, this.k.d, this.k.e);
                i();
                a("onHandleServerBusyRetryEvent, serverbusy, count = " + this.h);
                return;
            }
            if (b(iVarA)) {
                h();
                g();
            } else {
                j();
            }
        }
    }

    public i a(List<T> list) {
        if (this.d == null) {
            com.bytedance.sdk.openadsdk.core.n.f();
        }
        com.bytedance.sdk.openadsdk.core.o<T> oVar = this.d;
        if (oVar == null) {
            return null;
        }
        return oVar.a(list);
    }

    private void d() {
        if (this.g) {
            return;
        }
        a("onHandleRoutineRetryEvent");
        f();
    }

    private void e() {
        if (this.g) {
            return;
        }
        a("onHandleRoutineUploadEvent");
        f();
    }

    private void a(T t) {
        com.bytedance.sdk.openadsdk.utils.q.b("ReportEvent", "execute onHandleReceivedAdEvent()  start...");
        this.c.a(t);
        if (this.g) {
            return;
        }
        a("onHandleReceivedAdEvent");
        this.e.add(t);
        c(this.e);
        com.bytedance.sdk.openadsdk.utils.q.b("ReportEvent", "execute onHandleReceivedAdEvent() ... mIsServerBusy =" + this.g);
        if (n()) {
            com.bytedance.sdk.openadsdk.utils.q.b("ReportEvent", "execute onHandleReceivedAdEvent()  needUploadRoutine ... upload ");
            f();
        }
    }

    private void c(List<T> list) {
        if (list == null) {
            return;
        }
        if (list.size() <= 75) {
            a("start and return, checkAndDeleteEvent local size:" + list.size() + "less than:75");
            return;
        }
        int size = list.size() - 50;
        a("start checkAndDeleteEvent local size,deleteCnt:" + list.size() + "," + size);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < size; i++) {
            arrayList.add(list.get(i));
        }
        list.removeAll(arrayList);
        a("end checkAndDeleteEvent local size:" + list.size());
    }

    private void f() {
        com.bytedance.sdk.openadsdk.utils.q.c("ReportEvent", "execute doRoutineUpload ... start ");
        this.i.removeMessages(3);
        this.i.removeMessages(2);
        this.i.removeMessages(6);
        com.bytedance.sdk.openadsdk.utils.q.c("ReportEvent", "execute doRoutineUpload ... ListUtils.isEmpty(mCacheList) :" + com.bytedance.sdk.openadsdk.utils.o.a(this.e));
        if (com.bytedance.sdk.openadsdk.utils.o.a(this.e)) {
            this.f = System.currentTimeMillis();
            k();
            return;
        }
        if (!this.j.a()) {
            com.bytedance.sdk.openadsdk.utils.q.c("ReportEvent", "execute doRoutineUpload ...no network, wait retry ");
            j();
            return;
        }
        i iVarA = a(this.e);
        if (iVarA != null) {
            if (iVarA.a) {
                com.bytedance.sdk.openadsdk.utils.q.c("ReportEvent", "doRoutineUpload success");
                h();
                g();
            } else {
                if (a(iVarA)) {
                    l();
                    return;
                }
                if (b(iVarA)) {
                    h();
                    g();
                } else {
                    if (this.g) {
                        return;
                    }
                    j();
                }
            }
        }
    }

    private void g() {
        this.f = System.currentTimeMillis();
        o();
        k();
    }

    private void h() {
        this.c.a(this.e);
        this.e.clear();
    }

    private void i() {
        a(4, m());
    }

    private void j() {
        a(3, this.k.c);
    }

    private void k() {
        a(2, this.k.b);
    }

    private void a(int i, long j) {
        Message messageObtainMessage = this.i.obtainMessage();
        messageObtainMessage.what = i;
        this.i.sendMessageDelayed(messageObtainMessage, j);
    }

    private void l() {
        this.g = true;
        this.c.a(true);
        this.e.clear();
        this.i.removeMessages(3);
        this.i.removeMessages(2);
        i();
    }

    private long m() {
        return ((long) ((this.h % 3) + 1)) * this.k.f;
    }

    private static boolean a(i iVar) {
        return iVar.b == 509;
    }

    private static boolean b(i iVar) {
        return iVar.d;
    }

    private boolean n() {
        return !this.g && (this.e.size() >= this.k.a || System.currentTimeMillis() - this.f >= this.k.b);
    }

    private void o() {
        this.g = false;
        this.c.a(false);
        this.h = 0;
        this.c.a(0);
        this.i.removeMessages(4);
    }

    private void a(String str) {
        com.bytedance.sdk.openadsdk.utils.q.c(a, str);
    }

    /* JADX INFO: compiled from: AdEventThread.java */
    public static class b {
        final int a;
        final long b;
        final long c;
        final int d;
        final long e;
        final long f;

        b(int i, long j, long j2, int i2, long j3, long j4) {
            this.a = i;
            this.b = j;
            this.c = j2;
            this.d = i2;
            this.e = j3;
            this.f = j4;
        }

        public static b a() {
            return new b(1, 120000L, 15000L, 5, 172800000L, 300000L);
        }

        public static b b() {
            return new b(3, 120000L, 15000L, 5, 172800000L, 300000L);
        }
    }

    /* JADX INFO: compiled from: AdEventThread.java */
    private class c extends BroadcastReceiver {
        private c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            com.bytedance.sdk.openadsdk.utils.q.c(h.a, "onReceive: timer event");
            if (h.this.i == null) {
                return;
            }
            h.this.i.removeMessages(6);
            Message messageObtainMessage = h.this.i.obtainMessage();
            messageObtainMessage.what = 6;
            h.this.i.sendMessage(messageObtainMessage);
        }
    }
}

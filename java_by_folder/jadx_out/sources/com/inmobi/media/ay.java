package com.inmobi.media;

import android.content.ContentValues;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.inmobi.media.gm.a;
import com.ironsource.environment.TokenConstants;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: ClickManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ay implements fb.c {
    private static ExecutorService b;
    private static b c;
    private static HandlerThread d;
    private static ax f;
    private static ez.d h;
    private long j = 0;
    private final e k = new e() { // from class: com.inmobi.media.ay.7
        @Override // com.inmobi.media.ay.e
        public final void a(aw awVar) {
            if (awVar != null) {
                String unused = ay.a;
                ax unused2 = ay.f;
                ax.a(awVar);
            }
        }

        @Override // com.inmobi.media.ay.e
        public final void b(aw awVar) {
            if (awVar != null) {
                String unused = ay.a;
                ay.a(awVar);
                ay.this.b();
            }
        }
    };
    private static final String a = ay.class.getSimpleName();
    private static List<aw> e = new ArrayList();
    private static AtomicBoolean g = new AtomicBoolean(false);
    private static final Object i = new Object();

    /* JADX INFO: compiled from: ClickManager.java */
    static class a {
        static final ay a = new ay();
    }

    /* JADX INFO: compiled from: ClickManager.java */
    interface e {
        void a(aw awVar);

        void b(aw awVar);
    }

    public static ay a() {
        return a.a;
    }

    @Override // com.inmobi.media.fb.c
    public void a(fa faVar) {
        h = ((ez) faVar).imai;
    }

    public void b() {
        try {
            if (hb.a()) {
                synchronized (i) {
                    if (g.compareAndSet(false, true)) {
                        if (d == null) {
                            HandlerThread handlerThread = new HandlerThread("pingHandlerThread");
                            d = handlerThread;
                            handlerThread.start();
                        }
                        if (c == null) {
                            c = new b(d.getLooper());
                        }
                        if (ax.a()) {
                            g.set(false);
                            i();
                        } else {
                            Message messageObtain = Message.obtain();
                            messageObtain.what = 1;
                            c.sendMessage(messageObtain);
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.inmobi.media.ay$1] */
    public void a(final String str, final boolean z) {
        new Thread() { // from class: com.inmobi.media.ay.1
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                try {
                    if (((fn) fb.a(TokenConstants.MINIMIZED_IS_ROOT_DEVICE, gu.f(), null)).i()) {
                        return;
                    }
                    aw awVar = new aw(str, z, false, ay.h.maxRetries + 1);
                    String unused = ay.a;
                    ay.a(ay.this, awVar);
                } catch (Exception unused2) {
                    String unused3 = ay.a;
                }
            }
        }.start();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.inmobi.media.ay$2] */
    public void a(final String str, final Map<String, String> map, final boolean z) {
        new Thread() { // from class: com.inmobi.media.ay.2
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                try {
                    if (((fn) fb.a(TokenConstants.MINIMIZED_IS_ROOT_DEVICE, gu.f(), null)).i()) {
                        return;
                    }
                    aw awVar = new aw(str, (Map<String, String>) map, z, ay.h.maxRetries + 1);
                    String unused = ay.a;
                    ay.a(ay.this, awVar);
                } catch (Exception e2) {
                    String unused2 = ay.a;
                    fq.a().a(new gq(e2));
                }
            }
        }.start();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.inmobi.media.ay$3] */
    public void b(final String str, final boolean z) {
        new Thread() { // from class: com.inmobi.media.ay.3
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                try {
                    if (((fn) fb.a(TokenConstants.MINIMIZED_IS_ROOT_DEVICE, gu.f(), null)).i()) {
                        return;
                    }
                    aw awVar = new aw(str, z, true, ay.h.maxRetries + 1);
                    String unused = ay.a;
                    ay.a(ay.this, awVar);
                } catch (Exception unused2) {
                    String unused3 = ay.a;
                }
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void i() {
        try {
            g.set(false);
            synchronized (i) {
                if (!g.get() && d != null) {
                    d.getLooper().quit();
                    d.interrupt();
                    d = null;
                    c = null;
                }
            }
        } catch (Exception unused) {
        }
    }

    public ay() {
        try {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 5, 5L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new gz(a));
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            b = threadPoolExecutor;
            HandlerThread handlerThread = new HandlerThread("pingHandlerThread");
            d = handlerThread;
            handlerThread.start();
            c = new b(d.getLooper());
            h = ((ez) fb.a("ads", gu.f(), this)).imai;
            f = new ax();
            hf.a().a(new hf.c() { // from class: com.inmobi.media.ay.5
                @Override // com.inmobi.media.hf.c
                public final void a(boolean z) {
                    if (z) {
                        ay.this.b();
                    }
                }
            });
            if (Build.VERSION.SDK_INT >= 23) {
                hf.a().a("android.os.action.DEVICE_IDLE_MODE_CHANGED", new hf.c() { // from class: com.inmobi.media.ay.6
                    @Override // com.inmobi.media.hf.c
                    public final void a(boolean z) {
                        if (z) {
                            return;
                        }
                        ay.this.b();
                    }
                });
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: compiled from: ClickManager.java */
    static final class d {
        private e a;

        public d(e eVar) {
            this.a = eVar;
        }

        public final void a(aw awVar) {
            try {
                gh ghVar = new gh("GET", awVar.b);
                HashMap mapC = ay.c(awVar);
                if (!mapC.isEmpty()) {
                    ghVar.a(mapC);
                }
                ghVar.w = false;
                ghVar.q = false;
                ghVar.b(awVar.c);
                ghVar.o = awVar.i;
                ghVar.m = ay.h.pingTimeout * 1000;
                ghVar.n = ay.h.pingTimeout * 1000;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                gi giVarA = new gk(ghVar).a();
                try {
                    ic.a().a(ghVar.h());
                    ic.a().b(giVarA.d());
                    ic.a().c(SystemClock.elapsedRealtime() - jElapsedRealtime);
                } catch (Exception unused) {
                    String unused2 = ay.a;
                }
                if (!giVarA.a()) {
                    this.a.a(awVar);
                    return;
                }
                int i = giVarA.a.a;
                if (-9 == i) {
                    this.a.a(awVar);
                } else if (!awVar.i && (303 == i || 302 == i)) {
                    this.a.a(awVar);
                } else {
                    this.a.b(awVar);
                }
            } catch (Exception unused3) {
                String unused4 = ay.a;
                e eVar = this.a;
                new gg(-1, "Unknown error");
                eVar.b(awVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static HashMap<String, String> c(aw awVar) {
        HashMap<String, String> map = new HashMap<>();
        try {
            int i2 = (h.maxRetries - awVar.f) + 1;
            if (i2 > 0) {
                map.put("X-im-retry-count", String.valueOf(i2));
            }
        } catch (Exception unused) {
        }
        return map;
    }

    /* JADX INFO: compiled from: ClickManager.java */
    static final class c {
        e a;

        public c(e eVar) {
            this.a = eVar;
        }

        public final void a(aw awVar) {
            awVar.g.set(false);
            Handler handler = new Handler(Looper.getMainLooper());
            handler.post(new AnonymousClass1(awVar, handler));
        }

        /* JADX INFO: renamed from: com.inmobi.media.ay$c$1, reason: invalid class name */
        /* JADX INFO: compiled from: ClickManager.java */
        final class AnonymousClass1 implements Runnable {
            final /* synthetic */ aw a;
            final /* synthetic */ Handler b;

            AnonymousClass1(aw awVar, Handler handler) {
                this.a = awVar;
                this.b = handler;
            }

            @Override // java.lang.Runnable
            public final void run() {
                gh ghVar = new gh("GET", this.a.b);
                ghVar.w = false;
                ghVar.q = false;
                HashMap mapC = ay.c(this.a);
                if (!mapC.isEmpty()) {
                    ghVar.a(mapC);
                }
                gm gmVar = new gm(ghVar, new C01531());
                try {
                    gmVar.c = gmVar.new a(gu.c());
                    gmVar.c.setWebViewClient(gmVar.b);
                    gmVar.c.getSettings().setJavaScriptEnabled(true);
                    gmVar.c.getSettings().setCacheMode(2);
                    gmVar.c.loadUrl(gmVar.a.f(), gmVar.a.e());
                } catch (Exception unused) {
                }
            }

            /* JADX INFO: renamed from: com.inmobi.media.ay$c$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: ClickManager.java */
            final class C01531 extends WebViewClient {
                AtomicBoolean a = new AtomicBoolean(false);
                boolean b;
                boolean c;

                C01531() {
                }

                @Override // android.webkit.WebViewClient
                public final void onPageStarted(final WebView webView, String str, Bitmap bitmap) {
                    this.c = true;
                    this.b = false;
                    new Thread(new Runnable() { // from class: com.inmobi.media.ay.c.1.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                Thread.sleep(ay.h.pingTimeout * 1000);
                            } catch (InterruptedException unused) {
                            }
                            if (C01531.this.a.get()) {
                                return;
                            }
                            String unused2 = ay.a;
                            AnonymousClass1.this.a.g.set(true);
                            AnonymousClass1.this.b.post(new Runnable() { // from class: com.inmobi.media.ay.c.1.1.1.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    try {
                                        gm.a aVar = (gm.a) webView;
                                        if (aVar == null || aVar.a) {
                                            return;
                                        }
                                        webView.stopLoading();
                                    } catch (Throwable th) {
                                        fq.a().a(new gq(th));
                                    }
                                }
                            });
                            c.this.a.b(AnonymousClass1.this.a);
                        }
                    }).start();
                }

                @Override // android.webkit.WebViewClient
                public final void onPageFinished(WebView webView, String str) {
                    this.a.set(true);
                    if (this.b || AnonymousClass1.this.a.g.get()) {
                        return;
                    }
                    c.this.a.a(AnonymousClass1.this.a);
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedError(WebView webView, int i, String str, String str2) {
                    this.b = true;
                    c.this.a.b(AnonymousClass1.this.a);
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    this.b = true;
                    c.this.a.b(AnonymousClass1.this.a);
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                    this.b = true;
                    c.this.a.b(AnonymousClass1.this.a);
                }

                @Override // android.webkit.WebViewClient
                public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                    return (Build.VERSION.SDK_INT < 21 || AnonymousClass1.this.a.i || webResourceRequest.getUrl().toString().equals(AnonymousClass1.this.a.b)) ? false : true;
                }

                @Override // android.webkit.WebViewClient
                public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                    return (AnonymousClass1.this.a.i || str.equals(AnonymousClass1.this.a.b)) ? false : true;
                }

                @Override // android.webkit.WebViewClient
                public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                    if (Build.VERSION.SDK_INT < 26) {
                        return false;
                    }
                    webView.destroy();
                    return true;
                }
            }
        }
    }

    /* JADX INFO: compiled from: ClickManager.java */
    final class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) throws Throwable {
            try {
                int i = message.what;
                int i2 = 3;
                if (i == 1) {
                    String string = null;
                    if (((fn) fb.a(TokenConstants.MINIMIZED_IS_ROOT_DEVICE, gu.f(), null)).i()) {
                        return;
                    }
                    ax unused = ay.f;
                    int i3 = ay.h.maxEventBatch;
                    int i4 = ay.h.pingInterval;
                    ArrayList arrayList = new ArrayList();
                    go goVarA = go.a();
                    if (goVarA.a(TJAdUnitConstants.String.CLICK) != 0) {
                        if (-1 != i3) {
                            string = Integer.toString(i3);
                        }
                        List<ContentValues> listA = goVarA.a(TJAdUnitConstants.String.CLICK, ax.a, null, null, "ts", "ts < " + (System.currentTimeMillis() - ((long) i4)), "ts ASC ", string);
                        goVarA.b();
                        Iterator<ContentValues> it = listA.iterator();
                        while (it.hasNext()) {
                            arrayList.add(ax.a(it.next()));
                        }
                    }
                    List unused2 = ay.e = arrayList;
                    if (ay.e.isEmpty()) {
                        ax unused3 = ay.f;
                        if (ax.a()) {
                            ay.g.set(false);
                            return;
                        }
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 1;
                        sendMessageDelayed(messageObtain, ay.h.pingInterval * 1000);
                        return;
                    }
                    String unused4 = ay.a;
                    Iterator it2 = ay.e.iterator();
                    while (it2.hasNext()) {
                        it2.next();
                        String unused5 = ay.a;
                    }
                    aw awVar = (aw) ay.e.get(0);
                    Message messageObtain2 = Message.obtain();
                    messageObtain2.what = awVar.h ? 3 : 2;
                    messageObtain2.obj = awVar;
                    long jCurrentTimeMillis = System.currentTimeMillis() - awVar.d;
                    if (jCurrentTimeMillis < ay.h.pingInterval * 1000) {
                        sendMessageDelayed(messageObtain2, ((long) (ay.h.pingInterval * 1000)) - jCurrentTimeMillis);
                        return;
                    } else {
                        sendMessage(messageObtain2);
                        return;
                    }
                }
                if (i == 2) {
                    if (!hb.a()) {
                        ay.g.set(false);
                        ay.i();
                        return;
                    }
                    aw awVar2 = (aw) message.obj;
                    if (awVar2.f != 0 && !awVar2.a(ay.h.pingCacheExpiry)) {
                        if ((ay.h.maxRetries - awVar2.f) + 1 == 0) {
                            String unused6 = ay.a;
                        } else {
                            String unused7 = ay.a;
                        }
                        new d(new e() { // from class: com.inmobi.media.ay.b.1
                            @Override // com.inmobi.media.ay.e
                            public final void a(aw awVar3) {
                                b.a(b.this, awVar3);
                            }

                            @Override // com.inmobi.media.ay.e
                            public final void b(aw awVar3) {
                                String unused8 = ay.a;
                                ay.a(awVar3);
                                b.this.b(awVar3);
                            }
                        }).a(awVar2);
                        return;
                    }
                    a(awVar2);
                    return;
                }
                if (i == 3) {
                    if (!hb.a()) {
                        ay.g.set(false);
                        ay.i();
                        return;
                    }
                    aw awVar3 = (aw) message.obj;
                    if (awVar3.f != 0 && !awVar3.a(ay.h.pingCacheExpiry)) {
                        if ((ay.h.maxRetries - awVar3.f) + 1 == 0) {
                            String unused8 = ay.a;
                        } else {
                            String unused9 = ay.a;
                        }
                        new c(new e() { // from class: com.inmobi.media.ay.b.2
                            @Override // com.inmobi.media.ay.e
                            public final void a(aw awVar4) {
                                b.a(b.this, awVar4);
                            }

                            @Override // com.inmobi.media.ay.e
                            public final void b(aw awVar4) {
                                String unused10 = ay.a;
                                ay.a(awVar4);
                                b.this.b(awVar4);
                            }
                        }).a(awVar3);
                        return;
                    }
                    a(awVar3);
                    return;
                }
                if (i != 4) {
                    String unused10 = ay.a;
                    int i5 = message.what;
                    return;
                }
                aw awVar4 = (aw) message.obj;
                String unused11 = ay.a;
                ax unused12 = ay.f;
                ax.a(awVar4);
                ay.e.remove(awVar4);
                if (ay.e.isEmpty()) {
                    ax unused13 = ay.f;
                    if (ax.a()) {
                        String unused14 = ay.a;
                        ay.g.set(false);
                        return;
                    } else {
                        Message messageObtain3 = Message.obtain();
                        messageObtain3.what = 1;
                        sendMessage(messageObtain3);
                        return;
                    }
                }
                aw awVar5 = (aw) ay.e.get(0);
                Message messageObtain4 = Message.obtain();
                if (!awVar5.h) {
                    i2 = 2;
                }
                messageObtain4.what = i2;
                messageObtain4.obj = awVar5;
                sendMessage(messageObtain4);
            } catch (Exception unused15) {
                String unused16 = ay.a;
            }
        }

        private void a(aw awVar) {
            String unused = ay.a;
            b(awVar);
            ax unused2 = ay.f;
            ax.a(awVar);
            ay.e.remove(awVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(aw awVar) {
            int iIndexOf = ay.e.indexOf(awVar);
            if (-1 != iIndexOf) {
                aw awVar2 = (aw) ay.e.get(iIndexOf == ay.e.size() + (-1) ? 0 : iIndexOf + 1);
                Message messageObtain = Message.obtain();
                messageObtain.what = awVar2.h ? 3 : 2;
                messageObtain.obj = awVar2;
                if (System.currentTimeMillis() - awVar2.d < ay.h.pingInterval * 1000) {
                    sendMessageDelayed(messageObtain, ay.h.pingInterval * 1000);
                } else {
                    sendMessage(messageObtain);
                }
            }
        }

        static /* synthetic */ void a(b bVar, aw awVar) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 4;
            messageObtain.obj = awVar;
            bVar.sendMessage(messageObtain);
        }
    }

    static /* synthetic */ void a(ay ayVar, final aw awVar) {
        f.a(awVar, h.maxDbEvents);
        if (!hb.a()) {
            g.set(false);
            i();
        } else {
            b.submit(new Runnable() { // from class: com.inmobi.media.ay.4
                @Override // java.lang.Runnable
                public final void run() {
                    ay.this.j = SystemClock.elapsedRealtime();
                    if (awVar.h) {
                        new c(ay.this.k).a(awVar);
                    } else {
                        new d(ay.this.k).a(awVar);
                    }
                }
            });
        }
    }

    static /* synthetic */ void a(aw awVar) {
        if (awVar.f > 0) {
            awVar.f--;
            awVar.d = System.currentTimeMillis();
            go goVarA = go.a();
            goVarA.b(TJAdUnitConstants.String.CLICK, ax.b(awVar), "id = ?", new String[]{String.valueOf(awVar.a)});
            goVarA.b();
        }
    }
}

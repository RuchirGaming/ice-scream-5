package com.inmobi.media;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.ironsource.environment.TokenConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: ConfigComponent.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class fb {
    public static AtomicBoolean b;
    public static CopyOnWriteArrayList<fa> c;
    private static a f;
    private static final String d = fb.class.getSimpleName();
    public static boolean a = false;
    private static Map<fa, ArrayList<WeakReference<c>>> e = new HashMap();

    /* JADX INFO: compiled from: ConfigComponent.java */
    public interface c {
        void a(fa faVar);
    }

    static {
        HandlerThread handlerThread = new HandlerThread("ConfigBootstrapHandler");
        handlerThread.start();
        f = new a(handlerThread.getLooper());
        b = new AtomicBoolean(false);
        c = new CopyOnWriteArrayList<>();
    }

    public static void a() {
        if (b.getAndSet(true)) {
            return;
        }
        new fc();
        c.addAll(fc.a());
        a(TokenConstants.MINIMIZED_IS_ROOT_DEVICE, gu.f(), null);
    }

    public static void b() {
        if (b.getAndSet(false)) {
            c.clear();
            f.sendEmptyMessage(5);
        }
    }

    public static fa a(String str, String str2, c cVar) {
        fa faVarA = fa.a(str, str2);
        if (str2 == null) {
            return faVarA;
        }
        Message messageObtainMessage = f.obtainMessage();
        messageObtainMessage.what = 0;
        messageObtainMessage.obj = new fe(faVarA, cVar);
        f.sendMessage(messageObtainMessage);
        if (!c.isEmpty()) {
            for (fa faVar : c) {
                if (faVar.equals(faVarA)) {
                    return faVar;
                }
            }
        }
        return faVarA;
    }

    public static void a(String str) {
        new fc();
        fn fnVar = (fn) fc.a(TokenConstants.MINIMIZED_IS_ROOT_DEVICE, str);
        String str2 = fnVar.latestSdkInfo.version;
        String str3 = fnVar.latestSdkInfo.url;
        if (str2.trim().length() == 0 || !b(gv.b(), str2.trim())) {
            return;
        }
        ha.a((byte) 2, d, "A newer version (version " + str2 + ") of the InMobi SDK is available! You are currently on an older version (Version " + gv.b() + "). Please download the latest InMobi SDK from " + str3);
    }

    private static boolean a(long j, long j2) {
        return System.currentTimeMillis() - j > j2 * 1000;
    }

    private static void b(fa faVar) {
        Message messageObtainMessage = f.obtainMessage();
        messageObtainMessage.what = 1;
        messageObtainMessage.obj = faVar;
        f.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: compiled from: ConfigComponent.java */
    static class b {
        final String a;
        final String b;

        b(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a.equals(bVar.a) && this.b.equals(bVar.b);
        }

        public final int hashCode() {
            return this.a.hashCode() + this.b.hashCode();
        }
    }

    /* JADX INFO: compiled from: ConfigComponent.java */
    static final class a extends Handler implements ff.a {
        private List<fa> a;
        private Map<b, Map<String, fa>> b;
        private Map<String, fa> c;
        private ExecutorService d;

        a(Looper looper) {
            super(looper);
            this.a = new ArrayList();
            this.b = new HashMap();
            this.c = new HashMap();
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = 0;
            boolean z = true;
            switch (message.what) {
                case 0:
                    fe feVar = (fe) message.obj;
                    fa faVar = feVar.a;
                    if (!fb.b.get()) {
                        String unused = fb.d;
                        faVar.b();
                    } else {
                        fb.a(faVar, feVar.b);
                        if (faVar.g() == null) {
                            String unused2 = fb.d;
                            faVar.b();
                        } else {
                            fb.a(faVar.b(), faVar.g());
                        }
                    }
                    break;
                case 1:
                    fa faVar2 = (fa) message.obj;
                    if (faVar2.g() == null) {
                        String unused3 = fb.d;
                        faVar2.b();
                    } else {
                        String strB = faVar2.b();
                        String strG = faVar2.g();
                        new fc();
                        b bVar = new b(((fn) fc.a(TokenConstants.MINIMIZED_IS_ROOT_DEVICE, strG)).b(strB), strG);
                        if (this.b.get(bVar) != null && this.b.get(bVar).containsKey(strB)) {
                            i = 1;
                        }
                        Map<String, fa> map = this.c;
                        int i2 = (map == null || !map.containsKey(strB)) ? i : 1;
                        String unused4 = fb.d;
                        faVar2.b();
                        if (i2 != 0) {
                            String unused5 = fb.d;
                            faVar2.b();
                        } else {
                            this.a.add(faVar2);
                            if (!hasMessages(2)) {
                                Message messageObtain = Message.obtain();
                                messageObtain.what = 2;
                                messageObtain.obj = faVar2.g();
                                sendMessage(messageObtain);
                            }
                        }
                    }
                    break;
                case 2:
                    new fc();
                    sendEmptyMessageDelayed(3, ((fn) fc.a(TokenConstants.MINIMIZED_IS_ROOT_DEVICE, (String) message.obj)).waitTime * 1000);
                    break;
                case 3:
                    List<fa> list = this.a;
                    while (i < list.size()) {
                        fa faVar3 = list.get(i);
                        if (faVar3.g() != null) {
                            new fc();
                            b bVar2 = new b(((fn) fc.a(TokenConstants.MINIMIZED_IS_ROOT_DEVICE, faVar3.g())).b(faVar3.b()), faVar3.g());
                            HashMap map2 = (HashMap) this.b.get(bVar2);
                            if (map2 == null) {
                                map2 = new HashMap();
                                this.b.put(bVar2, map2);
                            }
                            map2.put(faVar3.b(), faVar3);
                        }
                        i++;
                    }
                    this.a.clear();
                    ExecutorService executorService = this.d;
                    if (executorService == null || executorService.isShutdown()) {
                        this.d = Executors.newFixedThreadPool(1, new gz(fb.d));
                        sendEmptyMessage(4);
                    }
                    break;
                case 4:
                    if (this.b.isEmpty()) {
                        String unused6 = fb.d;
                        sendEmptyMessage(5);
                    } else {
                        Map.Entry<b, Map<String, fa>> next = this.b.entrySet().iterator().next();
                        this.c = next.getValue();
                        this.b.remove(next.getKey());
                        b key = next.getKey();
                        Map<String, fa> mapA = this.c;
                        String str = next.getKey().b;
                        new fc();
                        fn fnVar = (fn) fc.a(TokenConstants.MINIMIZED_IS_ROOT_DEVICE, str);
                        int iH = fnVar.h();
                        int iE = fnVar.e();
                        hy hyVar = new hy(fnVar.f());
                        boolean zF = hl.f();
                        if (zF || !mapA.containsKey(TokenConstants.MINIMIZED_IS_ROOT_DEVICE)) {
                            z = zF;
                        } else {
                            mapA = fb.a(mapA);
                        }
                        try {
                            this.d.execute(new ff(this, new fg(mapA, hyVar, key.a, iE, iH, z, str), mapA.containsKey(TokenConstants.MINIMIZED_IS_ROOT_DEVICE) ? new fg(fb.a(mapA), hyVar, fnVar.k(), iE, iH, true, z, str) : null));
                        } catch (OutOfMemoryError unused7) {
                            String unused8 = fb.d;
                            return;
                        }
                    }
                    break;
                case 5:
                    ExecutorService executorService2 = this.d;
                    if (executorService2 != null && !executorService2.isShutdown()) {
                        this.c = null;
                        this.b.clear();
                        removeMessages(3);
                        this.d.shutdownNow();
                        break;
                    }
                    break;
                case 6:
                    fh.a aVar = (fh.a) message.obj;
                    new fc();
                    if (aVar.a()) {
                        String unused9 = fb.d;
                        aVar.b.b();
                    } else if (aVar.a == 304) {
                        String unused10 = fb.d;
                        aVar.b.b();
                        if (aVar.b.g() != null) {
                            fc.a(aVar.b.b(), aVar.b.g(), System.currentTimeMillis());
                        }
                    } else {
                        fc.a(aVar.b);
                        String unused11 = fb.d;
                        aVar.b.b();
                        String unused12 = fb.d;
                        aVar.b.c();
                        String unused13 = fb.d;
                        aVar.b.g();
                        fb.c.remove(aVar.b);
                        fb.c.add(aVar.b);
                        fb.a(aVar.b);
                    }
                    break;
                default:
                    String unused14 = fb.d;
                    int i3 = message.what;
                    break;
            }
        }

        @Override // com.inmobi.media.ff.a
        public final void a(fh.a aVar) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 6;
            messageObtain.obj = aVar;
            sendMessage(messageObtain);
        }

        @Override // com.inmobi.media.ff.a
        public final void a(String str) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 4;
            messageObtain.obj = str;
            sendMessage(messageObtain);
        }
    }

    private static boolean b(String str, String str2) {
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        try {
            for (String str3 : strArrSplit) {
                if (Integer.valueOf(str3).intValue() < 0) {
                    return false;
                }
            }
            for (String str4 : strArrSplit2) {
                if (Integer.valueOf(str4).intValue() < 0) {
                    return false;
                }
            }
            int length = strArrSplit.length < strArrSplit2.length ? strArrSplit.length : strArrSplit2.length;
            for (int i = 0; i < length; i++) {
                if (!strArrSplit[i].equals(strArrSplit2[i])) {
                    return Integer.valueOf(strArrSplit[i]).intValue() < Integer.valueOf(strArrSplit2[i]).intValue();
                }
            }
            return strArrSplit.length < strArrSplit2.length;
        } catch (NumberFormatException unused) {
        }
    }

    static /* synthetic */ void a(fa faVar, c cVar) {
        ArrayList<WeakReference<c>> arrayList = e.get(faVar);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(cVar == null ? null : new WeakReference<>(cVar));
        e.put(faVar, arrayList);
    }

    static /* synthetic */ void a(String str, String str2) {
        new fc();
        fa faVarA = fa.a(str, str2);
        if (fc.b(TokenConstants.MINIMIZED_IS_ROOT_DEVICE, str2)) {
            b(fa.a(TokenConstants.MINIMIZED_IS_ROOT_DEVICE, str2));
            return;
        }
        fn fnVar = (fn) fc.a(TokenConstants.MINIMIZED_IS_ROOT_DEVICE, str2);
        if (a(fc.c(fnVar.b(), str2), fnVar.a(fnVar.b()))) {
            b(fa.a(TokenConstants.MINIMIZED_IS_ROOT_DEVICE, str2));
        }
        if (TokenConstants.MINIMIZED_IS_ROOT_DEVICE.equals(str)) {
            return;
        }
        if (fc.b(str, str2)) {
            b(faVarA);
        } else if (a(fc.c(str, str2), fnVar.a(str))) {
            b(faVarA);
        }
    }

    static /* synthetic */ void a(fa faVar) {
        c cVar;
        ArrayList<WeakReference<c>> arrayList = e.get(faVar);
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null && (cVar = arrayList.get(i).get()) != null) {
                    cVar.a(faVar);
                }
            }
        }
    }

    static /* synthetic */ Map a(Map map) {
        HashMap map2 = new HashMap(1);
        map2.put(TokenConstants.MINIMIZED_IS_ROOT_DEVICE, map.get(TokenConstants.MINIMIZED_IS_ROOT_DEVICE));
        return map2;
    }
}

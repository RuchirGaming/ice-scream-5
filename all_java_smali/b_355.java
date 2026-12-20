package com.bytedance.sdk.openadsdk.m;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.adnet.b.i;
import com.bytedance.sdk.adnet.b.j;
import com.bytedance.sdk.adnet.core.m;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.o;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.utils.t;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: TrackAdUrlImpl.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class b implements com.bytedance.sdk.openadsdk.m.a {
    private final Context a;
    private final g b;
    private final ExecutorService c = Executors.newSingleThreadExecutor();

    public b(Context context, g gVar) {
        this.a = context;
        this.b = gVar;
    }

    public Context c() {
        Context context = this.a;
        return context == null ? n.a() : context;
    }

    @Override // com.bytedance.sdk.openadsdk.m.a
    public void a(List<String> list) {
        if (com.bytedance.sdk.openadsdk.core.h.d.a() && o.b(list)) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                new a(new f(UUID.randomUUID().toString() + "_" + System.currentTimeMillis(), it.next(), 5)).executeOnExecutor(this.c, new Void[0]);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.a
    public void a() {
        this.c.submit(new Runnable() { // from class: com.bytedance.sdk.openadsdk.m.b.1
            @Override // java.lang.Runnable
            public void run() {
                final List<f> listA = b.this.b.a();
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.m.b.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        b.this.b(listA);
                    }
                });
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.m.a
    public void b() {
        try {
            this.c.shutdownNow();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(List<f> list) {
        if (o.b(list)) {
            Iterator<f> it = list.iterator();
            while (it.hasNext()) {
                new a(it.next()).executeOnExecutor(this.c, new Void[0]);
            }
        }
    }

    /* JADX INFO: compiled from: TrackAdUrlImpl.java */
    private class a extends AsyncTask<Void, Void, Void> {
        private final f b;

        private a(f fVar) {
            this.b = fVar;
        }

        boolean a(String str) {
            return !TextUtils.isEmpty(str) && (str.startsWith("http://") || str.startsWith("https://"));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            m mVar;
            if (!com.bytedance.sdk.openadsdk.core.h.d.a() || !a(this.b.b())) {
                return null;
            }
            if (this.b.c() == 0) {
                b.this.b.c(this.b);
                return null;
            }
            while (this.b.c() > 0 && !isCancelled()) {
                try {
                    if (this.b.c() == 5) {
                        b.this.b.a(this.b);
                    }
                    if (!t.a(b.this.c())) {
                        break;
                    }
                    String strB = this.b.b();
                    i iVarA = i.a();
                    new j(0, af.b(strB), iVarA).setRetryPolicy(com.bytedance.sdk.openadsdk.j.e.b().a(10000)).build(com.bytedance.sdk.openadsdk.j.e.c().e());
                    try {
                        mVar = iVarA.get();
                    } catch (Throwable unused) {
                        mVar = null;
                    }
                    if (mVar != null && mVar.a()) {
                        b.this.b.c(this.b);
                        if (!q.c()) {
                            break;
                        }
                        q.c("trackurl", "track success : " + this.b.b());
                        break;
                    }
                    if (q.c()) {
                        q.c("trackurl", "track fail : " + this.b.b());
                    }
                    this.b.a(this.b.c() - 1);
                    if (this.b.c() == 0) {
                        b.this.b.c(this.b);
                        if (!q.c()) {
                            break;
                        }
                        q.c("trackurl", "track fail and delete : " + this.b.b());
                        break;
                    }
                    b.this.b.b(this.b);
                } catch (Throwable unused2) {
                }
            }
            return null;
        }
    }

    public static com.bytedance.sdk.openadsdk.m.a d() {
        return d.c();
    }
}

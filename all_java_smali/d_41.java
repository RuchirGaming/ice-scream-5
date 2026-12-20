package com.bytedance.sdk.openadsdk.component.reward.a;

import android.app.Activity;
import android.os.Build;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.component.reward.g;
import com.bytedance.sdk.openadsdk.component.reward.h;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.q;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: RewardFullVideoPlayerManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class d {
    long a;
    String d;
    boolean e;
    com.bytedance.sdk.openadsdk.core.video.nativevideo.c h;
    long i;
    private Activity j;
    private i k;
    private FrameLayout l;
    private String m;
    protected boolean b = false;
    boolean c = false;
    protected boolean f = false;
    protected final AtomicBoolean g = new AtomicBoolean(false);
    private boolean n = false;

    public d(Activity activity) {
        this.j = activity;
    }

    public void a(FrameLayout frameLayout, i iVar, String str, boolean z) {
        if (this.n) {
            return;
        }
        this.n = true;
        this.k = iVar;
        this.l = frameLayout;
        this.m = str;
        this.e = z;
        if (z) {
            this.h = new g(this.j, frameLayout, iVar);
        } else {
            this.h = new com.bytedance.sdk.openadsdk.component.reward.b(this.j, frameLayout, iVar);
        }
    }

    public boolean a() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.h;
        return (cVar == null || cVar.u() == null || !this.h.u().g()) ? false : true;
    }

    public boolean b() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.h;
        return (cVar == null || cVar.u() == null || !this.h.u().i()) ? false : true;
    }

    public boolean c() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.h;
        return cVar != null && cVar.x();
    }

    public void a(long j) {
        this.i = j;
    }

    public long d() {
        return this.i;
    }

    public boolean e() {
        return this.b;
    }

    public long f() {
        return this.a;
    }

    public void b(long j) {
        this.a = j;
    }

    public void a(boolean z) {
        this.b = z;
    }

    public void b(boolean z) {
        this.c = z;
    }

    public int g() {
        return ag.a(this.h, this.c);
    }

    public void h() {
        if (Build.VERSION.SDK_INT >= 26 || "C8817D".equals(Build.MODEL) || "M5".equals(Build.MODEL) || "R7t".equals(Build.MODEL)) {
            z();
            return;
        }
        try {
            if (a()) {
                this.h.i();
            }
        } catch (Throwable th) {
            q.b("RewardFullVideoPlayerManager onPause throw Exception :" + th.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(int i) {
        HashMap map = new HashMap();
        map.put("vbtt_skip_type", Integer.valueOf(i));
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.h;
        if (cVar != null) {
            Map<String, Object> mapA = ag.a(this.k, cVar.o(), this.h.u());
            for (Map.Entry entry : map.entrySet()) {
                mapA.put(entry.getKey(), entry.getValue());
            }
            mapA.put("play_type", Integer.valueOf(ag.a(this.h, this.c)));
            com.bytedance.sdk.openadsdk.d.e.a(this.j, this.k, this.m, "endcard_skip", this.h.p(), this.h.r(), mapA);
        }
    }

    private void z() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.h;
        if (cVar == null || cVar.u() == null) {
            return;
        }
        this.a = this.h.n();
        if (this.h.u().h() || !this.h.u().l()) {
            this.h.i();
            this.h.l();
            this.b = true;
        }
    }

    public void i() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.h;
        if (cVar == null) {
            return;
        }
        cVar.l();
        this.h = null;
    }

    public void j() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.h;
        if (cVar == null) {
            return;
        }
        cVar.j();
        this.h.m();
    }

    public void k() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.h;
        if (cVar != null) {
            cVar.m();
        }
    }

    public void l() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.h;
        if (cVar != null) {
            cVar.k();
        }
    }

    public void m() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.h;
        if (cVar != null) {
            cVar.i();
        }
    }

    public void a(Map<String, Object> map) {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.h;
        if (cVar != null) {
            cVar.a(map);
        }
    }

    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.c.a aVar) {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.h;
        if (cVar != null) {
            cVar.a(aVar);
        }
    }

    public void c(boolean z) {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.h;
        if (cVar != null) {
            cVar.c(z);
        }
    }

    public long n() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.h;
        if (cVar != null) {
            return cVar.q();
        }
        return 0L;
    }

    public int o() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.h;
        if (cVar != null) {
            return cVar.r();
        }
        return 0;
    }

    public long p() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.h;
        if (cVar != null) {
            return cVar.n();
        }
        return this.a;
    }

    public void q() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.h;
        if (cVar == null || cVar.u() == null) {
            return;
        }
        this.h.u().d();
    }

    public long r() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.h;
        if (cVar != null) {
            return cVar.p();
        }
        return 0L;
    }

    public void a(String str, Map<String, Object> map) {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.h;
        if (cVar != null) {
            Map<String, Object> mapA = ag.a(this.k, cVar.o(), this.h.u());
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    mapA.put(entry.getKey(), entry.getValue());
                }
            }
            com.bytedance.sdk.openadsdk.d.e.a(this.j, this.k, this.m, str, r(), o(), mapA);
            q.b("TTBaseVideoActivity", "event tag:" + this.m + ", TotalPlayDuration=" + r() + ",mBasevideoController.getPct()=" + o());
        }
    }

    public long s() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.h;
        if (cVar != null) {
            return cVar.s();
        }
        return 0L;
    }

    public boolean t() {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.h;
        if (cVar != null) {
            if (cVar.u() != null) {
                com.bytedance.sdk.openadsdk.core.video.d.d dVarU = this.h.u();
                if (dVarU.i() || dVarU.j()) {
                    ((com.bytedance.sdk.openadsdk.core.video.c.a) this.h).y();
                    return true;
                }
            } else if (e()) {
                a(false);
                ((com.bytedance.sdk.openadsdk.core.video.c.a) this.h).y();
                return true;
            }
        }
        return false;
    }

    public boolean u() {
        return this.h != null;
    }

    public boolean a(long j, boolean z) {
        String strH = this.k.B() != null ? this.k.B().h() : null;
        if (this.d != null) {
            File file = new File(this.d);
            if (file.exists() && file.length() > 0) {
                strH = this.d;
                b(true);
            }
        }
        String str = strH;
        q.e("wzj", "videoUrl:" + str);
        com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar = this.h;
        if (cVar == null) {
            return false;
        }
        return cVar.a(str, this.k.P(), this.l.getWidth(), this.l.getHeight(), null, this.k.S(), j, z);
    }

    public void a(String str) {
        this.d = str;
    }

    public String v() {
        return this.d;
    }

    public void d(boolean z) {
        i();
        if (TextUtils.isEmpty(this.d)) {
            if (z) {
                h.a(n.a()).a();
            } else {
                com.bytedance.sdk.openadsdk.component.reward.c.a(n.a()).b();
            }
        }
    }

    public void w() {
        try {
            if (a()) {
                this.f = true;
                m();
            }
        } catch (Throwable th) {
            q.e("TTBaseVideoActivity", "onPause throw Exception :" + th.getMessage());
        }
    }

    public void a(boolean z, com.bytedance.sdk.openadsdk.core.video.c.b bVar) {
        try {
            this.f = false;
            if (e()) {
                b(z, bVar);
            }
            if (b()) {
                l();
            }
        } catch (Throwable th) {
            q.e("TTBaseVideoActivity", "onContinue throw Exception :" + th.getMessage());
        }
    }

    public void b(boolean z, com.bytedance.sdk.openadsdk.core.video.c.b bVar) {
        if (z || this.f) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 26 || "C8817D".equals(Build.MODEL) || "M5".equals(Build.MODEL) || "R7t".equals(Build.MODEL)) {
            a(bVar);
        } else if (b()) {
            l();
        }
    }

    protected void a(com.bytedance.sdk.openadsdk.core.video.c.b bVar) {
        if (this.g.getAndSet(false) || !t() || bVar == null) {
            return;
        }
        bVar.a(f(), true);
    }

    public void x() {
        this.g.set(true);
    }

    public double y() {
        i iVar = this.k;
        if (iVar == null || iVar.B() == null) {
            return 0.0d;
        }
        return this.k.B().e();
    }
}

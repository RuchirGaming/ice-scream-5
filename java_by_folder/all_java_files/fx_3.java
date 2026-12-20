package com.inmobi.media;

import com.my.target.ads.Reward;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: EventProcessor.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class fx implements fz {
    private static final String f = fx.class.getSimpleName();
    public ScheduledExecutorService e;
    private fv g;
    private ga h;
    public AtomicBoolean a = new AtomicBoolean(false);
    public AtomicBoolean b = new AtomicBoolean(false);
    public List<String> d = new LinkedList();
    public HashMap<String, fu> c = new HashMap<>(1);

    public fx(fv fvVar, ga gaVar, fu fuVar) {
        this.g = fvVar;
        this.h = gaVar;
        a(fuVar);
    }

    public final void a(String str, boolean z) {
        if (this.b.get()) {
            return;
        }
        a(str, b(str).f, z);
    }

    private void a(final String str, long j, final boolean z) {
        if (this.d.contains(str)) {
            return;
        }
        this.d.add(str);
        if (this.e == null) {
            this.e = Executors.newSingleThreadScheduledExecutor(new gz(f));
        }
        this.e.scheduleAtFixedRate(new Runnable() { // from class: com.inmobi.media.fx.1
            final /* synthetic */ hy b = null;

            @Override // java.lang.Runnable
            public final void run() {
                fx.a(fx.this, str, this.b, z);
            }
        }, a(str), j, TimeUnit.SECONDS);
    }

    private long a(String str) {
        fu fuVarB = b(str);
        long jC = this.g.c();
        if (jC == -1) {
            this.g.c(System.currentTimeMillis());
        }
        long seconds = TimeUnit.MILLISECONDS.toSeconds(jC) + fuVarB.f;
        if (seconds - TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()) > 0) {
            return seconds - TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        }
        return 0L;
    }

    private fu b(String str) {
        return this.c.get(str);
    }

    public final void a(fu fuVar) {
        String str = fuVar.b;
        if (str == null) {
            str = Reward.DEFAULT;
        }
        this.c.put(str, fuVar);
    }

    @Override // com.inmobi.media.fz
    public final void a(fw fwVar) {
        fwVar.a.get(0).intValue();
        this.g.a(fwVar.a);
        this.g.c(System.currentTimeMillis());
        this.a.set(false);
    }

    @Override // com.inmobi.media.fz
    public final void a(fw fwVar, boolean z) {
        fwVar.a.get(0).intValue();
        if (fwVar.c && z) {
            this.g.a(fwVar.a);
        }
        this.g.c(System.currentTimeMillis());
        this.a.set(false);
    }

    static /* synthetic */ void a(fx fxVar, String str, hy hyVar, boolean z) {
        int i;
        long j;
        fw fwVarC;
        if (fxVar.b.get() || fxVar.a.get()) {
            return;
        }
        fxVar.g.b(fxVar.b(str).a);
        int iA = fxVar.g.a();
        int iA2 = hi.a();
        if (iA2 == 1) {
            i = fxVar.b(str).g;
        } else {
            i = fxVar.b(str).i;
        }
        if (iA2 == 1) {
            j = fxVar.b(str).h;
        } else {
            j = fxVar.b(str).j;
        }
        long j2 = j;
        if ((i <= iA || fxVar.g.a(fxVar.b(str).c) || fxVar.g.a(fxVar.b(str).f, fxVar.b(str).c)) && (fwVarC = fxVar.h.c()) != null) {
            fxVar.a.set(true);
            fu fuVarB = fxVar.b(str);
            fy fyVarA = fy.a();
            String str2 = fuVarB.e;
            int i2 = fuVarB.d + 1;
            fyVarA.a(fwVarC, str2, i2, i2, j2, hyVar, fxVar, z);
        }
    }
}

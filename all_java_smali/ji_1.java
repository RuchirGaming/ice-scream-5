package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ji {
    private final Context a;
    private final Executor b;
    private final ei c;
    private final ik d;
    private final iq e;
    private final ao f;
    private final hq g = new hq();
    private final hi h;
    private final s i;
    private final je j;

    public interface a {
        void a(hq hqVar, hr hrVar);

        void a(u uVar);
    }

    public ji(Context context, Executor executor, ei eiVar) {
        this.a = context.getApplicationContext();
        this.b = executor;
        this.c = eiVar;
        je jeVar = new je(context);
        this.j = jeVar;
        this.d = new ik(jeVar);
        this.e = new iq();
        this.f = new ao(context, this.g, this.j);
        this.h = new hi();
        this.i = new s();
    }

    public final void a(final com.yandex.mobile.ads.d dVar, final a aVar) {
        this.b.execute(new Runnable() { // from class: com.yandex.mobile.ads.impl.ji.1
            @Override // java.lang.Runnable
            public final void run() {
                if (dVar != null) {
                    ji.this.j.a(dVar);
                }
                ji.a(ji.this, aVar);
            }
        });
    }

    public final void a() {
        this.d.a();
        this.e.a(this.a);
        this.f.a();
    }

    static /* synthetic */ void a(ji jiVar, final a aVar) {
        jiVar.c.a(eh.IDENTIFIERS_LOADING);
        jiVar.d.a(new ik.a() { // from class: com.yandex.mobile.ads.impl.ji.2
            @Override // com.yandex.mobile.ads.impl.ik.a
            public final void a() {
                ji.this.c.b(eh.IDENTIFIERS_LOADING);
                ji.b(ji.this, aVar);
            }
        });
    }

    static /* synthetic */ void b(ji jiVar, final a aVar) {
        jiVar.c.a(eh.ADVERTISING_INFO_LOADING);
        jiVar.b.execute(new Runnable() { // from class: com.yandex.mobile.ads.impl.ji.3
            @Override // java.lang.Runnable
            public final void run() {
                ji.this.e.a(ji.this.a, new iw() { // from class: com.yandex.mobile.ads.impl.ji.3.1
                    @Override // com.yandex.mobile.ads.impl.iw
                    public final void a(io ioVar) {
                        ji.this.c.b(eh.ADVERTISING_INFO_LOADING);
                        if (ioVar != null) {
                            ji.this.g.a(ioVar.a());
                            ji.this.g.b(ioVar.b());
                        }
                        ji.c(ji.this, aVar);
                    }
                });
            }
        });
    }

    static /* synthetic */ void c(ji jiVar, final a aVar) {
        jiVar.b.execute(new Runnable() { // from class: com.yandex.mobile.ads.impl.ji.4
            @Override // java.lang.Runnable
            public final void run() {
                ji.this.f.a(new ao.a() { // from class: com.yandex.mobile.ads.impl.ji.4.1
                    @Override // com.yandex.mobile.ads.impl.ao.a
                    public final void a() {
                        aVar.a(ji.this.g, ji.this.j.a());
                    }

                    @Override // com.yandex.mobile.ads.impl.ao.a
                    public final void a(arz arzVar) {
                        u uVarA;
                        if (arzVar instanceof r) {
                            uVarA = v.a(((r) arzVar).a());
                        } else {
                            uVarA = y.d;
                        }
                        aVar.a(uVarA);
                    }
                });
            }
        });
    }
}

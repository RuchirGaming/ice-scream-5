package com.fyber.inneractive.sdk.d;

import android.os.CountDownTimer;
import com.fyber.inneractive.sdk.d.g;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.ao;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class l<AdContent extends g, EventsListener extends InneractiveUnitController.EventsListener> extends h<AdContent, EventsListener> implements com.fyber.inneractive.sdk.e.c {
    protected com.fyber.inneractive.sdk.e.c.a h;
    protected long j;
    public CountDownTimer k;
    private Runnable l;
    private Runnable m;
    private ao n;
    protected boolean i = false;
    private boolean o = false;

    public abstract long a();

    public abstract long a(long j);

    public abstract boolean a(AdContent adcontent);

    public abstract boolean b();

    public abstract boolean b(AdContent adcontent);

    public abstract boolean c();

    public abstract boolean c(AdContent adcontent);

    public abstract boolean d();

    static /* synthetic */ Runnable b(l lVar) {
        lVar.l = null;
        return null;
    }

    @Override // com.fyber.inneractive.sdk.d.h, com.fyber.inneractive.sdk.external.InneractiveAdRenderer
    public void initialize(InneractiveAdSpot inneractiveAdSpot) {
        super.initialize(inneractiveAdSpot);
    }

    @Override // com.fyber.inneractive.sdk.e.c
    public void a(com.fyber.inneractive.sdk.e.c.a aVar) throws InneractiveUnitController.AdDisplayError {
        if (this.a == null) {
            IAlog.d("%sYou must set the spot to render before calling renderAd", IAlog.a(this));
            throw new InneractiveUnitController.AdDisplayError("No spot ad to render");
        }
        if (aVar == null) {
            IAlog.d("%srenderAd called with a null activity!", IAlog.a(this));
            throw new InneractiveUnitController.AdDisplayError("Activity is null");
        }
        this.h = aVar;
    }

    @Override // com.fyber.inneractive.sdk.d.h, com.fyber.inneractive.sdk.external.InneractiveAdRenderer
    public void destroy() {
        if (this.l != null) {
            com.fyber.inneractive.sdk.util.m.a().removeCallbacks(this.l);
            this.l = null;
        }
        if (this.m != null) {
            com.fyber.inneractive.sdk.util.m.a().removeCallbacks(this.m);
            this.m = null;
        }
        com.fyber.inneractive.sdk.e.c.a aVar = this.h;
        if (aVar != null) {
            aVar.destroy();
        }
        this.h = null;
        CountDownTimer countDownTimer = this.k;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.k = null;
        }
        ao aoVar = this.n;
        if (aoVar != null) {
            aoVar.b = null;
            this.n = null;
        }
        super.destroy();
    }

    protected final void a(boolean z) {
        com.fyber.inneractive.sdk.h.n.a aVar;
        this.i = true;
        if (z) {
            if (this.b == null) {
                aVar = new com.fyber.inneractive.sdk.h.n.a(com.fyber.inneractive.sdk.h.m.FAIL_SAFE_ACTIVATED, (InneractiveAdRequest) null, (com.fyber.inneractive.sdk.j.e) null, (JSONArray) null);
            } else {
                aVar = new com.fyber.inneractive.sdk.h.n.a(com.fyber.inneractive.sdk.h.m.FAIL_SAFE_ACTIVATED, this.b.g(), this.b.e(), this.b.i().b());
            }
            aVar.a(new com.fyber.inneractive.sdk.h.n.b().a("is_endcard", Boolean.valueOf(d())));
            aVar.b(null);
        }
        com.fyber.inneractive.sdk.e.c.a aVar2 = this.h;
        if (aVar2 != null) {
            aVar2.showCloseButton(z, c());
        }
    }

    protected final void e() {
        this.i = true;
        com.fyber.inneractive.sdk.e.c.a aVar = this.h;
        if (aVar != null) {
            aVar.showAdditionalCloseButton();
        }
    }

    protected final void a(int i) {
        com.fyber.inneractive.sdk.e.c.a aVar = this.h;
        if (aVar != null) {
            aVar.updateCloseCountdown(i);
        }
    }

    protected final void f() {
        boolean zA;
        final boolean zC;
        final boolean zB;
        if (this.l == null) {
            this.j = a();
            if (this.b != null) {
                zA = a(this.b);
                zC = c(this.b);
                zB = b(this.b);
            } else {
                zA = false;
                zC = false;
                zB = false;
            }
            final long j = this.j;
            this.l = new Runnable() { // from class: com.fyber.inneractive.sdk.d.l.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (l.this.b()) {
                        l.this.m = new Runnable() { // from class: com.fyber.inneractive.sdk.d.l.1.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                IAlog.b("%sshowing fallback x transparent state is %s", IAlog.a(l.this), Boolean.valueOf(zC));
                                l.this.a(!zC);
                                if (zB) {
                                    l.this.e();
                                }
                                l.this.m = null;
                            }
                        };
                        long jA = l.this.a(j);
                        com.fyber.inneractive.sdk.util.m.a().postDelayed(l.this.m, jA);
                        IAlog.b("%sad contains custom close. Will show transparent x in %d", IAlog.a(l.this), Long.valueOf(jA));
                        l.b(l.this);
                        return;
                    }
                    IAlog.b("%sad does not contain custom close. Showing close button", IAlog.a(l.this));
                    l.this.a(false);
                }
            };
            IAlog.b("%senabling close with delay %d", IAlog.a(this), Long.valueOf(this.j));
            if (!zA || b()) {
                j_();
                return;
            }
            if (zA) {
                com.fyber.inneractive.sdk.e.c.a aVar = this.h;
                if (aVar != null) {
                    aVar.showCloseCountdown();
                }
                CountDownTimer countDownTimer = new CountDownTimer(this.j + 100) { // from class: com.fyber.inneractive.sdk.d.l.2
                    @Override // android.os.CountDownTimer
                    public final void onTick(long j2) {
                        l.this.a(((int) j2) / 1000);
                    }

                    @Override // android.os.CountDownTimer
                    public final void onFinish() {
                        if (l.this.k != null) {
                            l.this.k.cancel();
                        }
                        l.this.a(false);
                    }
                };
                this.k = countDownTimer;
                countDownTimer.start();
            }
        }
    }

    protected final void j_() {
        if (this.o) {
            return;
        }
        this.o = true;
        ao aoVar = new ao(TimeUnit.MILLISECONDS, this.j);
        this.n = aoVar;
        aoVar.b = new ao.b() { // from class: com.fyber.inneractive.sdk.d.l.3
            @Override // com.fyber.inneractive.sdk.util.ao.b
            public final void a() {
                com.fyber.inneractive.sdk.util.m.a().post(l.this.l);
                l.d(l.this);
            }
        };
        this.n.a();
    }

    @Override // com.fyber.inneractive.sdk.d.h
    protected final void k() {
        super.k();
    }

    @Override // com.fyber.inneractive.sdk.e.c
    public void h() {
        ao aoVar = this.n;
        if (aoVar != null) {
            aoVar.b();
        }
    }

    @Override // com.fyber.inneractive.sdk.e.c
    public void q() {
        ao aoVar = this.n;
        if (aoVar != null) {
            aoVar.c();
        }
    }

    @Override // com.fyber.inneractive.sdk.d.h
    public final int p() {
        com.fyber.inneractive.sdk.e.c.a aVar = this.h;
        if (aVar == null || aVar.getLayout() == null) {
            return 1;
        }
        return this.h.getLayout().getHeight();
    }

    @Override // com.fyber.inneractive.sdk.d.h
    public final int o() {
        com.fyber.inneractive.sdk.e.c.a aVar = this.h;
        if (aVar == null || aVar.getLayout() == null) {
            return 1;
        }
        return this.h.getLayout().getWidth();
    }

    static /* synthetic */ void d(l lVar) {
        ao aoVar = lVar.n;
        if (aoVar != null) {
            aoVar.b = null;
            lVar.n = null;
        }
    }
}

package com.tapjoy.internal;

import android.content.Context;
import com.tapjoy.TJActionRequest;
import com.tapjoy.TJError;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TapjoyConnectCore;
import com.tapjoy.TapjoyLog;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
abstract class gb<R> {
    volatile gb<R>.a b;

    protected abstract TJPlacement a(Context context, TJPlacementListener tJPlacementListener, R r);

    protected abstract String a(R r);

    gb() {
    }

    public final boolean c(R r) {
        if (!a()) {
            return false;
        }
        gb<R>.a aVarB = null;
        synchronized (this) {
            if (this.b == null) {
                aVarB = b(r);
                this.b = aVarB;
            }
        }
        if (aVarB == null) {
            return false;
        }
        aVarB.a();
        return true;
    }

    protected gb<R>.a b(R r) {
        return new a(this, r);
    }

    protected boolean a() {
        return !TapjoyConnectCore.isFullScreenViewOpen();
    }

    protected boolean a(Observer observer) {
        if (TapjoyConnectCore.isFullScreenViewOpen()) {
            ft.e.addObserver(observer);
            if (TapjoyConnectCore.isFullScreenViewOpen()) {
                return false;
            }
            ft.e.deleteObserver(observer);
        }
        if (hb.a().e()) {
            return true;
        }
        ft.c.addObserver(observer);
        if (!hb.a().e()) {
            return false;
        }
        ft.c.deleteObserver(observer);
        return true;
    }

    class a implements TJPlacementListener, Observer {
        private final R b;
        private final fj c;
        private volatile boolean d;
        private TJPlacement e;

        @Override // com.tapjoy.TJPlacementListener
        public final void onClick(TJPlacement tJPlacement) {
        }

        @Override // com.tapjoy.TJPlacementListener
        public final void onContentDismiss(TJPlacement tJPlacement) {
        }

        @Override // com.tapjoy.TJPlacementListener
        public final void onContentShow(TJPlacement tJPlacement) {
        }

        @Override // com.tapjoy.TJPlacementListener
        public final void onPurchaseRequest(TJPlacement tJPlacement, TJActionRequest tJActionRequest, String str) {
        }

        @Override // com.tapjoy.TJPlacementListener
        public final void onRequestSuccess(TJPlacement tJPlacement) {
        }

        @Override // com.tapjoy.TJPlacementListener
        public final void onRewardRequest(TJPlacement tJPlacement, TJActionRequest tJActionRequest, String str, int i) {
        }

        a(gb gbVar, R r) {
            this(r, new fj(10000L));
        }

        a(R r, fj fjVar) {
            this.b = r;
            this.c = fjVar;
        }

        final void a() {
            synchronized (this) {
                if (this.d) {
                    return;
                }
                if (this.c.a()) {
                    a("Timed out");
                    return;
                }
                if (!TapjoyConnectCore.isConnected()) {
                    ft.a.addObserver(this);
                    if (!TapjoyConnectCore.isConnected()) {
                        return;
                    } else {
                        ft.a.deleteObserver(this);
                    }
                }
                if (this.e == null) {
                    if (!gb.this.a()) {
                        a("Cannot request");
                        return;
                    }
                    TJPlacement tJPlacementA = gb.this.a(TapjoyConnectCore.getContext(), this, this.b);
                    this.e = tJPlacementA;
                    tJPlacementA.requestContent();
                    return;
                }
                if (this.e.isContentReady()) {
                    if (gb.this.a((Observer) this)) {
                        this.e.showContent();
                        a(null);
                    }
                }
            }
        }

        private void a(String str) {
            synchronized (this) {
                String strA = gb.this.a(this.b);
                if (str == null) {
                    TapjoyLog.i("SystemPlacement", "Placement " + strA + " is presented now");
                } else {
                    TapjoyLog.i("SystemPlacement", "Cannot show placement " + strA + " now (" + str + ")");
                }
                this.d = true;
                this.e = null;
                ft.a.deleteObserver(this);
                ft.e.deleteObserver(this);
                ft.c.deleteObserver(this);
            }
            gb.a(gb.this, this);
        }

        @Override // java.util.Observer
        public final void update(Observable observable, Object obj) {
            a();
        }

        @Override // com.tapjoy.TJPlacementListener
        public final void onRequestFailure(TJPlacement tJPlacement, TJError tJError) {
            a(tJError.message);
        }

        @Override // com.tapjoy.TJPlacementListener
        public final void onContentReady(TJPlacement tJPlacement) {
            a();
        }
    }

    static /* synthetic */ void a(gb gbVar, a aVar) {
        synchronized (gbVar) {
            if (gbVar.b == aVar) {
                gbVar.b = null;
            }
        }
    }
}

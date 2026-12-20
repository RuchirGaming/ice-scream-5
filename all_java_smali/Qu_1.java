package com.yandex.metrica.impl.ob;

import android.telephony.CellInfo;
import com.ironsource.sdk.constants.Constants;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class Qu<T extends CellInfo> implements InterfaceC1599jv<T>, N {
    private final String a = Constants.RequestParameters.LEFT_BRACKETS + getClass().getName() + Constants.RequestParameters.RIGHT_BRACKETS;
    private volatile Gt b;

    public void a(T t, Vu.a aVar) {
        b(t, aVar);
        if (a(t)) {
            c(t, aVar);
        }
    }

    protected abstract void b(T t, Vu.a aVar);

    protected abstract void c(T t, Vu.a aVar);

    private boolean a(T t) {
        Gt gt = this.b;
        if (gt == null || !gt.z) {
            return false;
        }
        return !gt.A || t.isRegistered();
    }

    @Override // com.yandex.metrica.impl.ob.N
    public void a(Gt gt) {
        this.b = gt;
    }
}

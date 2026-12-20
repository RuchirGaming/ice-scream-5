package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class YG extends C03676b {
    public final Context A00;

    public YG(Context context, AnonymousClass61 anonymousClass61) {
        super(context, anonymousClass61);
        this.A00 = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"Nullable Dereference"})
    public AbstractC03916z A03(HashMap<String, YH> map) {
        return new C1033Xc(SystemClock.elapsedRealtime(), A02(), map, EnumC03906y.A0C);
    }

    public final InterfaceC03766k A0G(List<C03756j> list, EnumC03726g enumC03726g) {
        return new YI(this, list, enumC03726g);
    }
}

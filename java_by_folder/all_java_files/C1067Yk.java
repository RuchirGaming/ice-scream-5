package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1067Yk extends C03676b {
    public C1067Yk(Context context, AnonymousClass61 anonymousClass61) {
        super(context, anonymousClass61);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"Nullable Dereference"})
    public AbstractC03916z A02(HashMap<String, C1068Yl> map) {
        return new C1033Xc(SystemClock.elapsedRealtime(), A02(), map, EnumC03906y.A0C);
    }

    public final InterfaceC03766k A0G() {
        return new C1069Ym(this);
    }
}

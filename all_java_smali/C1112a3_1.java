package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.SystemClock;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1112a3 extends C03676b {
    public final Context A00;
    public final ApplicationInfo A01;
    public final AnonymousClass61 A02;
    public final AnonymousClass74 A03;

    public C1112a3(Context context, AnonymousClass61 anonymousClass61) {
        super(context, anonymousClass61);
        this.A01 = context.getApplicationInfo();
        this.A00 = context;
        this.A02 = anonymousClass61;
        this.A03 = AnonymousClass74.A00(this.A00, this.A02.A0a(), this.A02.A0g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"Nullable Dereference"})
    public AbstractC03916z A05(HashMap<Integer, C1113a4> map) {
        return new C1033Xc(SystemClock.elapsedRealtime(), A02(), map, EnumC03906y.A06);
    }

    public final InterfaceC03766k A0G() {
        return new C1123aE(this);
    }

    public final InterfaceC03766k A0H() {
        return new C1125aG(this);
    }

    public final InterfaceC03766k A0I() {
        return new C1126aH(this);
    }

    public final InterfaceC03766k A0J() {
        return new C1130aL(this);
    }

    public final InterfaceC03766k A0K() {
        return new C1118a9(this);
    }

    public final InterfaceC03766k A0L() {
        return new C1115a6(this);
    }

    public final InterfaceC03766k A0M() {
        return new C1122aD(this);
    }

    public final InterfaceC03766k A0N() {
        return new C1121aC(this);
    }

    public final InterfaceC03766k A0O() {
        return new C1117a8(this);
    }

    public final InterfaceC03766k A0P() {
        return new C1114a5(this);
    }

    public final InterfaceC03766k A0Q() {
        return new C1116a7(this);
    }

    public final InterfaceC03766k A0R() {
        return new C1119aA(this);
    }

    public final InterfaceC03766k A0S() {
        return new C1120aB(this);
    }

    public final InterfaceC03766k A0T() {
        return new C1132aN(this);
    }

    public final InterfaceC03766k A0U() {
        return new C1131aM(this);
    }

    public final InterfaceC03766k A0V() {
        return new C1129aK(this);
    }

    public final InterfaceC03766k A0W() {
        return new C1128aJ(this);
    }

    public final InterfaceC03766k A0X() {
        return new C1127aI(this);
    }

    public final InterfaceC03766k A0Y() {
        return new C1124aF(this);
    }
}

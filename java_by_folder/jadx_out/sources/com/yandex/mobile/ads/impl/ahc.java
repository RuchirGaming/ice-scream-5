package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ahc implements agz<ald> {
    private final ahb a = new ahb();
    private final ahd b = new ahd();

    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    @Override // com.yandex.mobile.ads.impl.agz
    public final /* synthetic */ boolean a(ald aldVar) {
        boolean z;
        ald aldVar2 = aldVar;
        ala alaVarC = aldVar2.c();
        alc alcVarA = aldVar2.a();
        boolean z2 = alaVarC != null && ahb.a2(alaVarC);
        if (alcVarA == null) {
            z = false;
        } else {
            if (alcVarA.b() > 0.0f) {
                z = true;
            } else {
                z = false;
            }
        }
        if (alaVarC != null && alcVarA != null) {
            return z && z2;
        }
        if (alaVarC != null) {
            return z2;
        }
        if (alcVarA != null) {
            return z;
        }
        return false;
    }

    ahc() {
    }
}

package com.facebook.ads.redexgen.X;

import android.content.pm.ApplicationInfo;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1132aN implements InterfaceC03766k {
    public static String[] A01 = {"273FKnw5fEMMMPHYpDWr2uCxLH", "MURfYE", "2MrWxfjycJYz8CRz8nVEoUtgAppiNGkb", "dgs6GO1Bgwq7bEpFzLz1V7Vq3FkVRsxg", "uUhMN1Ac0a0MVvdzsNpT9rjxKSsemVru", "HLxj17LMU0ZLExoNf0E99eYx3QTlHuEl", "3ccBwYNuPT2bbHKd70up9vlieZX79PEX", "FpcSlILO2LyEt0C9jtDQqRZtHAa4Q2N9"};
    public final /* synthetic */ C1112a3 A00;

    public C1132aN(C1112a3 c1112a3) {
        this.A00 = c1112a3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (this.A00.A01 != null) {
            C1112a3 c1112a3 = this.A00;
            ApplicationInfo applicationInfo = c1112a3.A01;
            if (A01[1].length() == 3) {
                throw new RuntimeException();
            }
            A01[3] = "Yec9tINwCXE8zEgRYPM9thJfbPEs0Pqz";
            return c1112a3.A08(applicationInfo.taskAffinity);
        }
        return this.A00.A07(EnumC03876v.A07);
    }
}

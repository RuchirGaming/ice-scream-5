package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ha, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0627Ha extends IOException {
    public final int A00;
    public final HV A01;

    public C0627Ha(IOException iOException, HV hv, int i) {
        super(iOException);
        this.A01 = hv;
        this.A00 = i;
    }

    public C0627Ha(String str, HV hv, int i) {
        super(str);
        this.A01 = hv;
        this.A00 = i;
    }

    public C0627Ha(String str, IOException iOException, HV hv, int i) {
        super(str, iOException);
        this.A01 = hv;
        this.A00 = i;
    }
}

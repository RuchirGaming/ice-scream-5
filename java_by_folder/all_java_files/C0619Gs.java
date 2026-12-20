package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0619Gs implements InterfaceC0856Qe {
    public int A00;

    @Nullable
    public String A01;

    @Nullable
    public Map<String, List<String>> A02;

    @Nullable
    public byte[] A03;

    public C0619Gs(HttpURLConnection httpURLConnection, @Nullable byte[] bArr) {
        try {
            this.A00 = httpURLConnection.getResponseCode();
            this.A01 = httpURLConnection.getURL().toString();
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.A02 = httpURLConnection.getHeaderFields();
        this.A03 = bArr;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0856Qe
    @Nullable
    public final byte[] A5l() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0856Qe
    @Nullable
    public final String A5m() {
        byte[] bArr = this.A03;
        if (bArr != null) {
            return new String(bArr);
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0856Qe
    @Nullable
    public final Map<String, List<String>> A6g() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0856Qe
    public final int A7U() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0856Qe
    @Nullable
    public final String getUrl() {
        return this.A01;
    }
}

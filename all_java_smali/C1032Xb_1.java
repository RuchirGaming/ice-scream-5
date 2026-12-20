package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1032Xb extends AbstractC03916z<C6T> {
    public C1032Xb(long j, @Nullable C03896x c03896x, C6T c6t) {
        super(j, c03896x, c6t, EnumC03906y.A0B);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC03916z
    public final int A06() {
        return A07().A03();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC03916z
    public final JSONObject A08(JSONObject jSONObject) throws JSONException {
        return A07().A04(jSONObject);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.6z != com.facebook.ads.internal.botdetection.signals.model.signal_value.SignalValueTypeDef<com.facebook.ads.internal.botdetection.signals.biometric.model.SensorSignalRawValue> */
    @Override // com.facebook.ads.redexgen.X.AbstractC03916z
    public final boolean A0A(AbstractC03916z<C6T> abstractC03916z) {
        return A07().A05(abstractC03916z.A07());
    }
}

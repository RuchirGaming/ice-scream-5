package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class XZ extends AbstractC03916z<C6V> {
    public XZ(long j, @Nullable C03896x c03896x, C6V c6v) {
        super(j, c03896x, c6v, EnumC03906y.A0D);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC03916z
    public final int A06() {
        return A07().A09();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC03916z
    public final JSONObject A08(JSONObject jSONObject) throws JSONException {
        return A07().A0A(jSONObject);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.6z != com.facebook.ads.internal.botdetection.signals.model.signal_value.SignalValueTypeDef<com.facebook.ads.internal.botdetection.signals.biometric.model.TouchSignalRawValue> */
    @Override // com.facebook.ads.redexgen.X.AbstractC03916z
    public final boolean A0A(AbstractC03916z<C6V> abstractC03916z) {
        return A07().A0B(abstractC03916z.A07());
    }
}

package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ap, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1160ap implements C5Z {
    public static byte[] A03;
    public static String[] A04 = {"Yyt8Jrp", "FvQHlihhdkZe9tXm7YLHdG4gIBqm", "h7ITXytSbKbsxwMfZDKdUPEvMsTrizAq", "0TuNzKSIMRKA8K3EzRQL94hbriXTa7QT", "ySuQOOQJHVodSpCznPaDLfXVVxuxvbGA", "XYB8XYCfCTfWBGtKG07Wi1HuHmIQx2qC", "71D0xe3tljOi7f3b0iOVOXaXnoSWhNo4", "dwdYeokke3ChTNA3vTF4hdqHGwVronGN"};
    public final R4 A01;
    public Set<InterfaceC03435c> A00 = new HashSet();
    public final List<InterfaceC03425b> A02 = new ArrayList();

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 107);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{-72, -72, -67, Ascii.VT, -46, -72, -67, Ascii.VT, 41, 59, 59, 45, 60, 59};
    }

    static {
        A02();
    }

    public C1160ap(GC gc) {
        this.A01 = gc.A4M(R5.A0B);
        this.A01.A3E(new C1161aq(this));
        A03();
    }

    @Nullable
    public static Set<InterfaceC03435c> A01(JSONObject jSONObject) {
        C1159ao c1159aoA00;
        HashSet hashSet = new HashSet();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(A00(8, 6, 93));
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject assetJson = jSONArrayOptJSONArray.optJSONObject(i);
            if (assetJson == null || (c1159aoA00 = C1159ao.A00(assetJson)) == null) {
                return null;
            }
            hashSet.add(c1159aoA00);
            int i2 = A04[1].length();
            if (i2 == 21) {
                throw new RuntimeException();
            }
            String[] strArr = A04;
            strArr[6] = "2zeGpFgTpOohtr7xv9EhLTO87hKhrQIZ";
            strArr[3] = "Z45Lb0RXWpRaUi2IX7mXCACeVe5qt7dU";
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void A03() {
        if (!this.A01.A8U()) {
            BuildConfigApi.isDebug();
            return;
        }
        Set<InterfaceC03435c> setA01 = A01(this.A01.A6F());
        if (!this.A00.equals(setA01) && setA01 != null) {
            this.A00 = setA01;
            for (InterfaceC03425b listener : this.A02) {
                listener.A3Q();
            }
        }
        if (BuildConfigApi.isDebug()) {
            for (InterfaceC03435c interfaceC03435c : this.A00) {
                String.format(Locale.US, A00(0, 8, 45), interfaceC03435c.A7c(), interfaceC03435c.getUrl());
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.C5Z
    public final void A3C(InterfaceC03425b interfaceC03425b) {
        this.A02.add(interfaceC03425b);
    }

    @Override // com.facebook.ads.redexgen.X.C5Z
    public final synchronized Set<InterfaceC03435c> A5g() {
        return new HashSet(this.A00);
    }
}

package com.facebook.ads.redexgen.X;

import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class RunnableC0701Jy implements Runnable {
    public static byte[] A03;
    public final /* synthetic */ C8J A00;
    public final /* synthetic */ K1 A01;
    public final /* synthetic */ String A02;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 121);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{3, Ascii.ESC, 5, 60, 61, 39, 32, 59, 38, 45, 89, 78, 91, 68, 89, 95, 66, 69, 76, 54, 33, 53, 49, 33, 55, 48, Ascii.ESC, 45, 32};
    }

    public RunnableC0701Jy(K1 k1, String str, C8J c8j) {
        this.A01 = k1;
        this.A02 = str;
        this.A00 = c8j;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        ArrayList<K0> arrayList;
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            C04228n c04228n = new C04228n(A00(0, 3, 52));
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            jSONObject.put(A00(3, 7, 45), jSONArray);
            jSONObject.put(A00(19, 10, 61), this.A02);
            synchronized (this.A01.A0D) {
                arrayList = new ArrayList(this.A01.A0D);
                this.A01.A0D.clear();
            }
            for (K0 k0 : arrayList) {
                jSONArray.put(A00(0, 0, 60) + k0.A00 + ';' + k0.A02 + ';' + k0.A01);
            }
            c04228n.A05(jSONObject);
            c04228n.A03(1);
            this.A00.A06().A8r(A00(10, 9, 82), C04218m.A2E, c04228n);
        } catch (JSONException unused) {
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}

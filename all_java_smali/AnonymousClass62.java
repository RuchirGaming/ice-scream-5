package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.concurrent.ThreadSafe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.62, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
@ThreadSafe
@SuppressLint({"StaticFieldLeak"})
public final class AnonymousClass62 {
    public static EnumC03776l A06;
    public static byte[] A07;
    public static String[] A08 = {"eZKmHpMMDfaoBqW8nqrxEoXtMavqlqNM", "AtFM24PyHDF8", "75v22abHTVt154frUD1Ye4KyqdVteY4i", "Q1X3dzo1KUJ0DHl8HY6jDpMlStfBjogW", "z2ZYiDayfErc", "35EgzrmLPkhoCqMLba9eqfKFMV7fawsP", "opJsobvHgIMCHkez4yG45JKspLs2PehX", "oVaFSOpmfGo5v5TJJzClDpDAWRdHWsbi"};
    public static final AtomicReference<AnonymousClass62> A09;
    public AnonymousClass64 A00;
    public C6W A01;
    public final Context A02;
    public final AnonymousClass61 A03;
    public final AtomicReference<C6H> A04 = new AtomicReference<>();
    public final AtomicReference<C1148ad> A05 = new AtomicReference<>();

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 68);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A07 = new byte[]{99, 101, 116, 127, Ascii.EM, Ascii.DC4, 92, 90, 114, 109, 113};
    }

    static {
        A01();
        A09 = new AtomicReference<>();
    }

    public AnonymousClass62(Context context, AnonymousClass61 anonymousClass61, EnumC03776l enumC03776l) {
        this.A02 = context;
        this.A03 = anonymousClass61;
        this.A01 = new C6W(this.A02, this.A03);
        if (this.A04.get() == null && AnonymousClass78.A0E(enumC03776l)) {
            A02(enumC03776l);
        }
    }

    private synchronized void A02(EnumC03776l enumC03776l) {
        if (this.A04.get() == null) {
            C6D.A02(this.A03.A0Z());
            C1148ad c1148ad = new C1148ad(this.A03, this.A01);
            this.A05.set(c1148ad);
            this.A00 = new AnonymousClass64();
            this.A00.A00(c1148ad);
            if (this.A01.A06() && AnonymousClass78.A0E(enumC03776l)) {
                c1148ad.A05(enumC03776l);
            }
            A06 = enumC03776l;
            this.A00.A01(enumC03776l);
            this.A04.set(C6H.A00(this.A02, this.A03));
        }
    }

    private boolean A03(EnumC03776l enumC03776l) {
        if (AnonymousClass78.A0E(enumC03776l)) {
            A02(enumC03776l);
        }
        if (enumC03776l.equals(A06)) {
            return false;
        }
        A06 = enumC03776l;
        AnonymousClass64 anonymousClass64 = this.A00;
        if (anonymousClass64 != null) {
            anonymousClass64.A01(enumC03776l);
        }
        if (A08[0].charAt(4) == 't') {
            throw new RuntimeException();
        }
        A08[2] = "al3lqCaa3X6BhafyoLSdmdZ2qZ9PyUcx";
        return true;
    }

    private boolean A04(String str, EnumC03816p enumC03816p) {
        if (!AnonymousClass78.A0E(A06) || this.A04.get() == null) {
            return false;
        }
        C6W c6w = this.A01;
        if (c6w != null) {
            c6w.A05(EnumC03796n.A02, A06, str, enumC03816p);
            return true;
        }
        return true;
    }

    @SuppressLint({"CatchGeneralException"})
    public final void A05(MotionEvent motionEvent) {
        try {
            if (this.A04.get() == null) {
                return;
            }
            this.A04.get().A05(motionEvent);
        } catch (Throwable th) {
            C6D.A03(th);
        }
    }

    @SuppressLint({"CatchGeneralException"})
    public final synchronized boolean A06(String str) {
        EnumC03816p enumC03816pA00;
        String string;
        boolean zA03 = false;
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONObject(A00(0, 2, 69));
                        if (jSONObject != null) {
                            zA03 = jSONObject.has(A00(6, 2, 106)) ? false | A03(EnumC03776l.A00(jSONObject.getInt(A00(6, 2, 106)))) : false;
                            JSONArray jSONArray = jSONObject.getJSONArray(A00(2, 2, 83));
                            if (jSONObject.has(A00(8, 3, 69))) {
                                enumC03816pA00 = EnumC03816p.A00(jSONObject.getInt(A00(8, 3, 69)));
                            } else {
                                enumC03816pA00 = EnumC03816p.A04;
                            }
                            for (int i = 0; i < jSONArray.length(); i++) {
                                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                                if (jSONObject2.has(A00(4, 2, 52)) && (string = jSONObject2.getString(A00(4, 2, 52))) != null && !string.isEmpty()) {
                                    AnonymousClass78.A0B(this.A03, AnonymousClass68.A04.A02(), string);
                                    zA03 |= A04(string, enumC03816pA00);
                                }
                            }
                        } else {
                            return false;
                        }
                    } catch (JSONException unused) {
                    } catch (Throwable th) {
                        C6D.A03(th);
                    }
                    return zA03;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return false;
    }
}

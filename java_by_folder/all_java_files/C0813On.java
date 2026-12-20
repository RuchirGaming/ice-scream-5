package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.os.Build;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.On, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0813On {
    public static byte[] A0K;
    public static String[] A0L = {"FzSVXB4mYbOB8Ap0RZsCDdXVsmLfm8Jd", "1LkH26oE6mA26lQtC6YvQW7uIFVycFeK", "rW0HdwO1ZwlnSaQ2Af", "GQ1qj5ap6z56eCi2le", "uXieXG3T7mAXvJ2", "QucdoxB0vpGTNezXYptNtkyhh8Rjdnlc", "00yn0QSHmKstnvXW3I3NQQkY4p", "j2c94AiQV22NdXj9VV604tyulZ5jlQdF"};
    public static final AtomicInteger A0M;

    @Nullable
    public InterfaceC0811Ol A01;

    @Nullable
    public InterfaceC0812Om A02;

    @Nullable
    public QZ A03;
    public final AnonymousClass16 A06;
    public final C7J A07;
    public final XT A08;
    public final JT A09;
    public final C0678Jb A0A;
    public final C0803Ob A0C;
    public final S4 A0D;
    public final C0824Oy A0E;
    public final C0825Oz A0F;
    public final LinkedList<C0810Ok> A0I = new LinkedList<>();
    public final C0750Lz A0B = new C0750Lz();
    public final AtomicReference<String> A0J = new AtomicReference<>();
    public boolean A05 = true;
    public boolean A04 = false;
    public long A00 = -1;
    public final String A0H = UUID.randomUUID().toString();
    public final P1 A0G = new S5(this);

    public static String A0B(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0K, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 2);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0E() {
        A0K = new byte[]{37, 63, 39, 60, 39, 56, Ascii.CR, 34, 40, 62, 35, 37, 40, 5, 34, 56, 41, 62, 42, 45, 47, 41, 5, 0, 54, 1, Ascii.DC4, Ascii.VT, Ascii.SYN, Ascii.DLE, Ascii.CR, 10, 3, 34, Ascii.CR, 10, Ascii.CR, Ascii.ETB, Ascii.FF, 1, 0, 76, 67, 65, Ascii.ETB, 67, 77, 95, 96, 101, 83, 100, 113, 110, 115, 117, 104, 111, 102, 82, 117, 96, 115, 117, 100, 101, 41, 38, 36, 114, 38, 40, 58, 34, 55, 55, 34, 32, 43, 38, 39, Ascii.DC4, Ascii.NAK, Ascii.CR, 54, 46, Ascii.VT, Ascii.GS, Ascii.SUB, Ascii.SUB, Ascii.CR, 6, Ascii.FS, 63, 62, 38, Ascii.GS, 5, 88, 89, 118, 84, 67, 94, 65, 94, 67, 78, 103, 86, 66, 68, 82, 83, Ascii.US, Ascii.DLE, Ascii.DC2, 68, Ascii.DLE, Ascii.RS, Ascii.FF, 57, 56, Ascii.ETB, 53, 34, 63, 32, 63, 34, 47, 4, 51, 37, 35, 59, 51, 50, 126, 113, 115, 37, 113, 127, 109, 120, 121, 65, 118, 123, 98, 114, 69, 114, 118, 115, 63, 48, 50, 100, 48, 59, 55, 48, 50, 100, 48, 59, 55, 48, 50, 100, 48, 62, 44, 36, 37, Ascii.GS, 42, 39, 62, 46, Ascii.FS, 57, 34, 63, 63, 46, 37, 99, 108, 110, 56, 108, 103, 107, 108, 110, 56, 108, 98, 112, 79, 89, 72, 125, 73, 72, 84, 119, 89, 69, Ascii.DC4, Ascii.ESC, Ascii.EM, 79, Ascii.ESC, Ascii.DLE, Ascii.ESC, Ascii.EM, 79, Ascii.ESC, Ascii.NAK, 7, 95, 73, 88, 110, 77, 95, 73, Ascii.SUB, Ascii.CAN, 109, 95, 95, 73, 88, 95, 4, Ascii.VT, 9, 95, Ascii.VT, 0, Ascii.VT, 9, 95, Ascii.VT, 5, 83, 72, 83, 70, 75, 112, 113, 105, 82, 74, 98, 101, 123, 111, 112, 125, 124, 118, 92, 111, 124, 119, 109, 49, 62, 60, 106, 62, 53, 57, 62, 60, 106, 62, 53, 57, 62, 60, 106, 62, 48, 34, 17, Ascii.SO, 2, Ascii.DLE, 53, 2, 6, 3, Ascii.RS, 51, 8, 52, Ascii.SI, 8, Ascii.DLE, 79, SignedBytes.MAX_POWER_OF_TWO, 66, Ascii.DC4, SignedBytes.MAX_POWER_OF_TWO, 78, 92};
    }

    static {
        A0E();
        A0M = new AtomicInteger();
    }

    public C0813On(XT xt, AnonymousClass16 anonymousClass16, JT jt, int i) {
        this.A08 = xt;
        this.A09 = jt;
        this.A06 = anonymousClass16;
        this.A0D = new S4(this, xt);
        this.A07 = new C7J(this.A08);
        this.A0A = new C0678Jb(anonymousClass16.A0Q(), jt);
        this.A0C = new C0803Ob(anonymousClass16.A0V(), anonymousClass16.A0K().A0D().A08(), i);
        this.A0F = P0.A00(this.A08, anonymousClass16.A0Y(), this.A07, this.A0A, this.A0C, A0I());
        this.A0E = new C0824Oy(this.A08, this, jt, this.A0C, this.A0H, anonymousClass16.A0Q());
    }

    private void A0D() {
        A0G(new C0810Ok(A0B(202, 22, 62), new String[]{this.A0H, A0B(1, 5, 11)}));
        A0G(new C0810Ok(A0B(224, 26, 46), new String[]{Base64.encodeToString(this.A0F.A05.toString().getBytes(), 0).replace(A0B(0, 1, 45), A0B(0, 0, 109)), this.A0H}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(21)
    public synchronized void A0F() {
        if (this.A04) {
            while (!this.A0I.isEmpty()) {
                C0810Ok c0810OkPoll = this.A0I.poll();
                if (c0810OkPoll != null) {
                    this.A0D.A05(String.format(Locale.US, c0810OkPoll.A00, c0810OkPoll.A02));
                    if (c0810OkPoll.A01) {
                        this.A0A.A02(EnumC0677Ja.A0L, null);
                        this.A08.A0D().A4t(c0810OkPoll.A00);
                    } else {
                        continue;
                    }
                }
            }
        }
        String[] strArr = A0L;
        if (strArr[0].charAt(13) == strArr[7].charAt(13)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0L;
        strArr2[2] = "zGpus9wW0BJIjoljGX";
        strArr2[3] = "A1e8XSvn3Bv6Tp7Ifd";
    }

    private synchronized void A0G(C0810Ok c0810Ok) {
        this.A0I.offer(c0810Ok);
        A0F();
    }

    private boolean A0I() {
        return !A0J();
    }

    private boolean A0J() {
        return JD.A1y(this.A08, QJ.A03());
    }

    public final C0678Jb A0L() {
        return this.A0A;
    }

    public final C0750Lz A0M() {
        return this.A0B;
    }

    public final S4 A0N() {
        return this.A0D;
    }

    @Nullable
    public final String A0O() {
        return this.A0J.get();
    }

    public final void A0P() {
        A0G(new C0810Ok(A0B(22, 26, 102), new String[]{this.A0H}));
    }

    public final void A0Q() {
        A0G(new C0810Ok(A0B(48, 25, 3), new String[]{this.A0H}));
    }

    public final void A0R() {
        this.A05 = true;
    }

    public final void A0S() {
        this.A05 = false;
    }

    public final void A0T() {
        A0G(new C0810Ok(A0B(98, 23, 53), new String[]{this.A0H}));
    }

    public final void A0U() {
        A0G(new C0810Ok(A0B(292, 22, 101), new String[]{this.A0H}));
    }

    public final void A0V() {
        A0G(new C0810Ok(A0B(121, 24, 84), new String[]{this.A0H}));
    }

    public final void A0W(InterfaceC0811Ol interfaceC0811Ol) {
        this.A01 = interfaceC0811Ol;
    }

    public final void A0X(InterfaceC0812Om interfaceC0812Om) {
        this.A02 = interfaceC0812Om;
    }

    public final void A0Y(S3 s3) {
        this.A0E.A0L(s3);
    }

    public final void A0Z(@Nullable QZ qz) {
        this.A03 = qz;
    }

    public final void A0a(String str) {
        A0G(new C0810Ok(A0B(175, 27, 73), new String[]{this.A0H, str}));
    }

    public final void A0b(String str, String str2) {
        A0G(new C0810Ok(A0B(145, 30, 21), new String[]{this.A0H, str, str2}));
    }

    public final void A0c(String str, JSONObject jSONObject) {
        A0G(new C0810Ok(A0B(263, 29, 27), new String[]{this.A0H, str, jSONObject.toString()}, false));
    }

    public final void A0d(Map<String, String> map) {
        this.A09.A8p(this.A06.A0Q(), new C0796Nu(map).A03(this.A03).A05());
    }

    @SuppressLint({"AddJavascriptInterface"})
    public final void A0e(boolean z) {
        String str;
        int attachedDynamicAdViews;
        if (Build.VERSION.SDK_INT > 16) {
            this.A0D.addJavascriptInterface(this.A0E, A0B(6, 16, 78));
        }
        C0678Jb c0678Jb = this.A0A;
        EnumC0677Ja enumC0677Ja = EnumC0677Ja.A0O;
        String[] strArr = A0L;
        if (strArr[2].length() != strArr[3].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0L;
        strArr2[0] = "xUzOvs22CfktfeCCcYWx46fXBHS31rah";
        strArr2[7] = "foKCfE4j78jeFbkV7IcjWafsYMWx62Vp";
        c0678Jb.A02(enumC0677Ja, null);
        if (z) {
            str = this.A0F.A01;
            this.A00 = System.currentTimeMillis();
            this.A0D.loadUrl(str);
        } else {
            str = this.A0F.A00;
            this.A0D.loadUrl(str);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(A0B(260, 3, 21), str);
            jSONObject.put(A0B(86, 12, 106), C0814Oo.A00());
            jSONObject.put(A0B(250, 10, 37), A0M.getAndIncrement());
            String strA0B = A0B(73, 13, 65);
            if (z) {
                attachedDynamicAdViews = C04409f.getAttachedDynamicAdViews();
            } else {
                attachedDynamicAdViews = C04359a.getAttachedDynamicAdViews();
            }
            jSONObject.put(strA0B, attachedDynamicAdViews);
        } catch (JSONException unused) {
        }
        String funnelMessage = jSONObject.toString();
        this.A08.A0D().A4z(funnelMessage);
        A0D();
    }

    public final boolean A0f() {
        return this.A0E.A0M();
    }

    public final boolean A0g() {
        return this.A05;
    }
}

package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class AsyncTaskC0877Qz extends AsyncTask<String, Void, R0> {
    public static byte[] A05;
    public static String[] A06 = {"iMGBqiSHm2uYyOurEO", "JHkNge3qKUrOixxb", "Efd0ZU7p6XsOViiGEn9FTnCEMV0phXsZ", "Qqux8MYyckh5CceEy", "ksejtLtP", "6qwv67", "yXEFufBpuo", "JuPO8KFa"};
    public static final String A07;
    public static final Set<String> A08;
    public C8J A00;
    public InterfaceC0856Qe A01;
    public InterfaceC0876Qy A02;
    public Map<String, String> A03;
    public Map<String, String> A04;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 90);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A05 = new byte[]{48, 0, 3, 57, 33, Ascii.SYN, Ascii.SYN, Ascii.VT, Ascii.SYN, 68, Ascii.VT, Ascii.DC4, 1, 10, Ascii.CR, 10, 3, 68, 17, Ascii.SYN, 8, 94, 68, 122, 117, 122, 119, 116, 124, 44, 55, 46, 46};
    }

    static {
        A04();
        A07 = AsyncTaskC0877Qz.class.getSimpleName();
        A08 = new HashSet();
        A08.add(A01(0, 1, 73));
        A08.add(A01(29, 4, 24));
    }

    public AsyncTaskC0877Qz(C8J c8j) {
        this(c8j, null, null);
    }

    public AsyncTaskC0877Qz(C8J c8j, Map<String, String> map) {
        this(c8j, map, null);
    }

    public AsyncTaskC0877Qz(C8J c8j, @Nullable Map<String, String> map, @Nullable Map<String, String> map2) {
        this.A00 = c8j;
        Map<String, String> postData = map != null ? new HashMap<>(map) : null;
        this.A03 = postData;
        Map<String, String> extraData = map2 != null ? new HashMap<>(map2) : null;
        this.A04 = extraData;
    }

    private final R0 A00(String... strArr) throws Throwable {
        if (C0715Kn.A02(this)) {
            return null;
        }
        try {
            String str = strArr[0];
            if (!TextUtils.isEmpty(str) && !A08.contains(str)) {
                String strA02 = A02(str);
                if (this.A03 != null && !this.A03.isEmpty()) {
                    for (Map.Entry<String, String> entry : this.A03.entrySet()) {
                        String key = entry.getKey();
                        String url = entry.getValue();
                        strA02 = A03(strA02, key, url);
                    }
                }
                int i = 1;
                while (true) {
                    int i2 = i + 1;
                    if (i > 2) {
                        return null;
                    }
                    if (A06(strA02)) {
                        return new R0(this.A01);
                    }
                    i = i2;
                }
            }
            return null;
        } catch (Throwable th) {
            if (A06[6].length() == 31) {
                throw new RuntimeException();
            }
            A06[6] = "dO3qGWbyMuVAZQTwO1X30zVxIjEEo";
            C0715Kn.A00(th, this);
            return null;
        }
    }

    private String A02(String str) {
        try {
            return A03(str, A01(23, 6, 65), C0729Le.A01(this.A00.A02().A5f()));
        } catch (Exception unused) {
            return str;
        }
    }

    private String A03(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return str;
        }
        String strA01 = A01(3, 1, 92);
        if (str.contains(strA01)) {
            strA01 = A01(1, 1, 124);
        }
        return str + strA01 + str2 + A01(2, 1, 100) + URLEncoder.encode(str3);
    }

    private final void A05(R0 r0) throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            if (this.A02 != null) {
                this.A02.AD6(r0);
            }
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }

    @SuppressLint({"CatchGeneralException"})
    private boolean A06(String str) {
        InterfaceC0856Qe interfaceC0856QeACs;
        InterfaceC0857Qf interfaceC0857QfA00 = C0875Qx.A00(this.A00);
        try {
            if (this.A04 == null || this.A04.size() == 0) {
                interfaceC0856QeACs = interfaceC0857QfA00.ACs(str, new C0871Qt());
            } else {
                C0871Qt c0871Qt = new C0871Qt();
                c0871Qt.A05(this.A04);
                interfaceC0856QeACs = interfaceC0857QfA00.ACt(str, c0871Qt.A08());
            }
            this.A01 = interfaceC0856QeACs;
        } catch (Exception e) {
            Log.e(A07, A01(4, 19, 62) + str, e);
        }
        InterfaceC0856Qe interfaceC0856Qe = this.A01;
        return interfaceC0856Qe != null && interfaceC0856Qe.A7U() == 200;
    }

    public final void A07(InterfaceC0876Qy interfaceC0876Qy) {
        this.A02 = interfaceC0876Qy;
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ R0 doInBackground(String[] strArr) throws Throwable {
        if (C0715Kn.A02(this)) {
            return null;
        }
        try {
            return A00(strArr);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        InterfaceC0876Qy interfaceC0876Qy = this.A02;
        if (interfaceC0876Qy != null) {
            interfaceC0876Qy.AD4();
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(R0 r0) throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            A05(r0);
        } catch (Throwable th) {
            if (A06[3].length() != 17) {
                throw new RuntimeException();
            }
            A06[2] = "KahWFkeddZk466vYoInqTxrEqXEaISmf";
            C0715Kn.A00(th, this);
        }
    }
}

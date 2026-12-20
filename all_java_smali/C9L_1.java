package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9L, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C9L {
    public static String A00;
    public static byte[] A01;
    public static String[] A02 = {"Qr1EFu0kx1tI01867m6ODqfSZ9SwtWDI", "3TYgkAWbIjP9kMvunjr7VwfmqgOZ7ZQ4", "kyx9q1x7DLL5BxK3faNs604Sw4dxbCMr", "cJW9lkVABx2P1Kp63XktrUnlRFV2zQAL", "nhxLXaLaMxGTsXNVJcvnwyCHZZV2RS3H", "y9xLyKazRl3zNBUnfIZmAOMjGK0AXhl4", "DTEqb4TbXnNBCaxA5atVnYK0pSb9DMUi", "fZvghiN"};
    public static final AtomicBoolean A03;
    public static final AtomicReference<String> A04;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 19);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A01 = new byte[]{76, 55, 42, 46, 45, 34, 67, 45, Ascii.EM, 8, 5, 9, 2, Ascii.SI, 9, 34, 9, Ascii.CAN, Ascii.ESC, 3, Ascii.RS, 7, 42, 3, Ascii.RS, 45, 2, 8, Ascii.RS, 3, 5, 8, 87, 42, 46, 63, 34, 67, 71, 87, 42, 46, 45, 58, 67, 81, 44, 40, 40, 60, 69, 101, Ascii.CAN, Ascii.FS, Ascii.DC2, Ascii.GS, 113, Ascii.RS, 99, 103, 118, 115, 10, 39, 8, 2, Ascii.DC4, 9, Ascii.SI, 2, Ascii.DLE, Ascii.DC4, Ascii.ETB, Ascii.DC4, 121, 72, 76, 88, 93, 33, 17, 8, Ascii.RS, Ascii.SI, Ascii.DC4, Ascii.CR, Ascii.CR, 9, 50, 55, 50, 51, 43, 50, 38, 49, 61, 63, 124, 52, 51, 49, 55, 48, 61, 61, 57, 124, 51, 54, 33, 124, 59, 60, 38, 55, 32, 60, 51, 62, 124, 39, 51, 62, 60, 55, 60, 43, 48, 58, 59, 39, 39, 35, 125, 50, 52, 54, 61, 39, 60, 58, 44, 59, Ascii.SYN, 40, 46, 44, 39, 61, 50, 52, 34, 53, Ascii.CAN, 38, 32, 34, 41, 51, Ascii.CAN, 43, 38, 52, 51, Ascii.CAN, 53, 34, 33, 53, 34, 52, 47, 85, 71, SignedBytes.MAX_POWER_OF_TWO, 125, 84, 75, 71, 85};
    }

    static {
        A08();
        A00 = A00(87, 7, 79);
        A03 = new AtomicBoolean();
        A04 = new AtomicReference<>();
    }

    @TargetApi(17)
    @VisibleForTesting
    public static String A01(C8J c8j) {
        return WebSettings.getDefaultUserAgent(c8j);
    }

    @Nullable
    @SuppressLint({"CatchGeneralException"})
    public static String A02(final C8J c8j) {
        FutureTask futureTask = new FutureTask(new Callable<String>() { // from class: com.facebook.ads.redexgen.X.9K
            /* JADX INFO: Access modifiers changed from: private */
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final String call() {
                String str = (String) C9L.A04.get();
                if (str != null) {
                    return str;
                }
                WebView webView = new WebView(c8j.getApplicationContext());
                webView.setWebViewClient(new WebViewClient() { // from class: com.facebook.ads.redexgen.X.9J
                    @Override // android.webkit.WebViewClient
                    @RequiresApi(api = 26)
                    public final boolean onRenderProcessGone(WebView webView2, RenderProcessGoneDetail renderProcessGoneDetail) {
                        AbstractC0786Nk.A02(C04218m.A2V);
                        return true;
                    }
                });
                String userAgentString = webView.getSettings().getUserAgentString();
                webView.destroy();
                if (userAgentString != null) {
                    C9L.A04.set(userAgentString);
                }
                return userAgentString;
            }
        });
        for (int i = 0; i < 3; i++) {
            M1.A00(futureTask);
            try {
                return (String) futureTask.get();
            } catch (Throwable th) {
                A09(c8j, th);
                SystemClock.sleep(500L);
            }
        }
        return null;
    }

    public static String A03(C8J c8j, C04318w c04318w) {
        String strA06 = c04318w.A06();
        if (TextUtils.isEmpty(strA06)) {
            boolean andSet = A03.getAndSet(true);
            String[] strArr = A02;
            if (strArr[4].charAt(26) != strArr[3].charAt(26)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[1] = "SlGltdwaGCQXXY2U2bjZ1NfeES9SOW6r";
            strArr2[0] = "AnJMWH4pc3dV3Xqon1tLsffrk7nZCcYt";
            if (!andSet) {
                c8j.A06().A8q(A00(123, 7, 74), C04218m.A1O, new C04228n(A00(80, 7, 82)));
            }
        }
        return strA06;
    }

    @Nullable
    @SuppressLint({"CatchGeneralException"})
    public static String A04(C8J c8j, boolean z) {
        if (c8j == null) {
            return A00;
        }
        if (z) {
            return System.getProperty(A00(TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 10, 64));
        }
        String str = A04.get();
        if (str != null) {
            return str;
        }
        long jA01 = JC.A01(c8j);
        String strA00 = A00(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 23, 84);
        String strA01 = A00(IronSourceConstants.USING_CACHE_FOR_INIT_EVENT, 10, 90);
        String strA02 = A00(95, 28, 65);
        if (jA01 > 0) {
            SharedPreferences sharedPreferences = c8j.getSharedPreferences(ProcessUtils.getProcessSpecificName(strA02, c8j), 0);
            String string = sharedPreferences.getString(strA01, null);
            long j = sharedPreferences.getLong(strA00, 0L);
            if (!TextUtils.isEmpty(string) && System.currentTimeMillis() - j < jA01) {
                A04.set(string);
                return string;
            }
        }
        String strA03 = null;
        if (Build.VERSION.SDK_INT >= 17) {
            try {
                strA03 = A01(c8j);
                A04.set(strA03);
            } catch (Throwable th) {
                A09(c8j, th);
            }
        }
        if (strA03 == null) {
            strA03 = A02(c8j);
        }
        if (strA03 == null) {
            String userAgentString = A00;
            return userAgentString;
        }
        String[] strArr = A02;
        if (strArr[4].charAt(26) != strArr[3].charAt(26)) {
            throw new RuntimeException();
        }
        A02[7] = "Kvz6zSF";
        if (jA01 > 0) {
            String userAgentString2 = ProcessUtils.getProcessSpecificName(strA02, c8j);
            SharedPreferences sharedPreferences2 = c8j.getSharedPreferences(userAgentString2, 0);
            SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
            String userAgentString3 = A04.get();
            editorEdit.putString(strA01, userAgentString3).apply();
            sharedPreferences2.edit().putLong(strA00, System.currentTimeMillis()).apply();
        }
        return strA03;
    }

    public static String A05(C04318w c04318w, C8J c8j) {
        if (JC.A04(c8j)) {
            return A00(70, 5, 69) + A03(c8j, c04318w) + A00(39, 6, 127) + c04318w.A05() + A00(45, 6, 121) + c04318w.A03() + A00(38, 1, 111);
        }
        return A00(0, 0, 40);
    }

    public static String A06(C04318w c04318w, C8J c8j, boolean z) {
        return A04(c8j, z) + A00(0, 38, 127) + A00(63, 7, 117) + A00(57, 6, 54) + C04318w.A03 + A00(38, 1, 111) + A05(c04318w, c8j) + A00(75, 5, 29) + c8j.A03().A7f() + A00(51, 6, 77) + Locale.getDefault().toString() + A00(94, 1, 104);
    }

    public static void A09(C8J c8j, Throwable th) {
        c8j.A06().A8q(A00(173, 8, 49), C04218m.A2U, new C04228n(th));
    }
}

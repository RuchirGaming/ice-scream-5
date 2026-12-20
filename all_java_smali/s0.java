package com.adcolony.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Toast;
import androidx.core.view.ViewCompat;
import androidx.preference.PreferenceManager;
import com.google.android.exoplayer2.util.MimeTypes;
import com.tapjoy.TapjoyConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.zip.CRC32;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class s0 {
    static final int a = 128;
    static ExecutorService b = Executors.newSingleThreadExecutor();
    static Handler c;

    static class a implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;

        a(Context context, String str, int i) {
            this.a = context;
            this.b = str;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(this.a, this.b, this.c).show();
        }
    }

    s0() {
    }

    static int a(Context context, String str) {
        return a(b(context), str);
    }

    static SharedPreferences b(Context context) {
        try {
            Class.forName("androidx.preference.PreferenceManager");
            return PreferenceManager.getDefaultSharedPreferences(context);
        } catch (ClassNotFoundException unused) {
            return context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
        }
    }

    static boolean c(String str) {
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null) {
            return false;
        }
        try {
            (contextB instanceof Application ? (Application) contextB : ((Activity) contextB).getApplication()).getPackageManager().getApplicationInfo(str, 0);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Deprecated
    static int d() {
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null) {
            return 0;
        }
        try {
            return contextB.getPackageManager().getPackageInfo(contextB.getPackageName(), 0).versionCode;
        } catch (Exception unused) {
            new z.a().a("Failed to retrieve package info.").a(z.j);
            return 0;
        }
    }

    static boolean e(String str) {
        if (str != null && str.length() <= 128) {
            return true;
        }
        new z.a().a("String must be non-null and the max length is 128 characters.").a(z.g);
        return false;
    }

    static int f(String str) {
        try {
            return (int) Long.parseLong(str, 16);
        } catch (NumberFormatException unused) {
            new z.a().a("Unable to parse '").a(str).a("' as a color.").a(z.h);
            return ViewCompat.MEASURED_STATE_MASK;
        }
    }

    static Date g(String str) {
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mmZ", locale);
        try {
            try {
                try {
                    return simpleDateFormat.parse(str);
                } catch (Exception unused) {
                    return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", locale).parse(str);
                }
            } catch (Exception unused2) {
                return null;
            }
        } catch (Exception unused3) {
            return new SimpleDateFormat("yyyy-MM-dd", locale).parse(str);
        }
    }

    static class b {
        double a;
        double b = System.currentTimeMillis();

        b(double d) {
            a(d);
        }

        void a(double d) {
            this.a = d;
            double dCurrentTimeMillis = System.currentTimeMillis();
            Double.isNaN(dCurrentTimeMillis);
            this.b = (dCurrentTimeMillis / 1000.0d) + this.a;
        }

        double b() {
            double dCurrentTimeMillis = System.currentTimeMillis();
            Double.isNaN(dCurrentTimeMillis);
            double d = this.b - (dCurrentTimeMillis / 1000.0d);
            if (d <= 0.0d) {
                return 0.0d;
            }
            return d;
        }

        void c() {
            a(this.a);
        }

        public String toString() {
            return s0.a(b(), 2);
        }

        boolean a() {
            return b() == 0.0d;
        }
    }

    static int a(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getInt(str, -1);
        } catch (ClassCastException unused) {
            new z.a().a("Key " + str + " in SharedPreferences ").a("does not have an int value.").a(z.h);
            return -1;
        }
    }

    static String b(Context context, String str) {
        return b(b(context), str);
    }

    static String b(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, null);
        } catch (ClassCastException unused) {
            new z.a().a("Key " + str + " in SharedPreferences ").a("does not have a String value.").a(z.h);
            return null;
        }
    }

    static boolean f() {
        Context contextB = com.adcolony.sdk.a.b();
        return contextB != null && Build.VERSION.SDK_INT >= 24 && (contextB instanceof Activity) && ((Activity) contextB).isInMultiWindowMode();
    }

    static int e(Context context) {
        int identifier;
        if (context != null && (identifier = context.getResources().getIdentifier("status_bar_height", "dimen", TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE)) > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    static JSONObject a(JSONObject jSONObject) {
        jSONObject.remove("permissions");
        jSONObject.remove("launch_metadata");
        return jSONObject;
    }

    static int a(String str) {
        CRC32 crc32 = new CRC32();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            crc32.update(str.charAt(i));
        }
        return (int) crc32.getValue();
    }

    static String c() {
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null) {
            return "1.0";
        }
        try {
            return contextB.getPackageManager().getPackageInfo(contextB.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            new z.a().a("Failed to retrieve package info.").a(z.j);
            return "1.0";
        }
    }

    static String e() {
        Context contextB = com.adcolony.sdk.a.b();
        return ((contextB instanceof Activity) && contextB.getResources().getConfiguration().orientation == 1) ? "portrait" : "landscape";
    }

    static JSONArray d(Context context) {
        JSONArray jSONArrayA = x.a();
        if (context != null) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
                if (packageInfo.requestedPermissions != null) {
                    jSONArrayA = x.a();
                    int i = 0;
                    while (true) {
                        String[] strArr = packageInfo.requestedPermissions;
                        if (i >= strArr.length) {
                            break;
                        }
                        jSONArrayA.put(strArr[i]);
                        i++;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return jSONArrayA;
    }

    static String b() {
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null) {
            return "";
        }
        PackageManager packageManager = (contextB instanceof Application ? (Application) contextB : ((Activity) contextB).getApplication()).getPackageManager();
        try {
            return packageManager.getApplicationLabel(packageManager.getApplicationInfo(contextB.getPackageName(), 0)).toString();
        } catch (Exception unused) {
            new z.a().a("Failed to retrieve application label.").a(z.j);
            return "";
        }
    }

    static String a() {
        return UUID.randomUUID().toString();
    }

    static JSONArray a(int i) {
        JSONArray jSONArrayA = x.a();
        for (int i2 = 0; i2 < i; i2++) {
            x.b(jSONArrayA, a());
        }
        return jSONArrayA;
    }

    static boolean a(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr2 == null || strArr.length != strArr2.length) {
            return false;
        }
        Arrays.sort(strArr);
        Arrays.sort(strArr2);
        return Arrays.equals(strArr, strArr2);
    }

    static String c(Context context) {
        try {
            return context.getPackageName();
        } catch (Exception unused) {
            return "unknown";
        }
    }

    static int d(String str) {
        str.hashCode();
        if (str.equals("portrait")) {
            return 0;
        }
        return !str.equals("landscape") ? -1 : 1;
    }

    static boolean a(Runnable runnable) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper == null) {
            return false;
        }
        if (c == null) {
            c = new Handler(mainLooper);
        }
        if (mainLooper == Looper.myLooper()) {
            runnable.run();
            return true;
        }
        c.post(runnable);
        return true;
    }

    static String b(String str) {
        try {
            return v0.a(str);
        } catch (Exception unused) {
            return null;
        }
    }

    static boolean b(AudioManager audioManager) {
        if (audioManager == null) {
            new z.a().a("isAudioEnabled() called with a null AudioManager").a(z.j);
            return false;
        }
        try {
            return audioManager.getStreamVolume(3) > 0;
        } catch (Exception e) {
            new z.a().a("Exception occurred when accessing AudioManager.getStreamVolume: ").a(e.toString()).a(z.j);
            return false;
        }
    }

    static double a(AudioManager audioManager) {
        if (audioManager == null) {
            new z.a().a("getAudioVolume() called with a null AudioManager").a(z.j);
            return 0.0d;
        }
        try {
            double streamVolume = audioManager.getStreamVolume(3);
            double streamMaxVolume = audioManager.getStreamMaxVolume(3);
            if (streamMaxVolume == 0.0d) {
                return 0.0d;
            }
            Double.isNaN(streamVolume);
            Double.isNaN(streamMaxVolume);
            return streamVolume / streamMaxVolume;
        } catch (Exception e) {
            new z.a().a("Exception occurred when accessing AudioManager: ").a(e.toString()).a(z.j);
            return 0.0d;
        }
    }

    static String b(JSONArray jSONArray) throws JSONException {
        String str = "";
        for (int i = 0; i < jSONArray.length(); i++) {
            if (i > 0) {
                str = str + ",";
            }
            str = str + jSONArray.getInt(i);
        }
        return str;
    }

    static int b(View view) {
        if (view == null) {
            return 0;
        }
        int[] iArr = {0, 0};
        view.getLocationOnScreen(iArr);
        return (int) (iArr[1] / com.adcolony.sdk.a.c().j().n());
    }

    static AudioManager a(Context context) {
        if (context == null) {
            new z.a().a("getAudioManager called with a null Context").a(z.j);
            return null;
        }
        return (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
    }

    static String a(double d, int i) {
        StringBuilder sb = new StringBuilder();
        a(d, i, sb);
        return sb.toString();
    }

    static void a(double d, int i, StringBuilder sb) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            sb.append(d);
            return;
        }
        if (d < 0.0d) {
            d = -d;
            sb.append('-');
        }
        if (i == 0) {
            sb.append(Math.round(d));
            return;
        }
        long jPow = (long) Math.pow(10.0d, i);
        double d2 = jPow;
        Double.isNaN(d2);
        long jRound = Math.round(d * d2);
        sb.append(jRound / jPow);
        sb.append('.');
        long j = jRound % jPow;
        if (j == 0) {
            for (int i2 = 0; i2 < i; i2++) {
                sb.append('0');
            }
            return;
        }
        for (long j2 = j * 10; j2 < jPow; j2 *= 10) {
            sb.append('0');
        }
        sb.append(j);
    }

    static boolean a(String str, File file) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[8192];
                while (true) {
                    try {
                        try {
                            int i = fileInputStream.read(bArr);
                            if (i <= 0) {
                                break;
                            }
                            messageDigest.update(bArr, 0, i);
                        } catch (IOException e) {
                            throw new RuntimeException("Unable to process file for MD5", e);
                        }
                    } catch (Throwable th) {
                        fileInputStream.close();
                        throw th;
                    }
                    try {
                        fileInputStream.close();
                    } catch (IOException unused) {
                        new z.a().a("Exception on closing MD5 input stream").a(z.j);
                    }
                    throw th;
                }
                boolean zEquals = str.equals(String.format("%40s", new BigInteger(1, messageDigest.digest()).toString(16)).replace(' ', '0'));
                try {
                    fileInputStream.close();
                } catch (IOException unused2) {
                    new z.a().a("Exception on closing MD5 input stream").a(z.j);
                }
                return zEquals;
            } catch (FileNotFoundException unused3) {
                new z.a().a("Exception while getting FileInputStream").a(z.j);
                return false;
            }
        } catch (NoSuchAlgorithmException unused4) {
            new z.a().a("Exception while getting Digest").a(z.j);
            return false;
        }
    }

    static String a(JSONArray jSONArray) throws JSONException {
        String str = "";
        for (int i = 0; i < jSONArray.length(); i++) {
            if (i > 0) {
                str = str + ",";
            }
            switch (jSONArray.getInt(i)) {
                case 1:
                    str = str + "MO";
                    break;
                case 2:
                    str = str + "TU";
                    break;
                case 3:
                    str = str + "WE";
                    break;
                case 4:
                    str = str + "TH";
                    break;
                case 5:
                    str = str + "FR";
                    break;
                case 6:
                    str = str + "SA";
                    break;
                case 7:
                    str = str + "SU";
                    break;
            }
        }
        return str;
    }

    static boolean a(Intent intent, boolean z) {
        try {
            Context contextB = com.adcolony.sdk.a.b();
            if (contextB == null) {
                return false;
            }
            if (!(contextB instanceof Activity)) {
                intent.addFlags(268435456);
            }
            AdColonyInterstitial adColonyInterstitialF = com.adcolony.sdk.a.c().f();
            if (adColonyInterstitialF != null && adColonyInterstitialF.h()) {
                adColonyInterstitialF.f().f();
            }
            if (z) {
                contextB.startActivity(Intent.createChooser(intent, "Handle this via..."));
                return true;
            }
            contextB.startActivity(intent);
            return true;
        } catch (Exception e) {
            new z.a().a(e.toString()).a(z.h);
            return false;
        }
    }

    static boolean a(Intent intent) {
        return a(intent, false);
    }

    static boolean a(String str, int i) {
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null) {
            return false;
        }
        a(new a(contextB, str, i));
        return true;
    }

    static int a(o0 o0Var) {
        boolean z = false;
        try {
            Context contextB = com.adcolony.sdk.a.b();
            if (contextB == null) {
                return 0;
            }
            int i = (int) (contextB.getPackageManager().getPackageInfo(contextB.getPackageName(), 0).lastUpdateTime / 1000);
            int i2 = 1;
            if (new File(o0Var.a() + "AppVersion").exists()) {
                if (x.e(x.c(o0Var.a() + "AppVersion"), "last_update") != i) {
                    z = true;
                } else {
                    i2 = 0;
                }
            } else {
                z = true;
                i2 = 2;
            }
            if (z) {
                try {
                    JSONObject jSONObjectB = x.b();
                    x.b(jSONObjectB, "last_update", i);
                    x.j(jSONObjectB, o0Var.a() + "AppVersion");
                } catch (Exception unused) {
                    return i2;
                }
            }
            return i2;
        } catch (Exception unused2) {
            return 0;
        }
    }

    static int a(View view) {
        if (view == null) {
            return 0;
        }
        int[] iArr = {0, 0};
        view.getLocationOnScreen(iArr);
        return (int) (iArr[0] / com.adcolony.sdk.a.c().j().n());
    }
}

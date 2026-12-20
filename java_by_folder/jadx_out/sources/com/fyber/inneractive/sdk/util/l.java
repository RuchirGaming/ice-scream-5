package com.fyber.inneractive.sdk.util;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Environment;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.webkit.CookieSyncManager;
import android.webkit.WebView;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.google.android.exoplayer2.C;
import defpackage.C$r8$backportedMethods$utility$String$2$joinIterable;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class l {
    protected static Application a;
    static final Comparator<ResolveInfo> b = new Comparator<ResolveInfo>() { // from class: com.fyber.inneractive.sdk.util.l.1
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(ResolveInfo resolveInfo, ResolveInfo resolveInfo2) {
            ResolveInfo resolveInfo3 = resolveInfo;
            ResolveInfo resolveInfo4 = resolveInfo2;
            if (resolveInfo3.activityInfo == null || resolveInfo4.activityInfo == null || resolveInfo3.activityInfo.packageName == null) {
                return 1;
            }
            return resolveInfo3.activityInfo.packageName.compareTo(resolveInfo4.activityInfo.packageName);
        }
    };

    public static Application p() {
        return a;
    }

    public static void a(Application application) {
        a = application;
    }

    public static void q() {
        a.a();
    }

    public static int a(int i) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) a.getSystemService("window");
        if (windowManager == null) {
            return i;
        }
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return (int) ((i / displayMetrics.density) + 0.5f);
    }

    public static int b(int i) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) a.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return (int) ((i * displayMetrics.density) + 0.5f);
    }

    public static int s() {
        return a((Context) a);
    }

    private static boolean a(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static boolean a(String... strArr) {
        for (int i = 0; i < 2; i++) {
            if (!a(strArr[i])) {
                return false;
            }
        }
        return true;
    }

    private static int a(Context context) {
        int i = (context == null || context.getResources() == null || context.getResources().getConfiguration() == null) ? 1 : context.getResources().getConfiguration().orientation;
        try {
            if (Settings.System.getInt(context.getContentResolver(), "accelerometer_rotation", 0) != 1) {
                i = 1;
            }
        } catch (Throwable th) {
            IAlog.a("failed getOrientation. returning portrait orientation", th, new Object[0]);
        }
        Object[] objArr = new Object[1];
        objArr[0] = i == 1 ? "portrait" : "landscape";
        IAlog.b("The device orientation: %s", objArr);
        return i;
    }

    public static void a(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public static void t() {
        if (Build.VERSION.SDK_INT < 21) {
            CookieSyncManager.createInstance(a);
            CookieSyncManager.getInstance().startSync();
        }
    }

    public static void u() {
        if (Build.VERSION.SDK_INT < 21) {
            CookieSyncManager.getInstance().startSync();
        }
    }

    public static void v() {
        if (Build.VERSION.SDK_INT < 21) {
            CookieSyncManager.getInstance().stopSync();
        }
    }

    public static double a(Location location) {
        if (Build.VERSION.SDK_INT < 17) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long time = location.getTime();
            if (time <= 0 || jCurrentTimeMillis <= 0) {
                return 0.0d;
            }
            double d = jCurrentTimeMillis - time;
            Double.isNaN(d);
            return d / 1000.0d;
        }
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        long elapsedRealtimeNanos = location.getElapsedRealtimeNanos();
        if (jElapsedRealtimeNanos <= 0 || elapsedRealtimeNanos <= 0) {
            return 0.0d;
        }
        double d2 = jElapsedRealtimeNanos - elapsedRealtimeNanos;
        Double.isNaN(d2);
        return d2 / 1.0E9d;
    }

    public static float b(Location location) {
        if (Build.VERSION.SDK_INT >= 26) {
            return location.getVerticalAccuracyMeters();
        }
        return 0.0f;
    }

    public static void a(final WebView webView) {
        new Runnable() { // from class: com.fyber.inneractive.sdk.util.l.2
            @Override // java.lang.Runnable
            public final void run() {
                webView.getSettings().setDisplayZoomControls(false);
            }
        }.run();
    }

    public static Drawable c(int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            return a.getDrawable(i);
        }
        return a.getResources().getDrawable(i);
    }

    public static <P> void a(AsyncTask<P, ?, ?> asyncTask, P... pArr) {
        asyncTask.executeOnExecutor(m.a, pArr);
    }

    public static String d(String str) {
        return a.a(str);
    }

    public static void a(Throwable th, SharedPreferences sharedPreferences) {
        String strB = q.b(th);
        if (strB.contains("com.fyber.inneractive")) {
            sharedPreferences.edit().putString("FyberExceptionKey", strB).putString("FyberVersionKey", InneractiveAdManager.getVersion()).putString("FyberNameKey", th.getClass().getName()).putString("FyberDescriptionKey", th.getLocalizedMessage()).commit();
        }
    }

    private static class a {
        private static Map<String, String> a = new HashMap();

        static String a(String str) {
            String string = a.get(str);
            if (TextUtils.isEmpty(string)) {
                IAlog.b("Assets cache: reading file: %s", str);
                try {
                    InputStream inputStreamOpen = l.a.getAssets().open(str, 3);
                    StringBuffer stringBuffer = new StringBuffer();
                    byte[] bArr = new byte[4096];
                    for (int i = 0; i != -1; i = inputStreamOpen.read(bArr)) {
                        stringBuffer.append(new String(bArr, 0, i));
                    }
                    inputStreamOpen.close();
                    string = stringBuffer.toString();
                    IAlog.b("Assets cache: success - %s", str);
                } catch (IOException e) {
                    IAlog.b("Assets cache: Could not read response from file", new Object[0]);
                    IAlog.a(q.a(e), new Object[0]);
                }
                if (!TextUtils.isEmpty(string)) {
                    a.put(str, string);
                }
            } else {
                IAlog.b("Assets cache: returning cached assets for %s", str);
            }
            return string;
        }

        static void a() {
            a.clear();
        }
    }

    public static String a(String str, Collection<String> collection) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C$r8$backportedMethods$utility$String$2$joinIterable.join(str, collection);
        }
        return TextUtils.join(str, collection);
    }

    public static String b(String str, Collection<Integer> collection) {
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next()));
        }
        return a(str, arrayList);
    }

    public static String a(String str, Context context) {
        FileInputStream fileInputStreamOpenFileInput;
        String str2 = null;
        try {
            fileInputStreamOpenFileInput = context.openFileInput(str);
            try {
                int iAvailable = fileInputStreamOpenFileInput.available();
                byte[] bArr = new byte[iAvailable];
                if (fileInputStreamOpenFileInput.read(bArr) == iAvailable) {
                    str2 = new String(bArr, C.UTF8_NAME);
                }
            } catch (Throwable unused) {
                try {
                    IAlog.b("readFileFromContext failed reading %s", str);
                } finally {
                    q.b(fileInputStreamOpenFileInput);
                }
            }
        } catch (Throwable unused2) {
            fileInputStreamOpenFileInput = null;
        }
        return str2;
    }

    public static boolean a(String str, Context context, byte[] bArr) {
        FileOutputStream fileOutputStreamOpenFileOutput;
        try {
            fileOutputStreamOpenFileOutput = context.openFileOutput(str, 0);
            try {
                fileOutputStreamOpenFileOutput.write(bArr);
                fileOutputStreamOpenFileOutput.flush();
                q.b(fileOutputStreamOpenFileOutput);
                return true;
            } catch (Throwable unused) {
                try {
                    IAlog.b("writeFileWithContext failed writing %s", str);
                    return false;
                } finally {
                    q.b(fileOutputStreamOpenFileOutput);
                }
            }
        } catch (Throwable unused2) {
            fileOutputStreamOpenFileOutput = null;
        }
    }

    public static String y() {
        try {
            return Environment.getExternalStorageState();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void a(final com.fyber.inneractive.sdk.a.a aVar) {
        m.a(new Runnable() { // from class: com.fyber.inneractive.sdk.util.l.3
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (l.a == null || aVar == null) {
                        return;
                    }
                    l.a.getSharedPreferences("IAConfigurationPreferences", 0).edit().remove(aVar.a()).apply();
                } catch (Throwable unused) {
                }
            }
        });
    }

    public static int a(float f) {
        return (int) (TypedValue.applyDimension(1, f, a.getResources().getDisplayMetrics()) + 0.5f);
    }

    public static int r() {
        return ((WindowManager) a.getSystemService("window")).getDefaultDisplay().getRotation();
    }

    public static boolean c(String str) {
        try {
            return a.checkCallingOrSelfPermission(str) == 0;
        } catch (Throwable unused) {
        }
    }

    public static int w() {
        int i;
        WindowManager windowManager;
        Display defaultDisplay;
        Application application = a;
        if (application == null || (windowManager = (WindowManager) application.getSystemService("window")) == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            i = -1;
        } else {
            Point point = new Point();
            defaultDisplay.getSize(point);
            i = point.y;
        }
        if (i != -1) {
            return i;
        }
        try {
            DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
            if (displayMetrics != null) {
                i = displayMetrics.heightPixels;
            }
        } catch (Throwable unused) {
        }
        if (i == -1) {
            return 480;
        }
        return i;
    }

    public static int x() {
        int i;
        WindowManager windowManager;
        Display defaultDisplay;
        try {
            if (a == null || (windowManager = (WindowManager) a.getSystemService("window")) == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
                i = -1;
            } else {
                Point point = new Point();
                defaultDisplay.getSize(point);
                i = point.x;
            }
        } catch (Throwable unused) {
        }
        if (i != -1) {
            return i;
        }
        try {
            DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
            if (displayMetrics != null) {
                i = displayMetrics.widthPixels;
            }
        } catch (Throwable unused2) {
        }
        if (i == -1) {
            return 320;
        }
        return i;
    }
}

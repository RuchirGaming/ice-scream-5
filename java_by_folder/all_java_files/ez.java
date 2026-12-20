package com.my.target;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.media.AudioManager;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import com.google.android.exoplayer2.util.MimeTypes;
import com.ironsource.sdk.constants.Constants;
import com.tapjoy.TapjoyConstants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ez extends fb {
    private boolean hB = false;

    ez() {
    }

    private static File C(Context context) {
        File[] externalFilesDirs = context.getExternalFilesDirs(null);
        if (externalFilesDirs != null && externalFilesDirs.length != 0) {
            if (Build.VERSION.SDK_INT < 21) {
                return externalFilesDirs[externalFilesDirs.length - 1];
            }
            for (File file : externalFilesDirs) {
                if (a(file)) {
                    return file;
                }
            }
            File externalFilesDir = context.getExternalFilesDir(null);
            if (a(externalFilesDir)) {
                return externalFilesDir;
            }
        }
        return null;
    }

    private void D(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        if (audioManager == null) {
            return;
        }
        addParam("rs", audioManager.getRingerMode() == 2 ? "1" : "0");
    }

    private void E(Context context) {
        List<InputMethodInfo> enabledInputMethodList;
        InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
        if (inputMethodManager == null || (enabledInputMethodList = inputMethodManager.getEnabledInputMethodList()) == null) {
            return;
        }
        HashSet hashSet = null;
        Iterator<InputMethodInfo> it = enabledInputMethodList.iterator();
        while (it.hasNext()) {
            List<InputMethodSubtype> enabledInputMethodSubtypeList = inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true);
            if (enabledInputMethodSubtypeList != null) {
                for (InputMethodSubtype inputMethodSubtype : enabledInputMethodSubtypeList) {
                    if ("keyboard".equals(inputMethodSubtype.getMode())) {
                        String locale = inputMethodSubtype.getLocale();
                        if (!TextUtils.isEmpty(locale)) {
                            if (hashSet == null) {
                                hashSet = new HashSet();
                            }
                            hashSet.add(locale.split("_", 2)[0]);
                        }
                    }
                }
            }
        }
        if (hashSet == null || hashSet.isEmpty()) {
            return;
        }
        String strJoin = TextUtils.join(",", hashSet);
        if (TextUtils.isEmpty(strJoin)) {
            return;
        }
        addParam("kb_lang", strJoin);
    }

    private void F(Context context) {
        File filesDir = context.getFilesDir();
        if (filesDir == null) {
            return;
        }
        long totalSpace = filesDir.getTotalSpace();
        long freeSpace = filesDir.getFreeSpace();
        addParam("mm_tt", String.valueOf(totalSpace));
        addParam("mm_av", String.valueOf(freeSpace));
        File fileC = Build.VERSION.SDK_INT >= 19 ? C(context) : context.getExternalFilesDir(null);
        if (fileC == null) {
            return;
        }
        long totalSpace2 = fileC.getTotalSpace();
        long freeSpace2 = fileC.getFreeSpace();
        if (freeSpace == freeSpace2 && totalSpace == totalSpace2) {
            return;
        }
        addParam("emm_tt", String.valueOf(totalSpace2));
        addParam("emm_av", String.valueOf(freeSpace2));
    }

    private Point G(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return null;
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        Point point = new Point();
        if (Build.VERSION.SDK_INT >= 17) {
            defaultDisplay.getRealSize(point);
        } else {
            defaultDisplay.getSize(point);
        }
        return point;
    }

    private static boolean a(File file) {
        if (file == null) {
            return false;
        }
        return Environment.isExternalStorageRemovable(file) || !Environment.isExternalStorageEmulated(file);
    }

    @Override // com.my.target.fb
    public synchronized void collectData(Context context) {
        String str;
        String str2;
        PackageManager packageManager;
        String str3;
        String string;
        String strSubstring;
        String networkOperatorName;
        String str4;
        String str5;
        int i;
        int i2;
        String string2;
        String str6;
        if (this.hB) {
            return;
        }
        ae.a("collect application info...");
        String str7 = Build.DEVICE;
        String str8 = Build.MANUFACTURER;
        String str9 = Build.MODEL;
        String str10 = Build.VERSION.RELEASE;
        String packageName = context.getPackageName();
        String language = Locale.getDefault().getLanguage();
        String language2 = context.getResources().getConfiguration().locale.getLanguage();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        String str11 = "";
        int i3 = displayMetrics.densityDpi;
        float f = displayMetrics.density;
        TimeZone timeZone = TimeZone.getDefault();
        String string3 = "";
        try {
            StringBuilder sb = new StringBuilder();
            str = "";
            str2 = "";
            try {
                sb.append(timeZone.getDisplayName(false, 0));
                sb.append(" ");
                sb.append(timeZone.getID());
                string3 = sb.toString();
            } catch (Throwable th) {
                th = th;
                ae.b("Timezone name error " + th.getMessage());
            }
        } catch (Throwable th2) {
            th = th2;
            str = "";
            str2 = "";
        }
        String str12 = string3;
        af.b(new Runnable() { // from class: com.my.target.ez.1
            @Override // java.lang.Runnable
            public void run() {
                ez.this.addParam("rooted", String.valueOf(ez.this.dP() ? 1 : 0));
            }
        });
        PackageManager packageManager2 = null;
        try {
            packageManager2 = context.getPackageManager();
            try {
                PackageInfo packageInfo = packageManager2.getPackageInfo(packageName, 0);
                String str13 = packageInfo.versionName;
                try {
                    str11 = str13;
                    try {
                        string = Build.VERSION.SDK_INT >= 28 ? Long.toString(packageInfo.getLongVersionCode()) : Integer.toString(packageInfo.versionCode);
                        str3 = str11;
                        packageManager = packageManager2;
                    } catch (Throwable unused) {
                        packageManager2 = packageManager2;
                        packageManager = packageManager2;
                        str3 = str11;
                        string = "";
                    }
                } catch (Throwable unused2) {
                    str11 = str13;
                }
            } catch (Throwable unused3) {
            }
        } catch (Throwable unused4) {
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager != null) {
            networkOperatorName = telephonyManager.getNetworkOperatorName();
            String simOperator = telephonyManager.getSimState() == 5 ? telephonyManager.getSimOperator() : str;
            String networkOperator = telephonyManager.getNetworkOperator();
            if (TextUtils.isEmpty(networkOperator)) {
                str6 = simOperator;
            } else {
                str6 = simOperator;
                if (networkOperator.length() > 3) {
                    String strSubstring2 = networkOperator.substring(3);
                    strSubstring = networkOperator.substring(0, 3);
                    str5 = strSubstring2;
                }
                str4 = str6;
            }
            str5 = networkOperator;
            strSubstring = "";
            str4 = str6;
        } else {
            strSubstring = "";
            networkOperatorName = "";
            str4 = str;
            str5 = str2;
        }
        Point pointG = G(context);
        if (pointG != null) {
            i2 = pointG.x;
            i = pointG.y;
        } else {
            i = 0;
            i2 = 0;
        }
        String strEY = ij.ac(context).eY();
        if (TextUtils.isEmpty(strEY)) {
            string2 = UUID.randomUUID().toString();
            ij.ac(context).al(string2);
        } else {
            string2 = strEY;
        }
        String str14 = string2;
        int i4 = i2;
        addParam("dkm", (context.getResources().getConfiguration().uiMode & 48) == 32 ? "1" : "0");
        if (packageManager != null) {
            try {
                addParam("tscr", packageManager.hasSystemFeature("android.hardware.touchscreen") ? "1" : "0");
            } catch (Throwable unused5) {
            }
        }
        try {
            addParam("uimd", String.valueOf(((UiModeManager) context.getSystemService("uimode")).getCurrentModeType()));
        } catch (Throwable unused6) {
        }
        try {
            F(context);
        } catch (Throwable unused7) {
        }
        try {
            D(context);
        } catch (Throwable unused8) {
        }
        try {
            E(context);
        } catch (Throwable unused9) {
        }
        addParam("device", str7);
        addParam("os", Constants.JAVASCRIPT_INTERFACE_NAME);
        addParam("manufacture", str8);
        addParam("osver", str10);
        addParam(TapjoyConstants.TJC_APP_PLACEMENT, packageName);
        addParam("appver", str3);
        addParam("appbuild", string);
        addParam("lang", language);
        addParam("app_lang", language2);
        addParam("sim_loc", strSubstring);
        addParam("euname", str9);
        addParam("w", String.valueOf(i4));
        addParam("h", String.valueOf(i));
        addParam("dpi", String.valueOf(i3));
        addParam("density", String.valueOf(f));
        addParam("operator_id", str5);
        addParam("operator_name", networkOperatorName);
        addParam("sim_operator_id", str4);
        addParam(TapjoyConstants.TJC_DEVICE_TIMEZONE, str12);
        addParam("instance_id", str14);
        for (Map.Entry<String, String> entry : getMap().entrySet()) {
            ae.a(entry.getKey() + " = " + entry.getValue());
        }
        this.hB = true;
        ae.a("collected");
    }

    /* JADX WARN: Code duplicated, block: B:81:0x009e A[EXC_TOP_SPLITTER, PHI: r0 r8
      0x009e: PHI (r0v15 boolean) = (r0v16 boolean), (r0v13 boolean) binds: [B:42:0x00a3, B:38:0x009c] A[DONT_GENERATE, DONT_INLINE]
      0x009e: PHI (r8v6 java.lang.Process) = (r8v7 java.lang.Process), (r8v8 java.lang.Process) binds: [B:42:0x00a3, B:38:0x009c] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x00a6 A[SYNTHETIC] */
    boolean dP() {
        Process processExec;
        BufferedReader bufferedReader;
        String str = Build.TAGS;
        boolean z = str != null && str.contains("test-keys");
        if (!z) {
            String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"};
            for (int i = 0; i < 10; i++) {
                if (new File(strArr[i]).exists()) {
                    z = true;
                    break;
                }
            }
        }
        BufferedReader bufferedReader2 = null;
        if (!z) {
            Runtime runtime = Runtime.getRuntime();
            String[] strArr2 = {"/system/xbin/which su", "/system/bin/which su", "which su"};
            for (int i2 = 0; i2 < 3; i2++) {
                try {
                    processExec = runtime.exec(strArr2[i2]);
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                        try {
                            StringBuilder sb = new StringBuilder();
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb.append(line);
                            }
                            processExec.destroy();
                            if (TextUtils.isEmpty(sb.toString())) {
                                try {
                                    bufferedReader.close();
                                    if (processExec != null) {
                                        processExec.destroy();
                                    }
                                } catch (Throwable unused) {
                                    if (processExec != null) {
                                    }
                                }
                            } else {
                                try {
                                    bufferedReader.close();
                                    if (processExec != null) {
                                        try {
                                            processExec.destroy();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    z = true;
                                    break;
                                } catch (Throwable unused3) {
                                    z = true;
                                    if (processExec != null) {
                                        try {
                                            processExec.destroy();
                                        } catch (Throwable unused4) {
                                        }
                                    }
                                }
                            }
                            if (processExec != null) {
                                processExec.destroy();
                            }
                        } catch (Throwable unused5) {
                            if (bufferedReader != null) {
                            }
                            if (processExec != null) {
                                processExec.destroy();
                            }
                        }
                    } catch (Throwable unused6) {
                        bufferedReader = null;
                    }
                } catch (Throwable unused7) {
                    processExec = null;
                }
            }
        }
        if (!z) {
            try {
                try {
                    BufferedReader bufferedReader3 = new BufferedReader(new InputStreamReader(new FileInputStream(String.format(Locale.US, "/proc/%d/mounts", Integer.valueOf(Process.myPid())))));
                    try {
                        String[] strArr3 = {"/sbin/.magisk/", "/sbin/.core/mirror", "/sbin/.core/img", "/sbin/.core/db-0/magisk.db"};
                        while (true) {
                            String line2 = bufferedReader3.readLine();
                            if (line2 == null) {
                                break;
                            }
                            for (int i3 = 0; i3 < 4; i3++) {
                                if (line2.contains(strArr3[i3])) {
                                    z = true;
                                    break;
                                }
                            }
                        }
                        bufferedReader3.close();
                    } catch (Throwable unused8) {
                        bufferedReader2 = bufferedReader3;
                        if (bufferedReader2 != null) {
                            bufferedReader2.close();
                        }
                        return z;
                    }
                } catch (Throwable unused9) {
                }
            } catch (Throwable unused10) {
            }
        }
        return z;
    }
}

package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.TextView;
import com.ironsource.sdk.constants.Constants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: DisplayInfo.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class hj {
    private static final String a = hj.class.getSimpleName();
    private static String b = null;

    public static int a(int i) {
        return Math.round(i * a().c);
    }

    public static hk a() {
        Context contextC = gu.c();
        if (contextC == null) {
            return new hk(0, 0, 2.0f);
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) contextC.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        float f = displayMetrics.density;
        return new hk(Math.round(displayMetrics.widthPixels / f), Math.round(displayMetrics.heightPixels / f), f);
    }

    public static int b(int i) {
        return Math.round(i / a().c);
    }

    public static byte b() {
        Context contextC = gu.c();
        if (contextC == null) {
            return (byte) 1;
        }
        int rotation = ((WindowManager) contextC.getSystemService("window")).getDefaultDisplay().getRotation();
        int i = contextC.getResources().getConfiguration().orientation;
        if (i == 1) {
            return (rotation == 1 || rotation == 2) ? (byte) 2 : (byte) 1;
        }
        if (i != 2) {
            return (byte) 1;
        }
        return (rotation == 0 || rotation == 1) ? (byte) 3 : (byte) 4;
    }

    public static Map<String, String> c() {
        String str;
        HashMap map = new HashMap();
        try {
            map.put("d-device-screen-density", String.valueOf(a().c));
            hk hkVarA = a();
            map.put("d-device-screen-size", hkVarA.a + "X" + hkVarA.b);
            Context contextC = gu.c();
            if (contextC == null) {
                str = "0x0";
            } else {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ((WindowManager) contextC.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
                str = displayMetrics.widthPixels + "x" + displayMetrics.heightPixels;
            }
            map.put("d-density-dependent-screen-size", str);
            map.put("d-orientation", String.valueOf((int) b()));
            map.put("d-textsize", String.valueOf(new TextView(gu.c()).getTextSize()));
        } catch (Exception unused) {
        }
        return map;
    }

    public static void a(Context context) {
        Window window;
        WindowInsets rootWindowInsets;
        if (!(context instanceof Activity) || (window = ((Activity) context).getWindow()) == null || (rootWindowInsets = window.getDecorView().getRootWindowInsets()) == null) {
            return;
        }
        a(context, rootWindowInsets);
    }

    public static void a(final Context context, final WindowInsets windowInsets) {
        gu.a(new Runnable() { // from class: com.inmobi.media.hj.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    String[] strArrSplit = windowInsets.getSystemGestureInsets().toString().split("Insets");
                    StringBuffer stringBuffer = new StringBuffer();
                    if (strArrSplit.length > 1) {
                        String[] strArrSplit2 = strArrSplit[1].replaceAll("[^0-9,=a-zA-Z]*", "").split(",");
                        stringBuffer.append("{");
                        for (int i = 0; i < strArrSplit2.length; i++) {
                            String[] strArrSplit3 = strArrSplit2[i].split(Constants.RequestParameters.EQUAL);
                            if (strArrSplit3.length == 2) {
                                stringBuffer.append("\"" + strArrSplit3[0] + "\"");
                                stringBuffer.append(":");
                                stringBuffer.append(hj.b(Integer.parseInt(strArrSplit3[1])));
                                if (i < strArrSplit2.length - 1) {
                                    stringBuffer.append(", ");
                                }
                            }
                        }
                        stringBuffer.append("}");
                    }
                    if (stringBuffer.length() > 0) {
                        String unused = hj.b = stringBuffer.toString();
                        gp.a(context, "gesture_info_store").a("gesture_margin", stringBuffer.toString());
                    }
                } catch (Exception unused2) {
                    String unused3 = hj.a;
                }
            }
        });
    }

    public static String d() {
        String str = b;
        if (str != null) {
            return str;
        }
        Context contextC = gu.c();
        String strB = contextC == null ? null : gp.a(contextC, "gesture_info_store").b("gesture_margin");
        b = strB;
        return strB;
    }
}

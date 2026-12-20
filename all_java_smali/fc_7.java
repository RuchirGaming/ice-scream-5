package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import android.webkit.WebViewDatabase;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class fc {
    public static final long a = (long) (Math.floor(Math.random() * 4.294967295E9d) + 1.0d);

    public static void a(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception unused) {
            }
        }
    }

    public static boolean a(ag agVar) {
        return agVar == null || agVar.a_();
    }

    public static ResultReceiver a(ResultReceiver resultReceiver) {
        if (resultReceiver == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        resultReceiver.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        ResultReceiver resultReceiver2 = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return resultReceiver2;
    }

    public static void a(WebView webView) {
        try {
            WebView.class.getDeclaredMethod("onPause", new Class[0]).invoke(webView, new Object[0]);
        } catch (Exception unused) {
        }
    }

    public static void b(WebView webView) {
        try {
            WebView.class.getDeclaredMethod("onResume", new Class[0]).invoke(webView, new Object[0]);
        } catch (Exception unused) {
        }
    }

    public static Bitmap a(String str) {
        try {
            String strSubstring = str.substring(str.indexOf(",") + 1);
            if (TextUtils.isEmpty(strSubstring)) {
                return null;
            }
            byte[] bArrDecode = Base64.decode(strSubstring, 0);
            return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String a(Context context) {
        return context.getSharedPreferences("YadPreferenceFile", 0).getString("SessionData", null);
    }

    public static void a(Context context, String str) {
        context.getSharedPreferences("YadPreferenceFile", 0).edit().putString("SessionData", str).apply();
    }

    public static boolean b(Context context) {
        try {
            return WebViewDatabase.getInstance(context) != null;
        } catch (Throwable unused) {
        }
    }

    public static int b(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public static Integer c(String str) {
        try {
            return Integer.valueOf(str);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Long a(String str, Long l) {
        if (str != null) {
            try {
                return Long.valueOf(str);
            } catch (NumberFormatException unused) {
            }
        }
        return l;
    }

    public static <T> String a(T t) {
        return t.toString();
    }

    public static List<bw> a(aa aaVar, Map<String, String> map) {
        List<String> listF = aaVar.f();
        List<Long> listJ = aaVar.j();
        List<Integer> listK = aaVar.k();
        ArrayList arrayList = new ArrayList();
        if (listF != null) {
            int i = 0;
            while (i < listF.size()) {
                String strA = a(listF.get(i), map);
                long jLongValue = listJ.size() > i ? listJ.get(i).longValue() : 0L;
                int iIntValue = listK.size() > i ? listK.get(i).intValue() : 0;
                bw bwVar = new bw();
                bwVar.a(strA);
                bwVar.a(jLongValue);
                bwVar.a(iIntValue);
                arrayList.add(bwVar);
                i++;
            }
        }
        return arrayList;
    }

    private static String a(String str, Map<String, String> map) {
        if (map == null) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        return builderBuildUpon.build().toString();
    }

    public static int a(JSONObject jSONObject, String str, int i) {
        int iOptInt = jSONObject.optInt(str, i);
        return iOptInt >= 0 ? iOptInt : i;
    }
}

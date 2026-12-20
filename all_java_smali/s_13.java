package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MimeDetector.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class s {
    private static volatile s c;
    private Map<String, String> a;
    private volatile boolean b = false;
    private Context d;

    public static String a(Context context, String str) {
        if (str != null) {
            try {
                if (str.startsWith("http") && str.contains("?")) {
                    str = str.split("\\?")[0];
                    if (str.endsWith("/")) {
                        str = str.substring(0, str.length() - 1);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return a(context).a(str);
    }

    static s a(Context context) {
        if (c == null) {
            synchronized (s.class) {
                if (c == null) {
                    c = new s(context);
                }
            }
        }
        return c;
    }

    private s(Context context) {
        if (context != null && this.d == null) {
            this.d = context.getApplicationContext();
            a();
        }
        this.d = context;
    }

    public final String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strD = d(str);
        if (TextUtils.isEmpty(strD)) {
            return null;
        }
        return b(strD);
    }

    private static String b(String str) {
        String strSubstring;
        int iIndexOf = str.indexOf(47);
        int iIndexOf2 = str.indexOf(59);
        if (iIndexOf < 0) {
            return null;
        }
        String lowerCase = str.substring(0, iIndexOf).trim().toLowerCase(Locale.ENGLISH);
        if (!c(lowerCase)) {
            return null;
        }
        int i = iIndexOf + 1;
        if (iIndexOf2 < 0) {
            strSubstring = str.substring(i);
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        String lowerCase2 = strSubstring.trim().toLowerCase(Locale.ENGLISH);
        if (!c(lowerCase2)) {
            return null;
        }
        StringBuilder sb = new StringBuilder(lowerCase.length() + lowerCase2.length() + 1);
        sb.append(lowerCase);
        sb.append('/');
        sb.append(lowerCase2);
        return sb.toString();
    }

    private static boolean a(char c2) {
        return c2 > ' ' && c2 < 127 && "()<>@,;:/[]?=\\\"".indexOf(c2) < 0;
    }

    private static boolean c(String str) {
        int length = str.length();
        if (length == 0) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (!a(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private String d(String str) {
        String str2;
        String strE = e(str);
        if (strE.isEmpty()) {
            return null;
        }
        a();
        Map<String, String> map = this.a;
        if (map == null || map.isEmpty()) {
            return null;
        }
        do {
            str2 = this.a.get(strE);
            if (str2 == null) {
                strE = e(strE);
            }
            if (str2 != null) {
                break;
            }
        } while (!strE.isEmpty());
        return str2;
    }

    private static String e(String str) {
        int iIndexOf;
        return (str == null || str.isEmpty() || (iIndexOf = str.indexOf(46)) < 0 || iIndexOf >= str.length() + (-1)) ? "" : str.substring(iIndexOf + 1);
    }

    private void a() {
        if (this.d == null || this.b) {
            return;
        }
        synchronized (this) {
            if (!this.b) {
                List list = (List) AccessController.doPrivileged(new PrivilegedAction<List<String>>() { // from class: com.bytedance.sdk.openadsdk.utils.s.1
                    @Override // java.security.PrivilegedAction
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public List<String> run() {
                        BufferedReader bufferedReader;
                        InputStream inputStream = null;
                        try {
                            ArrayList arrayList = new ArrayList();
                            InputStream inputStreamOpen = s.this.d.getAssets().open("tt_mime_type.pro");
                            try {
                                bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen));
                                while (true) {
                                    try {
                                        String line = bufferedReader.readLine();
                                        if (line == null) {
                                            break;
                                        }
                                        if (!TextUtils.isEmpty(line)) {
                                            arrayList.add(line);
                                        }
                                    } catch (Throwable unused) {
                                        inputStream = inputStreamOpen;
                                        try {
                                            return Collections.emptyList();
                                        } finally {
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (Throwable unused2) {
                                                }
                                            }
                                            if (bufferedReader != null) {
                                                try {
                                                    bufferedReader.close();
                                                } catch (Throwable unused3) {
                                                }
                                            }
                                        }
                                    }
                                }
                                if (inputStreamOpen != null) {
                                    try {
                                        inputStreamOpen.close();
                                    } catch (Throwable unused4) {
                                    }
                                }
                                try {
                                    bufferedReader.close();
                                } catch (Throwable unused5) {
                                }
                                return arrayList;
                            } catch (Throwable unused6) {
                                bufferedReader = null;
                            }
                        } catch (Throwable unused7) {
                            bufferedReader = null;
                        }
                    }
                });
                this.a = new HashMap(list.size());
                String strSubstring = "";
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str = strSubstring + ((String) it.next());
                    if (str.endsWith("\\")) {
                        strSubstring = str.substring(0, str.length() - 1);
                    } else {
                        f(str);
                        strSubstring = "";
                    }
                }
                if (!strSubstring.isEmpty()) {
                    f(strSubstring);
                }
                this.b = true;
            }
        }
    }

    private void f(String str) {
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return;
        }
        if (strTrim.charAt(0) == '#') {
            return;
        }
        String strReplaceAll = strTrim.replaceAll("\\s*#.*", "");
        if (strReplaceAll.indexOf(61) > 0) {
            Matcher matcher = Pattern.compile("\\btype=(\"\\p{Graph}+?/\\p{Graph}+?\"|\\p{Graph}+/\\p{Graph}+\\b)").matcher(strReplaceAll);
            if (matcher.find()) {
                String strSubstring = matcher.group().substring(5);
                if (strSubstring.charAt(0) == '\"') {
                    strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
                }
                Matcher matcher2 = Pattern.compile("\\bexts=(\"[\\p{Graph}|\\p{Blank}]+?\"|\\p{Graph}+\\b)").matcher(strReplaceAll);
                if (matcher2.find()) {
                    String strSubstring2 = matcher2.group().substring(5);
                    if (strSubstring2.charAt(0) == '\"') {
                        strSubstring2 = strSubstring2.substring(1, strSubstring2.length() - 1);
                    }
                    for (String str2 : strSubstring2.split("[\\p{Blank}|\\p{Punct}]+")) {
                        a(str2, strSubstring);
                    }
                    return;
                }
                return;
            }
            return;
        }
        String[] strArrSplit = strReplaceAll.split("\\s+");
        for (int i = 1; i < strArrSplit.length; i++) {
            a(strArrSplit[i], strArrSplit[0]);
        }
    }

    private void a(String str, String str2) {
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty() || this.a.containsKey(str)) {
            return;
        }
        this.a.put(str, str2);
    }
}

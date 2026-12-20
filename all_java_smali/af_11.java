package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

/* JADX INFO: compiled from: TestHelperUtils.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class af {
    private static String a;

    /* JADX WARN: Code duplicated, block: B:33:0x006f A[Catch: Exception -> 0x006b, TRY_LEAVE, TryCatch #3 {Exception -> 0x006b, blocks: (B:29:0x0067, B:33:0x006f), top: B:53:0x0067 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0087 A[Catch: Exception -> 0x0083, TRY_LEAVE, TryCatch #7 {Exception -> 0x0083, blocks: (B:41:0x007f, B:45:0x0087), top: B:56:0x007f }] */
    /* JADX WARN: Code duplicated, block: B:56:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.FileReader] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.io.FileReader, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.FileReader] */
    public static String a(String str) throws Throwable {
        BufferedReader bufferedReader;
        Exception e;
        StringBuilder sb = new StringBuilder();
        ?? r1 = 0;
        ?? r2 = 0;
        try {
            try {
                File file = new File("data/data/com.union_test.internationad/" + ((String) str));
                if (!file.exists()) {
                    return null;
                }
                str = new FileReader(file);
                try {
                    bufferedReader = new BufferedReader(str);
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb.append(line);
                        } catch (Exception e2) {
                            e = e2;
                        }
                    }
                    String string = sb.toString();
                    try {
                        str.close();
                        bufferedReader.close();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    return string;
                } catch (Exception e4) {
                    bufferedReader = null;
                    e = e4;
                } catch (Throwable th) {
                    th = th;
                    r1 = str;
                    if (r1 != 0) {
                        try {
                            r1.close();
                            if (r1 != 0) {
                                (r2 == true ? 1 : 0).close();
                            }
                        } catch (Exception e5) {
                            e5.printStackTrace();
                            throw th;
                        }
                    } else if (r1 != 0) {
                        (r2 == true ? 1 : 0).close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e6) {
            bufferedReader = null;
            e = e6;
            str = 0;
        } catch (Throwable th3) {
            th = th3;
            if (r1 != 0) {
                r1.close();
                if (r1 != 0) {
                    (r2 == true ? 1 : 0).close();
                }
            } else if (r1 != 0) {
                (r2 == true ? 1 : 0).close();
            }
            throw th;
        }
        e.printStackTrace();
        if (str != 0) {
            try {
                str.close();
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        } else if (bufferedReader != null) {
            bufferedReader.close();
        }
        return sb.toString();
    }

    public static boolean a() {
        return q.c() && com.bytedance.sdk.openadsdk.core.g.b().s() && com.bytedance.sdk.openadsdk.core.g.b().t();
    }

    public static String b(String str) {
        try {
            if (!a()) {
                return str;
            }
            String strU = com.bytedance.sdk.openadsdk.core.g.b().u();
            if (TextUtils.isEmpty(strU)) {
                return str;
            }
            Log.d("TestHelperUtils", "AnyDoorId=" + strU);
            return Uri.parse(str).buildUpon().appendQueryParameter(b(), strU).appendQueryParameter("aid", "5001121").toString();
        } catch (Throwable unused) {
            return str;
        }
    }

    public static String b() {
        if (TextUtils.isEmpty(a)) {
            a = new String(Base64.decode("ZGV2aWNlX2lk", 0));
        }
        return a;
    }
}

package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class Kj {
    private final Ni a;
    private final String b;

    public Kj(Ni ni) {
        this(ni, null);
    }

    public void a() {
        synchronized (this) {
            this.a.commit();
        }
    }

    public String b() {
        return this.b;
    }

    String c(String str) {
        return this.a.getString(str, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends Kj> T d(String str) {
        synchronized (this) {
            this.a.remove(str);
        }
        return this;
    }

    public Kj(Ni ni, String str) {
        this.a = ni;
        this.b = str;
    }

    protected Io b(String str) {
        return new Io(str, b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected <T extends Kj> T b(String str, String str2) {
        synchronized (this) {
            this.a.a(str, str2);
        }
        return this;
    }

    public long a(String str, long j) {
        return this.a.getLong(str, j);
    }

    int a(String str, int i) {
        return this.a.getInt(str, i);
    }

    String a(String str, String str2) {
        return this.a.getString(str, str2);
    }

    public boolean a(String str, boolean z) {
        return this.a.getBoolean(str, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends Kj> T b(String str, long j) {
        synchronized (this) {
            this.a.a(str, j);
        }
        return this;
    }

    public boolean a(String str) {
        return this.a.a(str);
    }

    String[] a(String str, String[] strArr) {
        String string = this.a.getString(str, null);
        if (!TextUtils.isEmpty(string)) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                strArr = new String[jSONArray.length()];
                for (int i = 0; i < jSONArray.length(); i++) {
                    strArr[i] = jSONArray.optString(i);
                }
            } catch (Throwable unused) {
            }
        }
        return strArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected <T extends Kj> T b(String str, int i) {
        synchronized (this) {
            this.a.a(str, i);
        }
        return this;
    }

    List<String> a(String str, List<String> list) {
        String[] strArrA = a(str, list == null ? null : (String[]) list.toArray(new String[list.size()]));
        if (strArrA == null) {
            return null;
        }
        return Arrays.asList(strArrA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends Kj> T b(String str, boolean z) {
        synchronized (this) {
            this.a.a(str, z);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected <T extends Kj> T b(String str, String[] strArr) {
        String string;
        try {
            JSONArray jSONArray = new JSONArray();
            for (String str2 : strArr) {
                jSONArray.put(str2);
            }
            string = jSONArray.toString();
        } catch (Throwable unused) {
            string = null;
        }
        this.a.a(str, string);
        return this;
    }

    protected <T extends Kj> T b(String str, List<String> list) {
        return (T) b(str, (String[]) list.toArray(new String[list.size()]));
    }
}

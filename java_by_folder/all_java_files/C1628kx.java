package com.yandex.metrica.impl.ob;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1628kx {
    public final String a;
    public final String b;
    public final c c;
    public final int d;
    public final boolean e;
    public final d f;
    public final a g;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kx$a */
    enum a {
        LIST("LIST"),
        LABEL("LABEL"),
        BUTTON("BUTTON"),
        CONTAINER("CONTAINER"),
        TOOLBAR("TOOLBAR"),
        INPUT("INPUT"),
        IMAGE("IMAGE"),
        WEBVIEW("WEBVIEW"),
        OTHER("OTHER");

        private final String k;

        a(String str) {
            this.k = str;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kx$b */
    enum b {
        TEXT("TEXT"),
        HTML("HTML");

        final String d;

        b(String str) {
            this.d = str;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kx$c */
    enum c {
        TEXT_TOO_LONG("TEXT_TOO_LONG"),
        REGEXP_NOT_MATCHED("REGEXP_NOT_MATCHED"),
        IRRELEVANT_CLASS("IRRELEVANT_CLASS"),
        BAD_REGEXP_MATCHED("BAD_REGEXP_MATCHED"),
        EQUALS("EQUALS"),
        CONTAINS("CONTAINS");

        private final String h;

        c(String str) {
            this.h = str;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kx$d */
    enum d {
        VIEW_CONTAINER("VIEW_CONTAINER"),
        VIEW("VIEW");

        private final String d;

        d(String str) {
            this.d = str;
        }
    }

    C1628kx(String str, String str2, c cVar, int i, boolean z, d dVar, a aVar) {
        this.a = str;
        this.b = str2;
        this.c = cVar;
        this.d = i;
        this.e = z;
        this.f = dVar;
        this.g = aVar;
    }

    c a(C1627kw c1627kw) {
        return this.c;
    }

    JSONArray a(Zw zw) {
        return null;
    }

    boolean a() {
        return false;
    }

    public String toString() {
        return "UiElement{mClassName='" + this.a + "', mId='" + this.b + "', mParseFilterReason=" + this.c + ", mDepth=" + this.d + ", mListItem=" + this.e + ", mViewType=" + this.f + ", mClassType=" + this.g + '}';
    }

    public JSONObject a(Zw zw, c cVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("t", this.f.d);
            if (cVar == null) {
                jSONObject.put("cnt", a(zw));
            }
            if (zw.e) {
                JSONObject jSONObjectPut = new JSONObject().put("ct", this.g.k).put("cn", this.a).put("rid", this.b).put("d", this.d).put("lc", this.e).put("if", cVar != null);
                if (cVar != null) {
                    jSONObjectPut.put("fr", cVar.h);
                }
                jSONObject.put("i", jSONObjectPut);
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}

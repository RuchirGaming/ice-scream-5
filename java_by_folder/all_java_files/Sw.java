package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Sw extends C1628kx {
    public String h;
    public final int i;
    public Integer j;
    public final boolean k;
    public final a l;
    public final Float m;
    public final Float n;
    public final Float o;
    public final String p;
    public final Boolean q;
    public final Boolean r;
    public Integer s;

    enum a {
        START("START"),
        END("END"),
        MIDDLE("MIDDLE"),
        MARQUEE("MARQUEE"),
        NONE("NONE"),
        UNKNOWN("UNKNOWN");

        final String h;

        a(String str) {
            this.h = str;
        }

        static a a(TextUtils.TruncateAt truncateAt) {
            if (truncateAt == null) {
                return NONE;
            }
            int i = Rw.a[truncateAt.ordinal()];
            if (i == 1) {
                return START;
            }
            if (i == 2) {
                return END;
            }
            if (i != 3) {
                return i != 4 ? UNKNOWN : MARQUEE;
            }
            return MIDDLE;
        }
    }

    Sw(String str, String str2, C1628kx.c cVar, int i, boolean z, C1628kx.a aVar, String str3, Float f, Float f2, Float f3, String str4, Boolean bool, Boolean bool2, boolean z2, int i2, a aVar2) {
        super(str, str2, cVar, i, z, C1628kx.d.VIEW, aVar);
        this.h = str3;
        this.i = i2;
        this.l = aVar2;
        this.k = z2;
        this.m = f;
        this.n = f2;
        this.o = f3;
        this.p = str4;
        this.q = bool;
        this.r = bool2;
    }

    @Override // com.yandex.metrica.impl.ob.C1628kx
    JSONArray a(Zw zw) {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            String strSubstring = this.h;
            if (this.h.length() > zw.k) {
                this.j = Integer.valueOf(this.h.length());
                strSubstring = this.h.substring(0, zw.k);
            }
            jSONObject.put("t", C1628kx.b.TEXT.d);
            jSONObject.put("vl", strSubstring);
            jSONObject.put("i", a(zw, strSubstring));
            jSONArray.put(jSONObject);
        } catch (Throwable unused) {
        }
        return jSONArray;
    }

    @Override // com.yandex.metrica.impl.ob.C1628kx
    boolean a() {
        return true;
    }

    @Override // com.yandex.metrica.impl.ob.C1628kx
    public String toString() {
        return "TextViewElement{mText='" + this.h + "', mVisibleTextLength=" + this.i + ", mOriginalTextLength=" + this.j + ", mIsVisible=" + this.k + ", mTextShorteningType=" + this.l + ", mSizePx=" + this.m + ", mSizeDp=" + this.n + ", mSizeSp=" + this.o + ", mColor='" + this.p + "', mIsBold=" + this.q + ", mIsItalic=" + this.r + ", mRelativeTextSize=" + this.s + ", mClassName='" + this.a + "', mId='" + this.b + "', mParseFilterReason=" + this.c + ", mDepth=" + this.d + ", mListItem=" + this.e + ", mViewType=" + this.f + ", mClassType=" + this.g + '}';
    }

    private JSONObject a(Zw zw, String str) {
        int length;
        JSONObject jSONObject = new JSONObject();
        try {
            if (zw.a) {
                jSONObject.putOpt("sp", this.m).putOpt("sd", this.n).putOpt("ss", this.o);
            }
            if (zw.b) {
                jSONObject.put("rts", this.s);
            }
            if (zw.d) {
                jSONObject.putOpt("c", this.p).putOpt("ib", this.q).putOpt("ii", this.r);
            }
            if (zw.c) {
                jSONObject.put("vtl", this.i).put("iv", this.k).put("tst", this.l.h);
            }
            if (this.j != null) {
                length = this.j.intValue();
            } else {
                length = this.h.length();
            }
            if (zw.g) {
                jSONObject.put("tl", str.length()).put("otl", length);
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    @Override // com.yandex.metrica.impl.ob.C1628kx
    C1628kx.c a(C1627kw c1627kw) {
        C1628kx.c cVarA = super.a(c1627kw);
        return cVarA == null ? c1627kw.a(this.h) : cVarA;
    }
}

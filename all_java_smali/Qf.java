package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Qf extends C1569is {
    private List<String> w;
    private String x;
    private Boolean y;

    public static final class a extends C1435ds.a<Ge.a, a> {
        public final String d;
        public final boolean e;

        public a(String str, String str2, String str3, String str4, Boolean bool) {
            super(str, str2, str3);
            this.d = str4;
            this.e = ((Boolean) C1549hy.a((boolean) bool, true)).booleanValue();
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC1409cs
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean b(Ge.a aVar) {
            String str = aVar.a;
            if (str != null && !str.equals(this.a)) {
                return false;
            }
            String str2 = aVar.b;
            if (str2 != null && !str2.equals(this.b)) {
                return false;
            }
            String str3 = aVar.c;
            if (str3 != null && !str3.equals(this.c)) {
                return false;
            }
            String str4 = aVar.d;
            return str4 == null || str4.equals(this.d);
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC1409cs
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a a(Ge.a aVar) {
            return new a((String) C1549hy.b(aVar.a, this.a), (String) C1549hy.b(aVar.b, this.b), (String) C1549hy.b(aVar.c, this.c), (String) C1549hy.a(aVar.d, this.d), (Boolean) C1549hy.b(aVar.l, Boolean.valueOf(this.e)));
        }

        public a(Ge.a aVar) {
            this(aVar.a, aVar.b, aVar.c, aVar.d, aVar.l);
        }
    }

    public String F() {
        return this.x;
    }

    public List<String> G() {
        return this.w;
    }

    public Boolean H() {
        return this.y;
    }

    public void a(List<String> list) {
        this.w = list;
    }

    public void m(String str) {
        this.x = str;
    }

    @Override // com.yandex.metrica.impl.ob.C1569is
    public String toString() {
        return "DiagnosticRequestConfig{mDiagnosticHosts=" + this.w + ", mApiKey='" + this.x + "', statisticsSending=" + this.y + '}';
    }

    public static class b extends C1569is.a<Qf, a> {
        public b(Context context, String str) {
            super(context, str);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.yandex.metrica.impl.ob.C1435ds.b
        public Qf a() {
            return new Qf();
        }

        @Override // com.yandex.metrica.impl.ob.C1435ds.d
        public Qf a(C1435ds.c<a> cVar) {
            Qf qf = (Qf) super.a((C1435ds.c) cVar);
            qf.a(cVar.a.l);
            qf.m(cVar.b.d);
            qf.a(Boolean.valueOf(cVar.b.e));
            return qf;
        }
    }

    public void a(Boolean bool) {
        this.y = bool;
    }
}

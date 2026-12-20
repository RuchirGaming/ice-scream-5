package com.yandex.metrica.impl.ob;

import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Wx extends Nx {
    private static final int[] d = {3, 6, 4};
    private static final Wx e = new Wx();

    public Wx(String str) {
        super(str);
    }

    private boolean b(C1353aq.e.a aVar) {
        for (int i : d) {
            if (aVar.e == i) {
                return true;
            }
        }
        return false;
    }

    public static Wx h() {
        return e;
    }

    public void a(W w, String str) {
        if (C1789ra.c(w.l())) {
            StringBuilder sb = new StringBuilder(str);
            sb.append(": ");
            sb.append(w.g());
            if (C1789ra.e(w.l()) && !TextUtils.isEmpty(w.n())) {
                sb.append(" with value ");
                sb.append(w.n());
            }
            b(sb.toString());
        }
    }

    @Override // com.yandex.metrica.logger.a
    public String b() {
        return "AppMetrica";
    }

    public Wx() {
        this("");
    }

    public void a(C1353aq.e.a aVar, String str) {
        if (b(aVar)) {
            b(str + ": " + a(aVar));
        }
    }

    private String a(C1353aq.e.a aVar) {
        if (aVar.e == 3 && TextUtils.isEmpty(aVar.f)) {
            return "Native crash of app";
        }
        if (aVar.e == 4) {
            StringBuilder sb = new StringBuilder(aVar.f);
            byte[] bArr = aVar.g;
            if (bArr != null) {
                String str = new String(bArr);
                if (!TextUtils.isEmpty(str)) {
                    sb.append(" with value ");
                    sb.append(str);
                }
            }
            return sb.toString();
        }
        return aVar.f;
    }

    public void a(C1353aq.e eVar, String str) {
        for (C1353aq.e.a aVar : eVar.e) {
            a(aVar, str);
        }
    }
}

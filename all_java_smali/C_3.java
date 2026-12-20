package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C {
    private final Context a;
    private final Jj b;
    private final String c;
    private final C1657lz d;

    public C(Context context, Jj jj) {
        this(context, jj, context.getPackageName(), new C1657lz());
    }

    private List<String> b() {
        return this.b.f();
    }

    private List<String> c() {
        ArrayList arrayList = new ArrayList();
        try {
            Signature[] signatureArrD = C1818sd.a(28) ? d() : this.d.b(this.a, this.c, 64).signatures;
            if (signatureArrD != null) {
                for (Signature signature : signatureArrD) {
                    String strA = a(signature);
                    if (strA != null) {
                        arrayList.add(strA);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private Signature[] d() {
        SigningInfo signingInfo = this.d.b(this.a, this.c, 134217728).signingInfo;
        return signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
    }

    public List<String> a() {
        List<String> listB = b();
        if (listB.isEmpty()) {
            listB = c();
            if (!listB.isEmpty()) {
                a(listB);
            }
        }
        return listB;
    }

    C(Context context, Jj jj, String str, C1657lz c1657lz) {
        this.a = context;
        this.b = jj;
        this.c = str;
        this.d = c1657lz;
    }

    private String a(Signature signature) {
        try {
            return C1662md.a(MessageDigest.getInstance("SHA1").digest(signature.toByteArray()));
        } catch (Throwable unused) {
            return null;
        }
    }

    private void a(List<String> list) {
        this.b.a(list).a();
    }
}

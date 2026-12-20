package com.google.android.play.core.internal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class au {
    private final com.google.android.play.core.splitcompat.c a;
    private final Context b;
    private final aw c;

    public au(Context context, com.google.android.play.core.splitcompat.c cVar, aw awVar, byte[] bArr) {
        this.a = cVar;
        this.c = awVar;
        this.b = context;
    }

    private static X509Certificate c(Signature signature) {
        try {
            return (X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(signature.toByteArray()));
        } catch (CertificateException e) {
            Log.e("SplitCompat", "Cannot decode certificate.", e);
            return null;
        }
    }

    public final boolean a() {
        Signature[] signatureArr;
        String string;
        int i;
        try {
            File fileG = this.a.g();
            ArrayList<X509Certificate> arrayList = null;
            try {
                signatureArr = this.b.getPackageManager().getPackageInfo(this.b.getPackageName(), 64).signatures;
            } catch (PackageManager.NameNotFoundException unused) {
                signatureArr = null;
            }
            if (signatureArr != null) {
                arrayList = new ArrayList();
                for (Signature signature : signatureArr) {
                    X509Certificate x509CertificateC = c(signature);
                    if (x509CertificateC != null) {
                        arrayList.add(x509CertificateC);
                    }
                }
            }
            if (arrayList == null || arrayList.isEmpty()) {
                Log.e("SplitCompat", "No app certificates found.");
                return false;
            }
            File[] fileArrListFiles = fileG.listFiles();
            Arrays.sort(fileArrListFiles);
            int length = fileArrListFiles.length;
            while (true) {
                length--;
                if (length < 0) {
                    return true;
                }
                File file = fileArrListFiles[length];
                try {
                    String absolutePath = file.getAbsolutePath();
                    try {
                        X509Certificate[][] x509CertificateArrG = i.g(absolutePath);
                        if (x509CertificateArrG == null || x509CertificateArrG.length == 0 || x509CertificateArrG[0].length == 0) {
                            StringBuilder sb = new StringBuilder(String.valueOf(absolutePath).length() + 32);
                            sb.append("Downloaded split ");
                            sb.append(absolutePath);
                            sb.append(" is not signed.");
                            string = sb.toString();
                            break;
                        }
                        if (arrayList.isEmpty()) {
                            string = "No certificates found for app.";
                            break;
                        }
                        for (X509Certificate x509Certificate : arrayList) {
                            int length2 = x509CertificateArrG.length;
                            while (true) {
                                if (i < length2) {
                                    i = x509CertificateArrG[i][0].equals(x509Certificate) ? 0 : i + 1;
                                } else {
                                    Log.i("SplitCompat", "There's an app certificate that doesn't sign the split.");
                                }
                            }
                        }
                        try {
                            file.renameTo(this.a.d(file));
                        } catch (IOException e) {
                            Log.e("SplitCompat", "Cannot write verified split.", e);
                            return false;
                        }
                        Log.e("SplitCompat", "Split verification failure.");
                        return false;
                    } catch (Exception e2) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(absolutePath).length() + 32);
                        sb2.append("Downloaded split ");
                        sb2.append(absolutePath);
                        sb2.append(" is not signed.");
                        Log.e("SplitCompat", sb2.toString(), e2);
                    }
                } catch (Exception e3) {
                    Log.e("SplitCompat", "Split verification error.", e3);
                    return false;
                }
            }
            Log.e("SplitCompat", string);
            Log.e("SplitCompat", "Split verification failure.");
            return false;
        } catch (IOException e4) {
            Log.e("SplitCompat", "Cannot access directory for unverified splits.", e4);
            return false;
        }
    }

    public final boolean b(List<Intent> list) throws IOException {
        Iterator<Intent> it = list.iterator();
        while (it.hasNext()) {
            if (!this.a.c(it.next().getStringExtra("split_id")).exists()) {
                return false;
            }
        }
        return true;
    }
}

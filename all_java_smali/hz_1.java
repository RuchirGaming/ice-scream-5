package com.tapjoy.internal;

import android.graphics.Bitmap;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class hz {
    public URL a;
    public Bitmap b;
    public byte[] c;
    public ig d;
    private static final ai<URL, Bitmap> f = new ak.a(new am());
    public static final bd<hz> e = new bd<hz>() { // from class: com.tapjoy.internal.hz.1
        @Override // com.tapjoy.internal.bd
        public final /* synthetic */ hz a(bi biVar) {
            return new hz(biVar);
        }
    };

    public hz(URL url) {
        this.a = url;
    }

    public final boolean a() {
        return (this.b == null && this.c == null) ? false : true;
    }

    public final void b() throws Throwable {
        Bitmap bitmap;
        File fileA;
        Bitmap bitmap2;
        boolean zA = gc.b().a("mm_external_cache_enabled", true);
        boolean z = !zA;
        if (z) {
            Bitmap bitmapA = f.a(this.a);
            this.b = bitmapA;
            if (bitmapA != null) {
                return;
            }
        }
        if (zA && (fileA = hv.a.a(this.a)) != null) {
            FileInputStream fileInputStream = null;
            try {
                FileInputStream fileInputStream2 = new FileInputStream(fileA);
                try {
                    a(fileInputStream2);
                    kb.a(fileInputStream2);
                } catch (IOException unused) {
                    fileInputStream = fileInputStream2;
                    kb.a(fileInputStream);
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    kb.a(fileInputStream);
                    throw th;
                }
            } catch (IOException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
            if (this.b != null || this.c != null) {
                if (!z || (bitmap2 = this.b) == null) {
                    return;
                }
                f.a(this.a, bitmap2);
                return;
            }
            fileA.delete();
        }
        URLConnection uRLConnectionA = fk.a(this.a);
        long j = 0;
        String headerField = uRLConnectionA.getHeaderField("Cache-Control");
        if (!js.c(headerField)) {
            for (String str : headerField.split(",")) {
                String strTrim = str.trim();
                if (strTrim.startsWith("max-age=")) {
                    try {
                        j = Long.parseLong(strTrim.substring(8));
                        break;
                    } catch (NumberFormatException unused3) {
                        break;
                    }
                }
            }
        }
        InputStream inputStream = uRLConnectionA.getInputStream();
        ByteArrayInputStream byteArrayInputStreamA = a(inputStream);
        kb.a(inputStream);
        hv hvVar = hv.a;
        if (hv.a(j) && zA && (this.b != null || this.c != null)) {
            hv.a.a(this.a, byteArrayInputStreamA, j);
        }
        if (!z || (bitmap = this.b) == null) {
            return;
        }
        f.a(this.a, bitmap);
    }

    private ByteArrayInputStream a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        jz.a(inputStream, byteArrayOutputStream);
        byteArrayOutputStream.close();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArray);
        ih ihVar = new ih();
        ihVar.a(byteArray);
        ig igVarA = ihVar.a();
        if (igVarA.b == 0) {
            this.c = byteArray;
            this.d = igVarA;
        } else {
            r rVar = r.a;
            this.b = r.a(byteArrayInputStream);
            byteArrayInputStream.reset();
        }
        return byteArrayInputStream;
    }

    hz(bi biVar) {
        if (biVar.k() == bn.STRING) {
            this.a = biVar.e();
            return;
        }
        biVar.h();
        String strL = biVar.l();
        while (biVar.j()) {
            if ("url".equals(strL)) {
                this.a = biVar.e();
            } else {
                biVar.s();
            }
        }
        biVar.i();
    }
}

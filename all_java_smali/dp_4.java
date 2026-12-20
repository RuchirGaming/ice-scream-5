package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class dp {
    private static final com.google.android.play.core.internal.ag a = new com.google.android.play.core.internal.ag("PatchSliceTaskHandler");
    private final bb b;
    private final com.google.android.play.core.internal.ck<w> c;

    dp(bb bbVar, com.google.android.play.core.internal.ck<w> ckVar) {
        this.b = bbVar;
        this.c = ckVar;
    }

    public final void a(Cdo cdo) {
        File fileF = this.b.f(cdo.k, cdo.a, cdo.b);
        File file = new File(this.b.g(cdo.k, cdo.a, cdo.b), cdo.f);
        try {
            InputStream gZIPInputStream = cdo.h;
            if (cdo.e == 2) {
                gZIPInputStream = new GZIPInputStream(gZIPInputStream, 8192);
            }
            try {
                be beVar = new be(fileF, file);
                File fileH = this.b.h(cdo.k, cdo.c, cdo.d, cdo.f);
                if (!fileH.exists()) {
                    fileH.mkdirs();
                }
                ds dsVar = new ds(this.b, cdo.k, cdo.c, cdo.d, cdo.f);
                com.google.android.play.core.internal.br.k(beVar, gZIPInputStream, new by(fileH, dsVar), cdo.g);
                dsVar.d(0);
                gZIPInputStream.close();
                a.d("Patching and extraction finished for slice %s of pack %s.", cdo.f, cdo.k);
                this.c.a().e(cdo.j, cdo.k, cdo.f, 0);
                try {
                    cdo.h.close();
                } catch (IOException unused) {
                    a.e("Could not close file for slice %s of pack %s.", cdo.f, cdo.k);
                }
            } catch (Throwable th) {
                try {
                    gZIPInputStream.close();
                } catch (Throwable th2) {
                    com.google.android.play.core.internal.cj.a(th, th2);
                }
                throw th;
            }
        } catch (IOException e) {
            a.b("IOException during patching %s.", e.getMessage());
            throw new bv(String.format("Error patching slice %s of pack %s.", cdo.f, cdo.k), e, cdo.j);
        }
    }
}

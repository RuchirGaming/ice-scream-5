package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class dw {
    private static final com.google.android.play.core.internal.ag a = new com.google.android.play.core.internal.ag("VerifySliceTaskHandler");
    private final bb b;

    dw(bb bbVar) {
        this.b = bbVar;
    }

    private final void b(dv dvVar, File file) {
        try {
            File fileO = this.b.o(dvVar.k, dvVar.a, dvVar.b, dvVar.c);
            if (!fileO.exists()) {
                throw new bv(String.format("Cannot find metadata files for slice %s.", dvVar.c), dvVar.j);
            }
            try {
                if (!db.a(du.a(file, fileO)).equals(dvVar.d)) {
                    throw new bv(String.format("Verification failed for slice %s.", dvVar.c), dvVar.j);
                }
                a.d("Verification of slice %s of pack %s successful.", dvVar.c, dvVar.k);
            } catch (IOException e) {
                throw new bv(String.format("Could not digest file during verification for slice %s.", dvVar.c), e, dvVar.j);
            } catch (NoSuchAlgorithmException e2) {
                throw new bv("SHA256 algorithm not supported.", e2, dvVar.j);
            }
        } catch (IOException e3) {
            throw new bv(String.format("Could not reconstruct slice archive during verification for slice %s.", dvVar.c), e3, dvVar.j);
        }
    }

    public final void a(dv dvVar) {
        File fileH = this.b.h(dvVar.k, dvVar.a, dvVar.b, dvVar.c);
        if (!fileH.exists()) {
            throw new bv(String.format("Cannot find unverified files for slice %s.", dvVar.c), dvVar.j);
        }
        b(dvVar, fileH);
        File fileI = this.b.i(dvVar.k, dvVar.a, dvVar.b, dvVar.c);
        if (!fileI.exists()) {
            fileI.mkdirs();
        }
        if (!fileH.renameTo(fileI)) {
            throw new bv(String.format("Failed to move slice %s after verification.", dvVar.c), dvVar.j);
        }
    }
}

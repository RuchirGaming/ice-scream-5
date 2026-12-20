package com.fyber.inneractive.sdk.player.c.d.g;

import android.util.Log;
import com.fyber.inneractive.sdk.player.c.d.g;
import com.fyber.inneractive.sdk.player.c.k.k;
import com.fyber.inneractive.sdk.player.c.k.t;
import com.fyber.inneractive.sdk.player.c.l;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class c {
    public static b a(g gVar) throws InterruptedException, IOException {
        a aVarA;
        com.fyber.inneractive.sdk.player.c.k.a.a(gVar);
        k kVar = new k(16);
        if (a.a(gVar, kVar).a != t.e("RIFF")) {
            return null;
        }
        gVar.c(kVar.a, 0, 4);
        kVar.c(0);
        int iJ = kVar.j();
        if (iJ != t.e("WAVE")) {
            Log.e("WavHeaderReader", "Unsupported RIFF format: " + iJ);
            return null;
        }
        while (true) {
            aVarA = a.a(gVar, kVar);
            if (aVarA.a == t.e("fmt ")) {
                break;
            }
            gVar.c((int) aVarA.b);
        }
        com.fyber.inneractive.sdk.player.c.k.a.b(aVarA.b >= 16);
        gVar.c(kVar.a, 0, 16);
        kVar.c(0);
        int iF = kVar.f();
        int iF2 = kVar.f();
        int iO = kVar.o();
        int iO2 = kVar.o();
        int iF3 = kVar.f();
        int iF4 = kVar.f();
        int i = (iF2 * iF4) / 8;
        if (iF3 != i) {
            throw new l("Expected block alignment: " + i + "; got: " + iF3);
        }
        int iA = t.a(iF4);
        if (iA == 0) {
            Log.e("WavHeaderReader", "Unsupported WAV bit depth: " + iF4);
            return null;
        }
        if (iF != 1 && iF != 65534) {
            Log.e("WavHeaderReader", "Unsupported WAV format type: " + iF);
            return null;
        }
        gVar.c(((int) aVarA.b) - 16);
        return new b(iF2, iO, iO2, iF3, iF4, iA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {
        public final int a;
        public final long b;

        private a(int i, long j) {
            this.a = i;
            this.b = j;
        }

        public static a a(g gVar, k kVar) throws InterruptedException, IOException {
            gVar.c(kVar.a, 0, 8);
            kVar.c(0);
            return new a(kVar.j(), kVar.i());
        }
    }
}

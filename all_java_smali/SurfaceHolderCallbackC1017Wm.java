package com.facebook.ads.redexgen.X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import com.facebook.ads.internal.exoplayer2.Format;
import com.facebook.ads.internal.exoplayer2.metadata.Metadata;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class SurfaceHolderCallbackC1017Wm implements J9, BG, GO, E6, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public static String[] A01 = {"tENgV7sVRmCggStQb7ahqyncu3McMlqx", "EBCLDe86SI67l2WgLGk", "Xc2z6PWfFp", "ZjGJvfPpi7mMWyj8ThC73X2hXIQsvVeY", "O", "wm4K2NOZzdg8zteNHm", "uxR1U8t68FFaIgGW", "ZP1sAESULwb937k6ya35I8qp57tsUFN9"};
    public final /* synthetic */ DA A00;

    public SurfaceHolderCallbackC1017Wm(DA da) {
        this.A00 = da;
    }

    @Override // com.facebook.ads.redexgen.X.BG
    public final void A9s(String str, long j, long j2) {
        Iterator it = this.A00.A0I.iterator();
        while (it.hasNext()) {
            ((BG) it.next()).A9s(str, j, j2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.BG
    public final void A9t(C0495Bj c0495Bj) {
        Iterator it = this.A00.A0I.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String[] strArr = A01;
            if (strArr[0].charAt(30) == strArr[7].charAt(30)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[4] = "r";
            strArr2[1] = "Pw7sEp82k0vieihjeRw";
            if (!zHasNext) {
                DA da = this.A00;
                String[] strArr3 = A01;
                if (strArr3[0].charAt(30) == strArr3[7].charAt(30)) {
                    throw new RuntimeException();
                }
                A01[5] = "AJXnTxM8Cjr";
                da.A06 = null;
                this.A00.A09 = null;
                this.A00.A01 = 0;
                return;
            }
            BG bg = (BG) it.next();
            if (A01[3].charAt(20) != '3') {
                throw new RuntimeException();
            }
            A01[5] = "rZ";
            bg.A9t(c0495Bj);
        }
    }

    @Override // com.facebook.ads.redexgen.X.BG
    public final void A9u(C0495Bj c0495Bj) {
        this.A00.A09 = c0495Bj;
        Iterator it = this.A00.A0I.iterator();
        while (it.hasNext()) {
            ((BG) it.next()).A9u(c0495Bj);
        }
    }

    @Override // com.facebook.ads.redexgen.X.BG
    public final void A9v(Format format) {
        this.A00.A06 = format;
        Iterator it = this.A00.A0I.iterator();
        while (it.hasNext()) {
            ((BG) it.next()).A9v(format);
        }
    }

    @Override // com.facebook.ads.redexgen.X.BG
    public final void A9w(int i) {
        this.A00.A01 = i;
        for (BG bg : this.A00.A0I) {
            if (A01[2].length() == 11) {
                throw new RuntimeException();
            }
            A01[2] = "0C";
            bg.A9w(i);
        }
    }

    @Override // com.facebook.ads.redexgen.X.BG
    public final void A9x(int i, long j, long j2) {
        Iterator it = this.A00.A0I.iterator();
        while (it.hasNext()) {
            ((BG) it.next()).A9x(i, j, j2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.GO
    public final void AAG(List<GK> list) {
        this.A00.A0C = list;
        Iterator it = this.A00.A0K.iterator();
        while (it.hasNext()) {
            ((GO) it.next()).AAG(list);
        }
    }

    @Override // com.facebook.ads.redexgen.X.J9
    public final void AAS(int i, long j) {
        Iterator it = this.A00.A0L.iterator();
        while (it.hasNext()) {
            ((J9) it.next()).AAS(i, j);
        }
    }

    @Override // com.facebook.ads.redexgen.X.E6
    public final void ABJ(Metadata metadata) {
        Iterator it = this.A00.A0J.iterator();
        while (it.hasNext()) {
            ((E6) it.next()).ABJ(metadata);
        }
    }

    @Override // com.facebook.ads.redexgen.X.J9
    public final void ABs(Surface surface) {
        if (this.A00.A03 == surface) {
            Iterator it = this.A00.A0M.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
        Iterator it2 = this.A00.A0L.iterator();
        while (it2.hasNext()) {
            ((J9) it2.next()).ABs(surface);
        }
    }

    @Override // com.facebook.ads.redexgen.X.J9
    public final void ACP(String str, long j, long j2) {
        Iterator it = this.A00.A0L.iterator();
        while (it.hasNext()) {
            ((J9) it.next()).ACP(str, j, j2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.J9
    public final void ACQ(C0495Bj c0495Bj) {
        Iterator it = this.A00.A0L.iterator();
        while (it.hasNext()) {
            ((J9) it.next()).ACQ(c0495Bj);
        }
        this.A00.A07 = null;
        this.A00.A0A = null;
    }

    @Override // com.facebook.ads.redexgen.X.J9
    public final void ACR(C0495Bj c0495Bj) {
        this.A00.A0A = c0495Bj;
        for (J9 j9 : this.A00.A0L) {
            if (A01[3].charAt(20) != '3') {
                throw new RuntimeException();
            }
            A01[5] = "6iGRC7";
            j9.ACR(c0495Bj);
        }
    }

    @Override // com.facebook.ads.redexgen.X.J9
    public final void ACU(Format format) {
        this.A00.A07 = format;
        for (J9 j9 : this.A00.A0L) {
            String[] strArr = A01;
            if (strArr[0].charAt(30) == strArr[7].charAt(30)) {
                throw new RuntimeException();
            }
            A01[5] = "M1lNqMtLlEQhDRLPZV8vitTN6y5pnm";
            j9.ACU(format);
        }
    }

    @Override // com.facebook.ads.redexgen.X.J9
    public final void ACZ(int i, int i2, int i3, float f) {
        Iterator it = this.A00.A0M.iterator();
        while (it.hasNext()) {
            ((J0) it.next()).ACZ(i, i2, i3, f);
        }
        Iterator it2 = this.A00.A0L.iterator();
        while (it2.hasNext()) {
            ((J9) it2.next()).ACZ(i, i2, i3, f);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.A00.A0G(new Surface(surfaceTexture), true);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.A00.A0G(null, true);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.A00.A0G(surfaceHolder.getSurface(), false);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.A00.A0G(null, false);
    }
}

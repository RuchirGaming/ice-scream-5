package com.facebook.ads.redexgen.X;

import android.annotation.TargetApi;
import android.app.Activity;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.MediaController;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.google.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
@TargetApi(14)
public final class TextureViewSurfaceTextureListenerC0634Hh extends TextureView implements TextureView.SurfaceTextureListener, QG, QU, QI {
    public static byte[] A0N;
    public static String[] A0O = {"5i34yksohRV8hSvEB2dTOBGqhO", "V2RNkeamXobpzSRVkM4sjlG", "1HR", "8SLqGCa2wxiVkGjIaPVK9LXerY", "SSmTkZgpl4jZsKBndOsNgmbhAq5FKejN", "hgMiihLf1lx1lIiVFZ8jC", "euSTtDnbG06q2RqThlQcyR1Es6oMHQDw", "iHXqYQoKvaPWKvo"};
    public static final String A0P;
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public Uri A06;

    @Nullable
    public Surface A07;
    public View A08;

    @Nullable
    public MediaController A09;
    public XT A0A;
    public EnumC0835Pj A0B;

    @Nullable
    public QJ A0C;
    public QW A0D;
    public QW A0E;

    @Nullable
    public QX A0F;

    @Nullable
    public String A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0N, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 68);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A0N = new byte[]{86, 126, 126, 118, 125, 116, 49, 112, 125, 102, 112, 104, 98, 49, 101, 121, 99, 126, 102, 49, 112, 127, 49, 116, 105, 114, 116, 97, 101, 120, 126, 127, 49, 102, 120, 101, 121, 49, 98, 116, 101, 83, 112, 114, 122, 118, 99, 126, 100, 127, 117, 85, 99, 112, 102, 112, 115, 125, 116, 49, 126, 127, 49, 95, 126, 100, 118, 112, 101, 49, 112, 115, 126, 103, 116, 63, 49, 98, 126, 49, 102, 116, 49, 98, 120, 125, 116, 127, 101, 125, 104, 49, 120, 118, 127, 126, 99, 116, 49, 120, 101, 63, 76, 100, 100, 108, 103, 110, 43, 106, 103, 124, 106, 114, 120, 43, 127, 99, 121, 100, 124, 43, 106, 101, 43, 110, 115, 104, 110, 123, 127, 98, 100, 101, 43, 124, 98, 127, 99, 43, 120, 110, 127, 77, 100, 121, 110, 108, 121, 100, 126, 101, 111, 43, 100, 101, 43, 69, 100, 126, 108, 106, 127, 43, 106, 105, 100, 125, 110, 37, 43, 120, 100, 43, 124, 110, 43, 120, 98, 103, 110, 101, 127, 103, 114, 43, 98, 108, 101, 100, 121, 110, 43, 98, 127, 37, 33, Ascii.RS, 19, Ascii.DC2, Ascii.CAN, 87, 4, 3, Ascii.SYN, 3, Ascii.DC2, 87, Ascii.DC4, Ascii.US, Ascii.SYN, Ascii.EM, Ascii.DLE, Ascii.DC2, 19, 87, 3, Ascii.CAN, 87, 95, 93, 86, 93, 74, 81, 91};
        String[] strArr = A0O;
        if (strArr[4].charAt(4) == strArr[6].charAt(4)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0O;
        strArr2[3] = "4Rjqxy3w03hT2rk3wOaPN94qCv";
        strArr2[0] = "J56YrdEaTg6GnpCj3tljjm9xxp";
    }

    static {
        A07();
        A0P = TextureViewSurfaceTextureListenerC0634Hh.class.getSimpleName();
    }

    public TextureViewSurfaceTextureListenerC0634Hh(XT xt) {
        super(xt);
        this.A0D = QW.A04;
        this.A0E = QW.A04;
        this.A0L = false;
        this.A0M = false;
        this.A0J = false;
        this.A03 = 0;
        this.A02 = 0;
        this.A00 = 1.0f;
        this.A01 = -1;
        this.A0I = false;
        this.A0H = false;
        this.A0B = EnumC0835Pj.A04;
        this.A0K = false;
        this.A0A = xt;
    }

    public TextureViewSurfaceTextureListenerC0634Hh(XT xt, AttributeSet attributeSet) {
        super(xt, attributeSet);
        this.A0D = QW.A04;
        this.A0E = QW.A04;
        this.A0L = false;
        this.A0M = false;
        this.A0J = false;
        this.A03 = 0;
        this.A02 = 0;
        this.A00 = 1.0f;
        this.A01 = -1;
        this.A0I = false;
        this.A0H = false;
        this.A0B = EnumC0835Pj.A04;
        this.A0K = false;
        this.A0A = xt;
    }

    public TextureViewSurfaceTextureListenerC0634Hh(XT xt, AttributeSet attributeSet, int i) {
        super(xt, attributeSet, i);
        this.A0D = QW.A04;
        this.A0E = QW.A04;
        this.A0L = false;
        this.A0M = false;
        this.A0J = false;
        this.A03 = 0;
        this.A02 = 0;
        this.A00 = 1.0f;
        this.A01 = -1;
        this.A0I = false;
        this.A0H = false;
        this.A0B = EnumC0835Pj.A04;
        this.A0K = false;
        this.A0A = xt;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
    private void A04() {
        this.A0C = new QJ(this.A0A);
        this.A0C.A0H(this);
        this.A0C.A0G(this);
        this.A0C.A0I(false);
        if (this.A0J && !this.A0I) {
            Activity activityA0C = this.A0A.A0C();
            if (A0O[5].length() != 21) {
                throw new RuntimeException();
            }
            String[] strArr = A0O;
            strArr[4] = "kOzpobq3cn2ENPvO1dz11rE9gYrdsM2t";
            strArr[6] = "XeC6T5eSgweGxN3AGx0qK1AhpVQau6BW";
            if (activityA0C != null) {
                this.A09 = new MediaController(activityA0C);
                MediaController mediaController = this.A09;
                View view = this.A08;
                if (view == null) {
                    view = this;
                }
                mediaController.setAnchorView(view);
                this.A09.setMediaPlayer(new QO(this));
                this.A09.setEnabled(true);
            } else {
                this.A09 = null;
            }
        }
        String str = this.A0G;
        String[] strArr2 = A0O;
        if (strArr2[4].charAt(4) != strArr2[6].charAt(4)) {
            A0O[1] = "7OzxCvlMe7OewOex";
            if (str != null) {
                if (str.length() != 0 || this.A0K) {
                }
            }
            setVideoState(QW.A08);
            if (isAvailable()) {
                onSurfaceTextureAvailable(getSurfaceTexture(), 0, 0);
            }
        }
        String[] strArr3 = A0O;
        strArr3[4] = "NXAVCVHzJxAz58YH1UEgH4PHy83Kp8aQ";
        strArr3[6] = "f1ODdwAOeVqSGvJpvEMDUKedn4FgojKu";
        if (str != null) {
            if (str.length() != 0) {
            }
        }
        setVideoState(QW.A08);
        if (isAvailable()) {
            onSurfaceTextureAvailable(getSurfaceTexture(), 0, 0);
        }
        this.A0C.A0E(getContext(), this.A06);
        setVideoState(QW.A08);
        if (isAvailable()) {
            onSurfaceTextureAvailable(getSurfaceTexture(), 0, 0);
        }
    }

    private void A05() {
        QJ qj = this.A0C;
        if (qj == null) {
            return;
        }
        QH qhA08 = qj.A08();
        String[] strArr = A0O;
        if (strArr[3].length() != strArr[0].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0O;
        strArr2[3] = "yniwio37QFCiL85s5GWvJngxgc";
        strArr2[0] = "95HbvmBBNGyB2bovEph22CE4vZ";
        if (qhA08 != null) {
            A08(qhA08.A01, qhA08.A00);
        }
    }

    private void A06() {
        Surface surface = this.A07;
        if (surface != null) {
            surface.release();
            this.A07 = null;
        }
        QJ qj = this.A0C;
        if (qj != null) {
            qj.A09();
            if (A0O[5].length() != 21) {
                throw new RuntimeException();
            }
            String[] strArr = A0O;
            strArr[3] = "he0jjWxzFB8qDestWT3k7cDZmQ";
            strArr[0] = "YQusGxI3ZRGEiRLtvLIlZ3cCdg";
            this.A0C = null;
        }
        this.A09 = null;
        this.A0M = false;
        setVideoState(QW.A04);
    }

    private void A08(int i, int i2) {
        if (i != this.A03 || i2 != this.A02) {
            this.A03 = i;
            this.A02 = i2;
            if (this.A03 != 0 && this.A02 != 0) {
                requestLayout();
            }
        }
    }

    public static boolean A09() {
        return QJ.A03();
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public final void A7l() {
        if (!this.A0H) {
            ACn(false, 3);
        }
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public final boolean A7x() {
        QJ qj = this.A0C;
        return qj != null && qj.A0K();
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public final boolean A7y() {
        return this.A0M;
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public final boolean A8T() {
        return this.A0L;
    }

    @Override // com.facebook.ads.redexgen.X.QG
    public final void ABc(String str, Exception exc) {
        this.A0A.A0D().A9R(str);
        this.A0A.A0D().A2u(1);
        setVideoState(QW.A03);
        this.A0A.A06().A8q(A03(219, 7, 124), C04218m.A1C, new C04228n(exc));
    }

    @Override // com.facebook.ads.redexgen.X.QG
    public final void ABd(boolean z, int i) {
        if (this.A0C == null) {
            return;
        }
        if (i == 1) {
            setVideoState(QW.A04);
            return;
        }
        if (i == 2) {
            A05();
            int i2 = this.A01;
            if (A0O[1].length() == 30) {
                throw new RuntimeException();
            }
            String[] strArr = A0O;
            strArr[2] = "9yr";
            strArr[7] = "mKFyaVoRgsxwFz3";
            if (i2 < 0) {
                return;
            }
            int i3 = this.A01;
            this.A01 = -1;
            QX qx = this.A0F;
            if (qx == null) {
                return;
            }
            int currentPosition = getCurrentPosition();
            String[] strArr2 = A0O;
            if (strArr2[3].length() != strArr2[0].length()) {
                qx.AC1(i3, currentPosition);
                return;
            } else {
                A0O[5] = "bt2gfLOq6VYcjgDmYUS3R";
                qx.AC1(i3, currentPosition);
                return;
            }
        }
        if (i == 3) {
            A05();
            this.A04 = System.currentTimeMillis();
            setRequestedVolume(this.A00);
            long j = this.A05;
            if (j > 0 && j < this.A0C.A07()) {
                this.A0C.A0D(this.A05);
                this.A05 = 0L;
            }
            if (this.A0C.A06() != 0 && !z && this.A0M) {
                setVideoState(QW.A05);
                return;
            }
            if (z || this.A0D == QW.A06) {
                return;
            }
            setVideoState(QW.A07);
            QW qw = this.A0E;
            String[] strArr3 = A0O;
            if (strArr3[4].charAt(4) != strArr3[6].charAt(4)) {
                String[] strArr4 = A0O;
                strArr4[3] = "QOwsd8cFgtBxhwq2W5mYjt9JcX";
                strArr4[0] = "NiYGjjh9hUScPgNoOA1xOqSddN";
                if (qw != QW.A0A) {
                    return;
                }
            } else if (qw != QW.A0A) {
                return;
            }
            AEk(this.A0B, 8);
            QW qw2 = QW.A04;
            String[] strArr5 = A0O;
            if (strArr5[3].length() == strArr5[0].length()) {
                A0O[5] = "yetXNvPdXumqVjXfCpilY";
                this.A0E = qw2;
                return;
            }
        } else {
            if (i != 4) {
                return;
            }
            if (z) {
                setVideoState(QW.A06);
            }
            QJ qj = this.A0C;
            if (A0O[5].length() == 21) {
                A0O[5] = "KLjUXng8f5n9djrrPXv2F";
                if (qj != null) {
                    qj.A0I(false);
                    if (!z) {
                        this.A0C.A0A();
                    }
                }
                this.A0M = false;
                return;
            }
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.QI
    public final void ACZ(int i, int i2, int i3, float f) {
        A08(i, i2);
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public final void ACn(boolean z, int i) {
        this.A0A.A0D().A2q(i);
        this.A0E = QW.A05;
        this.A0L = z;
        QJ qj = this.A0C;
        if (qj != null) {
            qj.A0I(false);
        } else {
            setVideoState(QW.A04);
        }
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public final void AEf(int i) {
        this.A0A.A0D().A9S(i);
        setVideoState(QW.A09);
        AEr(5);
        this.A05 = 0L;
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public final void AEk(EnumC0835Pj enumC0835Pj, int i) {
        this.A0A.A0D().A31(i);
        this.A0L = false;
        this.A0E = QW.A0A;
        this.A0B = enumC0835Pj;
        if (this.A0C == null) {
            setup(this.A06);
        } else {
            if (this.A0D != QW.A07 && this.A0D != QW.A05 && this.A0D != QW.A06) {
                return;
            }
            this.A0C.A0I(true);
            setVideoState(QW.A0A);
        }
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public final void AEr(int i) {
        this.A0A.A0D().A33(i);
        this.A0E = QW.A04;
        QJ qj = this.A0C;
        if (qj != null) {
            qj.A0B();
            this.A0C.A09();
            this.A0C = null;
        }
        setVideoState(QW.A04);
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public final void destroy() {
        A06();
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public int getCurrentPosition() {
        QJ qj = this.A0C;
        if (qj != null) {
            return (int) qj.A06();
        }
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public int getDuration() {
        QJ qj = this.A0C;
        if (qj == null) {
            return 0;
        }
        return (int) qj.A07();
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public long getInitialBufferTime() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public EnumC0835Pj getStartReason() {
        return this.A0B;
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public QW getState() {
        return this.A0D;
    }

    public QW getTargetState() {
        return this.A0E;
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public int getVideoHeight() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public int getVideoWidth() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public View getView() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public float getVolume() {
        return this.A00;
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (JD.A1l(getContext()) && !isHardwareAccelerated()) {
            setVideoState(QW.A03);
            AEr(8);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = this.A07;
        if (surface != null) {
            surface.release();
        }
        this.A07 = new Surface(surfaceTexture);
        QJ qj = this.A0C;
        if (qj == null) {
            return;
        }
        qj.A0F(this.A07);
        if (this.A0D == QW.A05 && !this.A0L) {
            AEk(this.A0B, 7);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Surface surface = this.A07;
        if (surface != null) {
            surface.release();
            this.A07 = null;
            QJ qj = this.A0C;
            if (qj != null) {
                qj.A0F(null);
            }
        }
        if (this.A0D == QW.A05) {
            return true;
        }
        if (A0O[5].length() != 21) {
            throw new RuntimeException();
        }
        A0O[5] = "TScQzo9LVHiM3saFvXTgi";
        ACn(false, 5);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (this.A0C == null) {
            return;
        }
        MediaController mediaController = this.A09;
        if (mediaController != null && mediaController.isShowing()) {
            return;
        }
        if (!z) {
            if (this.A0D != QW.A05) {
                A7l();
            }
        } else {
            if (this.A0D != QW.A05 || this.A0L) {
                return;
            }
            AEk(this.A0B, 9);
        }
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public final void seekTo(int i) {
        if (this.A0C != null) {
            this.A01 = getCurrentPosition();
            this.A0C.A0D(i);
            return;
        }
        long j = i;
        String[] strArr = A0O;
        if (strArr[2].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        A0O[5] = "kfjJwAtkK1UY2s6fcoM3d";
        this.A05 = j;
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 24) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        boolean zIsDebugBuild = AdInternalSettings.isDebugBuild();
        if (A0O[5].length() != 21) {
            throw new RuntimeException();
        }
        A0O[1] = "HF5JdwiOlRNKOfaOH";
        if (!zIsDebugBuild) {
            return;
        }
        Log.w(A0P, A03(0, 102, 85));
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public void setBackgroundPlaybackEnabled(boolean z) {
        this.A0H = z;
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public void setControlsAnchorView(View view) {
        this.A08 = view;
        view.setOnTouchListener(new QQ(this));
    }

    @Override // android.view.TextureView, android.view.View
    public void setForeground(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 24) {
            super.setForeground(drawable);
            return;
        }
        if (!AdInternalSettings.isDebugBuild()) {
            return;
        }
        String str = A0P;
        String[] strArr = A0O;
        if (strArr[3].length() != strArr[0].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0O;
        strArr2[4] = "adR4uJi1AjYNmamYU7fKdN8LPQzpuqJY";
        strArr2[6] = "LCKmfGi2Ka9VnYBnqFwdGZK0MZJmec2m";
        Log.w(str, A03(102, 94, 79));
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public void setFullScreen(boolean z) {
        this.A0J = z;
        if (z && !this.A0I) {
            setOnTouchListener(new QP(this));
        }
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public void setRequestedVolume(float f) {
        this.A00 = f;
        if (this.A0C != null && this.A0D != QW.A08 && this.A0D != QW.A04) {
            this.A0C.A0C(f);
        }
    }

    public void setTestMode(boolean z) {
        this.A0K = z;
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public void setVideoMPD(@Nullable String str) {
        this.A0G = str;
    }

    private void setVideoState(QW qw) {
        if (qw != this.A0D) {
            if (BuildConfigApi.isDebug()) {
                String str = A03(196, 23, 51) + qw;
            }
            this.A0D = qw;
            if (this.A0D == QW.A0A) {
                this.A0M = true;
            }
            QX qx = this.A0F;
            if (qx != null) {
                qx.ACb(qw);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public void setVideoStateChangeListener(@Nullable QX qx) {
        this.A0F = qx;
    }

    @Override // com.facebook.ads.redexgen.X.QU
    public void setup(Uri uri) {
        this.A0A.A0D().A2t();
        if (this.A0C != null) {
            A06();
        }
        this.A06 = uri;
        setSurfaceTextureListener(this);
        A04();
    }
}

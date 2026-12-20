package com.facebook.ads.redexgen.X;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
@TargetApi(17)
public final class IG implements SurfaceTexture.OnFrameAvailableListener, Runnable {
    public static byte[] A06;
    public static String[] A07 = {"z9B36ia8K97HBzV57KLXDd85kTgEaner", "3aEbZTsiYTNeQPGx5CoRWw5p4SOqn8nC", "5PMa1SoMa", "guUavSodluS4w7iQ4cz7Prb1cjHmnXlo", "XQ3ANa4mFiDaGBXMlUj6SSOG1DIaUNGv", "ErhkRazw76yMn4ImtPATzT0IKQLdiPcq", "XnCbYJqvwyyMfYlC7feovYHfzjJDJtnj", "doPidwKYaz8uB3zDPTURUN8nIU2BS0bC"};
    public static final int[] A08;

    @Nullable
    public SurfaceTexture A00;

    @Nullable
    public EGLContext A01;

    @Nullable
    public EGLDisplay A02;

    @Nullable
    public EGLSurface A03;
    public final Handler A04;
    public final int[] A05 = new int[1];

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 72);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A06 = new byte[]{-72, -70, -65, -106, -69, -62, -62, -58, -72, -106, -62, -63, -71, -68, -70, 115, -71, -76, -68, -65, -72, -73, -115, 115, -58, -56, -74, -74, -72, -58, -58, -112, 120, -75, 127, 115, -63, -56, -64, -106, -62, -63, -71, -68, -70, -58, -82, -125, -80, -112, 120, -73, 127, 115, -74, -62, -63, -71, -68, -70, -58, -82, -125, -80, -112, 120, -58, -34, -32, -27, -68, -21, -34, -38, -19, -34, -68, -24, -25, -19, -34, -15, -19, -103, -33, -38, -30, -27, -34, -35, 41, 43, 48, 7, 54, 41, 37, 56, 41, Ascii.DC4, 38, 57, 42, 42, 41, 54, Ascii.ETB, 57, 54, 42, 37, 39, 41, -28, 42, 37, 45, 48, 41, 40, -60, -58, -53, -90, -60, -45, -93, -56, -46, -49, -53, -64, -40, 127, -59, -64, -56, -53, -60, -61, Ascii.SYN, Ascii.CAN, Ascii.GS, -6, Ascii.US, Ascii.SUB, 37, Ascii.SUB, Ascii.DC2, Ascii.GS, Ascii.SUB, 43, Ascii.SYN, -47, Ascii.ETB, Ascii.DC2, Ascii.SUB, Ascii.GS, Ascii.SYN, Ascii.NAK, 32, 34, 39, 8, Ascii.FS, 38, 32, -2, 48, 45, 45, 32, 41, 47, -37, 33, Ascii.FS, 36, 39, 32, Ascii.US, -34, -29, -66, -36, -27, -53, -36, -17, -21, -20, -23, -36, -22, -105, -35, -40, -32, -29, -36, -37, -91, -105, -68, -23, -23, -26, -23, -79, -105};
    }

    static {
        A05();
        A08 = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};
    }

    public IG(Handler handler) {
        this.A04 = handler;
    }

    public static EGLConfig A00(EGLDisplay eGLDisplay) {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplay, A08, 0, eGLConfigArr, 0, 1, iArr, 0);
        if (zEglChooseConfig && iArr[0] > 0 && eGLConfigArr[0] != null) {
            return eGLConfigArr[0];
        }
        throw new IE(C0664Il.A0P(A04(0, 67, 11), Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr[0]), eGLConfigArr[0]));
    }

    public static EGLContext A01(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i) {
        int[] iArr;
        if (i == 0) {
            iArr = new int[]{12440, 2, 12344};
            String[] strArr = A07;
            if (strArr[0].charAt(8) == strArr[4].charAt(8)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A07;
            strArr2[0] = "EHOXN3CdaNry4JqIO2ks6QCeQvbsrD6f";
            strArr2[4] = "WDbRDXwqXlaltRYbtKhuIsPK10OvfLD5";
        } else {
            iArr = new int[]{12440, 2, 12992, 1, 12344};
        }
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, iArr, 0);
        if (eGLContextEglCreateContext != null) {
            return eGLContextEglCreateContext;
        }
        throw new IE(A04(67, 23, 49));
    }

    public static EGLDisplay A02() {
        EGLDisplay display = EGL14.eglGetDisplay(0);
        if (display == null) {
            throw new IE(A04(120, 20, 23));
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(display, iArr, 0, iArr, 1)) {
            throw new IE(A04(IronSourceConstants.USING_CACHE_FOR_INIT_EVENT, 20, 105));
        }
        return display;
    }

    public static EGLSurface A03(EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext, int i) {
        int[] iArr;
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        if (i == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            if (i == 2) {
                iArr = new int[]{12375, 1, 12374, 1, 12992, 1, 12344};
            } else {
                iArr = new int[]{12375, 1, 12374, 1, 12344};
            }
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, iArr, 0);
            if (eGLSurfaceEglCreatePbufferSurface == null) {
                throw new IE(A04(90, 30, 124));
            }
        }
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContext)) {
            throw new IE(A04(160, 21, 115));
        }
        return eGLSurfaceEglCreatePbufferSurface;
    }

    public static void A06(int[] iArr) {
        GLES20.glGenTextures(1, iArr, 0);
        int errorCode = GLES20.glGetError();
        if (errorCode == 0) {
            return;
        }
        throw new IE(A04(181, 29, 47) + Integer.toHexString(errorCode));
    }

    public final SurfaceTexture A07() {
        return (SurfaceTexture) I6.A01(this.A00);
    }

    public final void A08() {
        this.A04.removeCallbacks(this);
        try {
            if (this.A00 != null) {
                this.A00.release();
                GLES20.glDeleteTextures(1, this.A05, 0);
            }
            EGLDisplay eGLDisplay = this.A02;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglMakeCurrent(this.A02, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface = this.A03;
            if (eGLSurface != null && !eGLSurface.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.A02, this.A03);
            }
            EGLContext eGLContext = this.A01;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.A02, eGLContext);
            }
            if (C0664Il.A02 >= 19) {
                EGL14.eglReleaseThread();
            }
            this.A02 = null;
            this.A01 = null;
            this.A03 = null;
            this.A00 = null;
        } catch (Throwable th) {
            EGLDisplay eGLDisplay2 = this.A02;
            if (eGLDisplay2 != null) {
                boolean zEquals = eGLDisplay2.equals(EGL14.EGL_NO_DISPLAY);
                String[] strArr = A07;
                if (strArr[0].charAt(8) == strArr[4].charAt(8)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A07;
                strArr2[0] = "cZVWzEhLkZEIrP1qq5upinuo09zsB0MT";
                strArr2[4] = "G9lsUv66nQNsakaGFa7QtvfOykR85q9q";
                if (!zEquals) {
                    EGL14.eglMakeCurrent(this.A02, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT);
                }
            }
            EGLSurface eGLSurface2 = this.A03;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.A02, this.A03);
            }
            EGLContext eGLContext2 = this.A01;
            if (eGLContext2 != null) {
                EGL14.eglDestroyContext(this.A02, eGLContext2);
            }
            if (C0664Il.A02 >= 19) {
                EGL14.eglReleaseThread();
            }
            this.A02 = null;
            this.A01 = null;
            this.A03 = null;
            this.A00 = null;
            throw th;
        }
    }

    public final void A09(int i) {
        this.A02 = A02();
        EGLConfig eGLConfigA00 = A00(this.A02);
        this.A01 = A01(this.A02, eGLConfigA00, i);
        this.A03 = A03(this.A02, eGLConfigA00, this.A01, i);
        A06(this.A05);
        this.A00 = new SurfaceTexture(this.A05[0]);
        this.A00.setOnFrameAvailableListener(this);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.A04.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            if (this.A00 != null) {
                this.A00.updateTexImage();
            }
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}

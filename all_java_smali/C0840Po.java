package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Po, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0840Po extends RelativeLayout implements QX, InterfaceC0829Pd, QV {
    public static byte[] A0D;
    public static String[] A0E = {"bTF0mPynjITMPKd7AWnGFE0wjuUHqGk", "NLuteA0O4hImypGMVaagZ7KROvpQko", "vHIsSgA1dNPe0TxNLDw8T5r", "Tu3OEd7", "fTm", "FLX2LFKD3Z9kyRG7iyj3Ajj18EKg1", "ES7oyLysdjBWPeOJZDQ9P8Sn", "e8"};
    public static final C0758Mh A0F;
    public static final C0718Kr A0G;
    public static final C0716Ko A0H;
    public static final KR A0I;
    public static final KQ A0J;
    public static final KN A0K;
    public static final KL A0L;
    public static final KK A0M;
    public int A00;
    public C0678Jb A01;
    public C0833Ph A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final Handler A06;
    public final Handler A07;
    public final View.OnTouchListener A08;
    public final XT A09;
    public final C9O<C9P, C9N> A0A;
    public final List<InterfaceC0836Pk> A0B;
    public final QU A0C;

    public static String A0F(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 103);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0I() {
        byte[] bArr = {4, 87, 73, 71, 4, 88, 83, 88, 69, 80, 4, 91, 69, 88, 71, 76, 4, 88, 77, 81, 73, 38, 88, 85, 85, 72, 81, 87, 79, 92, 3, 68, 87, 3};
        if (A0E[6].length() != 24) {
            throw new RuntimeException();
        }
        String[] strArr = A0E;
        strArr[5] = "dnbQEbQJ0095hjHrUlDt4BBpkj0Wp";
        strArr[7] = "GI";
        A0D = bArr;
    }

    static {
        A0I();
        A0H = new C0716Ko();
        A0F = new C0758Mh();
        A0I = new KR();
        A0J = new KQ();
        A0G = new C0718Kr();
        A0K = new KN();
        A0M = new KK();
        A0L = new KL();
    }

    public C0840Po(XT xt) {
        super(xt);
        this.A0B = new ArrayList();
        this.A06 = new Handler();
        this.A07 = new Handler();
        this.A0A = new C9O<>();
        this.A05 = true;
        this.A00 = 200;
        this.A08 = new ViewOnTouchListenerC0827Pb(this);
        this.A09 = xt;
        if (A0S(xt)) {
            this.A0C = new TextureViewSurfaceTextureListenerC0634Hh(xt);
        } else {
            this.A0C = new HZ(xt);
        }
        A0G();
    }

    public C0840Po(XT xt, AttributeSet attributeSet) {
        super(xt, attributeSet);
        this.A0B = new ArrayList();
        this.A06 = new Handler();
        this.A07 = new Handler();
        this.A0A = new C9O<>();
        this.A05 = true;
        this.A00 = 200;
        this.A08 = new ViewOnTouchListenerC0827Pb(this);
        this.A09 = xt;
        if (A0S(xt)) {
            this.A0C = new TextureViewSurfaceTextureListenerC0634Hh(xt, attributeSet);
        } else {
            this.A0C = new HZ(xt, attributeSet);
        }
        A0G();
    }

    public C0840Po(XT xt, AttributeSet attributeSet, int i) {
        super(xt, attributeSet, i);
        this.A0B = new ArrayList();
        this.A06 = new Handler();
        this.A07 = new Handler();
        this.A0A = new C9O<>();
        this.A05 = true;
        this.A00 = 200;
        this.A08 = new ViewOnTouchListenerC0827Pb(this);
        this.A09 = xt;
        if (A0S(xt)) {
            this.A0C = new TextureViewSurfaceTextureListenerC0634Hh(xt, attributeSet, i);
        } else {
            this.A0C = new HZ(xt, attributeSet, i);
        }
        A0G();
    }

    public static /* synthetic */ C0716Ko A0C() {
        C0716Ko c0716Ko = A0H;
        if (A0E[0].length() != 31) {
            throw new RuntimeException();
        }
        A0E[6] = "XnBln0F0zo0j2g49JSScdoR2";
        return c0716Ko;
    }

    private void A0G() {
        this.A09.A0D().A2p();
        this.A0C.setRequestedVolume(1.0f);
        this.A0C.setVideoStateChangeListener(this);
        this.A02 = new C0833Ph(this.A09, this.A0C);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        addView(this.A02, layoutParams);
        setOnTouchListener(this.A08);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0H() {
        this.A06.postDelayed(new C0844Ps(this), this.A00);
    }

    private final void A0J() {
        for (InterfaceC0836Pk plugin : this.A0B) {
            if (plugin instanceof AbstractC0761Mk) {
                A0Q((AbstractC0761Mk) plugin);
            }
            plugin.A8f(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0K(int i) {
        if (JD.A0p(this.A09)) {
            Toast.makeText(this.A09, A0F(21, 13, 124) + (i / 1000.0f) + A0F(0, 21, 125), 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0L(EnumC0677Ja enumC0677Ja) {
        C0678Jb c0678Jb = this.A01;
        if (c0678Jb == null) {
            return;
        }
        c0678Jb.A02(enumC0677Ja, null);
    }

    private void A0P(InterfaceC0836Pk interfaceC0836Pk) {
        if (interfaceC0836Pk instanceof AbstractC0761Mk) {
            A0R((AbstractC0761Mk) interfaceC0836Pk);
        }
        interfaceC0836Pk.AF4(this);
    }

    private void A0Q(AbstractC0761Mk abstractC0761Mk) {
        if (abstractC0761Mk.getParent() == null) {
            if (abstractC0761Mk instanceof C03937b) {
                this.A02.A00(abstractC0761Mk);
            } else {
                addView(abstractC0761Mk);
            }
        }
    }

    private void A0R(AbstractC0761Mk abstractC0761Mk) {
        if (abstractC0761Mk instanceof C03937b) {
            this.A02.A01(abstractC0761Mk);
        } else {
            M5.A0J(abstractC0761Mk);
        }
    }

    private boolean A0S(XT xt) {
        return JD.A1z(xt, QJ.A03());
    }

    public final void A0V() {
        this.A0C.setVideoStateChangeListener(null);
        this.A0C.destroy();
    }

    public final void A0W() {
        if (A0i()) {
            return;
        }
        this.A0C.A7l();
    }

    public final void A0X() {
        Iterator<InterfaceC0836Pk> it = this.A0B.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A0E[0].length() != 31) {
                throw new RuntimeException();
            }
            A0E[0] = "GYUlZXdJo7nruMh2UHaMalRUd7rYm0D";
            if (zHasNext) {
                InterfaceC0836Pk plugin = it.next();
                A0P(plugin);
            } else {
                this.A0B.clear();
                String[] strArr = A0E;
                if (strArr[4].length() != strArr[3].length()) {
                    String[] strArr2 = A0E;
                    strArr2[4] = "dBG";
                    strArr2[3] = "pEPub8w";
                    return;
                }
                return;
            }
        }
    }

    public final void A0Y(int i) {
        this.A06.removeCallbacksAndMessages(null);
        this.A0C.seekTo(i);
    }

    public final void A0Z(int i) {
        this.A0C.AEr(i);
    }

    public final void A0a(EnumC0831Pf enumC0831Pf) {
        this.A07.post(new C0841Pp(this));
        this.A0C.AEf(enumC0831Pf.A02());
    }

    public final void A0b(EnumC0835Pj enumC0835Pj, int i) {
        if (this.A03 && this.A0C.getState() == QW.A06) {
            this.A03 = false;
        }
        this.A0C.AEk(enumC0835Pj, i);
    }

    public final void A0c(InterfaceC0836Pk interfaceC0836Pk) {
        this.A0B.add(interfaceC0836Pk);
    }

    public final void A0d(InterfaceC0836Pk interfaceC0836Pk) {
        this.A0B.remove(interfaceC0836Pk);
        A0P(interfaceC0836Pk);
    }

    public final void A0e(boolean z, int i) {
        if (A0i()) {
            return;
        }
        this.A0C.ACn(z, i);
    }

    public final void A0f(boolean z, boolean z2, int i) {
        this.A05 = z2;
        A0e(z, i);
    }

    public final boolean A0g() {
        return this.A0C.A7x();
    }

    public final boolean A0h() {
        return getVolume() == 0.0f;
    }

    public final boolean A0i() {
        return getState() == QW.A05;
    }

    public final boolean A0j() {
        return A0i() && this.A0C.A8T();
    }

    public final boolean A0k() {
        return getState() == QW.A0A;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0829Pd
    public final boolean A8L() {
        return A0S(this.A09);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0829Pd
    public final boolean A8O() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.QX
    public final void ABC() {
        A0e(true, 4);
    }

    @Override // com.facebook.ads.redexgen.X.QX
    public final void ABD() {
        A0b(EnumC0835Pj.A05, 6);
    }

    @Override // com.facebook.ads.redexgen.X.QX
    public final void AC1(int i, int i2) {
        this.A07.post(new C0842Pq(this, i, i2));
        A0H();
    }

    @Override // com.facebook.ads.redexgen.X.QX
    public final void ACb(QW qw) {
        this.A07.post(new C0843Pr(this, qw, getCurrentPositionInMillis(), getDuration()));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0829Pd
    public int getCurrentPositionInMillis() {
        return this.A0C.getCurrentPosition();
    }

    public int getDuration() {
        return this.A0C.getDuration();
    }

    @NonNull
    public C9O<C9P, C9N> getEventBus() {
        return this.A0A;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0829Pd
    public long getInitialBufferTime() {
        return this.A0C.getInitialBufferTime();
    }

    public QW getState() {
        return this.A0C.getState();
    }

    public Handler getStateHandler() {
        return this.A07;
    }

    public TextureView getTextureView() {
        return (TextureView) this.A0C;
    }

    public int getVideoHeight() {
        return this.A0C.getVideoHeight();
    }

    public int getVideoProgressReportIntervalMs() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0829Pd
    public EnumC0835Pj getVideoStartReason() {
        return this.A0C.getStartReason();
    }

    public View getVideoView() {
        return this.A02;
    }

    public int getVideoWidth() {
        return this.A0C.getVideoWidth();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0829Pd
    public View getView() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0829Pd
    public float getVolume() {
        return this.A0C.getVolume();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        this.A0A.A02(A0L);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.A0A.A02(A0M);
        super.onDetachedFromWindow();
    }

    public void setControlsAnchorView(View view) {
        QU qu = this.A0C;
        if (qu != null) {
            qu.setControlsAnchorView(view);
        }
    }

    public void setFunnelLoggingHandler(C0678Jb c0678Jb) {
        this.A01 = c0678Jb;
    }

    public void setIsFullScreen(boolean z) {
        this.A04 = z;
        this.A0C.setFullScreen(z);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
    }

    public void setVideoMPD(@Nullable String str) {
        this.A0C.setVideoMPD(str);
    }

    public void setVideoProgressReportIntervalMs(int i) {
        this.A00 = i;
    }

    public void setVideoURI(@Nullable Uri uri) {
        if (uri == null) {
            A0X();
        } else {
            A0J();
            this.A0C.setup(uri);
        }
        this.A03 = false;
    }

    public void setVideoURI(@Nullable String str) {
        this.A09.A0D().A2w(str);
        setVideoURI(str != null ? Uri.parse(str) : null);
    }

    public void setVolume(float f) {
        if (f == 1.0f) {
            A0L(EnumC0677Ja.A0d);
            this.A09.A0D().A30();
        } else {
            A0L(EnumC0677Ja.A0c);
            this.A09.A0D().A2z();
        }
        this.A0C.setRequestedVolume(f);
        C9O<C9P, C9N> eventBus = getEventBus();
        if (A0E[2].length() == 19) {
            throw new RuntimeException();
        }
        A0E[2] = "etD2zaPMct9y2wbR2YehsJmmTem";
        eventBus.A02(A0K);
    }
}

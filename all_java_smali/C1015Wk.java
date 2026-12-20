package com.facebook.ads.redexgen.X;

import android.view.Surface;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.checkerframework.checker.nullness.qual.MonotonicNonNull;
import com.facebook.ads.internal.exoplayer2.Format;
import com.facebook.ads.internal.exoplayer2.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.source.TrackGroupArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1015Wk implements AX, E6, BG, J9, InterfaceC0578Fb, HL, InterfaceC0508Bx {
    public static String[] A05 = {"oWxliEG", "84CCzfJSWHAMzlT", "dVPYU5AFfnLld9", "202VfNqPV04zLFr42xUQnFXcv", "6C2OHs0d6U2aNpx0mThNdUqCMJf7H", "j36hHuSQknS9Y2BeP2DWP06EygcBzL55", "WN9koNHhTr4SbLKtJDKTY2JTPC", "f2Eog"};

    @MonotonicNonNull
    public InterfaceC0463Ac A00;
    public final I9 A03;
    public final CopyOnWriteArraySet<InterfaceC0479At> A04 = new CopyOnWriteArraySet<>();
    public final C0476Aq A02 = new C0476Aq();
    public final C0473An A01 = new C0473An();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.HL
    public final void A9z(int i, long j, long j2) {
        A01();
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    public C1015Wk(@Nullable InterfaceC0463Ac interfaceC0463Ac, I9 i9) {
        this.A00 = interfaceC0463Ac;
        this.A03 = (I9) I6.A01(i9);
    }

    private C0478As A00() {
        return A05(this.A02.A03());
    }

    private C0478As A01() {
        return A05(this.A02.A04());
    }

    private C0478As A02() {
        return A05(this.A02.A05());
    }

    private C0478As A03() {
        return A05(this.A02.A06());
    }

    private final C0478As A04(int i, @Nullable FL fl) {
        long jA00;
        I6.A01(this.A00);
        long jA55 = this.A03.A55();
        AbstractC0474Ao timeline = this.A00.A6D();
        if (i == this.A00.A6E()) {
            if (fl != null && fl.A01()) {
                if (this.A00.A68() == fl.A00 && this.A00.A69() == fl.A01) {
                    jA00 = this.A00.A6B();
                } else {
                    jA00 = 0;
                }
            } else {
                jA00 = this.A00.A66();
            }
        } else if (i >= timeline.A01() || (fl != null && fl.A01())) {
            jA00 = 0;
        } else {
            jA00 = timeline.A0B(i, this.A01).A00();
        }
        return new C0478As(jA55, timeline, i, fl, jA00, this.A00.A6B(), this.A00.A5p() - this.A00.A66());
    }

    private C0478As A05(@Nullable C0477Ar c0477Ar) {
        if (c0477Ar == null) {
            int iA6E = ((InterfaceC0463Ac) I6.A01(this.A00)).A6E();
            return A04(iA6E, this.A02.A07(iA6E));
        }
        return A04(c0477Ar.A00, c0477Ar.A01);
    }

    public final void A06() {
        if (!this.A02.A0F()) {
            C0478As c0478AsA02 = A02();
            this.A02.A09();
            for (InterfaceC0479At interfaceC0479At : this.A04) {
                String[] strArr = A05;
                if (strArr[1].length() == strArr[4].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A05;
                strArr2[1] = "PBkwxeOlbvYzAOz";
                strArr2[4] = "zMCnce58Qhbdr93RoMzV7EOLVlkYq";
                interfaceC0479At.onSeekStarted(c0478AsA02);
            }
        }
    }

    public final void A07() {
        Iterator it = new ArrayList(this.A02.A05).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String[] strArr = A05;
            if (strArr[1].length() == strArr[4].length()) {
                throw new RuntimeException();
            }
            A05[0] = "gG2PlvUwOW39eC8R";
            if (zHasNext) {
                C0477Ar c0477Ar = (C0477Ar) it.next();
                ABG(c0477Ar.A00, c0477Ar.A01);
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.BG
    public final void A9s(String str, long j, long j2) {
        C0478As eventTime = A03();
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInitialized(eventTime, 1, str, j2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.BG
    public final void A9t(C0495Bj c0495Bj) {
        C0478As c0478AsA00 = A00();
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderDisabled(c0478AsA00, 1, c0495Bj);
        }
    }

    @Override // com.facebook.ads.redexgen.X.BG
    public final void A9u(C0495Bj c0495Bj) {
        C0478As c0478AsA02 = A02();
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderEnabled(c0478AsA02, 1, c0495Bj);
        }
    }

    @Override // com.facebook.ads.redexgen.X.BG
    public final void A9v(Format format) {
        C0478As c0478AsA03 = A03();
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInputFormatChanged(c0478AsA03, 1, format);
        }
    }

    @Override // com.facebook.ads.redexgen.X.BG
    public final void A9w(int i) {
        C0478As c0478AsA03 = A03();
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onAudioSessionId(c0478AsA03, i);
        }
    }

    @Override // com.facebook.ads.redexgen.X.BG
    public final void A9x(int i, long j, long j2) {
        C0478As c0478AsA03 = A03();
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A05[2].length() == 13) {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[1] = "uqo4gq1KBxiMktN";
            strArr[4] = "Ndm2ibG2UK8Su1apjnSt0jhcojAUZ";
            if (zHasNext) {
                it.next().onAudioUnderrun(c0478AsA03, i, j, j2);
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0578Fb
    public final void AAN(int i, @Nullable FL fl, C0577Fa c0577Fa) {
        C0478As c0478AsA04 = A04(i, fl);
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDownstreamFormatChanged(c0478AsA04, c0577Fa);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0508Bx
    public final void AAO() {
        C0478As c0478AsA03 = A03();
        for (InterfaceC0479At listener : this.A04) {
            listener.onDrmKeysLoaded(c0478AsA03);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0508Bx
    public final void AAP() {
        C0478As c0478AsA03 = A03();
        for (InterfaceC0479At listener : this.A04) {
            listener.onDrmKeysRemoved(c0478AsA03);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0508Bx
    public final void AAQ() {
        C0478As c0478AsA03 = A03();
        for (InterfaceC0479At listener : this.A04) {
            listener.onDrmKeysRestored(c0478AsA03);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0508Bx
    public final void AAR(Exception exc) {
        C0478As c0478AsA03 = A03();
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDrmSessionManagerError(c0478AsA03, exc);
        }
    }

    @Override // com.facebook.ads.redexgen.X.J9
    public final void AAS(int i, long j) {
        C0478As c0478AsA00 = A00();
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDroppedVideoFrames(c0478AsA00, i, j);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0578Fb
    public final void AAz(int i, @Nullable FL fl, FZ fz, C0577Fa c0577Fa) {
        A04(i, fl);
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0578Fb
    public final void AB1(int i, @Nullable FL fl, FZ fz, C0577Fa c0577Fa) {
        A04(i, fl);
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0578Fb
    public final void AB4(int i, @Nullable FL fl, FZ fz, C0577Fa c0577Fa, IOException iOException, boolean z) {
        C0478As c0478AsA04 = A04(i, fl);
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onLoadError(c0478AsA04, fz, c0577Fa, iOException, z);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0578Fb
    public final void AB6(int i, @Nullable FL fl, FZ fz, C0577Fa c0577Fa) {
        A04(i, fl);
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AX
    public final void AB8(boolean z) {
        C0478As c0478AsA02 = A02();
        for (InterfaceC0479At interfaceC0479At : this.A04) {
            if (A05[2].length() == 13) {
                throw new RuntimeException();
            }
            A05[5] = "61iKEbH7Elk598B8IvoVeyiFcghmzjBq";
            interfaceC0479At.onLoadingChanged(c0478AsA02, z);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0578Fb
    public final void ABF(int i, FL fl) {
        this.A02.A0B(i, fl);
        C0478As c0478AsA04 = A04(i, fl);
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onMediaPeriodCreated(c0478AsA04);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0578Fb
    public final void ABG(int i, FL fl) {
        this.A02.A0C(i, fl);
        C0478As c0478AsA04 = A04(i, fl);
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String[] strArr = A05;
            if (strArr[7].length() == strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A05;
            strArr2[1] = "xQuAJnMHmsnkUtn";
            strArr2[4] = "I7nuhInD03G6TyFgZN1tEp7XA66Po";
            if (zHasNext) {
                it.next().onMediaPeriodReleased(c0478AsA04);
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.E6
    public final void ABJ(Metadata metadata) {
        C0478As c0478AsA02 = A02();
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onMetadata(c0478AsA02, metadata);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AX
    public final void ABZ(AU au) {
        C0478As c0478AsA02 = A02();
        for (InterfaceC0479At interfaceC0479At : this.A04) {
            if (A05[5].charAt(25) != 'g') {
                throw new RuntimeException();
            }
            A05[5] = "6kCd761y4Sm0JC2HIy7vlDu4Zge9adCZ";
            interfaceC0479At.onPlaybackParametersChanged(c0478AsA02, au);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AX
    public final void ABb(A9 a9) {
        C0478As c0478AsA02 = A02();
        for (InterfaceC0479At interfaceC0479At : this.A04) {
            String[] strArr = A05;
            if (strArr[7].length() == strArr[6].length()) {
                throw new RuntimeException();
            }
            A05[3] = "4uLQlqFUz3TKu9PUP8Ua0";
            interfaceC0479At.onPlayerError(c0478AsA02, a9);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AX
    public final void ABd(boolean z, int i) {
        C0478As c0478AsA02 = A02();
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onPlayerStateChanged(c0478AsA02, z, i);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AX
    public final void ABf(int i) {
        this.A02.A0A(i);
        C0478As c0478AsA02 = A02();
        for (InterfaceC0479At listener : this.A04) {
            listener.onPositionDiscontinuity(c0478AsA02, i);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0578Fb
    public final void ABo(int i, FL fl) {
        this.A02.A0D(i, fl);
        C0478As c0478AsA04 = A04(i, fl);
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onReadingStarted(c0478AsA04);
        }
    }

    @Override // com.facebook.ads.redexgen.X.J9
    public final void ABs(Surface surface) {
        C0478As c0478AsA03 = A03();
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            String[] strArr = A05;
            if (strArr[1].length() == strArr[4].length()) {
                throw new RuntimeException();
            }
            A05[0] = "zEYrHw08cBp169ZitgaAlaUGutwvX";
            if (zHasNext) {
                it.next().onRenderedFirstFrame(c0478AsA03, surface);
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.AX
    public final void AC2() {
        if (this.A02.A0F()) {
            this.A02.A08();
            C0478As c0478AsA02 = A02();
            for (InterfaceC0479At listener : this.A04) {
                listener.onSeekProcessed(c0478AsA02);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.AX
    public final void ACG(AbstractC0474Ao abstractC0474Ao, @Nullable Object obj, int i) {
        this.A02.A0E(abstractC0474Ao);
        C0478As c0478AsA02 = A02();
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onTimelineChanged(c0478AsA02, i);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AX
    public final void ACH(TrackGroupArray trackGroupArray, HE he) {
        C0478As c0478AsA02 = A02();
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onTracksChanged(c0478AsA02, trackGroupArray, he);
        }
    }

    @Override // com.facebook.ads.redexgen.X.J9
    public final void ACP(String str, long j, long j2) {
        C0478As eventTime = A03();
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInitialized(eventTime, 2, str, j2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.J9
    public final void ACQ(C0495Bj c0495Bj) {
        C0478As c0478AsA00 = A00();
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderDisabled(c0478AsA00, 2, c0495Bj);
        }
    }

    @Override // com.facebook.ads.redexgen.X.J9
    public final void ACR(C0495Bj c0495Bj) {
        C0478As c0478AsA02 = A02();
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderEnabled(c0478AsA02, 2, c0495Bj);
        }
    }

    @Override // com.facebook.ads.redexgen.X.J9
    public final void ACU(Format format) {
        C0478As c0478AsA03 = A03();
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onDecoderInputFormatChanged(c0478AsA03, 2, format);
        }
    }

    @Override // com.facebook.ads.redexgen.X.J9
    public final void ACZ(int i, int i2, int i3, float f) {
        C0478As c0478AsA03 = A03();
        Iterator<InterfaceC0479At> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().onVideoSizeChanged(c0478AsA03, i, i2, i3, f);
        }
    }
}

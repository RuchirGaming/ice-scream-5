package com.facebook.ads.redexgen.X;

import android.annotation.TargetApi;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1011Wg implements BL {
    public static boolean A0p;
    public static boolean A0q;
    public static byte[] A0r;
    public static String[] A0s = {"5Nyv0guRYVcKSAuezGPcUxg9vJAOBGI4", "vvUbbcGamjazB6O7sNKlV2Due1EGN4h1", "bCdq7Y65nqLa7O1PpyZ9UmfFfim1tIKH", "XSMaSGyqY735xp0uf5mX1ioiT5AfU73", "LbuXdG3g6wlkS0wgubrQcd1EFcxL1vaW", "BfdFnDj7fdcaZnnCNK5XWBslzsEwyMTC", "82TROEAjyC6M053XP3PwF3IgkAnZSWb8", "TH4S9e3rxD8emXavfeipeAwkF3kWLOvQ"};
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public long A0E;
    public long A0F;
    public long A0G;
    public long A0H;
    public long A0I;
    public long A0J;
    public long A0K;
    public long A0L;
    public AudioTrack A0M;

    @Nullable
    public AudioTrack A0N;

    @Nullable
    public AU A0O;
    public AU A0P;
    public B0 A0Q;

    @Nullable
    public BJ A0R;

    @Nullable
    public ByteBuffer A0S;

    @Nullable
    public ByteBuffer A0T;

    @Nullable
    public ByteBuffer A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public byte[] A0c;
    public B8[] A0d;
    public ByteBuffer[] A0e;
    public final ConditionVariable A0f;

    @Nullable
    public final B1 A0g;
    public final BR A0h;
    public final C1014Wj A0i;
    public final BU A0j;
    public final C1005Wa A0k;
    public final ArrayDeque<BW> A0l;
    public final boolean A0m;
    public final B8[] A0n;
    public final B8[] A0o;

    public static String A0I(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0r, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 75);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0O() {
        A0r = new byte[]{68, 72, Ascii.SI, 7, Ascii.FS, 72, 94, 106, 123, 118, 112, 75, 109, 126, 124, 116, 78, 99, 121, 105, 101, 100, 126, 99, 100, 127, 99, 126, 115, 42, 110, 111, 126, 111, 105, 126, 111, 110, 42, 81, 111, 114, 122, 111, 105, 126, 111, 110, 42, Ascii.SO, Ascii.SYN, 9, 4, 9, 1, 8, 63, 41, 63, 46, 46, 51, 52, 61, 122, 41, 46, 59, 54, 54, 63, 62, 122, 59, 47, 62, 51, 53, 122, 46, 40, 59, 57, 49, 102, 93, 86, 75, 67, 86, 80, 71, 86, 87, 19, 82, 70, 87, 90, 92, 19, 86, 93, 80, 92, 87, 90, 93, 84, 9, 19, 96, 91, 70, SignedBytes.MAX_POWER_OF_TWO, 69, 69, 90, 71, 65, 80, 81, Ascii.NAK, 86, 93, 84, 91, 91, 80, 89, Ascii.NAK, 86, 90, SignedBytes.MAX_POWER_OF_TWO, 91, 65, Ascii.SI, Ascii.NAK, 101, 10, 3, Ascii.US, Ascii.CAN, 9, Ascii.RS, 59, 40, 58, 40};
    }

    static {
        A0O();
        A0p = false;
        A0q = false;
    }

    public C1011Wg(@Nullable B1 b1, BU bu, boolean z) {
        this.A0g = b1;
        this.A0j = (BU) I6.A01(bu);
        this.A0m = z;
        this.A0f = new ConditionVariable(true);
        this.A0h = new BR(new C1012Wh(this, null));
        this.A0i = new C1014Wj();
        this.A0k = new C1005Wa();
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new C1008Wd(), this.A0i, this.A0k);
        Collections.addAll(arrayList, bu.A5i());
        this.A0o = (B8[]) arrayList.toArray(new B8[arrayList.size()]);
        this.A0n = new B8[]{new C1010Wf()};
        this.A00 = 1.0f;
        this.A0D = 0;
        this.A0Q = B0.A04;
        this.A01 = 0;
        this.A0P = AU.A04;
        this.A04 = -1;
        this.A0d = new B8[0];
        this.A0e = new ByteBuffer[0];
        this.A0l = new ArrayDeque<>();
    }

    public C1011Wg(@Nullable B1 b1, B8[] b8Arr) {
        this(b1, b8Arr, false);
    }

    public C1011Wg(@Nullable B1 b1, B8[] b8Arr, boolean z) {
        this(b1, new C1013Wi(b8Arr), z);
    }

    public static int A00(int i, ByteBuffer byteBuffer) {
        if (i == 7 || i == 8) {
            return BY.A00(byteBuffer);
        }
        if (i == 5) {
            return C0483Ax.A00();
        }
        if (i == 6) {
            return C0483Ax.A03(byteBuffer);
        }
        if (i == 14) {
            int iA02 = C0483Ax.A02(byteBuffer);
            if (iA02 == -1) {
                return 0;
            }
            int iA04 = C0483Ax.A04(byteBuffer, iA02);
            String[] strArr = A0s;
            if (strArr[5].charAt(2) != strArr[2].charAt(2)) {
                throw new RuntimeException();
            }
            A0s[3] = "Dqt88CMr8vwwAc3fZIJcRVt2XyhD8Cl";
            return iA04 * 16;
        }
        throw new IllegalStateException(A0I(84, 27, 120) + i);
    }

    @TargetApi(21)
    public static int A01(AudioTrack audioTrack, ByteBuffer byteBuffer, int i) {
        return audioTrack.write(byteBuffer, i, 1);
    }

    @TargetApi(21)
    private int A02(AudioTrack audioTrack, ByteBuffer byteBuffer, int i, long j) {
        if (this.A0S == null) {
            this.A0S = ByteBuffer.allocate(16);
            this.A0S.order(ByteOrder.BIG_ENDIAN);
            this.A0S.putInt(1431633921);
        }
        if (this.A03 == 0) {
            this.A0S.putInt(4, i);
            this.A0S.putLong(8, 1000 * j);
            this.A0S.position(0);
            this.A03 = i;
        }
        int iRemaining = this.A0S.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.A0S, iRemaining, 1);
            if (iWrite < 0) {
                this.A03 = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iA01 = A01(audioTrack, byteBuffer, i);
        String[] strArr = A0s;
        if (strArr[4].charAt(9) == strArr[1].charAt(9)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0s;
        strArr2[5] = "EGdI4VK4aN1uiBzzsuaeFo7lQ03tB7Gh";
        strArr2[2] = "vodoofn0TiYpLi76FRuwTlDh379TFVaK";
        if (iA01 < 0) {
            this.A03 = 0;
            return iA01;
        }
        this.A03 -= iA01;
        return iA01;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long A03() {
        return this.A0X ? this.A0J / ((long) this.A0B) : this.A0I;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long A04() {
        return this.A0X ? this.A0L / ((long) this.A09) : this.A0K;
    }

    private long A05(long j) {
        return A08(this.A0j.A7P()) + j;
    }

    private long A06(long j) {
        BW bwRemove = null;
        while (!this.A0l.isEmpty() && j >= this.A0l.getFirst().A01) {
            bwRemove = this.A0l.remove();
        }
        if (bwRemove != null) {
            this.A0P = bwRemove.A02;
            this.A0G = bwRemove.A01;
            this.A0F = bwRemove.A00 - this.A0H;
        }
        if (this.A0P.A01 == 1.0f) {
            return (this.A0F + j) - this.A0G;
        }
        if (this.A0l.isEmpty()) {
            return this.A0F + this.A0j.A6t(j - this.A0G);
        }
        return this.A0F + C0664Il.A0C(j - this.A0G, this.A0P.A01);
    }

    private long A07(long j) {
        return (((long) this.A0A) * j) / 1000000;
    }

    private long A08(long j) {
        return (1000000 * j) / ((long) this.A0A);
    }

    private long A09(long j) {
        return (1000000 * j) / ((long) this.A06);
    }

    @TargetApi(21)
    private AudioTrack A0D() {
        AudioAttributes audioAttributesA00;
        if (this.A0b) {
            audioAttributesA00 = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        } else {
            audioAttributesA00 = this.A0Q.A00();
        }
        AudioFormat audioFormatBuild = new AudioFormat.Builder().setChannelMask(this.A07).setEncoding(this.A08).setSampleRate(this.A0A).build();
        int i = this.A01;
        if (i == 0) {
            i = 0;
        }
        return new AudioTrack(audioAttributesA00, audioFormatBuild, this.A02, 1, i);
    }

    private AudioTrack A0E() throws BI {
        AudioTrack audioTrack;
        if (C0664Il.A02 >= 21) {
            audioTrack = A0D();
        } else {
            int iA03 = C0664Il.A03(this.A0Q.A03);
            int i = this.A01;
            String[] strArr = A0s;
            String str = strArr[4];
            String str2 = strArr[1];
            int state = str.charAt(9);
            if (state == str2.charAt(9)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0s;
            strArr2[4] = "uEqtixTroQ47jvhgXsjygxp317gkhCVZ";
            strArr2[1] = "MeWTB72qJhBmjPGmSmxXQDSK14yx53vJ";
            if (i == 0) {
                audioTrack = new AudioTrack(iA03, this.A0A, this.A07, this.A08, this.A02, 1);
            } else {
                audioTrack = new AudioTrack(iA03, this.A0A, this.A07, this.A08, this.A02, 1, i);
            }
        }
        int state2 = audioTrack.getState();
        if (state2 == 1) {
            return audioTrack;
        }
        try {
            audioTrack.release();
        } catch (Exception unused) {
        }
        throw new BI(state2, this.A0A, this.A07, this.A02);
    }

    private AudioTrack A0F(int i) {
        return new AudioTrack(3, 4000, 4, 2, 2, 0, i);
    }

    private void A0J() {
        int i = 0;
        while (true) {
            B8[] b8Arr = this.A0d;
            if (i < b8Arr.length) {
                B8 b8 = b8Arr[i];
                b8.flush();
                this.A0e[i] = b8.A6x();
                i++;
            } else {
                return;
            }
        }
    }

    private void A0K() throws BI {
        AU auA3O;
        this.A0f.block();
        this.A0M = A0E();
        int audioSessionId = this.A0M.getAudioSessionId();
        if (A0p && C0664Il.A02 < 21) {
            AudioTrack audioTrack = this.A0N;
            if (audioTrack != null) {
                int audioSessionId2 = audioTrack.getAudioSessionId();
                String[] strArr = A0s;
                if (strArr[4].charAt(9) == strArr[1].charAt(9)) {
                    throw new RuntimeException();
                }
                A0s[7] = "BXErtyYgJXamt9yde7CeLqS26Q9j6Dt3";
                if (audioSessionId != audioSessionId2) {
                    A0L();
                }
            }
            if (this.A0N == null) {
                this.A0N = A0F(audioSessionId);
            }
        }
        if (this.A01 != audioSessionId) {
            this.A01 = audioSessionId;
            BJ bj = this.A0R;
            if (bj != null) {
                bj.A9w(audioSessionId);
            }
        }
        if (this.A0V) {
            auA3O = this.A0j.A3O(this.A0P);
        } else {
            auA3O = AU.A04;
        }
        this.A0P = auA3O;
        A0N();
        this.A0h.A0G(this.A0M, this.A08, this.A09, this.A02);
        A0M();
    }

    private void A0L() {
        if (this.A0N == null) {
            return;
        }
        AudioTrack audioTrack = this.A0N;
        this.A0N = null;
        new BT(this, audioTrack).start();
    }

    private void A0M() {
        if (!A0U()) {
            return;
        }
        if (C0664Il.A02 >= 21) {
            AudioTrack audioTrack = this.A0M;
            float f = this.A00;
            if (A0s[3].length() != 31) {
                throw new RuntimeException();
            }
            A0s[7] = "8NL9PZoDB9Ch1WQJQaXfXaVAIVHPoweZ";
            A0Q(audioTrack, f);
            return;
        }
        A0R(this.A0M, this.A00);
    }

    private void A0N() {
        ArrayList arrayList = new ArrayList();
        for (B8 b8 : A0V()) {
            if (b8.A8F()) {
                arrayList.add(b8);
            } else {
                b8.flush();
            }
        }
        int size = arrayList.size();
        B8[] b8Arr = new B8[size];
        if (A0s[3].length() != 31) {
            throw new RuntimeException();
        }
        String[] strArr = A0s;
        strArr[5] = "YRdEguSYP1wOqJMzR8T0sEbN9ru3F1GF";
        strArr[2] = "jCd7Ib2fALhdhS4xedSLoMHgXMVbMQ2Z";
        this.A0d = (B8[]) arrayList.toArray(b8Arr);
        this.A0e = new ByteBuffer[size];
        A0J();
    }

    private void A0P(long j) throws BK {
        ByteBuffer input;
        int length = this.A0d.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                input = this.A0e[i - 1];
            } else {
                input = this.A0T;
                if (input == null) {
                    input = B8.A00;
                }
            }
            if (i == length) {
                A0S(input, j);
            } else {
                B8 audioProcessor = this.A0d[i];
                audioProcessor.ADB(input);
                ByteBuffer byteBufferA6x = audioProcessor.A6x();
                this.A0e[i] = byteBufferA6x;
                if (byteBufferA6x.hasRemaining()) {
                    i++;
                }
            }
            if (input.hasRemaining()) {
                return;
            } else {
                i--;
            }
        }
    }

    @TargetApi(21)
    public static void A0Q(AudioTrack audioTrack, float f) {
        audioTrack.setVolume(f);
    }

    public static void A0R(AudioTrack audioTrack, float f) {
        audioTrack.setStereoVolume(f, f);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00c6  */
    private void A0S(ByteBuffer byteBuffer, long j) throws BK {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        ByteBuffer byteBuffer2 = this.A0U;
        if (byteBuffer2 != null) {
            I6.A03(byteBuffer2 == byteBuffer);
        } else {
            this.A0U = byteBuffer;
            int bytesWritten = C0664Il.A02;
            if (bytesWritten < 21) {
                int iRemaining = byteBuffer.remaining();
                byte[] bArr = this.A0c;
                if (bArr != null) {
                    int bytesWritten2 = bArr.length;
                    if (bytesWritten2 < iRemaining) {
                        this.A0c = new byte[iRemaining];
                    }
                } else {
                    this.A0c = new byte[iRemaining];
                }
                int iPosition = byteBuffer.position();
                byteBuffer.get(this.A0c, 0, iRemaining);
                byteBuffer.position(iPosition);
                this.A0C = 0;
            }
        }
        int iRemaining2 = byteBuffer.remaining();
        int iA01 = 0;
        int bytesWritten3 = C0664Il.A02;
        if (bytesWritten3 < 21) {
            int bytesWritten4 = this.A0h.A0B(this.A0L);
            if (bytesWritten4 > 0) {
                int iMin = Math.min(iRemaining2, bytesWritten4);
                AudioTrack audioTrack = this.A0M;
                byte[] bArr2 = this.A0c;
                int bytesWritten5 = this.A0C;
                iA01 = audioTrack.write(bArr2, bytesWritten5, iMin);
                if (iA01 > 0) {
                    int bytesWritten6 = this.A0C;
                    this.A0C = bytesWritten6 + iA01;
                    int bytesWritten7 = byteBuffer.position();
                    byteBuffer.position(bytesWritten7 + iA01);
                }
            }
        } else if (!this.A0b) {
            iA01 = A01(this.A0M, byteBuffer, iRemaining2);
        } else {
            I6.A04(j != C.TIME_UNSET);
            String[] strArr = A0s;
            String str = strArr[6];
            String str2 = strArr[0];
            int iCharAt = str.charAt(18);
            int bytesWritten8 = str2.charAt(18);
            if (iCharAt != bytesWritten8) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0s;
            strArr2[6] = "uc8dsziOyfZDdpAIC1PVCulQ3xFiNwSU";
            strArr2[0] = "f1kQp84DxGThwffoyoPMW5CjH544FPQd";
            iA01 = A02(this.A0M, byteBuffer, iRemaining2, j);
        }
        this.A0E = SystemClock.elapsedRealtime();
        if (iA01 >= 0) {
            if (this.A0X) {
                this.A0L += (long) iA01;
            }
            if (iA01 == iRemaining2) {
                if (!this.A0X) {
                    long j2 = this.A0K;
                    int bytesWritten9 = this.A05;
                    this.A0K = j2 + ((long) bytesWritten9);
                }
                this.A0U = null;
                return;
            }
            return;
        }
        throw new BK(iA01);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0076 A[RETURN] */
    private boolean A0T() throws BK {
        boolean z = false;
        if (this.A04 == -1) {
            this.A04 = this.A0Z ? 0 : this.A0d.length;
            z = true;
        }
        while (true) {
            int i = this.A04;
            B8[] b8Arr = this.A0d;
            if (i < b8Arr.length) {
                B8 b8 = b8Arr[i];
                if (z) {
                    b8.ADA();
                }
                A0P(C.TIME_UNSET);
                boolean zA8J = b8.A8J();
                String[] strArr = A0s;
                if (strArr[4].charAt(9) == strArr[1].charAt(9)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0s;
                strArr2[4] = "2xZTToEoCwsl8MeSQ9EIUdCBiuq4j6Lb";
                strArr2[1] = "WXli42TSAlQlgSv7suJf6xw7W0hHNYE8";
                if (!zA8J) {
                    return false;
                }
                z = true;
                this.A04++;
            } else {
                ByteBuffer byteBuffer = this.A0U;
                if (A0s[3].length() == 31) {
                    String[] strArr3 = A0s;
                    strArr3[5] = "9QdkqYSTFHb7WYiPiRp7Y6nS2TP2i0It";
                    strArr3[2] = "gIdgEUZyaZheDXAdPlxJ5YfvFSsVsGnk";
                    if (byteBuffer != null) {
                        A0S(byteBuffer, C.TIME_UNSET);
                        if (this.A0U != null) {
                            return false;
                        }
                    }
                } else if (byteBuffer != null) {
                    A0S(byteBuffer, C.TIME_UNSET);
                    if (this.A0U != null) {
                        return false;
                    }
                }
                this.A04 = -1;
                return true;
            }
        }
    }

    private boolean A0U() {
        return this.A0M != null;
    }

    private B8[] A0V() {
        if (this.A0a) {
            return this.A0n;
        }
        return this.A0o;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0095  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f1 A[PHI: r5
      0x00f1: PHI (r5v2 int) = (r5v0 int), (r5v3 int) binds: [B:76:0x0163, B:53:0x00ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x0102  */
    /* JADX WARN: Code duplicated, block: B:58:0x0113  */
    /* JADX WARN: Code duplicated, block: B:74:0x0153  */
    /* JADX WARN: Code duplicated, block: B:81:0x0177  */
    @Override // com.facebook.ads.redexgen.X.BL
    public final void A44(int i, int sampleRate, int i2, int i3, @Nullable int[] iArr, int sampleRate2, int encoding) throws BH {
        boolean z;
        int i4;
        int i5;
        boolean flush;
        int iA05;
        boolean zA45 = false;
        this.A06 = i2;
        this.A0X = C0664Il.A0c(i);
        if (this.A0m && A8I(1073741824)) {
            boolean zA0b = C0664Il.A0b(i);
            String[] strArr = A0s;
            if (strArr[4].charAt(9) == strArr[1].charAt(9)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0s;
            strArr2[6] = "pSgUMuqclJtR7Wll0dPjJ2zzf2ilR1Rg";
            strArr2[0] = "HOjaWwZtZrcuosAAwRPsfae4433kR7Xp";
            if (zA0b) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.A0a = z;
        if (this.A0X) {
            this.A0B = C0664Il.A05(i, sampleRate);
        }
        int iA6z = i;
        boolean z2 = this.A0X && i != 4;
        this.A0V = z2 && !this.A0a;
        if (z2) {
            this.A0k.A00(sampleRate2, encoding);
            this.A0i.A00(iArr);
            for (B8 b8 : A0V()) {
                try {
                    zA45 |= b8.A45(i2, sampleRate, iA6z);
                    if (b8.A8F()) {
                        sampleRate = b8.A6y();
                        i2 = b8.A70();
                        iA6z = b8.A6z();
                    }
                } catch (B7 e) {
                    throw new BH(e);
                }
            }
        }
        switch (sampleRate) {
            case 1:
                i4 = 4;
                break;
            case 2:
                i4 = 12;
                break;
            case 3:
                i4 = 28;
                break;
            case 4:
                i4 = 204;
                break;
            case 5:
                i4 = 220;
                break;
            case 6:
                i4 = 252;
                break;
            case 7:
                i4 = 1276;
                break;
            case 8:
                i4 = A3.A00;
                break;
            default:
                throw new BH(A0I(111, 27, 126) + sampleRate);
        }
        int i6 = C0664Il.A02;
        String[] strArr3 = A0s;
        String str = strArr3[6];
        String str2 = strArr3[0];
        int channelConfig = str.charAt(18);
        if (channelConfig != str2.charAt(18)) {
            i5 = 5;
            if (i6 <= 23) {
                if (A0I(139, 6, 39).equals(C0664Il.A03)) {
                    if (A0I(49, 6, 11).equals(C0664Il.A05)) {
                        if (sampleRate != 3 || sampleRate == i5) {
                            i4 = 252;
                        } else if (sampleRate == 7) {
                            i4 = A3.A00;
                        }
                    }
                }
            }
        } else {
            String[] strArr4 = A0s;
            strArr4[4] = "YZfXt3sXT4j271kDE0ioC9OxQaOXWjH5";
            strArr4[1] = "T3cPMba1o5OKtrwqBxp9YFX0amMUuBH0";
            i5 = 5;
            if (i6 <= 23) {
                if (A0I(139, 6, 39).equals(C0664Il.A03)) {
                    if (A0I(49, 6, 11).equals(C0664Il.A05)) {
                        if (sampleRate != 3) {
                            i4 = 252;
                        } else {
                            i4 = 252;
                        }
                    }
                }
            }
        }
        int channelConfig2 = C0664Il.A02;
        if (channelConfig2 <= 25) {
            if (!A0I(145, 4, 22).equals(C0664Il.A03) || this.A0X) {
                flush = true;
            } else {
                flush = true;
                String[] strArr5 = A0s;
                String str3 = strArr5[5];
                String str4 = strArr5[2];
                int channelConfig3 = str3.charAt(2);
                if (channelConfig3 != str4.charAt(2)) {
                    throw new RuntimeException();
                }
                String[] strArr6 = A0s;
                strArr6[6] = "lyxpn71WQn9dckKW56P9nO6T9wnpMgEk";
                strArr6[0] = "LnPBCXPfIDTyG7NKycPeENmI65ZDVhzG";
                if (sampleRate == 1) {
                    i4 = 12;
                }
            }
        } else {
            flush = true;
        }
        if (!zA45 && A0U() && this.A08 == iA6z) {
            int i7 = this.A0A;
            int channelConfig4 = A0s[3].length();
            if (channelConfig4 != 31) {
                throw new RuntimeException();
            }
            A0s[7] = "QJheChQOtEbeash7G8AcHOsRzFDcTJZ5";
            if (i7 == i2 && this.A07 == i4) {
                return;
            }
        }
        reset();
        this.A0Z = z2;
        this.A0A = i2;
        this.A07 = i4;
        this.A08 = iA6z;
        if (this.A0X) {
            iA05 = C0664Il.A05(this.A08, sampleRate);
        } else {
            iA05 = -1;
        }
        this.A09 = iA05;
        if (i3 != 0) {
            this.A02 = i3;
            return;
        }
        if (this.A0X) {
            int channelCount = AudioTrack.getMinBufferSize(i2, i4, this.A08);
            if (channelCount == -2) {
                flush = false;
            }
            I6.A04(flush);
            this.A02 = C0664Il.A06(channelCount * 4, ((int) A07(250000L)) * this.A09, (int) Math.max(channelCount, A07(750000L) * ((long) this.A09)));
            return;
        }
        int channelConfig5 = this.A08;
        if (channelConfig5 == i5 || channelConfig5 == 6) {
            this.A02 = CacheDataSink.DEFAULT_BUFFER_SIZE;
        } else if (channelConfig5 == 7) {
            this.A02 = 49152;
        } else {
            this.A02 = 294912;
        }
    }

    @Override // com.facebook.ads.redexgen.X.BL
    public final void A4m() {
        if (this.A0b) {
            this.A0b = false;
            this.A01 = 0;
            reset();
        }
    }

    @Override // com.facebook.ads.redexgen.X.BL
    public final void A58(int i) {
        I6.A04(C0664Il.A02 >= 21);
        if (!this.A0b || this.A01 != i) {
            this.A0b = true;
            this.A01 = i;
            reset();
        }
    }

    @Override // com.facebook.ads.redexgen.X.BL
    public final long A6C(boolean z) {
        if (!A0U() || this.A0D == 0) {
            return Long.MIN_VALUE;
        }
        return this.A0H + A05(A06(Math.min(this.A0h.A0C(z), A08(A04()))));
    }

    @Override // com.facebook.ads.redexgen.X.BL
    public final AU A78() {
        return this.A0P;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0083  */
    /* JADX WARN: Code duplicated, block: B:41:0x0093  */
    /* JADX WARN: Code duplicated, block: B:54:0x010b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0119  */
    /* JADX WARN: Code duplicated, block: B:58:0x012c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0132  */
    /* JADX WARN: Code duplicated, block: B:63:0x013c  */
    /* JADX WARN: Code duplicated, block: B:65:0x014c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0163  */
    /* JADX WARN: Code duplicated, block: B:69:0x0173  */
    /* JADX WARN: Code duplicated, block: B:73:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f3  */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x0173, please report this as an issue */
    @Override // com.facebook.ads.redexgen.X.BL
    public final boolean A7m(ByteBuffer byteBuffer, long j) throws BI, BK {
        int i;
        String[] strArr;
        long jA09;
        int i2;
        BJ bj;
        long jAbs;
        long j2;
        ByteBuffer byteBuffer2 = this.A0T;
        I6.A03(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (!A0U()) {
            A0K();
            if (this.A0Y) {
                ACw();
            }
        }
        if (!this.A0h.A0L(A04())) {
            return false;
        }
        ByteBuffer byteBuffer3 = this.A0T;
        String strA0I = A0I(6, 10, 84);
        if (byteBuffer3 == null) {
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (!this.A0X && this.A05 == 0) {
                this.A05 = A00(this.A08, byteBuffer);
                if (this.A05 == 0) {
                    return true;
                }
            }
            if (this.A0O != null) {
                boolean zA0T = A0T();
                String[] strArr2 = A0s;
                if (strArr2[6].charAt(18) == strArr2[0].charAt(18)) {
                    A0s[7] = "32G65PTM58F7sQCdfpmp6BeZ89jlEc3c";
                    if (!zA0T) {
                        return false;
                    }
                    AU au = this.A0O;
                    this.A0O = null;
                    this.A0l.add(new BW(this.A0j.A3O(au), Math.max(0L, j), A08(A04()), null));
                    A0N();
                    i = this.A0D;
                    strArr = A0s;
                    if (strArr[6].charAt(18) != strArr[0].charAt(18)) {
                        String[] strArr3 = A0s;
                        strArr3[5] = "fLdk8aATSmJXoquyNHeNsiC6Q5oLlXzM";
                        strArr3[2] = "ENde7HZSsZADB3fZdejE9kxAgCgEEhM2";
                        if (i == 0) {
                            this.A0H = Math.max(0L, j);
                            if (A0s[3].length() != 31) {
                                throw new RuntimeException();
                            }
                            String[] strArr4 = A0s;
                            strArr4[5] = "k8d1uoKGcn9oqEPcbfqEuDtWZEluvqcv";
                            strArr4[2] = "0FdbLpGzKjPPYkWO7EHSmW7ecHxpzOIE";
                            this.A0D = 1;
                        } else {
                            jA09 = this.A0H + A09(A03());
                            if (this.A0D == 1) {
                                jAbs = Math.abs(jA09 - j);
                                if (A0s[7].charAt(5) != 'v') {
                                    String[] strArr5 = A0s;
                                    strArr5[5] = "Mjd2F7C7kiLCVUTRblLdSlwSo04If9jH";
                                    strArr5[2] = "SFdTDB39f2uDBeT9Tbwwt5W5QdPlKJfQ";
                                    if (jAbs > 200000) {
                                        Log.e(strA0I, A0I(16, 33, 65) + jA09 + A0I(0, 6, 35) + j + A0I(TsExtractor.TS_STREAM_TYPE_DTS, 1, 115));
                                        this.A0D = 2;
                                    }
                                } else {
                                    A0s[7] = "vGS91cAAG7hMw0xriamqCYCKlpI1kVhb";
                                    if (jAbs > 200000) {
                                        Log.e(strA0I, A0I(16, 33, 65) + jA09 + A0I(0, 6, 35) + j + A0I(TsExtractor.TS_STREAM_TYPE_DTS, 1, 115));
                                        this.A0D = 2;
                                    }
                                }
                            }
                            i2 = this.A0D;
                            if (A0s[3].length() == 31) {
                                String[] strArr6 = A0s;
                                strArr6[6] = "1n9GuuRZsd3tbftYhBPGe0z5aHsix9eq";
                                strArr6[0] = "CrYGxTKVQxqkoEEYRaPu1U1mUEDoOHWT";
                                if (i2 == 2) {
                                    this.A0H += j - jA09;
                                    this.A0D = 1;
                                    bj = this.A0R;
                                    if (bj != null) {
                                        bj.ABe();
                                    }
                                }
                            }
                        }
                        if (this.A0X) {
                            this.A0J += (long) byteBuffer.remaining();
                        } else {
                            j2 = this.A0I;
                            if (A0s[7].charAt(5) != 'v') {
                                A0s[7] = "RMIgxhGSPUjaAJeGU8ndpU4l5tEpmaGN";
                                this.A0I = j2 + ((long) this.A05);
                            }
                        }
                        this.A0T = byteBuffer;
                    } else {
                        A0s[7] = "e4cnN7UP0SnjMswao4r9LHhuRWlwcAUo";
                        if (i == 0) {
                            this.A0H = Math.max(0L, j);
                            if (A0s[3].length() != 31) {
                                throw new RuntimeException();
                            }
                            String[] strArr7 = A0s;
                            strArr7[5] = "k8d1uoKGcn9oqEPcbfqEuDtWZEluvqcv";
                            strArr7[2] = "0FdbLpGzKjPPYkWO7EHSmW7ecHxpzOIE";
                            this.A0D = 1;
                        } else {
                            jA09 = this.A0H + A09(A03());
                            if (this.A0D == 1) {
                                jAbs = Math.abs(jA09 - j);
                                if (A0s[7].charAt(5) != 'v') {
                                    String[] strArr8 = A0s;
                                    strArr8[5] = "Mjd2F7C7kiLCVUTRblLdSlwSo04If9jH";
                                    strArr8[2] = "SFdTDB39f2uDBeT9Tbwwt5W5QdPlKJfQ";
                                    if (jAbs > 200000) {
                                        Log.e(strA0I, A0I(16, 33, 65) + jA09 + A0I(0, 6, 35) + j + A0I(TsExtractor.TS_STREAM_TYPE_DTS, 1, 115));
                                        this.A0D = 2;
                                    }
                                } else {
                                    A0s[7] = "vGS91cAAG7hMw0xriamqCYCKlpI1kVhb";
                                    if (jAbs > 200000) {
                                        Log.e(strA0I, A0I(16, 33, 65) + jA09 + A0I(0, 6, 35) + j + A0I(TsExtractor.TS_STREAM_TYPE_DTS, 1, 115));
                                        this.A0D = 2;
                                    }
                                }
                            }
                            i2 = this.A0D;
                            if (A0s[3].length() == 31) {
                                String[] strArr9 = A0s;
                                strArr9[6] = "1n9GuuRZsd3tbftYhBPGe0z5aHsix9eq";
                                strArr9[0] = "CrYGxTKVQxqkoEEYRaPu1U1mUEDoOHWT";
                                if (i2 == 2) {
                                    this.A0H += j - jA09;
                                    this.A0D = 1;
                                    bj = this.A0R;
                                    if (bj != null) {
                                        bj.ABe();
                                    }
                                }
                            }
                        }
                        if (this.A0X) {
                            this.A0J += (long) byteBuffer.remaining();
                        } else {
                            j2 = this.A0I;
                            if (A0s[7].charAt(5) != 'v') {
                                A0s[7] = "RMIgxhGSPUjaAJeGU8ndpU4l5tEpmaGN";
                                this.A0I = j2 + ((long) this.A05);
                            }
                        }
                        this.A0T = byteBuffer;
                    }
                }
            } else {
                i = this.A0D;
                strArr = A0s;
                if (strArr[6].charAt(18) != strArr[0].charAt(18)) {
                    String[] strArr10 = A0s;
                    strArr10[5] = "fLdk8aATSmJXoquyNHeNsiC6Q5oLlXzM";
                    strArr10[2] = "ENde7HZSsZADB3fZdejE9kxAgCgEEhM2";
                    if (i == 0) {
                        this.A0H = Math.max(0L, j);
                        if (A0s[3].length() != 31) {
                            throw new RuntimeException();
                        }
                        String[] strArr11 = A0s;
                        strArr11[5] = "k8d1uoKGcn9oqEPcbfqEuDtWZEluvqcv";
                        strArr11[2] = "0FdbLpGzKjPPYkWO7EHSmW7ecHxpzOIE";
                        this.A0D = 1;
                    } else {
                        jA09 = this.A0H + A09(A03());
                        if (this.A0D == 1) {
                            jAbs = Math.abs(jA09 - j);
                            if (A0s[7].charAt(5) != 'v') {
                                String[] strArr12 = A0s;
                                strArr12[5] = "Mjd2F7C7kiLCVUTRblLdSlwSo04If9jH";
                                strArr12[2] = "SFdTDB39f2uDBeT9Tbwwt5W5QdPlKJfQ";
                                if (jAbs > 200000) {
                                    Log.e(strA0I, A0I(16, 33, 65) + jA09 + A0I(0, 6, 35) + j + A0I(TsExtractor.TS_STREAM_TYPE_DTS, 1, 115));
                                    this.A0D = 2;
                                }
                            } else {
                                A0s[7] = "vGS91cAAG7hMw0xriamqCYCKlpI1kVhb";
                                if (jAbs > 200000) {
                                    Log.e(strA0I, A0I(16, 33, 65) + jA09 + A0I(0, 6, 35) + j + A0I(TsExtractor.TS_STREAM_TYPE_DTS, 1, 115));
                                    this.A0D = 2;
                                }
                            }
                        }
                        i2 = this.A0D;
                        if (A0s[3].length() == 31) {
                            String[] strArr13 = A0s;
                            strArr13[6] = "1n9GuuRZsd3tbftYhBPGe0z5aHsix9eq";
                            strArr13[0] = "CrYGxTKVQxqkoEEYRaPu1U1mUEDoOHWT";
                            if (i2 == 2) {
                                this.A0H += j - jA09;
                                this.A0D = 1;
                                bj = this.A0R;
                                if (bj != null) {
                                    bj.ABe();
                                }
                            }
                        }
                    }
                    if (this.A0X) {
                        this.A0J += (long) byteBuffer.remaining();
                    } else {
                        j2 = this.A0I;
                        if (A0s[7].charAt(5) != 'v') {
                            A0s[7] = "RMIgxhGSPUjaAJeGU8ndpU4l5tEpmaGN";
                            this.A0I = j2 + ((long) this.A05);
                        }
                    }
                    this.A0T = byteBuffer;
                } else {
                    A0s[7] = "e4cnN7UP0SnjMswao4r9LHhuRWlwcAUo";
                    if (i == 0) {
                        this.A0H = Math.max(0L, j);
                        if (A0s[3].length() != 31) {
                            throw new RuntimeException();
                        }
                        String[] strArr14 = A0s;
                        strArr14[5] = "k8d1uoKGcn9oqEPcbfqEuDtWZEluvqcv";
                        strArr14[2] = "0FdbLpGzKjPPYkWO7EHSmW7ecHxpzOIE";
                        this.A0D = 1;
                    } else {
                        jA09 = this.A0H + A09(A03());
                        if (this.A0D == 1) {
                            jAbs = Math.abs(jA09 - j);
                            if (A0s[7].charAt(5) != 'v') {
                                String[] strArr15 = A0s;
                                strArr15[5] = "Mjd2F7C7kiLCVUTRblLdSlwSo04If9jH";
                                strArr15[2] = "SFdTDB39f2uDBeT9Tbwwt5W5QdPlKJfQ";
                                if (jAbs > 200000) {
                                    Log.e(strA0I, A0I(16, 33, 65) + jA09 + A0I(0, 6, 35) + j + A0I(TsExtractor.TS_STREAM_TYPE_DTS, 1, 115));
                                    this.A0D = 2;
                                }
                            } else {
                                A0s[7] = "vGS91cAAG7hMw0xriamqCYCKlpI1kVhb";
                                if (jAbs > 200000) {
                                    Log.e(strA0I, A0I(16, 33, 65) + jA09 + A0I(0, 6, 35) + j + A0I(TsExtractor.TS_STREAM_TYPE_DTS, 1, 115));
                                    this.A0D = 2;
                                }
                            }
                        }
                        i2 = this.A0D;
                        if (A0s[3].length() == 31) {
                            String[] strArr16 = A0s;
                            strArr16[6] = "1n9GuuRZsd3tbftYhBPGe0z5aHsix9eq";
                            strArr16[0] = "CrYGxTKVQxqkoEEYRaPu1U1mUEDoOHWT";
                            if (i2 == 2) {
                                this.A0H += j - jA09;
                                this.A0D = 1;
                                bj = this.A0R;
                                if (bj != null) {
                                    bj.ABe();
                                }
                            }
                        }
                    }
                    if (this.A0X) {
                        this.A0J += (long) byteBuffer.remaining();
                    } else {
                        j2 = this.A0I;
                        if (A0s[7].charAt(5) != 'v') {
                            A0s[7] = "RMIgxhGSPUjaAJeGU8ndpU4l5tEpmaGN";
                            this.A0I = j2 + ((long) this.A05);
                        }
                    }
                    this.A0T = byteBuffer;
                }
            }
            throw new RuntimeException();
        }
        if (!this.A0Z) {
            A0S(this.A0T, j);
        } else {
            A0P(j);
        }
        if (!this.A0T.hasRemaining()) {
            this.A0T = null;
            return true;
        }
        if (this.A0h.A0K(A04())) {
            Log.w(strA0I, A0I(55, 29, 17));
            reset();
            return true;
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.BL
    public final void A7p() {
        if (this.A0D == 1) {
            this.A0D = 2;
        }
    }

    @Override // com.facebook.ads.redexgen.X.BL
    public final boolean A7v() {
        return A0U() && this.A0h.A0J(A04());
    }

    @Override // com.facebook.ads.redexgen.X.BL
    public final boolean A8I(int i) {
        if (C0664Il.A0c(i)) {
            return i != 4 || C0664Il.A02 >= 21;
        }
        B1 b1 = this.A0g;
        return b1 != null && b1.A04(i);
    }

    @Override // com.facebook.ads.redexgen.X.BL
    public final boolean A8J() {
        return !A0U() || (this.A0W && !A7v());
    }

    @Override // com.facebook.ads.redexgen.X.BL
    public final void ACw() {
        this.A0Y = true;
        if (A0U()) {
            this.A0h.A0E();
            AudioTrack audioTrack = this.A0M;
            if (A0s[3].length() != 31) {
                throw new RuntimeException();
            }
            A0s[3] = "NrYH7da7InJYZ7DcifiCDIWgHy9XttZ";
            audioTrack.play();
        }
    }

    @Override // com.facebook.ads.redexgen.X.BL
    public final void ACx() throws BK {
        if (this.A0W) {
            return;
        }
        boolean zA0U = A0U();
        String[] strArr = A0s;
        if (strArr[6].charAt(18) != strArr[0].charAt(18)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0s;
        strArr2[6] = "potoNIjJr8c5PhhOHWP3V8xbrUltb98O";
        strArr2[0] = "s7h49TBBG9Upv5zOzLPi805BwVxtpEdY";
        if (zA0U && A0T()) {
            this.A0h.A0F(A04());
            this.A0M.stop();
            this.A03 = 0;
            this.A0W = true;
        }
    }

    @Override // com.facebook.ads.redexgen.X.BL
    public final void ADS() {
        reset();
        A0L();
        for (B8 b8 : this.A0o) {
            b8.reset();
            if (A0s[3].length() != 31) {
                throw new RuntimeException();
            }
            String[] strArr = A0s;
            strArr[5] = "qwdTDv5zTd3QZESqVqPfOIKdJj7Lz8kg";
            strArr[2] = "LbdTDWALSGuogzF76GUONHDiI7JL2ED4";
        }
        for (B8 b9 : this.A0n) {
            b9.reset();
        }
        this.A01 = 0;
        this.A0Y = false;
        if (A0s[7].charAt(5) != 'v') {
            A0s[3] = "7yJp0zMcRreZgWUPzTirOlbpECU1qPL";
            return;
        }
        String[] strArr2 = A0s;
        strArr2[5] = "IJdzF7l1OUCqcHSZRNfx63TpictB3CeC";
        strArr2[2] = "IidC6PogfV1YW6p29FProDWayU60rDbu";
    }

    @Override // com.facebook.ads.redexgen.X.BL
    public final void AEI(B0 b0) {
        if (this.A0Q.equals(b0)) {
            return;
        }
        this.A0Q = b0;
        if (this.A0b) {
            return;
        }
        reset();
        this.A01 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.BL
    public final void AEP(BJ bj) {
        this.A0R = bj;
    }

    @Override // com.facebook.ads.redexgen.X.BL
    public final AU AET(AU au) {
        if (A0U() && !this.A0V) {
            this.A0P = AU.A04;
            return this.A0P;
        }
        AU au2 = this.A0O;
        if (au2 == null) {
            if (!this.A0l.isEmpty()) {
                au2 = this.A0l.getLast().A02;
            } else {
                au2 = this.A0P;
            }
        }
        if (!au.equals(au2)) {
            if (A0U()) {
                this.A0O = au;
            } else {
                this.A0P = this.A0j.A3O(au);
            }
        }
        return this.A0P;
    }

    @Override // com.facebook.ads.redexgen.X.BL
    public final void pause() {
        this.A0Y = false;
        if (A0U() && this.A0h.A0I()) {
            this.A0M.pause();
        }
    }

    @Override // com.facebook.ads.redexgen.X.BL
    public final void reset() {
        if (A0U()) {
            this.A0J = 0L;
            this.A0I = 0L;
            this.A0L = 0L;
            this.A0K = 0L;
            this.A05 = 0;
            AU au = this.A0O;
            if (au != null) {
                this.A0P = au;
                this.A0O = null;
            } else if (!this.A0l.isEmpty()) {
                ArrayDeque<BW> arrayDeque = this.A0l;
                if (A0s[7].charAt(5) == 'v') {
                    throw new RuntimeException();
                }
                A0s[7] = "7Zd0LJuJ8v1AsDIGeh9Ten8e10sO09Lx";
                this.A0P = arrayDeque.getLast().A02;
            }
            this.A0l.clear();
            this.A0F = 0L;
            this.A0G = 0L;
            this.A0T = null;
            this.A0U = null;
            A0J();
            this.A0W = false;
            this.A04 = -1;
            this.A0S = null;
            this.A03 = 0;
            this.A0D = 0;
            if (this.A0h.A0H()) {
                this.A0M.pause();
            }
            AudioTrack audioTrack = this.A0M;
            this.A0M = null;
            this.A0h.A0D();
            this.A0f.close();
            new BS(this, audioTrack).start();
        }
    }

    @Override // com.facebook.ads.redexgen.X.BL
    public final void setVolume(float f) {
        if (this.A00 != f) {
            this.A00 = f;
            A0M();
        }
    }
}

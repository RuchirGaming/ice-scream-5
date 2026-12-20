package com.facebook.ads.redexgen.X;

import android.os.ConditionVariable;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.common.base.Ascii;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.NavigableSet;
import java.util.TreeSet;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class UJ implements InterfaceC0643Hq {
    public static boolean A06;
    public static byte[] A07;
    public static String[] A08 = {"eH4syubUz2tR66H4aXOA", "1d5DSBS1mhWRL66KnLBZBpyHNgki7Rvu", "v9uLJ4dIwyz0Tb4FaO07wTfk2F9lBV8v", "E1Se3PKWItYNl2w7Z0lUvGDZb88eKAvD", "3tvSVqejLSP4DWhBG1hRQ7meIfhtlUpf", "obkGL38LbEEikSiwJ4pDHOfB9GOmWii2", "dwvV", "8LO"};
    public static final HashSet<File> A09;
    public long A00;
    public boolean A01;
    public final UL A02;
    public final C0651Hy A03;
    public final File A04;
    public final HashMap<String, ArrayList<InterfaceC0642Hp>> A05;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 71);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A07 = new byte[]{106, 69, 68, 95, 67, 78, 89, Ascii.VT, 120, 66, 70, 91, 71, 78, 104, 74, 72, 67, 78, Ascii.VT, 66, 69, 88, 95, 74, 69, 72, 78, Ascii.VT, 94, 88, 78, 88, Ascii.VT, 95, 67, 78, Ascii.VT, 77, 68, 71, 79, 78, 89, 17, Ascii.VT, 82, 104, 108, 113, 109, 100, 66, 96, 98, 105, 100, 94, 100, 96, 125, 97, 104, 78, 108, 110, 101, 104, 35, 100, 99, 100, 121, 100, 108, 97, 100, 119, 104, 37, 36, 0, 39, 60, 33, 58, 61, 52, 115, 58, 61, 55, 54, 43, 115, 53, 58, 63, 54, 115, 53, 50, 58, 63, 54, 55, Ascii.FS, Ascii.RS, Ascii.FS, Ascii.ETB, Ascii.SUB, Ascii.ESC, 32, Ascii.FS, Ascii.DLE, 17, Ascii.VT, Ascii.SUB, 17, Ascii.VT, 32, Ascii.SYN, 17, Ascii.ESC, Ascii.SUB, 7, 81, Ascii.SUB, 7, Ascii.SYN};
    }

    static {
        A06();
        A09 = new HashSet<>();
    }

    public UJ(File file, UL ul) {
        this(file, ul, null, false);
    }

    public UJ(File file, UL ul, C0651Hy c0651Hy) {
        if (A0D(file)) {
            this.A04 = file;
            this.A02 = ul;
            this.A03 = c0651Hy;
            this.A05 = new HashMap<>();
            ConditionVariable conditionVariable = new ConditionVariable();
            new I3(this, A03(57, 24, 74), conditionVariable).start();
            conditionVariable.block();
            return;
        }
        throw new IllegalStateException(A03(0, 46, 108) + file);
    }

    public UJ(File file, UL ul, byte[] bArr, boolean z) {
        this(file, ul, new C0651Hy(file, bArr, z));
    }

    private UI A00(String str, long j) throws C0641Ho {
        UI uiA06;
        C0650Hx c0650HxA09 = this.A03.A09(str);
        if (c0650HxA09 == null) {
            return UI.A02(str, j);
        }
        while (true) {
            uiA06 = c0650HxA09.A06(j);
            if (!uiA06.A05 || uiA06.A03.exists()) {
                break;
            }
            A05();
        }
        return uiA06;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0643Hq
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final synchronized UI AEn(String str, long j) throws C0641Ho, InterruptedException {
        UI uiAEo;
        while (true) {
            uiAEo = AEo(str, j);
            if (uiAEo == null) {
                wait();
            }
        }
        return uiAEo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0643Hq
    /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final synchronized UI AEo(String str, long j) throws C0641Ho {
        boolean z = this.A01;
        if (A08[0].length() != 10) {
            A08[3] = "i1JHZi6uUAd1FxW2ulRZEzuIvuRnbT2M";
            I6.A04(!z);
            UI uiA00 = A00(str, j);
            if (uiA00.A05) {
                UI uiA07 = this.A03.A09(str).A07(uiA00);
                A0C(uiA00, uiA07);
                return uiA07;
            }
            C0650Hx c0650HxA0A = this.A03.A0A(str);
            if (!c0650HxA0A.A0D()) {
                c0650HxA0A.A0B(true);
                return uiA00;
            }
            return null;
        }
        throw new RuntimeException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04() {
        if (!this.A04.exists()) {
            this.A04.mkdirs();
            return;
        }
        this.A03.A0E();
        File[] fileArrListFiles = this.A04.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (!file.getName().equals(A03(106, 24, 56))) {
                UI span = file.length() > 0 ? UI.A00(file, this.A03) : null;
                if (span != null) {
                    A0A(span);
                } else {
                    file.delete();
                }
            }
        }
        this.A03.A0F();
        try {
            this.A03.A0G();
        } catch (C0641Ho e) {
            Log.e(A03(46, 11, 70), A03(81, 25, 20), e);
        }
    }

    private void A05() throws C0641Ho {
        ArrayList arrayList = new ArrayList();
        for (C0650Hx cachedContent : this.A03.A0D()) {
            for (UI ui : cachedContent.A08()) {
                if (!ui.A03.exists()) {
                    arrayList.add(ui);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            A08((C0647Hu) arrayList.get(i), false);
        }
        this.A03.A0F();
        this.A03.A0G();
    }

    private void A07(C0647Hu c0647Hu) {
        ArrayList<InterfaceC0642Hp> arrayList = this.A05.get(c0647Hu.A04);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).AC8(this, c0647Hu);
            }
        }
        this.A02.AC8(this, c0647Hu);
    }

    private void A08(C0647Hu c0647Hu, boolean z) throws C0641Ho {
        C0650Hx c0650HxA09 = this.A03.A09(c0647Hu.A04);
        if (c0650HxA09 == null || !c0650HxA09.A0E(c0647Hu)) {
            return;
        }
        this.A00 -= c0647Hu.A01;
        if (z) {
            try {
                this.A03.A0H(c0650HxA09.A03);
                this.A03.A0G();
            } finally {
                A07(c0647Hu);
            }
        }
    }

    private void A0A(UI ui) {
        this.A03.A0A(ui.A04).A09(ui);
        this.A00 += ui.A01;
        A0B(ui);
    }

    private void A0B(UI ui) {
        ArrayList<InterfaceC0642Hp> arrayList = this.A05.get(ui.A04);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).AC7(this, ui);
            }
        }
        this.A02.AC7(this, ui);
    }

    private void A0C(UI ui, C0647Hu c0647Hu) {
        ArrayList<InterfaceC0642Hp> arrayList = this.A05.get(ui.A04);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).AC9(this, ui, c0647Hu);
            }
        }
        this.A02.AC9(this, ui, c0647Hu);
    }

    public static synchronized boolean A0D(File file) {
        if (A06) {
            return true;
        }
        boolean zAdd = A09.add(file.getAbsoluteFile());
        if (A08[3].charAt(1) != '1') {
            throw new RuntimeException();
        }
        String[] strArr = A08;
        strArr[4] = "IKpjWyjLYfQpiBWntIG6MWMycmL9Fi0T";
        strArr[1] = "4yvCWPfRVkN5zdYzJ7yblhOZllwt9yTn";
        return zAdd;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0643Hq
    public final synchronized void A3N(String str, I2 i2) throws C0641Ho {
        I6.A04(!this.A01);
        this.A03.A0I(str, i2);
        this.A03.A0G();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0643Hq
    public final synchronized void A42(File file) throws C0641Ho {
        I6.A04(!this.A01);
        UI uiA00 = UI.A00(file, this.A03);
        I6.A04(uiA00 != null);
        C0650Hx c0650HxA09 = this.A03.A09(uiA00.A04);
        I6.A01(c0650HxA09);
        I6.A04(c0650HxA09.A0D());
        if (file.exists()) {
            if (file.length() == 0) {
                file.delete();
                return;
            }
            long jA00 = I1.A00(c0650HxA09.A05());
            if (jA00 != -1) {
                long j = uiA00.A02;
                long length = uiA00.A01;
                I6.A04(j + length <= jA00);
            }
            A0A(uiA00);
            this.A03.A0G();
            notifyAll();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0643Hq
    public final synchronized long A5r() {
        I6.A04(!this.A01);
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0643Hq
    public final synchronized long A5s(String str, long j, long j2) {
        C0650Hx c0650HxA09;
        I6.A04(!this.A01);
        c0650HxA09 = this.A03.A09(str);
        return c0650HxA09 != null ? c0650HxA09.A04(j, j2) : -j2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0643Hq
    @NonNull
    public final synchronized NavigableSet<C0647Hu> A5t(String str) {
        TreeSet treeSet;
        I6.A04(!this.A01);
        C0650Hx c0650HxA09 = this.A03.A09(str);
        if (c0650HxA09 == null || c0650HxA09.A0C()) {
            treeSet = new TreeSet();
        } else {
            treeSet = new TreeSet((Collection) c0650HxA09.A08());
        }
        return treeSet;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0643Hq
    public final synchronized long A64(String str) {
        return I1.A00(A65(str));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0643Hq
    public final synchronized I0 A65(String str) {
        I6.A04(!this.A01);
        return this.A03.A0B(str);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0643Hq
    public final synchronized void ADW(C0647Hu c0647Hu) {
        I6.A04(!this.A01);
        C0650Hx c0650HxA09 = this.A03.A09(c0647Hu.A04);
        I6.A01(c0650HxA09);
        I6.A04(c0650HxA09.A0D());
        c0650HxA09.A0B(false);
        this.A03.A0H(c0650HxA09.A03);
        notifyAll();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0643Hq
    public final synchronized void ADd(C0647Hu c0647Hu) throws C0641Ho {
        I6.A04(!this.A01);
        A08(c0647Hu, true);
        if (A08[0].length() == 10) {
            throw new RuntimeException();
        }
        A08[2] = "mDPrx6EC7JunlTiRZIITWuDkOY6RMx2Q";
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0643Hq
    public final synchronized void AEK(String str, long j) throws C0641Ho {
        I2 i2 = new I2();
        I1.A05(i2, j);
        A3N(str, i2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0643Hq
    public final synchronized File AEl(String str, long j, long j2) throws C0641Ho {
        C0650Hx c0650HxA09;
        I6.A04(!this.A01);
        c0650HxA09 = this.A03.A09(str);
        I6.A01(c0650HxA09);
        I6.A04(c0650HxA09.A0D());
        if (!this.A04.exists()) {
            this.A04.mkdirs();
            A05();
        }
        this.A02.ACA(this, str, j, j2);
        return UI.A04(this.A04, c0650HxA09.A02, j, System.currentTimeMillis());
    }
}

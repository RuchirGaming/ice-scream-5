package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.annotation.VisibleForTesting;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Vector;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class QZ {
    public static byte[] A0G;
    public static String[] A0H = {"4lWoymCKcFFqvR4KGqpukkAdeBkDHFLG", "4SfXhahvn2cvHTwc", "1H78NFRDPNrHyZuRtW6OfnE16", "5zR7eGXCNOES3F", "tNutlosLurIud7dAWRzPLPvdzTHVgEY0", "XrTXE7Mp98Q", "ALMz8CaD4gcY6rgjWR0f79B0Q", "oMfYSWXrIKFBNYq7bMfMNj8ewYt05Dn"};
    public static final String A0I;
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public AbstractRunnableC0722Kv A04;
    public C0852Qa A05;
    public Map<String, Integer> A06;
    public boolean A07;
    public boolean A08;
    public final int A09;
    public final int A0A;
    public final Handler A0B;
    public final View A0C;
    public final XT A0D;
    public final WeakReference<QY> A0E;
    public final boolean A0F;

    public static String A0H(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0G, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 88);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0M() {
        A0G = new byte[]{-40, -32, -35, -26, -23, Ascii.RS, -35, -35, -31, -28, 45, 55, -28, -60, Ascii.ESC, Ascii.CR, Ascii.CAN, Ascii.FF, -60, Ascii.SYN, 9, 5, Ascii.ETB, 19, Ascii.DC2, -34, -60, -79, -91, -19, -62, -89, -54, -122, -49, -39, -122, -43, -44, -122, -38, -43, -42, -122, -43, -52, -122, -38, -50, -53, -122, -78, -43, -55, -47, -39, -55, -40, -53, -53, -44, -108, -58, -28, -15, -15, -14, -9, -93, -22, -24, -9, -93, -17, -14, -26, -28, -9, -20, -14, -15, -93, -14, -15, -93, -10, -26, -11, -24, -24, -15, -79, -86, -43, -53, -39, -44, -115, -38, -122, -45, -57, -47, -53, -122, -39, -53, -44, -39, -53, -122, -38, -43, -122, -39, -53, -38, -122, -55, -50, -53, -55, -47, -122, -49, -44, -38, -53, -40, -36, -57, -46, -122, -52, -43, -40, -122, -44, -43, -44, -109, -40, -53, -42, -53, -57, -38, -122, -55, -50, -53, -55, -47, -53, -40, -108, -16, 10, Ascii.RS, Ascii.FF, Ascii.SUB, 6, Ascii.ETB, 9, -59, Ascii.SO, Ascii.CAN, -59, Ascii.DC4, 7, Ascii.CAN, Ascii.EM, Ascii.ETB, Ascii.SUB, 8, Ascii.EM, Ascii.SO, 19, Ascii.FF, -59, Ascii.ESC, Ascii.SO, 10, Ascii.FS, -45, -23, -7, 8, -5, -5, 4, -74, -1, 9, -74, 4, 5, 10, -74, -1, 4, 10, -5, 8, -9, -7, 10, -1, Ascii.FF, -5, -60, -64, -44, -47, -116, -32, -43, -49, -41, -47, -34, -116, -49, -51, -38, -38, -37, -32, -116, -50, -47, -116, -38, -47, -45, -51, -32, -43, -30, -47, Ascii.FS, 47, 43, 61, -26, -31, -19, -21, -84, -28, -33, -31, -29, -32, -19, -19, -23, -84, -33, -30, -15, -84, -25, -20, -14, -29, -16, -20, -33, -22, -84, -12, -25, -29, -11, -84, -60, -13, -22, -22, -47, -31, -16, -29, -29, -20, -65, -30, -46, -19, -19, -22, -32, -33, -16, -2, -46, -11, -25, -6, -10, 8, -79, -7, -14, 4, -79, -6, -1, 7, -6, 4, -6, -13, -3, -10, -79, -11, -6, -2, -10, -1, 4, -6, 0, -1, 4, -79, -71, 8, -50, 40, -4, Ascii.US, 17, 36, 32, 50, -37, 35, Ascii.FS, 46, -37, 41, 42, -37, 43, Ascii.FS, 45, 32, 41, 47, -23, -28, -72, -37, -51, -32, -36, -18, -105, -32, -22, -105, -27, -26, -21, -105, -35, -20, -29, -29, -16, -105, -26, -27, -105, -22, -38, -23, -36, -36, -27, -105, -33, -26, -23, -32, -15, -26, -27, -21, -40, -29, -29, -16, -91, -29, -73, -38, -52, -33, -37, -19, -106, -33, -23, -106, -28, -27, -22, -106, -20, -33, -23, -33, -40, -30, -37, -106, -36, -24, -27, -29, -106, -22, -34, -37, -106, -40, -27, -22, -22, -27, -29, -92, 4, -40, -5, -19, 0, -4, Ascii.SO, -73, 0, 10, -73, 5, 6, Ascii.VT, -73, Ascii.CR, 0, 10, 0, -7, 3, -4, -73, -3, 9, 6, 4, -73, Ascii.VT, -1, -4, -73, Ascii.VT, 6, 7, -59, 54, 10, 45, Ascii.US, 50, 46, SignedBytes.MAX_POWER_OF_TWO, -23, 50, 60, -23, 55, 62, 53, 53, -9, -17, -61, -26, -40, -21, -25, -7, -94, -21, -11, -94, -10, -15, -15, -94, -10, -12, -29, -16, -11, -14, -29, -12, -25, -16, -10, -80, 40, -4, Ascii.US, 17, 36, 32, 50, -37, 36, 46, -37, 49, 36, 46, 36, Ascii.GS, 39, 32, -23, 62, Ascii.DC2, 53, 39, 58, 54, 72, -15, 65, 50, 67, 54, 63, 69, -15, 58, 68, -15, 63, SignedBytes.MAX_POWER_OF_TWO, 69, -15, 68, 54, 69, -15, 69, SignedBytes.MAX_POWER_OF_TWO, -15, 39, Ascii.SUB, 36, Ascii.SUB, 19, Ascii.GS, Ascii.SYN, -1, SignedBytes.MAX_POWER_OF_TWO, Ascii.DC4, 55, 41, 60, 56, 74, -13, 73, 60, 70, 60, 53, 63, 56, -13, 52, 69, 56, 52, -13, 60, 70, -13, 71, 66, 66, -13, 70, SignedBytes.MAX_POWER_OF_TWO, 52, 63, 63, -13, 46, -8, 1, 5, 57, -8, -8, -13, 73, 60, 70, 60, 53, 63, 56, -1, -13, 54, 72, 69, 69, 56, 65, 71, -13, 71, 59, 69, 56, 70, 59, 66, 63, 55, -13, -8, 1, 5, 57, -8, -8, 48, Ascii.SYN, -22, Ascii.CR, -1, Ascii.DC2, Ascii.SO, 32, -55, 32, Ascii.DC2, Ascii.ETB, Ascii.CR, Ascii.CAN, 32, -55, Ascii.DC2, Ascii.FS, -55, Ascii.ETB, Ascii.CAN, Ascii.GS, -55, Ascii.FS, Ascii.SO, Ascii.GS, -55, Ascii.GS, Ascii.CAN, -55, -1, -14, -4, -14, -21, -11, -18, -41, 39, 40, 45, -39, 47, 34, Ascii.RS, 48, Ascii.SUB, Ascii.ESC, 37, Ascii.RS, 34, Ascii.DC4, Ascii.DC2, 5, 1, 19, -3, -2, 8, 1, 59, 53, 9, 5, -10, 19, 17, -19, -33, -28, -38, -27, -19};
    }

    static {
        A0M();
        A0I = QZ.class.getSimpleName();
    }

    public QZ(View view, int i, int i2, boolean z, WeakReference<QY> weakReference, XT xt) {
        this.A0B = new Handler();
        this.A01 = 0;
        this.A02 = 1000;
        this.A08 = true;
        this.A05 = new C0852Qa(C0Q.A0M);
        this.A06 = new HashMap();
        this.A03 = 0L;
        this.A00 = 0;
        this.A07 = true;
        this.A0D = xt;
        this.A0C = view;
        if (this.A0C.getId() == -1) {
            M5.A0K(this.A0C);
        }
        this.A0A = i;
        this.A0E = weakReference;
        this.A0F = z;
        if (i2 < 0) {
            if (BuildConfigApi.isDebug()) {
                Log.w(A0I, A0H(211, 29, 20));
            }
            i2 = 0;
        }
        this.A09 = i2;
    }

    public QZ(View view, int i, WeakReference<QY> weakReference, XT xt) {
        this(view, i, 0, false, weakReference, xt);
    }

    public QZ(View view, int i, boolean z, WeakReference<QY> weakReference, XT xt) {
        this(view, i, 0, z, weakReference, xt);
    }

    @VisibleForTesting
    public static float A00(View view) {
        float alpha = view.getAlpha();
        while (view.getParent() instanceof ViewGroup) {
            view = (View) view.getParent();
            float alpha2 = view.getAlpha();
            if (alpha2 < 0.0f) {
                alpha2 = 0.0f;
            }
            if (alpha2 > 1.0f) {
                alpha2 = 1.0f;
            }
            alpha *= alpha2;
        }
        return alpha;
    }

    @VisibleForTesting
    public static int A01(int viewArea, View view) {
        int width = view.getWidth() * view.getHeight();
        return (int) Math.max(viewArea, Math.ceil(width > 0 ? 100.0f / width : 100.0f));
    }

    public static /* synthetic */ int A05(QZ qz) {
        int i = qz.A00;
        qz.A00 = i + 1;
        return i;
    }

    public static int A08(Vector<Rect> vector) {
        int i;
        int size = vector.size();
        int[] iArr = new int[size * 2];
        int[] iArr2 = new int[size * 2];
        boolean[][] zArr = (boolean[][]) Array.newInstance((Class<?>) boolean.class, size * 2, size * 2);
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Rect rectElementAt = vector.elementAt(i4);
            int i5 = i2 + 1;
            iArr[i2] = rectElementAt.left;
            int i6 = i3 + 1;
            int yPos = rectElementAt.bottom;
            iArr2[i3] = yPos;
            i2 = i5 + 1;
            int yPos2 = rectElementAt.right;
            iArr[i5] = yPos2;
            i3 = i6 + 1;
            int yPos3 = rectElementAt.top;
            iArr2[i6] = yPos3;
        }
        Arrays.sort(iArr);
        Arrays.sort(iArr2);
        for (int i7 = 0; i7 < size; i7++) {
            Rect rectElementAt2 = vector.elementAt(i7);
            int xPos = rectElementAt2.left;
            int iA09 = A09(iArr, xPos);
            int xPos2 = rectElementAt2.right;
            int iA010 = A09(iArr, xPos2);
            int rightEdgeIndex = rectElementAt2.top;
            int iA011 = A09(iArr2, rightEdgeIndex);
            int i8 = rectElementAt2.bottom;
            int leftEdgeIndex = A0H[0].charAt(24);
            if (leftEdgeIndex != 101) {
                throw new RuntimeException();
            }
            A0H[5] = "OkBp9M6GoSG";
            int iA012 = A09(iArr2, i8);
            for (int i9 = iA09 + 1; i9 <= iA010; i9++) {
                for (int m = iA011 + 1; m <= iA012; m++) {
                    zArr[i9][m] = true;
                }
            }
        }
        int i10 = 0;
        for (int i11 = 0; i11 < i; i11++) {
            int i12 = 0;
            while (true) {
                int i13 = size * 2;
                String[] strArr = A0H;
                String str = strArr[3];
                String str2 = strArr[6];
                int j = str.length();
                int i14 = str2.length();
                if (j == i14) {
                    throw new RuntimeException();
                }
                A0H[5] = "8mdjYFfHzfR";
                if (i12 < i13) {
                    if (zArr[i11][i12]) {
                        int i15 = i11 - 1;
                        int i16 = iArr[i11] - iArr[i15];
                        int j2 = iArr2[i12];
                        int i17 = i12 - 1;
                        i = i16 * (j2 - iArr2[i17]);
                    } else {
                        i = 0;
                    }
                    i10 += i;
                    String[] strArr2 = A0H;
                    String str3 = strArr2[3];
                    String str4 = strArr2[6];
                    int j3 = str3.length();
                    int i18 = str4.length();
                    if (j3 != i18) {
                        A0H[5] = "Lo9ucXqSR57";
                        i12++;
                    } else {
                        String[] strArr3 = A0H;
                        strArr3[3] = "Va2huEuqJLy8G9";
                        strArr3[6] = "xLD3f1Ctst12pSyAioan4nQjy";
                        i12 += 0;
                    }
                }
            }
        }
        return i10;
    }

    public static int A09(int[] iArr, int high) {
        int mid = 0;
        int length = iArr.length;
        while (mid < length) {
            int i = ((length - mid) / 2) + mid;
            if (iArr[i] == high) {
                return i;
            }
            int i2 = iArr[i];
            String[] strArr = A0H;
            if (strArr[2].length() == strArr[7].length()) {
                throw new RuntimeException();
            }
            A0H[0] = "QqEyOv5K4c2a7TamOIPTrCyFewVDGSxi";
            if (i2 > high) {
                length = i;
            } else {
                mid = i + 1;
            }
        }
        return -1;
    }

    public static C0852Qa A0E(View view, int i, XT xt) {
        DisplayMetrics displayMetrics;
        if (view == null) {
            A0N(null, false, A0H(472, 16, 113));
            return new C0852Qa(C0Q.A08);
        }
        boolean zA1p = JD.A1p(xt);
        String strA0H = A0H(534, 37, 121);
        String strA0H2 = A0H(331, 22, 99);
        if (zA1p) {
            if (view.getParent() == null) {
                A0N(view, false, strA0H2);
                return new C0852Qa(C0Q.A0K);
            }
            if (!view.isShown()) {
                A0N(view, false, strA0H);
                return new C0852Qa(C0Q.A0N);
            }
        } else {
            if (view.getParent() == null) {
                A0N(view, false, strA0H2);
                return new C0852Qa(C0Q.A0H);
            }
            if (!view.isShown()) {
                A0N(view, false, strA0H);
                return new C0852Qa(C0Q.A0H);
            }
        }
        if (view.getWindowVisibility() != 0) {
            A0N(view, false, A0H(647, 37, 81));
            return new C0852Qa(C0Q.A0I);
        }
        if (view.getMeasuredWidth() <= 0 || view.getMeasuredHeight() <= 0) {
            A0N(view, false, A0H(295, 36, 57) + view.getMeasuredWidth() + A0H(27, 4, 45) + view.getMeasuredHeight());
            return new C0852Qa(C0Q.A0G);
        }
        if (A00(view) < 0.9f) {
            A0N(view, false, A0H(488, 27, 42));
            return new C0852Qa(C0Q.A0B);
        }
        int targetVisibleAreaSize = view.getWidth();
        int height = view.getHeight();
        if (A0H[4].charAt(15) == 'A') {
            A0H[4] = "6urEtCeD4ew6lB3ALfyGXwnH3LBfrVYN";
            int[] iArr = new int[2];
            try {
                view.getLocationOnScreen(iArr);
                Rect rect = new Rect();
                if (!view.getGlobalVisibleRect(rect)) {
                    return new C0852Qa(C0Q.A07);
                }
                int heightPixels = Build.VERSION.SDK_INT;
                if (A0H[1].length() == 16) {
                    A0H[1] = "Od97VXu84qI514kY";
                    if (heightPixels >= 17) {
                        Display display = ((WindowManager) xt.getSystemService(A0H(713, 6, 30))).getDefaultDisplay();
                        displayMetrics = new DisplayMetrics();
                        display.getRealMetrics(displayMetrics);
                    } else {
                        displayMetrics = xt.getResources().getDisplayMetrics();
                    }
                    Vector<Rect> rectVector = A0K(view);
                    int areaSize = A08(rectVector);
                    rectVector.add(rect);
                    int targetAreaSize = A08(rectVector) - areaSize;
                    int measuredHeight = view.getMeasuredHeight();
                    int areaSize2 = view.getMeasuredWidth();
                    float f = (targetAreaSize * 1.0f) / (measuredHeight * areaSize2);
                    boolean zA1g = JD.A1g(xt);
                    int heightPixels2 = A01(i, view);
                    float f2 = heightPixels2 / 100.0f;
                    if (!zA1g) {
                        int mViewabilityThreshold = iArr[0];
                        if (mViewabilityThreshold < 0 || displayMetrics.widthPixels - iArr[0] < targetVisibleAreaSize) {
                            A0N(view, false, A0H(353, 44, 31));
                            return new C0852Qa(C0Q.A0D, f);
                        }
                        int widthPixels = (int) ((((double) height) * (100.0d - ((double) heightPixels2))) / 100.0d);
                        if (rect.top - iArr[1] > widthPixels) {
                            A0N(view, false, A0H(436, 36, 63));
                            return new C0852Qa(C0Q.A0E, f);
                        }
                        if ((iArr[1] + height) - rect.bottom > widthPixels) {
                            A0N(view, false, A0H(397, 39, 30));
                            return new C0852Qa(C0Q.A0C, f);
                        }
                    } else if (f < f2) {
                        A0N(view, false, String.format(Locale.US, A0H(571, 76, 123), Float.valueOf(f), Float.valueOf(f2)));
                        return new C0852Qa(C0Q.A04, f);
                    }
                    if (!MM.A03(xt)) {
                        A0N(view, false, A0H(185, 26, 62));
                        return new C0852Qa(C0Q.A0L, f);
                    }
                    Map<String, String> mapA01 = MN.A01(xt);
                    if (M6.A04(mapA01)) {
                        A0N(view, false, A0H(156, 29, 77));
                        return new C0852Qa(C0Q.A0A, f);
                    }
                    if (JD.A1I(xt) && M6.A03(mapA01)) {
                        A0N(view, false, A0H(31, 31, 14));
                        return new C0852Qa(C0Q.A05, f, mapA01);
                    }
                    A0N(view, true, A0H(515, 19, 99));
                    return new C0852Qa(C0Q.A0J, f, mapA01);
                }
            } catch (NullPointerException unused) {
                A0N(view, false, A0H(62, 30, 43));
                return new C0852Qa(C0Q.A0G);
            }
        }
        throw new RuntimeException();
    }

    public static Vector<Rect> A0K(View view) {
        Vector<Rect> vector = new Vector<>();
        if (!(view.getParent() instanceof ViewGroup)) {
            return vector;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        int childIndex = viewGroup.indexOfChild(view);
        for (int i = childIndex + 1; i < i; i++) {
            View childAt = viewGroup.getChildAt(i);
            boolean z = !(childAt instanceof PM);
            boolean z2 = ((childAt instanceof S4) && C0853Qb.A00(childAt)) ? false : true;
            if (z && z2) {
                vector.addAll(A0L(childAt));
            }
        }
        vector.addAll(A0K(viewGroup));
        return vector;
    }

    public static Vector<Rect> A0L(View view) {
        Vector<Rect> vector = new Vector<>();
        if (!view.isShown() || (Build.VERSION.SDK_INT >= 11 && view.getAlpha() <= 0.0f)) {
            return vector;
        }
        int i = (view.getClass().getName().equals(A0H(245, 50, 38)) && view.getBackground() != null && (view.getBackground() instanceof GradientDrawable)) ? 1 : 0;
        if ((view instanceof ViewGroup) && (C0853Qb.A00(view) || i != 0)) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                vector.addAll(A0L(viewGroup.getChildAt(i2)));
            }
            return vector;
        }
        Rect rect = new Rect();
        if (view.getGlobalVisibleRect(rect)) {
            vector.add(rect);
        }
        return vector;
    }

    public static void A0N(View view, boolean z, String str) {
        if (BuildConfigApi.isDebug()) {
            StringBuilder sb = new StringBuilder();
            sb.append(A0H(PsExtractor.VIDEO_STREAM_MASK, 5, 110));
            sb.append(view);
            sb.append(A0H(9, 4, 108));
            sb.append(z ? A0H(698, 8, 68) : A0H(684, 12, 97));
            sb.append(A0H(13, 14, 76));
            sb.append(str);
            sb.toString();
        }
    }

    public final synchronized String A0R() {
        String str;
        str = C0Q.valuesCustom()[this.A05.A01()].toString() + String.format(Locale.US, A0H(0, 9, 96), Float.valueOf(this.A05.A00() * 100.0f));
        String[] strArr = A0H;
        if (strArr[2].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0H;
        strArr2[3] = "JOA7A9ZNQCl2Un";
        strArr2[6] = "QxqmxS0D1VLzWHVOZgw4LxCbp";
        return str;
    }

    public final synchronized Map<String, String> A0S() {
        HashMap map;
        map = new HashMap();
        map.put(A0H(708, 3, 59), String.valueOf(this.A05.A01()));
        map.put(A0H(706, 2, 109), String.valueOf(this.A05.A00()));
        map.put(A0H(696, 2, 84), new JSONObject(this.A06).toString());
        map.put(A0H(711, 2, 69), C0749Ly.A05(this.A03));
        map.putAll(this.A05.A03());
        return map;
    }

    public final synchronized void A0T() {
        this.A05 = new C0852Qa(C0Q.A0M);
    }

    public final synchronized void A0U() {
        if (this.A04 != null) {
            A0V();
        }
        if (this.A07) {
            this.A0D.A0D().A34();
        }
        this.A04 = new C4L(this, this.A0D);
        this.A0B.postDelayed(this.A04, this.A01);
        this.A08 = false;
        this.A00 = 0;
        this.A05 = new C0852Qa(C0Q.A0M);
        this.A06 = new HashMap();
    }

    public final synchronized void A0V() {
        if (this.A07) {
            this.A0D.A0D().A35();
        }
        this.A0B.removeCallbacks(this.A04);
        this.A04 = null;
        this.A08 = true;
        this.A00 = 0;
    }

    public final void A0W(int i) {
        this.A01 = i;
    }

    public final void A0X(int i) {
        if (BuildConfigApi.isDebug() && !this.A0F) {
            Log.w(A0I, A0H(92, 64, 14));
        }
        this.A02 = i;
    }

    public final void A0Y(boolean z) {
        this.A07 = z;
    }

    public final synchronized boolean A0Z() {
        return this.A08;
    }
}

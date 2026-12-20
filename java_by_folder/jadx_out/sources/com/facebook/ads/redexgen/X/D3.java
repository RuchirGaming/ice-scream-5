package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.facebook.ads.internal.exoplayer2.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.metadata.id3.ApicFrame;
import com.facebook.ads.internal.exoplayer2.metadata.id3.CommentFrame;
import com.facebook.ads.internal.exoplayer2.metadata.id3.Id3Frame;
import com.facebook.ads.internal.exoplayer2.metadata.id3.InternalFrame;
import com.facebook.ads.internal.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class D3 {
    public static byte[] A00;
    public static String[] A01 = {"JLqiHSvdfqtEv8b1RfsccUDTgBsY5P7e", "pNltYe0DhFIpitgSIEi0zi0z7LgjRjg3", "QIjIEwCvhgb560p1OMiECGtkVXCQy3er", "KHs9hye8jiwr48prwbb7IMXWCnSDCWiY", "yyBpVHi0j1NoAOinFQPWg7opFcoOFj1Z", "zrgyUuiGmn5ero9isYCfajoNViVl9QPH", "whRWIRw337nw8NXc5gXNsvGgchD", "lhywLkOHL1xCVlOZTw9pXaD5EeZGan4i"};
    public static final int A02;
    public static final int A03;
    public static final int A04;
    public static final int A05;
    public static final int A06;
    public static final int A07;
    public static final int A08;
    public static final int A09;
    public static final int A0A;
    public static final int A0B;
    public static final int A0C;
    public static final int A0D;
    public static final int A0E;
    public static final int A0F;
    public static final int A0G;
    public static final int A0H;
    public static final int A0I;
    public static final int A0J;
    public static final int A0K;
    public static final int A0L;
    public static final int A0M;
    public static final int A0N;
    public static final int A0O;
    public static final int A0P;
    public static final int A0Q;
    public static final int A0R;
    public static final int A0S;
    public static final int A0T;
    public static final int A0U;
    public static final String[] A0V;

    public static String A09(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 121);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A00 = new byte[]{-34, -34, -34, -34, -21, -30, -63, 4, 2, 17, 6, Ascii.CR, Ascii.CR, 2, 44, 61, 63, -55, -21, -15, -20, 6, 40, 46, 41, -27, Ascii.SI, 38, 63, 63, Ascii.SO, 48, 54, 49, -19, Ascii.GS, 66, 59, 56, 37, 71, 83, 89, 87, 88, 77, 71, 19, 62, 70, 55, 68, SignedBytes.MAX_POWER_OF_TWO, 36, 65, 53, 61, -55, -12, -4, -19, -6, -10, -23, -4, -15, -2, -19, 2, 46, 35, 42, 38, 47, 53, Ascii.EM, 70, 65, 69, 61, -9, 44, Ascii.ETB, 36, 42, Ascii.GS, Ascii.ETB, 40, Ascii.SUB, Ascii.ESC, -54, -23, -12, -12, -23, -20, -12, 19, 37, 37, 33, 68, SignedBytes.MAX_POWER_OF_TWO, 83, -9, Ascii.SUB, Ascii.ETB, 36, Ascii.ETB, -4, 35, 33, -38, -4, Ascii.ESC, 40, Ascii.RS, -15, Ascii.ESC, Ascii.DLE, Ascii.DC2, Ascii.SUB, -49, -4, Ascii.DC4, 35, Ascii.DLE, Ascii.ESC, -19, Ascii.ETB, 32, Ascii.DLE, Ascii.DC2, Ascii.GS, Ascii.FF, Ascii.RS, Ascii.RS, 56, 98, 107, 91, 105, 39, 84, 84, 89, 94, 5, 39, 70, 88, 88, -60, -12, -21, -10, -46, -15, -14, -25, 5, 6, 5, Ascii.SYN, 9, Ascii.CAN, -33, 1, 8, Ascii.DLE, 5, -1, 44, 81, 74, 86, 75, 78, 91, 9, 54, 94, 92, 82, 76, -35, 2, -5, 8, Ascii.CR, 9, 8, Ascii.NAK, 58, 65, 68, 71, 69, 56, 93, 103, 94, 104, 105, 94, 86, 99, Ascii.NAK, 60, 86, 99, 92, 104, 105, 86, Ascii.NAK, 71, 86, 101, Ascii.SI, 52, 62, 53, 63, SignedBytes.MAX_POWER_OF_TWO, 53, 45, 58, -20, Ascii.RS, 45, 60, -51, -14, -4, -13, -3, -2, -13, -21, -8, -86, -36, -7, -19, -11, Ascii.EM, 66, 55, 73, 73, 63, 57, -10, 40, 69, 57, 65, Ascii.ETB, SignedBytes.MAX_POWER_OF_TWO, 53, 71, 71, 61, 55, 53, SignedBytes.MAX_POWER_OF_TWO, 52, 93, 102, 83, 43, 84, 93, 74, Ascii.NAK, 48, 87, 93, 91, 77, -60, -16, -18, -26, -27, -6, -52, -8, -9, -3, -18, -10, -7, -8, -5, -22, -5, 2, -87, -52, -15, -5, -14, -4, -3, -14, -22, -9, 38, 82, 88, 81, 87, 85, 92, 42, 89, 86, 90, 90, 86, 93, 76, 89, 53, 103, 94, 102, 9, 38, 51, 40, 42, Ascii.VT, 40, 53, 42, 44, -25, Ascii.SI, 40, 51, 51, -52, -23, -6, -13, -1, -23, -2, -19, -29, 4, 0, 19, 7, -65, -20, 4, 19, 0, Ascii.VT, -20, 17, Ascii.ESC, Ascii.VT, Ascii.ETB, 1, 47, 34, Ascii.RS, 42, 0, 46, 49, 41, -36, -30, -36, -2, Ascii.GS, 47, 47, -41, 5, 8, 0, -77, -26, 2, -1, 2, 34, 83, 67, 82, -9, 19, 37, 43, -46, -2, Ascii.ESC, 37, 38, Ascii.ETB, 32, Ascii.ESC, 32, Ascii.EM, -38, 1, -6, -8, 9, 7, 4, 3, -2, -8, -40, 7, -5, 1, -4, -10, 0, 48, 45, 42, -24, 3, 42, 48, 46, 32, Ascii.SUB, 74, 71, 68, 2, 41, 58, 56, 61, 67, 68, 5, 53, 50, 47, 36, 33, 46, 35, 37, -45, -18, -10, -7, -14, -15, -83, 1, -4, -83, -3, -18, -1, 0, -14, -83, -16, -4, -6, -6, -14, -5, 1, -83, -18, 1, 1, -1, -10, -17, 2, 1, -14, -57, -83, 41, 68, 76, 79, 72, 71, 3, 87, 82, 3, 83, 68, 85, 86, 72, 3, 70, 82, 89, 72, 85, 3, 68, 85, 87, 3, 68, 87, 87, 85, 76, 69, 88, 87, 72, -16, Ascii.VT, 19, Ascii.SYN, Ascii.SI, Ascii.SO, -54, Ascii.RS, Ascii.EM, -54, Ascii.SUB, Ascii.VT, Ascii.FS, Ascii.GS, Ascii.SI, -54, 19, Ascii.CAN, Ascii.SO, Ascii.SI, 34, -39, Ascii.CR, Ascii.EM, Ascii.US, Ascii.CAN, Ascii.RS, -54, Ascii.VT, Ascii.RS, Ascii.RS, Ascii.FS, 19, Ascii.FF, Ascii.US, Ascii.RS, Ascii.SI, -28, -54, 32, 59, 67, 70, 63, 62, -6, 78, 73, -6, 74, 59, 76, 77, 63, -6, 77, 78, 59, 72, 62, 59, 76, 62, -6, 65, 63, 72, 76, 63, -6, 61, 73, 62, 63, 50, 77, 85, 88, 81, 80, Ascii.FF, 96, 91, Ascii.FF, 92, 77, 94, 95, 81, Ascii.FF, 96, 81, 100, 96, Ascii.FF, 77, 96, 96, 94, 85, 78, 97, 96, 81, 38, Ascii.FF, 6, 33, 41, 44, 37, 36, -32, 52, 47, -32, 48, 33, 50, 51, 37, -32, 53, 41, 46, 52, -8, -32, 33, 52, 52, 50, 41, 34, 53, 52, 37, -32, 54, 33, 44, 53, 37, 19, 46, 54, 57, 50, 49, -19, 65, 60, -19, 61, 46, 63, SignedBytes.MAX_POWER_OF_TWO, 50, -19, 66, 54, 59, 65, 5, -19, 46, 65, 65, 63, 54, 47, 66, 65, 50, 7, -19, -64, -37, -19, -18, -102, -64, -17, -19, -29, -23, -24, -38, 3, 0, -1, Ascii.CAN, 65, 62, 61, -1, 36, 65, 53, 61, -33, 8, 5, 4, 5, 8, Ascii.VT, -2, -28, Ascii.DLE, 3, 3, 17, Ascii.DC2, Ascii.ETB, 10, 3, 41, 88, 81, 78, Ascii.ESC, 74, 72, 62, 68, 67, 49, 75, 87, 79, Ascii.SYN, 48, 61, 54, 66, 67, 48, -6, 34, Ascii.DC4, -27, Ascii.CR, 17, Ascii.SO, 3, 10, -35, 5, 10, -2, -1, -7, Ascii.FS, 68, 73, 61, 62, 56, -11, 39, 68, 56, SignedBytes.MAX_POWER_OF_TWO, -63, -20, -17, -24, -31, -33, 63, 88, 105, 91, Ascii.ETB, 73, 102, 90, 98, Ascii.ESC, 52, 69, 55, 54, 66, 69, 56, 41, 70, 66, 87, 90, 1, 46, 70, 85, 66, 77, 63, 96, 103, 36, 63, 102, 103, -49, -10, -4, -6, -20, -19, Ascii.SUB, Ascii.DC2, Ascii.DC4, Ascii.SUB, Ascii.ETB, Ascii.EM, 36, 37, Ascii.RS, Ascii.NAK, 35, 17, Ascii.DC4, 38, Ascii.EM, 35, Ascii.US, 34, 41, Ascii.RS, 41, 42, 35, Ascii.SUB, 40, Ascii.FS, Ascii.SYN, 37, 33, Ascii.SUB, 40, 40, -6, Ascii.US, Ascii.NAK, Ascii.SUB, Ascii.SYN, Ascii.US, 68, 58, 75, 73, 74, 72, 63, 55, 66, Ascii.SUB, 63, 68, 69, 67, 70, 62, 54, 63, 69, 50, 61, -55, -18, -13, -12, -14, -11, -19, -27, -18, -12, -31, -20, -96, -48, -17, -16, 35, 72, 77, 78, 76, 79, 71, 63, 72, 78, 59, 70, -6, 44, 73, 61, 69, Ascii.FS, 51, 76, 76, 63, 86, 111, 111, 32, 59, 106, 99, 96, 59, 97, 96, 97, -16, Ascii.ESC, Ascii.DC4, Ascii.CR, Ascii.DC2, Ascii.VT, 37, 58, 77, 66, 71, -9, Ascii.SUB, -40, -15, Ascii.DC4, -23, 1, 0, 5, Ascii.DLE, -3, Ascii.DLE, 5, Ascii.DC2, 1, -14, 10, Ascii.ETB, 10, 19, Ascii.FF, Ascii.SUB, 10, -55, -31, -16, -35, -32, -35, -16, -35, -47, -16, -27, -24, 63, 87, 102, 83, 94, -32, 8, 
        6, -4, -10, -12, -1, 8, Ascii.ESC, 46, 35, 41, 40, Ascii.ESC, 38, -38, 0, 41, 38, 37, 41, 60, 79, 68, 81, SignedBytes.MAX_POWER_OF_TWO, -5, Ascii.FS, 72, SignedBytes.MAX_POWER_OF_TWO, 77, 68, 62, 60, 73, -6, 17, 19, 17, Ascii.RS, Ascii.FS, 33, Ascii.SUB, Ascii.ETB, Ascii.DLE, 39, 57, -30, 3, 41, 39, 3, Ascii.SUB, 44, -43, Ascii.FF, Ascii.SYN, 43, Ascii.SUB, SignedBytes.MAX_POWER_OF_TWO, 97, 91, 101, 87, -37, -8, -16, -11, -15, -1, 49, 82, 71, 84, 67, Ascii.CR, 50, 38, 35, 48, Ascii.DC4, 51, 48, 47, 37, Ascii.GS, 60, 57, SignedBytes.MAX_POWER_OF_TWO, 56, -19, Ascii.GS, 66, 59, 56, -45, -14, -13, -25, 6, 7, -60, -35, 6, 3, 2, Ascii.GS, 60, 61, -4, 19, 66, 59, 56, Ascii.DC2, 49, 52, 48, -30, 9, 52, 49, 49, 56, 39, -22, 9, 17, -1, Ascii.FF, -70, -36, -5, 6, 6, -5, -2, Ascii.DC4, 54, 37, 50, 47, 55, 47, 81, 72, 76, 84, 82, -46, -12, -15, -23, -12, -25, -11, -11, -21, -8, -25, -94, -44, -15, -27, -19, 36, 71, 77, 55, 60, 53, 56, 57, SignedBytes.MAX_POWER_OF_TWO, 61, 55, -54, -19, -13, -35, -30, -33, -34, -33, -26, -29, -35, -102, -52, -23, -35, -27, -27, 10, 3, 0, -15, Ascii.SYN, Ascii.SI, Ascii.FF, -63, -13, Ascii.DLE, 4, Ascii.FF, -10, -54, -26, 55, 70, 85, 39, 54, 75, 58, -17, 2, 4, 4, -2, 2, 6, Ascii.EM, 40, 38, 35, 66, 85, 102, 89, 102, 81, 92, Ascii.ESC, 49, 66, 61, 49, 54, 50, 44, -23, Ascii.FS, 56, 62, 53, 32, 61, 49, 57, 54, 83, 71, 79, 4, 10, 4, 54, 83, 80, 80, 62, 76, 87, 94, 76, -23, -9, 3, -8, -9, 66, 80, 99, 88, 97, 84, -35, -14, -7, 1, -2, -1, -8, -17, -3, Ascii.SUB, 50, 40, -49, -25, -27, -20, -20, -31, -32, -100, -15, -22, -25, -22, -21, -13, -22, -100, -23, -31, -16, -35, -32, -35, -16, -35, -100, -31, -22, -16, -18, -11, -74, -100, 4, Ascii.GS, 32, 40, -47, -5, Ascii.DC2, Ascii.RS, 34, 59, 62, 70, -17, 33, 62, 50, 58, 61, 89, 88, 75, 94, 75, Ascii.ESC, 55, 61, 52, Ascii.SUB, 54, 60, 53, 43, -25, 10, 51, 48, 55, 10, 38, 44, 37, Ascii.ESC, 43, 41, Ascii.CAN, Ascii.SUB, 34, -25, 3, 9, 8, -4, -7, 6, 2, -76, -26, 3, -9, -1, -33, -4, -19, -17, -15, 36, 65, 54, 54, 52, 57, -29, 7, -7, -2, -9, 60, 98, 86, 89, 81, 88, 87, 82, 76, 9, 59, 88, 76, 84, Ascii.DC2, 56, 44, 47, 39, 46, 45, 56, -41, -3, -14, -8, -20, -12, -13, -12, 0, -19, -8, -18, -36, -54, -40, -43, 33, Ascii.DLE, Ascii.SUB, Ascii.GS, 54, 37, 49, 47, 70, 53, 65, SignedBytes.MAX_POWER_OF_TWO, 39, Ascii.ETB, 37, Ascii.SYN, 6, -5, 6, -29, Ascii.DLE, 5, Ascii.DLE, -18, -14, -18, -29, -49, 5, 1, -10, -29, 69, 65, SignedBytes.MAX_POWER_OF_TWO, 68, -44, -46, -61, -53, -45, -46, -50, -79, -37, -38, -42, -56, 51, 50, 46, 34, 70, 69, 65, 66, -34, -35, -39, -34, -4, -5, -5, -19, Ascii.DC2, Ascii.DC4, 17, 6, Ascii.CR, Ascii.NAK, Ascii.ESC, Ascii.GS, Ascii.SUB, Ascii.SI, Ascii.SYN, Ascii.RS, Ascii.SUB, Ascii.SYN, Ascii.EM, Ascii.ESC, -40, -27, -14, -21, -13, 36, 53, 51, 56, 62, 63, 17, 34, 32, 37, 43, 44, -22, 6, 43, 33, 50, 48, 49, 47, 38, Ascii.RS, 41, -2, Ascii.SI, Ascii.FS, Ascii.FS, Ascii.EM, Ascii.FS, 62, 82, 92, 75, 93, 82, 10, 55, 79, 94, 75, 86, 67, 94, 95, Ascii.SI, 35, Ascii.US, -17, Ascii.CR, -4, 4, 7, 0, Ascii.CR, 36, 66, 49, 62, 51, 53, Ascii.ESC, 57, 48, 41, 40, 51, 39, 69, 60, 67, 0, Ascii.ESC, 66, 67, -23, -25, -32, -24, 75, 100, 104, 91, 89, 101, 93, 100, 95, 112, 91, 90, Ascii.SYN, 89, 101, 108, 91, 104, Ascii.SYN, 87, 104, 106, Ascii.SYN, 92, 98, 87, 93, 105, 48, Ascii.SYN, 76, 101, 89, 87, 98, -14, -46, -29, -27, 68, 79, 69, Ascii.GS, 39, 46, 0, Ascii.FF, 10, 55, 67, 74, 70, -36, -23, -30, -27, 58, 55, 79, -32, -27, -17, -25, 17, Ascii.SI, Ascii.CAN, 72, 79, 83, 70, -11, 0, -2, 19, Ascii.ETB, Ascii.VT, 17, Ascii.SI, -39, Ascii.DC4, Ascii.SUB, Ascii.SI, 17, 62, 66, 54, 60, 58, 4, 69, 67, 60, 76, 89, 82, 7, -6, 6, Ascii.US, Ascii.SYN, Ascii.DLE, Ascii.US, 32, 34, Ascii.FS, Ascii.NAK, 46, 42, Ascii.FS, Ascii.FS, 67, 63, 49, 60, -4, -8, -22, -5, 83, 79, 67, 79, 86, 82, 81, 80, Ascii.FF, 8, Ascii.FF, 7, 60, 53, 56, 55, 85, 80, 80, 32, Ascii.RS, Ascii.ETB, Ascii.CR, Ascii.VT, 4, 7, 74, 76, 73, 62, -15, -22, -32, 57, 52, 54};
    }

    static {
        A0A();
        A0A = C0664Il.A08(A09(1691, 3, 32));
        A0B = C0664Il.A08(A09(1733, 3, 51));
        A04 = C0664Il.A08(A09(1638, 3, 65));
        A0C = C0664Il.A08(A09(1652, 3, 93));
        A03 = C0664Il.A08(A09(14, 3, 114));
        A07 = C0664Il.A08(A09(1730, 3, 104));
        A02 = C0664Il.A08(A09(1635, 3, 106));
        A05 = C0664Il.A08(A09(1641, 3, 36));
        A06 = C0664Il.A08(A09(1747, 3, 73));
        A09 = C0664Il.A08(A09(1688, 3, 103));
        A08 = C0664Il.A08(A09(1659, 3, 49));
        A0F = C0664Il.A08(A09(1644, 4, 91));
        A0I = C0664Il.A08(A09(1662, 4, 104));
        A0J = C0664Il.A08(A09(1666, 3, 21));
        A0G = C0664Il.A08(A09(1655, 4, 3));
        A0S = C0664Il.A08(A09(1736, 4, 32));
        A0R = C0664Il.A08(A09(1726, 4, 79));
        A0E = C0664Il.A08(A09(1648, 4, 0));
        A0D = C0664Il.A08(A09(1631, 4, 24));
        A0Q = C0664Il.A08(A09(1718, 4, 106));
        A0M = C0664Il.A08(A09(1706, 4, 87));
        A0O = C0664Il.A08(A09(1710, 4, 16));
        A0N = C0664Il.A08(A09(1702, 4, 66));
        A0P = C0664Il.A08(A09(1714, 4, 103));
        A0L = C0664Il.A08(A09(1698, 4, 53));
        A0H = C0664Il.A08(A09(1694, 4, 54));
        A0U = C0664Il.A08(A09(1722, 4, 32));
        A0T = C0664Il.A08(A09(1740, 4, 93));
        A0K = C0664Il.A08(A09(0, 4, 56));
        A0V = new String[]{A09(137, 5, 125), A09(246, 12, 93), A09(309, 7, 106), A09(329, 5, 76), A09(363, 5, 47), A09(744, 4, 106), A09(791, 6, 1), A09(825, 7, 126), A09(930, 4, 89), A09(993, 5, 121), A09(1042, 7, 73), A09(1062, 6, 19), A09(1073, 5, 69), A09(1093, 3, 10), A09(IronSourceConstants.RV_INSTANCE_CLOSED, 3, 43), A09(IronSourceConstants.RV_INSTANCE_VISIBLE, 3, 108), A09(IronSourceConstants.RV_INSTANCE_LOAD_NO_FILL, 6, 36), A09(1244, 4, 85), A09(1518, 6, 87), A09(875, 10, 93), A09(57, 11, 15), A09(1284, 3, 78), A09(352, 11, 38), A09(1135, 6, 75), A09(1356, 10, 62), A09(437, 11, 92), A09(68, 7, 72), A09(1584, 8, 90), A09(1626, 5, 125), A09(934, 9, 124), A09(748, 6, 92), A09(1572, 6, 87), A09(258, 9, 91), A09(885, 12, 88), A09(17, 4, 15), A09(832, 5, 14), A09(754, 4, 113), A09(1346, 10, 78), A09(768, 6, 37), A09(IronSourceError.ERROR_RV_EXPIRED_ADS, 5, 121), A09(47, 10, 89), A09(96, 4, 57), A09(1342, 4, 79), A09(1190, 4, 28), A09(1379, 5, 19), A09(963, 10, 35), A09(897, 16, 7), A09(913, 17, 97), A09(421, 6, 26), A09(774, 6, 29), A09(344, 8, 15), A09(1524, 17, 68), A09(411, 10, 28), A09(1096, 8, 30), A09(448, 9, 71), A09(368, 5, 68), A09(1366, 13, 27), A09(281, 6, 8), A09(325, 4, 121), A09(758, 7, 86), A09(1559, 6, 118), A09(219, 13, 83), A09(1104, 8, 84), A09(947, 6, 45), A09(1018, 15, 98), A09(159, 7, 43), A09(1049, 8, 60), A09(1163, 11, 91), A09(IronSourceConstants.RV_INSTANCE_SHOW_CHANCE, 4, 92), A09(1275, 9, 17), A09(1565, 7, 34), A09(958, 5, 50), A09(1578, 6, 78), A09(30, 9, 84), A09(21, 9, 76), A09(1078, 5, 75), A09(1219, 5, 59), A09(998, 7, 26), A09(1248, 11, 107), A09(797, 9, 126), A09(714, 4, 27), A09(718, 9, 89), A09(1005, 13, 65), A09(1390, 5, 23), A09(703, 11, 1), A09(104, 5, 60), A09(953, 5, 96), A09(1224, 7, 119), A09(166, 6, 35), A09(128, 9, 50), A09(80, 10, 61), A09(780, 11, 92), A09(1147, 16, 9), A09(1174, 16, 1), A09(1395, 14, 112), A09(1327, 9, 86), A09(109, 8, 65), A09(PsExtractor.AUDIO_STREAM, 6, 89), A09(397, 14, 57), A09(39, 8, 107), A09(837, 6, 44), A09(1384, 6, 88), A09(185, 7, 33), A09(1068, 5, 105), A09(TsExtractor.TS_STREAM_TYPE_AC4, 13, 112), A09(1336, 6, 113), A09(1409, 8, 70), A09(142, 10, 108), A09(1141, 6, 102), A09(IronSourceConstants.RV_CALLBACK_AVAILABILITY_FALSE, 11, 73), A09(1269, 6, 118), A09(1319, 8, 56), A09(267, 4, 120), A09(1513, 5, 11), A09(1264, 5, 29), A09(727, 8, 32), A09(90, 6, 15), A09(1123, 12, 33), A09(1231, 13, 80), A09(735, 9, 37), A09(393, 4, 101), A09(1194, 9, 40), A09(384, 9, 26), A09(5, 9, 40), A09(427, 10, 66), A09(334, 10, 78), A09(765, 3, 58), A09(373, 11, 67), A09(271, 10, 111), A09(806, 8, 90), A09(1541, 6, 49), A09(870, 5, 56), A09(152, 7, 9), A09(1033, 9, 51), A09(1083, 10, 84), A09(100, 4, 102), A09(198, 21, 124), A09(814, 11, 104), A09(117, 11, 54), A09(316, 9, 110), A09(287, 22, 16), A09(232, 14, 17), A09(973, 8, 44), A09(1259, 5, 114), A09(1547, 12, 113), A09(75, 5, 95), A09(943, 4, 120), A09(1417, 8, 11)};
    }

    public static int A00(IV iv) {
        iv.A0Z(4);
        if (iv.A08() == AbstractC0517Cq.A0F) {
            iv.A0Z(8);
            return iv.A0E();
        }
        String strA09 = A09(981, 12, 3);
        if (A01[6].length() == 26) {
            throw new RuntimeException();
        }
        A01[0] = "zJt8I7rR02Kn6vpROaQj5meT4erjWbfO";
        Log.w(strA09, A09(633, 37, 71));
        return -1;
    }

    public static Metadata.Entry A01(IV iv) {
        int typeTopByte = iv.A08() + iv.A06();
        int shortType = iv.A08();
        int endPosition = shortType >> 24;
        int i = endPosition & 255;
        try {
            if (i == 169 || i == 65533) {
                int i2 = 16777215 & shortType;
                int endPosition2 = A04;
                if (i2 == endPosition2) {
                    CommentFrame commentFrameA03 = A03(shortType, iv);
                    iv.A0Y(typeTopByte);
                    return commentFrameA03;
                }
                int endPosition3 = A0A;
                if (i2 != endPosition3) {
                    int endPosition4 = A0B;
                    if (i2 != endPosition4) {
                        int endPosition5 = A05;
                        if (i2 != endPosition5) {
                            int endPosition6 = A06;
                            if (i2 != endPosition6) {
                                int endPosition7 = A0C;
                                if (i2 == endPosition7) {
                                    TextInformationFrame textInformationFrameA07 = A07(shortType, A09(1445, 4, 90), iv);
                                    iv.A0Y(typeTopByte);
                                    return textInformationFrameA07;
                                }
                                int endPosition8 = A03;
                                if (i2 == endPosition8) {
                                    TextInformationFrame textInformationFrameA08 = A07(shortType, A09(1457, 4, 37), iv);
                                    iv.A0Y(typeTopByte);
                                    return textInformationFrameA08;
                                }
                                int endPosition9 = A07;
                                if (i2 == endPosition9) {
                                    TextInformationFrame textInformationFrameA09 = A07(shortType, A09(1493, 4, 47), iv);
                                    iv.A0Y(typeTopByte);
                                    return textInformationFrameA09;
                                }
                                int endPosition10 = A02;
                                if (i2 == endPosition10) {
                                    TextInformationFrame textInformationFrameA010 = A07(shortType, A09(1425, 4, 51), iv);
                                    iv.A0Y(typeTopByte);
                                    return textInformationFrameA010;
                                }
                                int endPosition11 = A09;
                                if (i2 == endPosition11) {
                                    TextInformationFrame textInformationFrameA011 = A07(shortType, A09(1592, 4, 27), iv);
                                    iv.A0Y(typeTopByte);
                                    return textInformationFrameA011;
                                }
                                int endPosition12 = A08;
                                if (i2 == endPosition12) {
                                    TextInformationFrame textInformationFrameA012 = A07(shortType, A09(1441, 4, 121), iv);
                                    iv.A0Y(typeTopByte);
                                    return textInformationFrameA012;
                                }
                                int endPosition13 = A0J;
                                if (i2 == endPosition13) {
                                    TextInformationFrame textInformationFrameA013 = A07(shortType, A09(1449, 4, 57), iv);
                                    iv.A0Y(typeTopByte);
                                    return textInformationFrameA013;
                                }
                            }
                        }
                        TextInformationFrame textInformationFrameA014 = A07(shortType, A09(1437, 4, 105), iv);
                        iv.A0Y(typeTopByte);
                        return textInformationFrameA014;
                    }
                }
                TextInformationFrame textInformationFrameA015 = A07(shortType, A09(1453, 4, 67), iv);
                iv.A0Y(typeTopByte);
                if (A01[3].charAt(3) == 'b') {
                    throw new RuntimeException();
                }
                String[] strArr = A01;
                strArr[1] = "m64NDxCBzKuFnKNjsIhM21uECfiUbJhp";
                strArr[7] = "y6MDsMTaC9YXXx5pm8FE8i9XXAEPqQCa";
                return textInformationFrameA015;
            }
            int endPosition14 = A0I;
            if (shortType == endPosition14) {
                TextInformationFrame textInformationFrameA016 = A08(iv);
                iv.A0Y(typeTopByte);
                String[] strArr2 = A01;
                String str = strArr2[1];
                String str2 = strArr2[7];
                int iCharAt = str.charAt(22);
                int endPosition15 = str2.charAt(22);
                if (iCharAt == endPosition15) {
                    return textInformationFrameA016;
                }
                A01[6] = "5DD6LJdERswd3j4tZle3lKcXT3C";
                return textInformationFrameA016;
            }
            int endPosition16 = A0G;
            if (shortType == endPosition16) {
                TextInformationFrame textInformationFrameA06 = A06(shortType, A09(1465, 4, 120), iv);
                iv.A0Y(typeTopByte);
                return textInformationFrameA06;
            }
            int endPosition17 = A0S;
            if (shortType == endPosition17) {
                TextInformationFrame textInformationFrameA017 = A06(shortType, A09(1469, 4, 7), iv);
                iv.A0Y(typeTopByte);
                return textInformationFrameA017;
            }
            int endPosition18 = A0R;
            if (shortType == endPosition18) {
                Id3Frame id3FrameA04 = A04(shortType, A09(1429, 4, 15), iv, true, false);
                iv.A0Y(typeTopByte);
                return id3FrameA04;
            }
            int endPosition19 = A0E;
            if (shortType == endPosition19) {
                Id3Frame id3FrameA05 = A04(shortType, A09(1433, 4, 84), iv, true, true);
                iv.A0Y(typeTopByte);
                return id3FrameA05;
            }
            int endPosition20 = A0F;
            if (shortType == endPosition20) {
                ApicFrame apicFrameA02 = A02(iv);
                iv.A0Y(typeTopByte);
                return apicFrameA02;
            }
            int endPosition21 = A0D;
            if (shortType == endPosition21) {
                TextInformationFrame textInformationFrameA018 = A07(shortType, A09(1461, 4, 56), iv);
                iv.A0Y(typeTopByte);
                return textInformationFrameA018;
            }
            int endPosition22 = A0Q;
            if (shortType == endPosition22) {
                TextInformationFrame textInformationFrameA019 = A07(shortType, A09(1489, 4, 17), iv);
                iv.A0Y(typeTopByte);
                return textInformationFrameA019;
            }
            int endPosition23 = A0M;
            if (shortType == endPosition23) {
                TextInformationFrame textInformationFrameA020 = A07(shortType, A09(1473, 4, 6), iv);
                iv.A0Y(typeTopByte);
                return textInformationFrameA020;
            }
            int endPosition24 = A0O;
            if (shortType == endPosition24) {
                TextInformationFrame textInformationFrameA021 = A07(shortType, A09(1477, 4, 14), iv);
                iv.A0Y(typeTopByte);
                return textInformationFrameA021;
            }
            int endPosition25 = A0N;
            if (shortType == endPosition25) {
                TextInformationFrame textInformationFrameA022 = A07(shortType, A09(1485, 4, 121), iv);
                iv.A0Y(typeTopByte);
                return textInformationFrameA022;
            }
            int endPosition26 = A0P;
            if (shortType == endPosition26) {
                TextInformationFrame textInformationFrameA023 = A07(shortType, A09(1481, 4, 102), iv);
                iv.A0Y(typeTopByte);
                return textInformationFrameA023;
            }
            int endPosition27 = A0L;
            if (shortType == endPosition27) {
                Id3Frame id3FrameA06 = A04(shortType, A09(843, 14, 87), iv, false, false);
                iv.A0Y(typeTopByte);
                return id3FrameA06;
            }
            int endPosition28 = A0H;
            if (shortType == endPosition28) {
                Id3Frame id3FrameA07 = A04(shortType, A09(857, 13, 92), iv, false, true);
                iv.A0Y(typeTopByte);
                return id3FrameA07;
            }
            int endPosition29 = A0U;
            if (shortType == endPosition29) {
                TextInformationFrame textInformationFrameA024 = A07(shortType, A09(1503, 10, 78), iv);
                iv.A0Y(typeTopByte);
                return textInformationFrameA024;
            }
            int endPosition30 = A0T;
            if (shortType == endPosition30) {
                TextInformationFrame textInformationFrameA025 = A07(shortType, A09(1497, 6, 69), iv);
                iv.A0Y(typeTopByte);
                return textInformationFrameA025;
            }
            int endPosition31 = A0K;
            if (shortType == endPosition31) {
                Id3Frame id3FrameA08 = A05(iv, typeTopByte);
                iv.A0Y(typeTopByte);
                return id3FrameA08;
            }
            String str3 = A09(1287, 32, 3) + AbstractC0517Cq.A02(shortType);
            iv.A0Y(typeTopByte);
            return null;
        } catch (Throwable th) {
            iv.A0Y(typeTopByte);
            throw th;
        }
    }

    public static ApicFrame A02(IV iv) {
        String strA09;
        int atomType = iv.A08();
        int iA08 = iv.A08();
        int i = AbstractC0517Cq.A0F;
        String strA010 = A09(981, 12, 3);
        if (iA08 != i) {
            String[] strArr = A01;
            if (strArr[1].charAt(22) == strArr[7].charAt(22)) {
                throw new RuntimeException();
            }
            A01[0] = "7eph1fLTh2YVQj3q7V4mBddTy7HaxieF";
            Log.w(strA010, A09(492, 35, 106));
            return null;
        }
        int fullVersionInt = AbstractC0517Cq.A00(iv.A08());
        if (fullVersionInt == 13) {
            strA09 = A09(1669, 10, 49);
        } else {
            strA09 = fullVersionInt == 14 ? A09(1679, 9, 92) : null;
        }
        if (strA09 == null) {
            StringBuilder sb = new StringBuilder();
            String mimeType = A09(1596, 30, 125);
            sb.append(mimeType);
            sb.append(fullVersionInt);
            String mimeType2 = sb.toString();
            Log.w(strA010, mimeType2);
            return null;
        }
        iv.A0Z(4);
        byte[] bArr = new byte[atomType - 16];
        iv.A0c(bArr, 0, bArr.length);
        return new ApicFrame(strA09, null, 3, bArr);
    }

    public static CommentFrame A03(int atomSize, IV iv) {
        int iA08 = iv.A08();
        if (iv.A08() == AbstractC0517Cq.A0F) {
            iv.A0Z(8);
            String strA0R = iv.A0R(iA08 - 16);
            return new CommentFrame(A09(1744, 3, 3), strA0R, strA0R);
        }
        Log.w(A09(981, 12, 3), A09(457, 35, 20) + AbstractC0517Cq.A02(atomSize));
        return null;
    }

    public static Id3Frame A04(int value, String str, IV iv, boolean z, boolean z2) {
        int iA00 = A00(iv);
        if (z2) {
            String[] strArr = A01;
            if (strArr[1].charAt(22) == strArr[7].charAt(22)) {
                throw new RuntimeException();
            }
            A01[4] = "GljOgddo2S5PTONVqYc6TLRbjc7vNKoR";
            iA00 = Math.min(1, iA00);
        }
        if (iA00 >= 0) {
            if (z) {
                return new TextInformationFrame(str, null, Integer.toString(iA00));
            }
            return new CommentFrame(A09(1744, 3, 3), str, Integer.toString(iA00));
        }
        Log.w(A09(981, 12, 3), A09(670, 33, 84) + AbstractC0517Cq.A02(value));
        return null;
    }

    public static Id3Frame A05(IV iv, int i) {
        String strA0R = null;
        String strA0R2 = null;
        int atomPosition = -1;
        int atomSize = -1;
        while (iv.A06() < i) {
            int iA06 = iv.A06();
            int iA08 = iv.A08();
            int iA09 = iv.A08();
            iv.A0Z(4);
            int atomType = AbstractC0517Cq.A0e;
            if (iA09 == atomType) {
                int atomType2 = iA08 - 12;
                strA0R = iv.A0R(atomType2);
            } else {
                int atomType3 = AbstractC0517Cq.A0o;
                if (iA09 == atomType3) {
                    int atomType4 = iA08 - 12;
                    strA0R2 = iv.A0R(atomType4);
                } else {
                    int atomType5 = AbstractC0517Cq.A0F;
                    if (iA09 == atomType5) {
                        atomPosition = iA06;
                        atomSize = iA08;
                    }
                    int atomType6 = iA08 - 12;
                    iv.A0Z(atomType6);
                }
            }
        }
        if (strA0R == null || strA0R2 == null || atomPosition == -1) {
            if (A01[0].charAt(23) != 'T') {
                throw new RuntimeException();
            }
            A01[0] = "CXapLAnRFGrcKvV6tyGgZCOTEzfo7Q4K";
            return null;
        }
        iv.A0Y(atomPosition);
        iv.A0Z(16);
        int atomType7 = atomSize - 16;
        return new InternalFrame(strA0R, strA0R2, iv.A0R(atomType7));
    }

    public static TextInformationFrame A06(int atomSize, String str, IV iv) {
        int iA08 = iv.A08();
        if (iv.A08() == AbstractC0517Cq.A0F && iA08 >= 22) {
            iv.A0Z(10);
            int iA0I = iv.A0I();
            if (iA0I > 0) {
                String value = A09(0, 0, 20) + iA0I;
                int iA0I2 = iv.A0I();
                if (iA0I2 > 0) {
                    value = value + A09(4, 1, 67) + iA0I2;
                }
                return new TextInformationFrame(str, null, value);
            }
        }
        Log.w(A09(981, 12, 3), A09(IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 39, 49) + AbstractC0517Cq.A02(atomSize));
        return null;
    }

    public static TextInformationFrame A07(int atomSize, String str, IV iv) {
        int iA08 = iv.A08();
        if (iv.A08() == AbstractC0517Cq.A0F) {
            iv.A0Z(8);
            return new TextInformationFrame(str, null, iv.A0R(iA08 - 16));
        }
        Log.w(A09(981, 12, 3), A09(601, 32, 115) + AbstractC0517Cq.A02(atomSize));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    public static TextInformationFrame A08(IV iv) {
        String str;
        int iA00 = A00(iv);
        if (iA00 > 0) {
            String[] strArr = A0V;
            if (iA00 <= strArr.length) {
                str = strArr[iA00 - 1];
            } else {
                str = null;
            }
        } else {
            str = null;
        }
        if (str != null) {
            return new TextInformationFrame(A09(1441, 4, 121), null, str);
        }
        Log.w(A09(981, 12, 3), A09(566, 35, 97));
        return null;
    }
}

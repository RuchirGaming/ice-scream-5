package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.unity3d.ads.BuildConfig;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class JD {
    public static JD A01;
    public static byte[] A02;
    public static String[] A03 = {"lby1W0wNbQrJZLPqMH4DTOw3yxUdqdf", "kgmV30Pytio8Y45c0SmevPSfJ", "GuqAlZnTPhAyqf6xpABukX78gW1eK", "0NViSQPmvGXLcgxETt4LuQqf8msO5qX", "Lug9XUXTwCkms8e17b8k", "9KOEFfUvG6glq1MfonBkT6Lvp1EWxJyS", "tUrZTe4M4NOwFWRIXhIm4QJOvCAxV", "2InOXM9Ds0dFubkAVSo31GYyY3vE8A8q"};
    public static final String[] A04;
    public static final String[] A05;
    public final SharedPreferences A00;

    public static String A0P(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A03[5].charAt(10) != 'g') {
                throw new RuntimeException();
            }
            String[] strArr = A03;
            strArr[3] = "rwxiKY1yX8M1uCycGOqUPfCL86zZ3gS";
            strArr[0] = "P38LhqS18Cw18aUWRDVsuYtPAT7MPJu";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 46);
            i4++;
        }
    }

    public static void A0a() {
        A02 = new byte[]{108, 73, 107, 100, 105, 111, 102, 82, 126, 127, 101, 120, 127, 100, 116, 3, 47, 46, 52, 41, 46, 53, 37, 127, 106, 92, 70, 19, 68, 90, 95, 95, 19, 81, 86, 19, 71, 82, 88, 86, 93, 19, 71, 92, 19, 82, 93, 92, 71, 91, 86, 65, 19, 87, 86, SignedBytes.MAX_POWER_OF_TWO, 71, 90, 93, 82, 71, 90, 92, 93, Ascii.GS, 6, 17, Ascii.EM, 8, 112, 109, 112, 109, 0, 45, 58, 50, 35, 91, 71, 91, 71, 70, 70, 70, 43, 123, 108, 100, 117, 125, Ascii.FF, 10, 121, 123, 123, 113, 124, 125, 118, 108, 121, 116, 71, 123, 116, 113, 123, 115, 107, 71, 123, 119, 118, 126, 113, 127, 34, 32, 32, 42, 39, 38, 45, 55, 34, 47, Ascii.FS, 32, 47, 42, 32, 40, 48, Ascii.FS, 32, 44, 45, 37, 42, 36, 109, 55, 52, 44, Ascii.FS, 48, 55, 38, 51, Ascii.FS, 32, 34, 45, 32, 38, 47, Ascii.FS, 33, 54, 55, 55, 44, 45, Ascii.FS, 55, 38, 59, 55, Ascii.EM, Ascii.ESC, Ascii.ESC, 17, Ascii.FS, Ascii.GS, Ascii.SYN, Ascii.FF, Ascii.EM, Ascii.DC4, 39, Ascii.ESC, Ascii.DC4, 17, Ascii.ESC, 19, Ascii.VT, 39, Ascii.ESC, Ascii.ETB, Ascii.SYN, Ascii.RS, 17, Ascii.US, 86, Ascii.FF, Ascii.SI, Ascii.ETB, 39, Ascii.VT, Ascii.FF, Ascii.GS, 8, 39, Ascii.ESC, Ascii.ETB, Ascii.SYN, Ascii.RS, 17, 10, Ascii.NAK, 39, Ascii.SUB, Ascii.CR, Ascii.FF, Ascii.FF, Ascii.ETB, Ascii.SYN, 39, Ascii.FF, Ascii.GS, 0, Ascii.FF, 3, 1, 1, Ascii.VT, 6, 7, Ascii.FF, Ascii.SYN, 3, Ascii.SO, 61, 1, Ascii.SO, Ascii.VT, 1, 9, 17, 61, 1, Ascii.CR, Ascii.FF, 4, Ascii.VT, 5, 76, Ascii.SYN, Ascii.NAK, Ascii.CR, 61, 17, Ascii.SYN, 7, Ascii.DC2, 61, 1, Ascii.CR, Ascii.FF, 4, Ascii.VT, Ascii.DLE, Ascii.SI, 3, Ascii.SYN, Ascii.VT, Ascii.CR, Ascii.FF, 68, 70, 70, 76, 65, SignedBytes.MAX_POWER_OF_TWO, 75, 81, 68, 73, 122, 70, 73, 76, 70, 78, 86, 122, 70, 74, 75, 67, 76, 66, Ascii.VT, 81, 82, 74, 122, 86, 81, SignedBytes.MAX_POWER_OF_TWO, 85, 122, 70, 74, 75, 67, 76, 87, 72, 68, 81, 76, 74, 75, 122, 71, 74, 65, 92, Ascii.RS, Ascii.FS, Ascii.FS, Ascii.SYN, Ascii.ESC, Ascii.SUB, 17, Ascii.VT, Ascii.RS, 19, 32, Ascii.FS, 19, Ascii.SYN, Ascii.FS, Ascii.DC4, Ascii.FF, 32, Ascii.FS, Ascii.DLE, 17, Ascii.EM, Ascii.SYN, Ascii.CAN, 81, Ascii.VT, 8, Ascii.DLE, 32, Ascii.FF, Ascii.VT, Ascii.SUB, Ascii.SI, 32, Ascii.FS, Ascii.DLE, 17, Ascii.EM, Ascii.SYN, Ascii.CR, Ascii.DC2, Ascii.RS, Ascii.VT, Ascii.SYN, Ascii.DLE, 17, 32, Ascii.VT, Ascii.SYN, Ascii.VT, 19, Ascii.SUB, 100, 97, 107, 114, 90, 100, 102, 102, 96, 117, 113, 100, 103, 105, 96, 90, 118, 113, 100, 102, 110, 113, 119, 100, 102, 96, 90, 102, 106, 107, 113, 96, 125, 113, 90, 99, 108, 105, 113, 96, 119, 90, 118, 108, 127, 96, Ascii.ETB, Ascii.DC2, Ascii.CAN, 1, 41, Ascii.ETB, Ascii.NAK, Ascii.NAK, 19, 6, 2, Ascii.ETB, Ascii.DC4, Ascii.SUB, 19, 41, 5, 2, Ascii.ETB, Ascii.NAK, Ascii.GS, 2, 4, Ascii.ETB, Ascii.NAK, 19, 41, Ascii.SUB, 19, Ascii.CAN, 17, 2, Ascii.RS, 63, 58, 48, 41, 1, 63, 50, 50, 49, 41, 1, 61, 49, 49, 53, 55, 59, 1, 51, 63, 48, 63, 57, 59, 44, 1, 55, 48, 55, 42, 55, 63, 50, 55, 36, 63, 42, 55, 49, 48, 1, 55, 48, 1, 60, 63, 45, 59, 1, 63, 58, 1, 61, 49, 48, 42, 44, 49, 50, 50, 59, 44, 121, 124, 118, 111, 71, 121, 118, 124, 106, 119, 113, 124, 71, 121, 116, 116, 119, 111, 71, 116, 119, 121, 124, 71, 124, 109, 106, 113, 118, 127, 71, 107, 112, 119, 111, 113, 118, 127, Ascii.US, Ascii.SUB, Ascii.DLE, 9, 33, Ascii.US, Ascii.DLE, Ascii.SUB, Ascii.FF, 17, Ascii.ETB, Ascii.SUB, 33, Ascii.US, Ascii.DLE, Ascii.FF, 33, Ascii.SUB, Ascii.ESC, 10, Ascii.ESC, Ascii.GS, 10, 17, Ascii.FF, 33, Ascii.ESC, Ascii.DLE, Ascii.US, Ascii.FS, Ascii.DC2, Ascii.ESC, 46, 43, 33, 56, Ascii.DLE, 46, 33, 43, 61, 32, 38, 43, Ascii.DLE, 46, 33, 61, Ascii.DLE, 43, 42, 59, 42, 44, 59, 32, 61, Ascii.DLE, 59, 38, 34, 42, 32, 58, 59, Ascii.DLE, 34, 60, 62, 59, 49, 40, 0, 62, 49, 59, 45, 48, 54, 59, 0, 61, 51, 62, 60, 52, 51, 54, 44, 43, 58, 59, 0, 54, 49, 43, 58, 49, 43, 0, 42, 45, 51, 0, 47, 45, 58, 57, 54, 39, 58, 44, 112, 117, 127, 102, 78, 112, 127, 117, 99, 126, 120, 117, 78, 115, 125, 126, 114, 122, 78, 100, 127, 98, 112, 119, 116, 78, 97, 125, 112, 104, 112, 115, 125, 116, 78, 118, 112, 124, 116, 98, 78, 114, 112, 114, 121, 116, 33, 36, 46, 55, Ascii.US, 33, 46, 36, 50, 47, 41, 36, Ascii.US, 35, 33, 35, 40, 37, Ascii.US, 45, 47, 36, 53, 44, 37, Ascii.US, 45, 33, 56, Ascii.US, 51, 41, 58, 37, 5, 0, 10, 19, 59, 5, 10, 0, Ascii.SYN, Ascii.VT, Ascii.CR, 0, 59, 7, 5, 7, Ascii.FF, 1, 59, 9, Ascii.VT, 0, 17, 8, 1, 59, Ascii.SYN, 1, Ascii.DLE, Ascii.SYN, Ascii.GS, 59, 8, Ascii.CR, 9, Ascii.CR, Ascii.DLE, 115, 118, 124, 101, 77, 115, 124, 118, 96, 125, 123, 118, 77, 113, 115, 96, 125, 103, 97, 119, 126, 77, 101, 122, 123, 102, 119, 77, 123, 124, 102, 119, 96, 97, 102, 123, 102, 123, 115, 126, Ascii.FS, Ascii.EM, 19, 10, 34, Ascii.FS, 19, Ascii.EM, Ascii.SI, Ascii.DC2, Ascii.DC4, Ascii.EM, 34, Ascii.RS, Ascii.DC2, Ascii.DLE, Ascii.CR, Ascii.SI, Ascii.CAN, Ascii.SO, Ascii.SO, 34, Ascii.DC4, Ascii.DLE, Ascii.FS, Ascii.SUB, Ascii.CAN, Ascii.SO, 34, Ascii.EM, 8, Ascii.SI, Ascii.DC4, 19, Ascii.SUB, 34, Ascii.EM, Ascii.DC2, 10, 19, 17, Ascii.DC2, Ascii.FS, Ascii.EM, 69, SignedBytes.MAX_POWER_OF_TWO, 74, 83, 123, 69, 74, SignedBytes.MAX_POWER_OF_TWO, 86, 75, 77, SignedBytes.MAX_POWER_OF_TWO, 123, SignedBytes.MAX_POWER_OF_TWO, 65, 66, 69, 81, 72, 80, 123, 69, 87, 87, 65, 80, 123, 84, 86, 65, 72, 75, 69, SignedBytes.MAX_POWER_OF_TWO, 123, 87, 77, 94, 65, 123, 70, 93, 80, 65, 87, 97, 100, 110, 119, 95, 97, 110, 100, 114, 111, 105, 100, 95, 100, 105, 115, 97, 98, 108, 101, 95, 112, 108, 97, 121, 97, 98, 108, 101, 95, 112, 114, 101, 99, 97, 99, 104, 101, 71, 66, 72, 81, 121, 71, 72, 66, 84, 73, 79, 66, 121, 67, 72, 71, 68, 74, 67, 121, 72, 71, 82, 79, 80, 67, 121, SignedBytes.MAX_POWER_OF_TWO, 83, 72, 72, 67, 74, 126, 123, 113, 104, SignedBytes.MAX_POWER_OF_TWO, 126, 113, 123, 109, 112, 118, 123, SignedBytes.MAX_POWER_OF_TWO, 122, 103, 112, SignedBytes.MAX_POWER_OF_TWO, 111, 115, 126, 102, 
        122, 109, SignedBytes.MAX_POWER_OF_TWO, 124, 126, 124, 119, 122, SignedBytes.MAX_POWER_OF_TWO, 114, 126, 103, SignedBytes.MAX_POWER_OF_TWO, 108, 118, 101, 122, 125, 120, 114, 107, 67, 125, 114, 120, 110, 115, 117, 120, 67, 122, 125, 117, 112, 67, 115, 114, 67, 107, 121, 126, 106, 117, 121, 107, 67, 121, 110, 110, 115, 110, 111, 55, 50, 56, 33, 9, 55, 56, 50, 36, 57, 63, 50, 9, 48, 57, 36, 53, 51, 9, 62, 55, 36, 50, 33, 55, 36, 51, 9, 55, 53, 53, 51, 58, 51, 36, 55, 34, 63, 57, 56, 80, 85, 95, 70, 110, 80, 95, 85, 67, 94, 88, 85, 110, 89, 88, 85, 84, 110, 71, 88, 85, 84, 94, 65, 67, 94, 86, 67, 84, 66, 66, 110, 80, 95, 88, 92, 80, 69, 88, 94, 95, Ascii.FF, 9, 3, Ascii.SUB, 50, Ascii.FF, 3, 9, Ascii.US, 2, 4, 9, 50, 4, 0, Ascii.FF, 10, 8, 50, Ascii.SO, Ascii.FF, Ascii.SO, 5, 8, 50, Ascii.RS, Ascii.EM, 2, Ascii.US, 8, 50, Ascii.SI, Ascii.DC4, Ascii.EM, 8, 50, Ascii.SO, 2, Ascii.CAN, 3, Ascii.EM, 120, 125, 119, 110, 70, 120, 119, 125, 107, 118, 112, 125, 70, 116, 124, 116, 118, 107, 96, 70, 118, 105, 109, 106, 111, 101, 124, 84, 106, 101, 111, 121, 100, 98, 111, 84, 102, 121, 104, 84, 98, 102, 123, 121, 110, 120, 120, 98, 100, 101, 84, 109, 100, 121, 84, 101, 106, 127, 98, 125, 110, 84, 125, 98, 111, 110, 100, 84, 106, 111, 120, 84, 125, 57, 10, Ascii.SI, 5, Ascii.FS, 52, 10, 5, Ascii.SI, Ascii.EM, 4, 2, Ascii.SI, 52, 5, 10, Ascii.US, 2, Ascii.GS, Ascii.SO, 52, 8, 10, Ascii.EM, 4, Ascii.RS, Ascii.CAN, Ascii.SO, 7, 52, Ascii.SO, 19, Ascii.US, Ascii.SO, 5, Ascii.CAN, 2, 4, 5, 52, Ascii.GS, 10, Ascii.EM, 2, 10, 5, Ascii.US, Ascii.NAK, Ascii.DLE, Ascii.SUB, 3, 43, Ascii.NAK, Ascii.SUB, Ascii.DLE, 6, Ascii.ESC, Ascii.GS, Ascii.DLE, 43, Ascii.SUB, Ascii.NAK, 0, Ascii.GS, 2, 17, 43, Ascii.SUB, 17, 3, 43, Ascii.ETB, Ascii.NAK, 6, Ascii.ESC, 1, 7, 17, Ascii.CAN, 43, Ascii.DLE, 17, 7, Ascii.GS, 19, Ascii.SUB, 106, 111, 101, 124, 84, 106, 101, 111, 121, 100, 98, 111, 84, 101, 110, 127, 124, 100, 121, 96, 84, 111, 110, 109, 106, 126, 103, 127, 84, 104, 100, 101, 101, 110, 104, 127, 98, 100, 101, 84, 127, 98, 102, 110, 100, 126, 127, 84, 102, 120, 43, 46, 36, 61, Ascii.NAK, 43, 36, 46, 56, 37, 35, 46, Ascii.NAK, 36, 47, 62, 61, 37, 56, 33, Ascii.NAK, 46, 47, 44, 43, 63, 38, 62, Ascii.NAK, 56, 47, 43, 46, Ascii.NAK, 62, 35, 39, 47, 37, 63, 62, Ascii.NAK, 39, 57, 71, 66, 72, 81, 121, 71, 72, 66, 84, 73, 79, 66, 121, 72, 67, 82, 81, 73, 84, 77, 121, 66, 67, SignedBytes.MAX_POWER_OF_TWO, 71, 83, 74, 82, 121, 84, 67, 82, 84, 79, 67, 85, 121, 72, 83, 75, 121, 124, 118, 111, 71, 121, 118, 124, 106, 119, 113, 124, 71, 118, 125, 108, 111, 119, 106, 115, 71, 124, 125, 126, 121, 109, 116, 108, 71, 108, 112, 106, 119, 108, 108, 116, 125, 71, 108, 113, 117, 125, 119, 109, 108, 71, 117, 107, 103, 98, 104, 113, 89, 103, 104, 98, 116, 105, 111, 98, 89, 104, 99, 114, 113, 105, 116, 109, 89, 98, 99, 96, 103, 115, 106, 114, 89, 114, 111, 107, 99, 105, 115, 114, 89, 107, 117, 124, 121, 115, 106, 66, 124, 115, 121, 111, 114, 116, 121, 66, 114, 105, 110, 113, 66, 120, 115, 124, 127, 113, 120, 121, 56, 61, 55, 46, 6, 56, 55, 61, 43, 54, 48, 61, 6, 43, 60, 41, 54, 43, 45, 6, 41, 43, 60, 42, 60, 55, 45, 56, 45, 48, 54, 55, 6, 60, 43, 43, 54, 43, 6, 46, 49, 60, 55, 6, 55, 54, 6, 48, 52, 41, 43, 60, 42, 42, 48, 54, 55, 86, 83, 89, SignedBytes.MAX_POWER_OF_TWO, 104, 86, 89, 83, 69, 88, 94, 83, 104, 69, 82, 71, 88, 69, 67, 104, 71, 69, 82, 68, 82, 89, 67, 86, 67, 94, 88, 89, 104, 82, 69, 69, 88, 69, 68, 104, 94, 89, 68, 67, 82, 86, 83, 104, 88, 81, 104, 94, 89, 67, 82, 69, 89, 86, 91, 91, 94, 84, 77, 101, 91, 84, 94, 72, 85, 83, 94, 101, 73, 82, 85, 79, 86, 94, 101, 88, 86, 85, 89, 81, 101, 73, 67, 84, 89, 101, 85, 84, 101, 88, 91, 89, 81, 93, 72, 85, 79, 84, 94, 52, 49, 59, 34, 10, 52, 59, 49, 39, 58, 60, 49, 10, 38, 61, 58, 32, 57, 49, 10, 61, 60, 49, 48, 10, 57, 58, 52, 49, 48, 39, Ascii.SO, Ascii.VT, 1, Ascii.CAN, 48, Ascii.SO, 1, Ascii.VT, Ascii.GS, 0, 6, Ascii.VT, 48, Ascii.FS, 7, 0, Ascii.SUB, 3, Ascii.VT, 48, 6, 1, 6, Ascii.ESC, 48, Ascii.SUB, 1, Ascii.FS, 4, 6, Ascii.US, Ascii.US, Ascii.SO, Ascii.CR, 3, 10, 48, Ascii.FS, 10, Ascii.FF, 0, 1, Ascii.VT, Ascii.FS, 48, Ascii.FF, 0, 2, Ascii.US, 3, 10, Ascii.ESC, 10, 109, 104, 98, 123, 83, 109, 98, 104, 126, 99, 101, 104, 83, 127, 100, 99, 121, 96, 104, 83, 126, 105, 127, 105, 120, 83, 106, 99, 111, 121, 127, 83, 99, 98, 83, 98, 109, 120, 101, 122, 105, 83, 126, 105, 124, 99, 126, 120, 101, 98, 107, 58, 63, 53, 44, 4, 58, 53, 63, 41, 52, 50, 63, 4, 46, 57, 45, 41, 56, 35, 38, 44, 53, Ascii.GS, 35, 44, 38, 48, 45, 43, 38, Ascii.GS, 55, 49, 39, Ascii.GS, 33, 35, 33, 42, 39, Ascii.GS, 47, 45, 38, 55, 46, 39, Ascii.GS, 36, 45, 48, Ascii.GS, 43, 47, 35, 37, 39, 49, 91, 94, 84, 77, 101, 91, 84, 94, 72, 85, 83, 94, 101, 79, 73, 95, 101, 73, 78, 95, 91, 87, 83, 84, 93, 101, 83, 87, 91, 93, 95, 101, 94, 95, 89, 85, 94, 83, 84, 93, 45, 40, 34, 59, 19, 45, 34, 40, 62, 35, 37, 40, 19, 59, 36, 37, 56, 41, 32, 37, 63, 56, 41, 40, 19, 37, 34, 56, 
        41, 34, 56, 19, 57, 62, 32, 19, 60, 62, 41, 42, 37, 52, 41, 63, 7, 2, 8, 17, 57, 7, Ascii.NAK, Ascii.NAK, 3, Ascii.DC2, 57, 0, 3, Ascii.DC2, 5, Ascii.SO, Ascii.SI, 8, 1, 57, 19, 8, Ascii.SI, 0, Ascii.SI, 3, 2, 41, 44, 38, 63, Ascii.ETB, 42, 41, 38, 38, 45, 58, Ascii.ETB, 38, 39, 60, 33, 46, 49, Ascii.ETB, 41, 44, Ascii.ETB, 36, 39, 41, 44, 45, 44, Ascii.ETB, 39, 38, Ascii.ETB, 41, 59, 59, 45, 60, 59, Ascii.ETB, 36, 39, 41, 44, 45, 44, 114, 119, 125, 100, 76, 113, 118, 125, 112, 123, 126, 114, 97, 120, 76, 97, 118, 99, 124, 97, 103, 76, 122, 125, 103, 118, 97, 101, 114, 127, 76, 126, 96, 122, 127, 117, 108, 68, 121, 119, 116, 120, 112, 68, 119, 116, 120, 112, 104, 120, 105, 126, 126, 117, Ascii.NAK, Ascii.DLE, Ascii.SUB, 3, 43, Ascii.ETB, 6, Ascii.NAK, 7, Ascii.FS, 43, 7, Ascii.FS, Ascii.GS, 17, Ascii.CAN, Ascii.DLE, 43, 17, Ascii.SUB, Ascii.NAK, Ascii.SYN, Ascii.CAN, 17, Ascii.DLE, 91, 94, 84, 77, 101, 89, 78, 91, 101, 91, 84, 83, 87, 91, 78, 83, 85, 84, 101, 94, 95, 86, 91, 67, 101, 87, 73, 51, 54, 60, 37, Ascii.CR, 49, 38, 51, Ascii.CR, 63, 59, 60, Ascii.CR, 33, 49, 51, 62, 55, Ascii.CR, 51, 60, 59, 63, 51, 38, 59, 61, 60, Ascii.CR, 34, 55, 32, 49, 55, 60, 38, 51, 53, 55, 35, 38, 44, 53, Ascii.GS, 38, 45, Ascii.GS, 46, 39, 49, 49, Ascii.GS, 49, 54, 48, 43, 33, 54, Ascii.GS, 49, 39, 33, 45, 44, 38, Ascii.GS, 33, 42, 35, 44, 44, 39, 46, Ascii.GS, 43, 47, 50, Ascii.SUB, Ascii.US, Ascii.NAK, Ascii.FF, 36, Ascii.RS, Ascii.NAK, Ascii.SUB, Ascii.EM, Ascii.ETB, Ascii.RS, 36, Ascii.SUB, Ascii.SO, Ascii.SI, Ascii.DC4, 36, Ascii.US, Ascii.RS, 8, Ascii.SI, 9, Ascii.DC4, 2, 36, Ascii.ETB, Ascii.RS, Ascii.SUB, Ascii.DLE, 8, 66, 71, 77, 84, 124, 70, 77, 66, 65, 79, 70, 124, 65, 74, 71, 71, 70, 81, 124, 87, 76, 72, 70, 77, 124, 74, 77, 69, 76, 52, 49, 59, 34, 10, 48, 59, 52, 55, 57, 48, 10, 49, 48, 55, 32, 50, 10, 58, 35, 48, 39, 57, 52, 44, 37, 32, 42, 51, Ascii.ESC, 33, 42, 37, 38, 40, 33, Ascii.ESC, 33, 60, 43, 52, 40, 37, 61, 33, 54, Ascii.ESC, 39, 37, 39, 44, 33, 89, 92, 86, 79, 103, 93, 86, 89, 90, 84, 93, 103, 93, SignedBytes.MAX_POWER_OF_TWO, 87, 72, 84, 89, 65, 93, 74, 103, 91, 89, 91, 80, 93, 103, 94, 87, 74, 103, 92, 75, 84, 87, 82, 88, 65, 105, 83, 88, 87, 84, 90, 83, 105, 83, 78, 89, 70, 90, 87, 79, 83, 68, 105, SignedBytes.MAX_POWER_OF_TWO, 4, 58, 63, 53, 44, 4, 62, 53, 58, 57, 55, 62, 4, 61, 46, 53, 53, 62, 55, 47, 42, 32, 57, 17, 43, 32, 47, 44, 34, 43, 17, 39, 32, 34, 39, 32, 43, 17, 54, 17, 33, 59, 58, 17, 32, 33, 32, 17, 40, 59, 34, 34, 61, 45, 60, 43, 43, 32, 17, 33, 32, 17, 61, 42, 37, 10, Ascii.SI, 5, Ascii.FS, 52, Ascii.SO, 5, 10, 9, 7, Ascii.SO, 52, 5, Ascii.SO, Ascii.US, Ascii.FS, 4, Ascii.EM, 0, 65, 68, 78, 87, 127, 69, 78, 65, 66, 76, 69, 127, 80, 82, 69, 76, 79, 65, 68, 94, 91, 81, 72, 96, 90, 81, 94, 93, 83, 90, 96, 77, 94, 88, 90, 96, 76, 87, 94, 84, 90, Ascii.CAN, Ascii.GS, Ascii.ETB, Ascii.SO, 38, Ascii.FS, Ascii.ETB, Ascii.CAN, Ascii.ESC, Ascii.NAK, Ascii.FS, 38, 10, 0, Ascii.ETB, Ascii.SUB, Ascii.CR, 8, 2, Ascii.ESC, 51, 9, Ascii.DC4, Ascii.FS, 3, Ascii.US, 9, 51, Ascii.SUB, 5, 8, 9, 3, 51, Ascii.ESC, Ascii.CR, Ascii.CAN, Ascii.SI, 4, 51, Ascii.CAN, 5, 1, 9, 77, 72, 66, 91, 115, 74, 69, SignedBytes.MAX_POWER_OF_TWO, 88, 73, 94, 115, 78, 69, 72, 72, 69, 66, 75, 115, 88, 67, 71, 73, 66, Ascii.ESC, Ascii.RS, Ascii.DC4, Ascii.CR, 37, 19, Ascii.ETB, 10, 9, 37, 9, Ascii.US, Ascii.EM, Ascii.NAK, Ascii.DC4, Ascii.RS, 37, Ascii.EM, Ascii.DC2, Ascii.ESC, Ascii.DC4, Ascii.DC4, Ascii.US, Ascii.SYN, 37, Ascii.US, Ascii.DC4, Ascii.ESC, Ascii.CAN, Ascii.SYN, Ascii.US, Ascii.RS, 100, 97, 107, 114, 90, 108, 107, 113, 96, 119, 118, 113, 108, 113, 108, 100, 105, 90, 107, 96, 114, 90, 108, 104, 100, 98, 96, 90, 97, 96, 118, 108, 98, 107, 79, 74, SignedBytes.MAX_POWER_OF_TWO, 89, 113, 66, 65, 73, 113, 77, 93, 113, 77, 67, 94, 96, 101, 111, 118, 94, 109, 110, 102, 102, 104, 111, 102, 94, 100, 111, 101, 113, 110, 104, 111, 117, 94, 113, 115, 100, 103, 104, 121, Ascii.SI, 10, 0, Ascii.EM, 49, 0, Ascii.SI, Ascii.SUB, 7, Ascii.CAN, Ascii.VT, 49, Ascii.CR, Ascii.SI, Ascii.FS, 1, Ascii.ESC, Ascii.GS, Ascii.VT, 2, 49, Ascii.CR, 1, 3, Ascii.RS, Ascii.SI, Ascii.CR, Ascii.SUB, 49, Ascii.SUB, 6, Ascii.FS, Ascii.VT, Ascii.GS, 6, 1, 2, 10, Ascii.DC4, 17, Ascii.ESC, 2, 42, Ascii.ESC, Ascii.DC4, 1, Ascii.FS, 3, Ascii.DLE, 42, 3, Ascii.FS, Ascii.DLE, 2, 42, 6, Ascii.ESC, Ascii.DC4, 5, 6, Ascii.GS, Ascii.SUB, 1, 42, Ascii.EM, Ascii.SUB, Ascii.DC2, Ascii.DC2, Ascii.FS, Ascii.ESC, Ascii.DC2, 42, Ascii.DLE, Ascii.ESC, Ascii.DC4, Ascii.ETB, Ascii.EM, Ascii.DLE, 17, 117, 112, 122, 99, 75, 123, 122, 112, 113, 98, 125, 119, 113, 75, 124, 125, 103, 96, 123, 102, 109, 75, 112, 117, 96, 117, 75, 113, 122, 117, 118, 120, 113, 112, 121, 124, 118, 111, 71, 119, 104, 125, 118, 71, 126, 122, 71, 121, 104, 104, 71, 121, 116, 111, 121, 97, 107, 123, 126, 116, 109, 69, 106, 118, 123, 99, 123, 120, 118, 127, 69, 121, 118, 115, 121, 113, 69, 119, 123, 98, 69, 126, 127, 118, 123, 99, 69, 119, 105, 43, 46, 36, 61, Ascii.NAK, 58, 38, 43, 51, 43, 40, 38, 47, Ascii.NAK, 46, 35, 57, 43, 40, 38, 47, Ascii.NAK, 56, 47, 39, 37, 62, 47, Ascii.NAK, 37, 36, Ascii.NAK, 36, 47, 62, 61, 37, 56, 33, Ascii.NAK, 38, 37, 57, 57, 56, 61, 55, 46, 6, 41, 53, 56, 32, 56, 59, 53, 60, 42, 6, 53, 54, 62, 62, 48, 55, 62, 6, 60, 55, 56, 59, 53, 60, 61, 109, 104, 98, 123, 83, 124, 96, 109, 117, 109, 110, 96, 105, 127, 83, 
        98, 105, 123, 83, 104, 105, 127, 101, 107, 98, 10, Ascii.SI, 5, Ascii.FS, 52, Ascii.ESC, 7, 10, Ascii.DC2, 10, 9, 7, Ascii.SO, Ascii.CAN, 52, Ascii.CAN, 3, 4, Ascii.FS, 52, Ascii.SO, 5, Ascii.SI, 8, 10, Ascii.EM, Ascii.SI, 100, 97, 107, 114, 90, 117, 119, 96, 105, 106, 100, 97, 90, 108, 107, 113, 96, 119, 118, 113, 108, 113, 108, 100, 105, 90, 97, 124, 107, 100, 104, 108, 102, 90, 114, 96, 103, 115, 108, 96, 114, 0, 5, Ascii.SI, Ascii.SYN, 62, 17, 19, 4, Ascii.CR, Ascii.SO, 0, 5, 62, 19, Ascii.ETB, 62, 5, Ascii.CAN, Ascii.SI, 0, Ascii.FF, 8, 2, 62, Ascii.SYN, 4, 3, Ascii.ETB, 8, 4, Ascii.SYN, Ascii.ETB, Ascii.DC2, Ascii.CAN, 1, 41, 6, 4, 19, 0, 19, Ascii.CAN, 2, 41, 6, Ascii.SUB, Ascii.ETB, Ascii.SI, Ascii.ETB, Ascii.DC4, Ascii.SUB, 19, 41, Ascii.ETB, 3, 2, Ascii.EM, 41, Ascii.NAK, Ascii.SUB, Ascii.US, Ascii.NAK, Ascii.GS, 52, 49, 59, 34, 10, 37, 32, 39, 50, 48, 10, 58, 59, 10, 97, 100, 102, 10, 39, 48, 38, 37, 58, 59, 38, 48, 81, 84, 94, 71, 111, 66, 85, 83, 95, 93, SignedBytes.MAX_POWER_OF_TWO, 69, 68, 85, 111, 82, 68, 111, 81, 86, 68, 85, 66, 111, 85, 72, 68, 66, 81, 67, 111, 83, 88, 81, 94, 87, 85, 115, 118, 124, 101, 77, 96, 100, 77, 112, 103, 116, 116, 119, 96, 77, 113, 122, 119, 113, 121, 77, 119, 124, 115, 112, 126, 119, 118, 61, 56, 50, 43, 3, 46, 42, 3, 44, 48, 61, 37, 62, 61, 63, 55, 3, 63, 46, 61, 47, 52, 3, 58, 61, 48, 48, 62, 61, 63, 55, 71, 66, 72, 81, 121, 85, 67, 72, 66, 121, 84, 82, SignedBytes.MAX_POWER_OF_TWO, 121, 86, 71, 84, 71, 75, 85, 99, 102, 108, 117, 93, 113, 103, 108, 102, 107, 108, 101, 93, 100, 112, 103, 115, 119, 103, 108, 97, 123, 93, 97, 99, 114, 114, 107, 108, 101, 93, 99, 110, 110, 109, 117, 103, 102, 58, 63, 53, 44, 4, 40, 62, 47, 4, 47, 62, 35, 47, 4, 56, 52, 55, 52, 41, 4, 63, 34, 53, 58, 54, 50, 56, 58, 55, 55, 34, 121, 124, 118, 111, 71, 107, 112, 119, 109, 116, 124, 71, 121, 124, 124, 71, 125, 96, 108, 125, 118, 107, 113, 119, 118, 71, 108, 119, 71, 104, 116, 121, 97, 121, 122, 116, 125, 107, 34, 39, 45, 52, Ascii.FS, 48, 43, 44, 54, 47, 39, Ascii.FS, 32, 47, 38, 34, 49, Ascii.FS, 37, 38, 34, 55, 54, 49, 38, Ascii.FS, 32, 44, 45, 37, 42, 36, Ascii.FS, 44, 45, Ascii.FS, 32, 49, 34, 48, 43, 38, 48, Ascii.EM, Ascii.FS, Ascii.SYN, Ascii.SI, 39, Ascii.VT, Ascii.DLE, Ascii.ETB, Ascii.CR, Ascii.DC4, Ascii.FS, 39, 17, Ascii.US, Ascii.SYN, Ascii.ETB, 10, Ascii.GS, 39, Ascii.FS, Ascii.GS, Ascii.VT, Ascii.FF, 10, Ascii.ETB, 1, 39, Ascii.ESC, Ascii.EM, Ascii.DC4, Ascii.DC4, 94, 91, 81, 72, 96, 76, 87, 80, 74, 83, 91, 96, 86, 81, 92, 77, 90, 82, 90, 81, 75, 96, 77, 90, 75, 77, 70, 96, 92, 80, 74, 81, 75, 90, 77, 96, 80, 81, 96, 90, 82, 79, 75, 70, 96, 77, 90, 76, 79, 80, 81, 76, 90, 44, 41, 35, 58, Ascii.DC2, 62, 37, 34, 56, 33, 41, Ascii.DC2, 36, 35, 36, 57, Ascii.DC2, 43, 63, 34, 32, Ascii.DC2, 46, 34, 35, 57, 40, 35, 57, Ascii.DC2, 61, 63, 34, 59, 36, 41, 40, 63, 32, 37, 47, 54, Ascii.RS, 50, 41, 46, 52, 45, 37, Ascii.RS, 40, 47, 40, 53, Ascii.RS, 46, 47, Ascii.RS, 34, 45, 32, 50, 50, Ascii.RS, 45, 46, 32, 37, 40, 47, 38, 125, 120, 114, 107, 67, 111, 116, 115, 105, 112, 120, 67, 112, 115, 123, 67, 125, 111, 111, 121, 104, 67, 105, 110, 112, 68, 65, 75, 82, 122, 86, 77, 74, 80, 73, 65, 122, 85, 87, SignedBytes.MAX_POWER_OF_TWO, 70, 74, 72, 85, 80, 81, SignedBytes.MAX_POWER_OF_TWO, 122, 71, 76, 65, 65, SignedBytes.MAX_POWER_OF_TWO, 87, 122, 81, 74, 78, SignedBytes.MAX_POWER_OF_TWO, 75, 34, 39, 45, 52, Ascii.FS, 48, 40, 42, 51, Ascii.FS, 53, 42, 39, 38, 44, Ascii.FS, 45, 44, 45, Ascii.FS, 43, 34, 49, 39, 52, 34, 49, 38, Ascii.FS, 34, 32, 32, 38, 47, 38, 49, 34, 55, 38, 39, 10, Ascii.SI, 5, Ascii.FS, 52, Ascii.CAN, Ascii.US, 10, 8, 0, Ascii.US, Ascii.EM, 10, 8, Ascii.SO, 52, Ascii.FF, Ascii.EM, 4, Ascii.RS, Ascii.ESC, 2, 5, Ascii.FF, 52, Ascii.SO, 5, 10, 9, 7, Ascii.SO, Ascii.SI, 46, 43, 33, 56, Ascii.DLE, 60, 54, 33, 44, Ascii.DLE, 46, 41, 59, 42, 61, Ascii.DLE, 46, 43, Ascii.DLE, 35, 32, 46, 43, 1, 4, Ascii.SO, Ascii.ETB, 63, 19, Ascii.EM, Ascii.SO, 3, 63, 5, Ascii.SO, 4, Ascii.DLE, Ascii.SI, 9, Ascii.SO, Ascii.DC4, 63, Ascii.DLE, Ascii.DC2, 5, 6, 9, Ascii.CAN, 52, 49, 59, 34, 10, 33, 60, 56, 48, 10, 33, 58, 10, 34, 52, 60, 33, 10, 51, 58, 39, 10, 35, 60, 49, 48, 58, 10, 37, 57, 52, 44, 10, 56, 38, 76, 73, 67, 90, 114, 89, 68, SignedBytes.MAX_POWER_OF_TWO, 72, 114, 89, 66, 114, 90, 76, 68, 89, 114, 75, 66, 95, 114, 91, 68, 73, 72, 66, 114, 93, 95, 72, 93, 76, 95, 72, 73, 114, SignedBytes.MAX_POWER_OF_TWO, 94, Ascii.FF, 9, 3, Ascii.SUB, 50, Ascii.EM, 4, 0, 8, 2, Ascii.CAN, Ascii.EM, 50, Ascii.US, 8, Ascii.SUB, Ascii.FF, Ascii.US, 9, 8, 9, 50, Ascii.ESC, 4, 9, 8, 2, 79, 74, SignedBytes.MAX_POWER_OF_TWO, 89, 113, 90, 92, 71, 73, 73, 75, 92, 113, SignedBytes.MAX_POWER_OF_TWO, 79, 90, 71, 88, 75, 113, 92, 75, 73, 71, 93, 90, 75, 92, 113, 88, 71, 75, 89, 113, 75, 92, 92, 65, 92, 113, 77, 79, 66, 66, 76, 79, 77, 69, 55, 50, 56, 33, 9, 35, 56, 63, 39, 35, 51, 9, 50, 52, 9, 56, 55, 59, 51, 9, 38, 51, 36, 9, 38, 36, 57, 53, 51, 37, 37, 126, 123, 113, 104, SignedBytes.MAX_POWER_OF_TWO, 106, 108, 122, SignedBytes.MAX_POWER_OF_TWO, 126, 111, 111, SignedBytes.MAX_POWER_OF_TWO, 123, 118, 120, 122, 108, 107, SignedBytes.MAX_POWER_OF_TWO, 126, 111, 118, 3, 6, Ascii.FF, Ascii.NAK, 61, Ascii.ETB, 17, 7, 61, 1, 3, 1, 10, 7, 6, 61, 7, Ascii.SUB, 7, 1, Ascii.ETB, Ascii.SYN, Ascii.CR, Ascii.DLE, 61, 4, Ascii.CR, Ascii.DLE, 61, 
        Ascii.FF, 7, Ascii.SYN, Ascii.NAK, Ascii.CR, Ascii.DLE, 9, 121, 124, 118, 111, 71, 109, 107, 125, 71, 123, 121, 123, 112, 125, 124, 71, 125, 96, 125, 123, 109, 108, 119, 106, 71, 113, 118, 71, 123, 121, 123, 112, 125, 71, 117, 121, 118, 121, 127, 125, 106, 33, 36, 46, 55, Ascii.US, 53, 51, 37, Ascii.US, 50, 41, 48, 48, 44, 37, Ascii.US, 33, 46, 41, 45, 33, 52, 41, 47, 46, 104, 109, 103, 126, 86, 127, 96, 108, 126, 104, 107, 96, 101, 96, 125, 112, 86, 106, 97, 108, 106, 98, 86, 104, 123, 108, 104, 86, 107, 104, 122, 108, 109, 7, 19, Ascii.DC2, 9, Ascii.DC4, 9, Ascii.DC2, 7, Ascii.DC2, 3, 57, 2, Ascii.SI, Ascii.NAK, 7, 4, 10, 3, 2, 98, 118, 119, 108, 113, 108, 119, 98, 119, 102, 92, 102, 109, 98, 97, 111, 102, 103, 121, 118, 115, 121, 113, 125, 111, 123, 104, 126, 69, 110, 115, 119, 127, 69, 119, 105, 33, 45, 47, 108, 36, 35, 33, 39, 32, 45, 45, 41, 108, 35, 38, 49, 108, 4, 7, 3, Ascii.SYN, Ascii.ETB, Ascii.DLE, 7, Ascii.GS, 1, Ascii.CR, Ascii.FF, 4, Ascii.VT, 5, 108, 104, 111, 104, 108, 116, 108, 94, 100, 109, 96, 113, 114, 100, 101, 94, 117, 104, 108, 100, 94, 96, 103, 117, 100, 115, 94, 104, 108, 113, 115, 100, 114, 114, 104, 110, 111, 101, 126, 103, 103, 86, 65, 87, 80, 86, 77, 71, 80, 65, SignedBytes.MAX_POWER_OF_TWO, 123, SignedBytes.MAX_POWER_OF_TWO, 69, 80, 69, 123, 84, 86, 75, 71, 65, 87, 87, 77, 74, 67, 123, 71, 75, 73, 70, 77, 74, 69, 80, 77, 75, 74, 87, 65, 70, 83, 81, 89, 109, 70, SignedBytes.MAX_POWER_OF_TWO, 83, 81, 87, 109, 65, 83, 95, 66, 94, 87, 109, SignedBytes.MAX_POWER_OF_TWO, 83, 70, 87, 100, 123, 118, 119, 125, 77, 115, 124, 118, 77, 119, 124, 118, 113, 115, 96, 118, 77, 115, 103, 102, 125, 96, 125, 102, 115, 102, 119, 107, 107, 107};
    }

    static {
        A0a();
        A04 = new String[0];
        A05 = new String[]{A0P(86, 5, 14), A0P(65, 9, 115), A0P(74, 12, 88)};
    }

    public JD(Context context) {
        this.A00 = context.getApplicationContext().getSharedPreferences(ProcessUtils.getProcessSpecificName(A0P(4161, 31, 108), context), 0);
    }

    public static float A00(Context context) {
        return A0O(context).A21(A0P(2194, 39, 124), 0.98f);
    }

    public static int A01(Context context) {
        return A0O(context).A22(A0P(417, 33, 88), 100);
    }

    public static int A02(Context context) {
        return A0O(context).A22(A0P(2088, 33, 61), 0);
    }

    public static int A03(Context context) {
        return A0O(context).A22(A0P(2167, 27, 20), -1);
    }

    public static int A04(Context context) {
        return A0O(context).A22(A0P(742, 37, 74), 3);
    }

    public static int A05(Context context) {
        return A0O(context).A22(A0P(4143, 18, 52), 0);
    }

    public static int A06(Context context) {
        return A0O(context).A22(A0P(582, 36, 97), PathInterpolatorCompat.MAX_NUM_POINTS);
    }

    public static int A07(Context context) {
        return A0O(context).A22(A0P(1333, 50, 37), 30000);
    }

    public static int A08(Context context) {
        return A0O(context).A22(A0P(1427, 40, 8), 3);
    }

    public static int A09(Context context) {
        return A0O(context).A22(A0P(1383, 44, 100), 8000);
    }

    public static int A0A(Context context) {
        return A0O(context).A22(A0P(1467, 48, 54), 100);
    }

    public static int A0B(Context context) {
        return A0O(context).A22(A0P(1515, 39, 40), 60000);
    }

    public static int A0C(Context context) {
        return A0O(context).A22(A0P(2743, 38, 64), 225);
    }

    public static int A0D(Context context) {
        return A0O(context).A22(A0P(1133, 41, 67), 3145728);
    }

    public static int A0E(Context context) {
        return A0O(context).A22(A0P(4192, 37, 47), -1);
    }

    public static int A0F(Context context) {
        return A0O(context).A22(A0P(2879, 32, 52), 2000);
    }

    public static int A0G(Context context) {
        return A0O(context).A22(A0P(371, 46, 43), -1);
    }

    public static int A0H(Context context) {
        return A0O(context).A22(A0P(4272, 23, 28), 0);
    }

    public static int A0I(Context context) {
        return A0O(context).A22(A0P(3768, 35, 123), PathInterpolatorCompat.MAX_NUM_POINTS);
    }

    public static int A0J(Context context) {
        return A0O(context).A22(A0P(3803, 39, 3), PathInterpolatorCompat.MAX_NUM_POINTS);
    }

    public static int A0K(Context context) {
        return A0O(context).A22(A0P(1248, 46, 69), 0);
    }

    public static long A0L(Context context) {
        return A0O(context).A23(A0P(708, 34, 110), 67108864L);
    }

    public static long A0M(Context context) {
        return A0O(context).A23(A0P(863, 45, 10), PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
    }

    public static long A0N(Context context) {
        return A0O(context).A23(A0P(979, 38, 49), 16777216L);
    }

    public static synchronized JD A0O(Context context) {
        if (A01 == null) {
            A01 = new JD(context);
        }
        return A01;
    }

    public static String A0Q(Context context) {
        return A0O(context).A24(A0P(2715, 28, 47), A0P(4323, 3, 50));
    }

    public static String A0R(Context context) {
        return A0O(context).A24(A0P(3743, 25, 78), A0P(4323, 3, 50));
    }

    public static String A0S(Context context) {
        return A0O(context).A24(A0P(117, 52, 109), A0P(1, 6, 36));
    }

    public static String A0T(Context context) {
        return A0O(context).A24(A0P(268, 51, 11), A0P(24, 41, 29));
    }

    public static String A0U(Context context) {
        return A0O(context).A24(A0P(169, 53, 86), A0P(7, 8, 63));
    }

    public static String A0V(Context context) {
        return A0O(context).A24(A0P(319, 52, 81), A0P(15, 9, 110));
    }

    public static Set<String> A0W(Context context) {
        return A0O(context).A0Z(A0P(618, 44, 113), A04);
    }

    public static Set<String> A0X(Context context) {
        return A0O(context).A0Z(A0P(4233, 39, 10), A05);
    }

    public static Set<String> A0Y(Context context) {
        return A0O(context).A0Z(A0P(1972, 44, 98), A04);
    }

    private Set<String> A0Z(String str, String[] strArr) {
        JSONArray jSONArray;
        String strA24 = A24(str, null);
        try {
            if (strA24 != null) {
                jSONArray = new JSONArray(strA24);
            } else {
                jSONArray = new JSONArray((Collection) Arrays.asList(strArr));
            }
            int length = jSONArray.length();
            LinkedHashSet linkedHashSet = new LinkedHashSet(length);
            for (int i = 0; i < length; i++) {
                linkedHashSet.add(jSONArray.getString(i));
            }
            return linkedHashSet;
        } catch (JSONException unused) {
            return new LinkedHashSet();
        }
    }

    @SuppressLint({"ApplySharedPref"})
    public static void A0b(Context context) {
        A0O(context).A00.edit().clear().commit();
    }

    private void A0c(@Nullable String str, @Nullable String str2) throws JSONException {
        if (str == null || str.isEmpty() || str.equals(A0P(91, 2, 121))) {
            return;
        }
        A0d(new JSONObject(str), str2);
    }

    private void A0d(JSONObject jSONObject, @Nullable String key) throws JSONException {
        SharedPreferences.Editor editorEdit = this.A00.edit();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (next.equals(A0P(93, 24, 54))) {
                A0c(jSONObject.getString(next), next);
            } else {
                String string = next;
                if (key != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(key);
                    String sharedPrefKey = A0P(0, 1, 108);
                    sb.append(sharedPrefKey);
                    sb.append(string);
                    string = sb.toString();
                }
                String sharedPrefKey2 = jSONObject.getString(next);
                editorEdit.putString(string, sharedPrefKey2);
            }
        }
        editorEdit.apply();
    }

    public static boolean A0e(Context context) {
        return A0O(context).A24(A0P(4295, 28, 60), A0P(4106, 19, 72)).equals(A0P(4125, 18, 45));
    }

    public static boolean A0f(Context context) {
        return A0O(context).A27(A0P(512, 38, 54), false);
    }

    public static boolean A0g(Context context) {
        return A0O(context).A27(A0P(3167, 37, 30), false);
    }

    public static boolean A0h(Context context) {
        return A0O(context).A27(A0P(IronSourceConstants.IS_AUCTION_SUCCESS, 29, 13), true);
    }

    public static boolean A0i(Context context) {
        return A0O(context).A27(A0P(3010, 27, 69), false);
    }

    public static boolean A0j(Context context) {
        return A0O(context).A27(A0P(819, 44, 83), true);
    }

    public static boolean A0k(Context context) {
        return A0O(context).A27(A0P(2142, 25, 90), true);
    }

    public static boolean A0l(Context context) {
        return A0O(context).A27(A0P(2911, 44, 100), true);
    }

    public static boolean A0m(Context context) {
        return A0O(context).A27(A0P(450, 62, 112), false);
    }

    public static boolean A0n(Context context) {
        return A0O(context).A27(A0P(2271, 30, 85), false);
    }

    public static boolean A0o(Context context) {
        return A0O(context).A27(A0P(946, 33, 8), true);
    }

    public static boolean A0p(Context context) {
        return A0O(context).A27(A0P(2581, 28, 66), false);
    }

    public static boolean A0q(Context context) {
        return A0O(context).A27(A0P(1017, 35, 50), false);
    }

    public static boolean A0r(Context context) {
        return A0O(context).A27(A0P(2441, 18, 117), false);
    }

    public static boolean A0s(Context context) {
        return A0O(context).A27(A0P(550, 32, 80), false);
    }

    public static boolean A0t(Context context) {
        return A0O(context).A27(A0P(2609, 25, 2), false);
    }

    public static boolean A0u(Context context) {
        if (Build.VERSION.SDK_INT < 18) {
            return false;
        }
        JD jdA0O = A0O(context);
        String strA0P = A0P(2330, 25, 123);
        if (A03[5].charAt(10) != 'g') {
            throw new RuntimeException();
        }
        String[] strArr = A03;
        strArr[3] = "eVi9wsoxiKuO8fS3Ni664QsxmOwf4Hz";
        strArr[0] = "nOcXZ0DMfofG3U9htYbEeRQSfAelmGW";
        return jdA0O.A27(strA0P, false);
    }

    public static boolean A0v(Context context) {
        return A0O(context).A27(A0P(2822, 34, 58), false);
    }

    public static boolean A0w(Context context) {
        return A0O(context).A27(A0P(1174, 23, 55), false);
    }

    public static boolean A0x(Context context) {
        return A0O(context).A27(A0P(2781, 41, 91), false);
    }

    public static boolean A0y(Context context) {
        return A0O(context).A27(A0P(2543, 22, 17), false);
    }

    public static boolean A0z(Context context) {
        return A0O(context).A27(A0P(3204, 28, 60), true);
    }

    public static boolean A10(Context context) {
        return A0O(context).A27(A0P(3232, 31, 114), true);
    }

    public static boolean A11(Context context) {
        return A0O(context).A27(A0P(3688, 32, 69), false);
    }

    public static boolean A12(Context context) {
        return A0O(context).A27(A0P(222, 46, 76), false);
    }

    public static boolean A13(Context context) {
        return A0O(context).A27(A0P(2700, 15, 0), false);
    }

    public static boolean A14(Context context) {
        return A0O(context).A27(A0P(2233, 38, 108), false);
    }

    public static boolean A15(Context context) {
        return A0O(context).A27(A0P(2505, 19, 69), true);
    }

    public static boolean A16(Context context) {
        return A0O(context).A27(A0P(2043, 45, 102), false);
    }

    public static boolean A17(Context context) {
        return A0O(context).A27(A0P(1554, 25, 51), true);
    }

    public static boolean A18(Context context) {
        return A0O(context).A27(A0P(3037, 41, 43), true);
    }

    public static boolean A19(Context context) {
        return A0O(context).A27(A0P(2524, 19, 14), true);
    }

    public static boolean A1A(Context context) {
        return A0O(context).A27(A0P(3078, 31, 79), true);
    }

    public static boolean A1B(Context context) {
        return A0O(context).A27(A0P(3109, 32, 88), true);
    }

    public static boolean A1C(Context context) {
        return A0O(context).A27(A0P(1579, 57, 119), false);
    }

    public static boolean A1D(Context context) {
        return A0O(context).A27(A0P(1636, 59, 25), true);
    }

    public static boolean A1E(Context context) {
        return A0O(context).A27(A0P(2634, 32, 84), false);
    }

    public static boolean A1F(Context context) {
        return A0O(context).A27(A0P(3283, 38, 44), true);
    }

    public static boolean A1G(Context context) {
        return A0O(context).A27(A0P(3352, 38, 54), true);
    }

    public static boolean A1H(Context context) {
        return A0O(context).A27(A0P(2856, 23, 54), true);
    }

    public static boolean A1I(Context context) {
        return A0O(context).A27(A0P(2121, 21, 53), false);
    }

    public static boolean A1J(Context context) {
        return A0O(context).A27(A0P(1695, 44, 20), true);
    }

    public static boolean A1K(Context context) {
        return Build.VERSION.SDK_INT >= 16 && A0O(context).A27(A0P(662, 46, 63), false);
    }

    public static boolean A1L(Context context) {
        return A0O(context).A27(A0P(3390, 43, 109), true);
    }

    public static boolean A1M(Context context) {
        return A0O(context).A27(A0P(908, 38, 46), false);
    }

    public static boolean A1N(Context context) {
        return A0O(context).A27(A0P(2955, 30, 119), true);
    }

    public static boolean A1O(Context context) {
        return A0O(context).A27(A0P(2016, 27, 72), false);
    }

    public static boolean A1P(Context context) {
        return A0O(context).A27(A0P(1197, 51, 37), false);
    }

    public static boolean A1Q(Context context) {
        return A0O(context).A27(A0P(IronSourceError.ERROR_DO_IS_LOAD_TIMED_OUT, 40, 120), true);
    }

    public static boolean A1R(Context context) {
        return A0O(context).A27(A0P(1739, 31, 123), false);
    }

    public static boolean A1S(Context context) {
        return A0O(context).A27(A0P(1092, 41, 31), false);
    }

    public static boolean A1T(Context context) {
        return A0O(context).A27(A0P(3433, 31, 86), false);
    }

    public static boolean A1U(Context context) {
        return A0O(context).A27(A0P(3464, 53, 17), false);
    }

    public static boolean A1V(Context context) {
        return A0O(context).A27(A0P(3517, 38, 99), true);
    }

    public static boolean A1W(Context context) {
        return A0O(context).A27(A0P(3555, 33, 111), false);
    }

    public static boolean A1X(Context context) {
        return A0O(context).A27(A0P(1770, 53, 65), false);
    }

    public static boolean A1Y(Context context) {
        return A0O(context).A27(A0P(3588, 25, 50), false);
    }

    public static boolean A1Z(Context context) {
        return A0O(context).A27(A0P(3613, 35, 11), false);
    }

    public static boolean A1a(Context context) {
        return A0O(context).A27(A0P(3141, 26, 123), false);
    }

    public static boolean A1b(Context context) {
        return A0O(context).A27(A0P(1823, 51, 34), true);
    }

    public static boolean A1c(Context context) {
        return A0O(context).A27(A0P(3263, 20, 8), false);
    }

    public static boolean A1d(Context context) {
        return A0O(context).A27(A0P(3321, 31, 117), false);
    }

    public static boolean A1e(Context context) {
        return A0O(context).A27(A0P(BuildConfig.VERSION_CODE, 23, 97), true);
    }

    public static boolean A1f(Context context) {
        return A0O(context).A27(A0P(3842, 27, 67), false);
    }

    public static boolean A1g(Context context) {
        return A0O(context).A27(A0P(4073, 33, 39), false);
    }

    public static boolean A1h(Context context) {
        return A0O(context).A27(A0P(2459, 46, 96), true);
    }

    public static boolean A1i(Context context) {
        return A0O(context).A27(A0P(2666, 34, 43), false);
    }

    public static boolean A1j(Context context) {
        return A0O(context).A27(A0P(4048, 25, 110), false);
    }

    public static boolean A1k(Context context) {
        return A0O(context).A27(A0P(3917, 31, 120), false);
    }

    public static boolean A1l(Context context) {
        return A0O(context).A27(A0P(3648, 40, 109), true);
    }

    public static boolean A1m(Context context) {
        return A0O(context).A27(A0P(2565, 16, 87), true);
    }

    public static boolean A1n(Context context) {
        return A0O(context).A27(A0P(3869, 48, 0), false);
    }

    public static boolean A1o(Context context) {
        return A0O(context).A27(A0P(3948, 23, 49), true);
    }

    public static boolean A1p(Context context) {
        return A0O(context).A27(A0P(1874, 18, 117), false);
    }

    public static boolean A1q(Context context) {
        return A0O(context).A27(A0P(1892, 40, 108), false);
    }

    public static boolean A1r(Context context) {
        return A0O(context).A27(A0P(3971, 36, 76), false);
    }

    public static boolean A1s(Context context) {
        return A0O(context).A27(A0P(4007, 41, 54), true);
    }

    public static boolean A1t(Context context) {
        return A0O(context).A27(A0P(779, 40, 60), false);
    }

    public static boolean A1u(Context context) {
        return A0O(context).A27(A0P(1294, 39, 90), false);
    }

    public static boolean A1v(Context context) {
        return A0O(context).A27(A0P(2985, 25, 34), false);
    }

    public static boolean A1w(Context context) {
        return A0O(context).A27(A0P(1932, 40, 20), true);
    }

    public static boolean A1x(Context context, boolean z) {
        return A1z(context, z) && A0O(context).A27(A0P(2355, 27, 106), false);
    }

    public static boolean A1y(Context context, boolean z) {
        return Build.VERSION.SDK_INT >= 21 && A1x(context, z) && A0O(context).A27(A0P(2382, 35, 22), true);
    }

    public static boolean A1z(Context context, boolean z) {
        return z && Build.VERSION.SDK_INT >= 19 && A0O(context).A27(A0P(2417, 24, 24), false);
    }

    public final double A20(String str, double d) {
        String string = this.A00.getString(str, String.valueOf(d));
        if (string != null) {
            try {
                if (string.equals(A0P(4229, 4, 37))) {
                    return d;
                }
                d = Double.parseDouble(string);
                return d;
            } catch (NumberFormatException unused) {
                return d;
            }
        }
        return d;
    }

    public final float A21(String str, float f) {
        String string = this.A00.getString(str, String.valueOf(f));
        if (string != null) {
            try {
                if (string.equals(A0P(4229, 4, 37))) {
                    return f;
                }
                f = Float.parseFloat(string);
                return f;
            } catch (NumberFormatException unused) {
                return f;
            }
        }
        return f;
    }

    public final int A22(String str, int i) {
        String string = this.A00.getString(str, String.valueOf(i));
        if (string != null) {
            try {
                if (string.equals(A0P(4229, 4, 37))) {
                    return i;
                }
                i = Integer.parseInt(string);
                return i;
            } catch (NumberFormatException unused) {
                return i;
            }
        }
        return i;
    }

    public final long A23(String str, long j) {
        String string = this.A00.getString(str, String.valueOf(j));
        if (string != null) {
            try {
                if (string.equals(A0P(4229, 4, 37))) {
                    return j;
                }
                j = Long.parseLong(string);
                return j;
            } catch (NumberFormatException unused) {
                return j;
            }
        }
        return j;
    }

    public final String A24(String str, String str2) {
        String string = this.A00.getString(str, str2);
        return (string == null || string.equals(A0P(4229, 4, 37))) ? str2 : string;
    }

    public final void A25(@Nullable String str) throws JSONException {
        A0c(str, null);
    }

    public final void A26(@Nullable JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        A0d(jSONObject, null);
    }

    public final boolean A27(String str, boolean z) {
        String string = this.A00.getString(str, String.valueOf(z));
        if (string != null) {
            boolean zEquals = string.equals(A0P(4229, 4, 37));
            if (A03[5].charAt(10) != 'g') {
                throw new RuntimeException();
            }
            A03[7] = "2ZyfpebDvRtNljKwQKDVcWpHPVLB6mST";
            return zEquals ? z : Boolean.parseBoolean(string);
        }
        return z;
    }
}

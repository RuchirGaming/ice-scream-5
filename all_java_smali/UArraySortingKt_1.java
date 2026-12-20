package kotlin.collections;

import kotlin.Metadata;
import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.UnsignedKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UArraySorting.kt */
/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0012\u001a*\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a*\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a*\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a*\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a*\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a*\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a*\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a*\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001a\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u0003H\u0001ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001a\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\bH\u0001ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001a\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000bH\u0001ø\u0001\u0000¢\u0006\u0004\b \u0010!\u001a\u001a\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000eH\u0001ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, d2 = {"partition", "", "array", "Lkotlin/UByteArray;", "left", "right", "partition-4UcCI2c", "([BII)I", "Lkotlin/UIntArray;", "partition-oBK06Vg", "([III)I", "Lkotlin/ULongArray;", "partition--nroSd4", "([JII)I", "Lkotlin/UShortArray;", "partition-Aa5vz7o", "([SII)I", "quickSort", "", "quickSort-4UcCI2c", "([BII)V", "quickSort-oBK06Vg", "([III)V", "quickSort--nroSd4", "([JII)V", "quickSort-Aa5vz7o", "([SII)V", "sortArray", "sortArray-GBYM_sE", "([B)V", "sortArray--ajY-9A", "([I)V", "sortArray-QwZRm1k", "([J)V", "sortArray-rL5Bavg", "([S)V", "kotlin-stdlib"}, k = 2, mv = {1, 1, 16})
public final class UArraySortingKt {
    /* JADX INFO: renamed from: partition-4UcCI2c, reason: not valid java name */
    private static final int m367partition4UcCI2c(byte[] bArr, int i, int i2) {
        int i3;
        byte bM114getimpl = UByteArray.m114getimpl(bArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                i3 = bM114getimpl & 255;
                if (Intrinsics.compare(UByteArray.m114getimpl(bArr, i) & 255, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UByteArray.m114getimpl(bArr, i2) & 255, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                byte bM114getimpl2 = UByteArray.m114getimpl(bArr, i);
                UByteArray.m119setVurrAj0(bArr, i, UByteArray.m114getimpl(bArr, i2));
                UByteArray.m119setVurrAj0(bArr, i2, bM114getimpl2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: quickSort-4UcCI2c, reason: not valid java name */
    private static final void m371quickSort4UcCI2c(byte[] bArr, int i, int i2) {
        int iM367partition4UcCI2c = m367partition4UcCI2c(bArr, i, i2);
        int i3 = iM367partition4UcCI2c - 1;
        if (i < i3) {
            m371quickSort4UcCI2c(bArr, i, i3);
        }
        if (iM367partition4UcCI2c < i2) {
            m371quickSort4UcCI2c(bArr, iM367partition4UcCI2c, i2);
        }
    }

    /* JADX INFO: renamed from: partition-Aa5vz7o, reason: not valid java name */
    private static final int m368partitionAa5vz7o(short[] sArr, int i, int i2) {
        int i3;
        short sM347getimpl = UShortArray.m347getimpl(sArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                int iM347getimpl = UShortArray.m347getimpl(sArr, i) & UShort.MAX_VALUE;
                i3 = sM347getimpl & UShort.MAX_VALUE;
                if (Intrinsics.compare(iM347getimpl, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UShortArray.m347getimpl(sArr, i2) & UShort.MAX_VALUE, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                short sM347getimpl2 = UShortArray.m347getimpl(sArr, i);
                UShortArray.m352set01HTLdE(sArr, i, UShortArray.m347getimpl(sArr, i2));
                UShortArray.m352set01HTLdE(sArr, i2, sM347getimpl2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: quickSort-Aa5vz7o, reason: not valid java name */
    private static final void m372quickSortAa5vz7o(short[] sArr, int i, int i2) {
        int iM368partitionAa5vz7o = m368partitionAa5vz7o(sArr, i, i2);
        int i3 = iM368partitionAa5vz7o - 1;
        if (i < i3) {
            m372quickSortAa5vz7o(sArr, i, i3);
        }
        if (iM368partitionAa5vz7o < i2) {
            m372quickSortAa5vz7o(sArr, iM368partitionAa5vz7o, i2);
        }
    }

    /* JADX INFO: renamed from: partition-oBK06Vg, reason: not valid java name */
    private static final int m369partitionoBK06Vg(int[] iArr, int i, int i2) {
        int iM183getimpl = UIntArray.m183getimpl(iArr, (i + i2) / 2);
        while (i <= i2) {
            while (UnsignedKt.uintCompare(UIntArray.m183getimpl(iArr, i), iM183getimpl) < 0) {
                i++;
            }
            while (UnsignedKt.uintCompare(UIntArray.m183getimpl(iArr, i2), iM183getimpl) > 0) {
                i2--;
            }
            if (i <= i2) {
                int iM183getimpl2 = UIntArray.m183getimpl(iArr, i);
                UIntArray.m188setVXSXFK8(iArr, i, UIntArray.m183getimpl(iArr, i2));
                UIntArray.m188setVXSXFK8(iArr, i2, iM183getimpl2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: quickSort-oBK06Vg, reason: not valid java name */
    private static final void m373quickSortoBK06Vg(int[] iArr, int i, int i2) {
        int iM369partitionoBK06Vg = m369partitionoBK06Vg(iArr, i, i2);
        int i3 = iM369partitionoBK06Vg - 1;
        if (i < i3) {
            m373quickSortoBK06Vg(iArr, i, i3);
        }
        if (iM369partitionoBK06Vg < i2) {
            m373quickSortoBK06Vg(iArr, iM369partitionoBK06Vg, i2);
        }
    }

    /* JADX INFO: renamed from: partition--nroSd4, reason: not valid java name */
    private static final int m366partitionnroSd4(long[] jArr, int i, int i2) {
        long jM252getimpl = ULongArray.m252getimpl(jArr, (i + i2) / 2);
        while (i <= i2) {
            while (UnsignedKt.ulongCompare(ULongArray.m252getimpl(jArr, i), jM252getimpl) < 0) {
                i++;
            }
            while (UnsignedKt.ulongCompare(ULongArray.m252getimpl(jArr, i2), jM252getimpl) > 0) {
                i2--;
            }
            if (i <= i2) {
                long jM252getimpl2 = ULongArray.m252getimpl(jArr, i);
                ULongArray.m257setk8EXiF4(jArr, i, ULongArray.m252getimpl(jArr, i2));
                ULongArray.m257setk8EXiF4(jArr, i2, jM252getimpl2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: quickSort--nroSd4, reason: not valid java name */
    private static final void m370quickSortnroSd4(long[] jArr, int i, int i2) {
        int iM366partitionnroSd4 = m366partitionnroSd4(jArr, i, i2);
        int i3 = iM366partitionnroSd4 - 1;
        if (i < i3) {
            m370quickSortnroSd4(jArr, i, i3);
        }
        if (iM366partitionnroSd4 < i2) {
            m370quickSortnroSd4(jArr, iM366partitionnroSd4, i2);
        }
    }

    /* JADX INFO: renamed from: sortArray-GBYM_sE, reason: not valid java name */
    public static final void m375sortArrayGBYM_sE(byte[] array) {
        Intrinsics.checkParameterIsNotNull(array, "array");
        m371quickSort4UcCI2c(array, 0, UByteArray.m115getSizeimpl(array) - 1);
    }

    /* JADX INFO: renamed from: sortArray-rL5Bavg, reason: not valid java name */
    public static final void m377sortArrayrL5Bavg(short[] array) {
        Intrinsics.checkParameterIsNotNull(array, "array");
        m372quickSortAa5vz7o(array, 0, UShortArray.m348getSizeimpl(array) - 1);
    }

    /* JADX INFO: renamed from: sortArray--ajY-9A, reason: not valid java name */
    public static final void m374sortArrayajY9A(int[] array) {
        Intrinsics.checkParameterIsNotNull(array, "array");
        m373quickSortoBK06Vg(array, 0, UIntArray.m184getSizeimpl(array) - 1);
    }

    /* JADX INFO: renamed from: sortArray-QwZRm1k, reason: not valid java name */
    public static final void m376sortArrayQwZRm1k(long[] array) {
        Intrinsics.checkParameterIsNotNull(array, "array");
        m370quickSortnroSd4(array, 0, ULongArray.m253getSizeimpl(array) - 1);
    }
}

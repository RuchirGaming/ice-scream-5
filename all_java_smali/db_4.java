package com.google.android.play.core.assetpacks;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Base64;
import com.google.android.exoplayer2.C;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class db {
    private static a a;

    static String a(List<File> list) throws NoSuchAlgorithmException, IOException {
        int i;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA256");
        byte[] bArr = new byte[8192];
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            FileInputStream fileInputStream = new FileInputStream(it.next());
            do {
                try {
                    i = fileInputStream.read(bArr);
                    if (i > 0) {
                        messageDigest.update(bArr, 0, i);
                    }
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        com.google.android.play.core.internal.cj.a(th, th2);
                    }
                    throw th;
                }
            } while (i != -1);
            fileInputStream.close();
        }
        return Base64.encodeToString(messageDigest.digest(), 11);
    }

    static AssetLocation b(String str, String str2) throws IOException {
        Long lValueOf;
        int i;
        com.google.android.play.core.internal.aw.c(str != null, "Attempted to get file location from a null apk path.");
        com.google.android.play.core.internal.aw.c(str2 != null, String.format("Attempted to get file location in apk %s with a null file path.", str));
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
        byte[] bArr = new byte[22];
        randomAccessFile.seek(randomAccessFile.length() - 22);
        randomAccessFile.readFully(bArr);
        bj bjVarK = c(bArr, 0) == 1347093766 ? k(bArr) : null;
        byte b = 5;
        if (bjVarK == null) {
            long length = randomAccessFile.length() - 22;
            long j = (-65536) + length;
            if (j < 0) {
                j = 0;
            }
            int iMin = (int) Math.min(PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID, randomAccessFile.length());
            byte[] bArr2 = new byte[iMin];
            byte[] bArr3 = new byte[22];
            loop0: while (true) {
                long jMax = Math.max(3 + (length - ((long) iMin)), j);
                randomAccessFile.seek(jMax);
                randomAccessFile.readFully(bArr2);
                for (int i2 = iMin - 4; i2 >= 0; i2 -= 4) {
                    byte b2 = bArr2[i2];
                    if (b2 == b) {
                        i = 2;
                    } else if (b2 == 6) {
                        i = 3;
                    } else if (b2 != 75) {
                        i = b2 != 80 ? -1 : 0;
                    } else {
                        i = 1;
                    }
                    if (i >= 0 && i2 >= i && c(bArr2, i2 - i) == 1347093766) {
                        randomAccessFile.seek((jMax + ((long) i2)) - ((long) i));
                        randomAccessFile.readFully(bArr3);
                        bjVarK = k(bArr3);
                        break loop0;
                    }
                    b = 5;
                }
                if (jMax == j) {
                    throw new ZipException(String.format("End Of Central Directory signature not found in APK %s", str));
                }
                length = jMax;
            }
        }
        long jE = bjVarK.a;
        byte[] bytes = str2.getBytes(C.UTF8_NAME);
        byte[] bArr4 = new byte[46];
        byte[] bArr5 = new byte[str2.length()];
        int i3 = 0;
        while (true) {
            if (i3 >= bjVarK.b) {
                lValueOf = null;
                break;
            }
            randomAccessFile.seek(jE);
            randomAccessFile.readFully(bArr4);
            int iC = c(bArr4, 0);
            if (iC != 1347092738) {
                throw new ZipException(String.format("Missing central directory file header signature when looking for file %s in APK %s. Read %d entries out of %d. Found %d instead of the header signature %d.", str2, str, Integer.valueOf(i3), Integer.valueOf(bjVarK.b), Integer.valueOf(iC), 1347092738));
            }
            randomAccessFile.seek(jE + 28);
            int iE = e(bArr4, 28);
            if (iE == str2.length()) {
                randomAccessFile.seek(46 + jE);
                randomAccessFile.read(bArr5);
                if (Arrays.equals(bArr5, bytes)) {
                    lValueOf = Long.valueOf(d(bArr4, 42));
                    break;
                }
            }
            jE += (long) (iE + 46 + e(bArr4, 30) + e(bArr4, 32));
            i3++;
        }
        if (lValueOf == null) {
            return null;
        }
        long jLongValue = lValueOf.longValue();
        byte[] bArr6 = new byte[8];
        randomAccessFile.seek(22 + jLongValue);
        randomAccessFile.readFully(bArr6);
        return AssetLocation.a(str, jLongValue + 30 + ((long) e(bArr6, 4)) + ((long) e(bArr6, 6)), d(bArr6, 0));
    }

    static int c(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    static long d(byte[] bArr, int i) {
        return ((long) ((e(bArr, i + 2) << 16) | e(bArr, i))) & 4294967295L;
    }

    static int e(byte[] bArr, int i) {
        return ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255);
    }

    public static boolean f(int i) {
        return i == 1 || i == 7 || i == 2 || i == 3;
    }

    public static boolean g(int i) {
        return i == 5 || i == 6 || i == 4;
    }

    public static boolean h(int i) {
        return i == 2 || i == 7 || i == 3;
    }

    static boolean i(int i, int i2) {
        if (i == 5) {
            if (i2 != 5) {
                return true;
            }
            i = 5;
        }
        if (i == 6 && i2 != 6 && i2 != 5) {
            return true;
        }
        if (i == 4 && i2 != 4) {
            return true;
        }
        if (i == 3 && (i2 == 2 || i2 == 7 || i2 == 1 || i2 == 8)) {
            return true;
        }
        if (i == 2) {
            return i2 == 1 || i2 == 8;
        }
        return false;
    }

    static synchronized a j(Context context) {
        if (a == null) {
            bq bqVar = new bq(null);
            bqVar.b(new n(com.google.android.play.core.splitcompat.p.c(context)));
            a = bqVar.a();
        }
        return a;
    }

    private static bj k(byte[] bArr) {
        int iE = e(bArr, 10);
        d(bArr, 12);
        return new bj(d(bArr, 16), iE);
    }
}

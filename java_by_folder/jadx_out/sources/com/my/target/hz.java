package com.my.target;

import android.util.Base64OutputStream;
import com.google.android.exoplayer2.C;
import com.vungle.warren.model.AdvertisementDBAdapter;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.zip.DeflaterOutputStream;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class hz {
    public static String ag(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(AdvertisementDBAdapter.AdvertisementColumns.COLUMN_MD5);
            messageDigest.update(str.getBytes(Charset.forName(C.UTF8_NAME)));
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(String.format("%02X", Byte.valueOf(b)));
            }
            return sb.toString().toLowerCase(Locale.ROOT);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005d A[Catch: all -> 0x0065, TryCatch #3 {all -> 0x0065, blocks: (B:20:0x0058, B:22:0x005d, B:24:0x0062), top: B:43:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0062 A[Catch: all -> 0x0065, DONT_GENERATE, TRY_LEAVE, TryCatch #3 {all -> 0x0065, blocks: (B:20:0x0058, B:22:0x005d, B:24:0x0062), top: B:43:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x006e A[Catch: all -> 0x0076, TryCatch #4 {all -> 0x0076, blocks: (B:28:0x0069, B:30:0x006e, B:32:0x0073), top: B:45:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0073 A[Catch: all -> 0x0076, FINALLY_INSNS, TRY_LEAVE, TryCatch #4 {all -> 0x0076, blocks: (B:28:0x0069, B:30:0x006e, B:32:0x0073), top: B:45:0x0069 }] */
    public static String ah(String str) {
        Base64OutputStream base64OutputStream;
        DeflaterOutputStream deflaterOutputStream;
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                base64OutputStream = new Base64OutputStream(byteArrayOutputStream2, 0);
                try {
                    deflaterOutputStream = new DeflaterOutputStream(base64OutputStream);
                    try {
                        deflaterOutputStream.write(str.getBytes());
                        deflaterOutputStream.close();
                        String strReplaceAll = byteArrayOutputStream2.toString().replaceAll("\n", "");
                        try {
                            deflaterOutputStream.close();
                            base64OutputStream.close();
                            byteArrayOutputStream2.close();
                        } catch (Throwable unused) {
                        }
                        return strReplaceAll;
                    } catch (Throwable th) {
                        th = th;
                        byteArrayOutputStream = byteArrayOutputStream2;
                        try {
                            ae.a("cannot obtain bidder token: " + th.getMessage());
                            if (deflaterOutputStream != null) {
                                try {
                                    deflaterOutputStream.close();
                                    if (base64OutputStream != null) {
                                        base64OutputStream.close();
                                    }
                                    if (byteArrayOutputStream != null) {
                                    }
                                } catch (Throwable unused2) {
                                    return "";
                                }
                            } else {
                                if (base64OutputStream != null) {
                                    base64OutputStream.close();
                                }
                                if (byteArrayOutputStream != null) {
                                }
                            }
                            return "";
                        } finally {
                            if (deflaterOutputStream != null) {
                                try {
                                    deflaterOutputStream.close();
                                    if (base64OutputStream != null) {
                                        base64OutputStream.close();
                                    }
                                    if (byteArrayOutputStream != null) {
                                        byteArrayOutputStream.close();
                                    }
                                } catch (Throwable unused3) {
                                }
                            } else {
                                if (base64OutputStream != null) {
                                    base64OutputStream.close();
                                }
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    deflaterOutputStream = null;
                }
            } catch (Throwable th3) {
                th = th3;
                base64OutputStream = null;
                deflaterOutputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            base64OutputStream = null;
            deflaterOutputStream = null;
        }
    }
}

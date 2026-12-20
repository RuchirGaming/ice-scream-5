package com.google.android.play.core.assetpacks;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.SequenceInputStream;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class bt {
    private static final com.google.android.play.core.internal.ag a = new com.google.android.play.core.internal.ag("ExtractChunkTaskHandler");
    private final byte[] b = new byte[8192];
    private final bb c;
    private final com.google.android.play.core.internal.ck<w> d;
    private final com.google.android.play.core.internal.ck<aw> e;
    private final bz f;

    bt(bb bbVar, com.google.android.play.core.internal.ck<w> ckVar, com.google.android.play.core.internal.ck<aw> ckVar2, bz bzVar) {
        this.c = bbVar;
        this.d = ckVar;
        this.e = ckVar2;
        this.f = bzVar;
    }

    private final File b(bs bsVar) {
        File fileH = this.c.h(bsVar.k, bsVar.a, bsVar.b, bsVar.c);
        if (!fileH.exists()) {
            fileH.mkdirs();
        }
        return fileH;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0179  */
    public final void a(bs bsVar) {
        InputStream sequenceInputStream;
        dy dyVarA;
        File fileJ;
        long length;
        int iMin;
        int iMax;
        long j;
        ds dsVar = new ds(this.c, bsVar.k, bsVar.a, bsVar.b, bsVar.c);
        File fileO = this.c.o(bsVar.k, bsVar.a, bsVar.b, bsVar.c);
        if (!fileO.exists()) {
            fileO.mkdirs();
        }
        try {
            InputStream inputStream = bsVar.i;
            InputStream gZIPInputStream = bsVar.d != 1 ? inputStream : new GZIPInputStream(inputStream, 8192);
            try {
                if (bsVar.e > 0) {
                    dr drVarE = dsVar.e();
                    int iE = drVarE.e();
                    int i = bsVar.e;
                    if (iE != i - 1) {
                        throw new bv(String.format("Trying to resume with chunk number %s when previously processed chunk was number %s.", Integer.valueOf(i), Integer.valueOf(drVarE.e())), bsVar.j);
                    }
                    int iA = drVarE.a();
                    if (iA == 1) {
                        a.a("Resuming zip entry from last chunk during file %s.", drVarE.b());
                        File file = new File(drVarE.b());
                        if (!file.exists()) {
                            throw new bv("Partial file specified in checkpoint does not exist. Corrupt directory.", bsVar.j);
                        }
                        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                        randomAccessFile.seek(drVarE.c());
                        long jD = drVarE.d();
                        while (true) {
                            iMin = (int) Math.min(jD, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
                            iMax = Math.max(gZIPInputStream.read(this.b, 0, iMin), 0);
                            if (iMax > 0) {
                                randomAccessFile.write(this.b, 0, iMax);
                            }
                            j = jD - ((long) iMax);
                            if (j <= 0 || iMax <= 0) {
                                break;
                                break;
                            }
                            jD = j;
                        }
                        long length2 = randomAccessFile.length();
                        randomAccessFile.close();
                        if (iMax != iMin) {
                            a.a("Chunk has ended while resuming the previous chunks file content.", new Object[0]);
                            dsVar.a(file.getCanonicalPath(), length2, j, bsVar.e);
                        } else {
                            sequenceInputStream = gZIPInputStream;
                        }
                    } else if (iA == 2) {
                        a.a("Resuming zip entry from last chunk during local file header.", new Object[0]);
                        File fileN = this.c.n(bsVar.k, bsVar.a, bsVar.b, bsVar.c);
                        if (!fileN.exists()) {
                            throw new bv("Checkpoint extension file not found.", bsVar.j);
                        }
                        sequenceInputStream = new SequenceInputStream(new FileInputStream(fileN), gZIPInputStream);
                    } else {
                        if (iA != 3) {
                            throw new bv(String.format("Slice checkpoint file corrupt. Unexpected FileExtractionStatus %s.", Integer.valueOf(drVarE.a())), bsVar.j);
                        }
                        a.a("Resuming central directory from last chunk.", new Object[0]);
                        dsVar.f(gZIPInputStream, drVarE.c());
                        if (!bsVar.a()) {
                            throw new bv("Chunk has ended twice during central directory. This should not be possible with chunk sizes of 50MB.", bsVar.j);
                        }
                    }
                    sequenceInputStream = null;
                } else {
                    sequenceInputStream = gZIPInputStream;
                }
                if (sequenceInputStream != null) {
                    bm bmVar = new bm(sequenceInputStream);
                    File fileB = b(bsVar);
                    do {
                        dyVarA = bmVar.a();
                        if (!dyVarA.g() && !bmVar.c()) {
                            if (!dyVarA.c() || dyVarA.b()) {
                                dsVar.h(dyVarA.i(), bmVar);
                            } else {
                                dsVar.g(dyVarA.i());
                                File file2 = new File(fileB, dyVarA.d());
                                file2.getParentFile().mkdirs();
                                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                int i2 = bmVar.read(this.b);
                                while (i2 > 0) {
                                    fileOutputStream.write(this.b, 0, i2);
                                    i2 = bmVar.read(this.b);
                                }
                                fileOutputStream.close();
                            }
                        }
                        if (bmVar.b()) {
                            break;
                        }
                    } while (!bmVar.c());
                    if (bmVar.c()) {
                        a.a("Writing central directory metadata.", new Object[0]);
                        dsVar.h(dyVarA.i(), sequenceInputStream);
                    }
                    if (!bsVar.a()) {
                        if (dyVarA.g()) {
                            a.a("Writing slice checkpoint for partial local file header.", new Object[0]);
                            dsVar.b(dyVarA.i(), bsVar.e);
                        } else if (bmVar.c()) {
                            a.a("Writing slice checkpoint for central directory.", new Object[0]);
                            dsVar.c(bsVar.e);
                        } else {
                            if (dyVarA.f() == 0) {
                                a.a("Writing slice checkpoint for partial file.", new Object[0]);
                                fileJ = new File(b(bsVar), dyVarA.d());
                                length = dyVarA.e() - bmVar.d();
                                if (fileJ.length() != length) {
                                    throw new bv("Partial file is of unexpected size.");
                                }
                            } else {
                                a.a("Writing slice checkpoint for partial unextractable file.", new Object[0]);
                                fileJ = dsVar.j();
                                length = fileJ.length();
                            }
                            dsVar.a(fileJ.getCanonicalPath(), length, bmVar.d(), bsVar.e);
                        }
                    }
                }
                gZIPInputStream.close();
                if (bsVar.a()) {
                    try {
                        dsVar.d(bsVar.e);
                    } catch (IOException e) {
                        a.b("Writing extraction finished checkpoint failed with %s.", e.getMessage());
                        throw new bv("Writing extraction finished checkpoint failed.", e, bsVar.j);
                    }
                }
                a.d("Extraction finished for chunk %s of slice %s of pack %s of session %s.", Integer.valueOf(bsVar.e), bsVar.c, bsVar.k, Integer.valueOf(bsVar.j));
                this.d.a().e(bsVar.j, bsVar.k, bsVar.c, bsVar.e);
                try {
                    bsVar.i.close();
                } catch (IOException unused) {
                    a.e("Could not close file for chunk %s of slice %s of pack %s.", Integer.valueOf(bsVar.e), bsVar.c, bsVar.k);
                }
                if (bsVar.h == 3) {
                    aw awVarA = this.e.a();
                    String str = bsVar.k;
                    long j2 = bsVar.g;
                    awVarA.b(AssetPackState.b(str, 3, 0, j2, j2, this.f.c(str, bsVar), 1));
                }
            } catch (Throwable th) {
                try {
                    gZIPInputStream.close();
                    throw th;
                } catch (Throwable th2) {
                    com.google.android.play.core.internal.cj.a(th, th2);
                    throw th;
                }
            }
        } catch (IOException e2) {
            a.b("IOException during extraction %s.", e2.getMessage());
            throw new bv(String.format("Error extracting chunk %s of slice %s of pack %s of session %s.", Integer.valueOf(bsVar.e), bsVar.c, bsVar.k, Integer.valueOf(bsVar.j)), e2, bsVar.j);
        }
    }
}

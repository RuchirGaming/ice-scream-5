package com.google.android.play.core.internal;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.util.Log;
import com.google.android.play.core.splitcompat.SplitCompat;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class at implements com.google.android.play.core.splitinstall.f {
    private final Context a;
    private final com.google.android.play.core.splitcompat.c b;
    private final au c;
    private final Executor d;
    private final com.google.android.play.core.splitcompat.p e;

    public at(Context context, Executor executor, au auVar, com.google.android.play.core.splitcompat.c cVar, com.google.android.play.core.splitcompat.p pVar) {
        this.a = context;
        this.b = cVar;
        this.c = auVar;
        this.d = executor;
        this.e = pVar;
    }

    static /* synthetic */ void c(at atVar, com.google.android.play.core.splitinstall.d dVar) {
        try {
            if (SplitCompat.a(com.google.android.play.core.splitcompat.p.c(atVar.a))) {
                Log.i("SplitCompat", "Splits installed.");
                dVar.a();
            } else {
                Log.e("SplitCompat", "Emulating splits failed.");
                dVar.c(-12);
            }
        } catch (Exception e) {
            Log.e("SplitCompat", "Error emulating splits.", e);
            dVar.c(-12);
        }
    }

    static /* synthetic */ void d(at atVar, List list, com.google.android.play.core.splitinstall.d dVar) {
        Integer numE = atVar.e(list);
        if (numE == null) {
            return;
        }
        if (numE.intValue() == 0) {
            dVar.b();
        } else {
            dVar.c(numE.intValue());
        }
    }

    private final Integer e(List<Intent> list) {
        FileLock fileLockTryLock;
        try {
            FileChannel channel = new RandomAccessFile(this.b.f(), "rw").getChannel();
            Integer numValueOf = null;
            try {
                try {
                    fileLockTryLock = channel.tryLock();
                } catch (OverlappingFileLockException unused) {
                    fileLockTryLock = null;
                }
                if (fileLockTryLock != null) {
                    int i = 0;
                    try {
                        Log.i("SplitCompat", "Copying splits.");
                        for (Intent intent : list) {
                            String stringExtra = intent.getStringExtra("split_id");
                            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.a.getContentResolver().openAssetFileDescriptor(intent.getData(), "r");
                            File fileB = this.b.b(stringExtra);
                            if ((fileB.exists() && fileB.length() != assetFileDescriptorOpenAssetFileDescriptor.getLength()) || !fileB.exists()) {
                                if (this.b.c(stringExtra).exists()) {
                                    continue;
                                } else {
                                    BufferedInputStream bufferedInputStream = new BufferedInputStream(assetFileDescriptorOpenAssetFileDescriptor.createInputStream());
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(fileB);
                                        try {
                                            byte[] bArr = new byte[4096];
                                            while (true) {
                                                int i2 = bufferedInputStream.read(bArr);
                                                if (i2 <= 0) {
                                                    break;
                                                }
                                                fileOutputStream.write(bArr, 0, i2);
                                                try {
                                                    bufferedInputStream.close();
                                                } catch (Throwable th) {
                                                    cj.a(th, th);
                                                }
                                                throw th;
                                            }
                                            fileOutputStream.close();
                                            bufferedInputStream.close();
                                        } catch (Throwable th2) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (Throwable th3) {
                                                cj.a(th2, th3);
                                            }
                                            throw th2;
                                        }
                                    } catch (Throwable th4) {
                                        bufferedInputStream.close();
                                        throw th4;
                                    }
                                }
                            }
                        }
                        Log.i("SplitCompat", "Splits copied.");
                        try {
                            if (this.c.a()) {
                                Log.i("SplitCompat", "Splits verified.");
                            } else {
                                Log.e("SplitCompat", "Split verification failed.");
                                i = -11;
                            }
                        } catch (Exception e) {
                            Log.e("SplitCompat", "Error verifying splits.", e);
                        }
                    } catch (Exception e2) {
                        Log.e("SplitCompat", "Error copying splits.", e2);
                        i = -13;
                    }
                    numValueOf = Integer.valueOf(i);
                    fileLockTryLock.release();
                }
                if (channel != null) {
                    channel.close();
                }
                return numValueOf;
            } catch (Throwable th5) {
                if (channel != null) {
                    try {
                        channel.close();
                    } catch (Throwable th6) {
                        cj.a(th5, th6);
                    }
                }
                throw th5;
            }
        } catch (Exception e3) {
            Log.e("SplitCompat", "Error locking files.", e3);
            return -13;
        }
    }

    @Override // com.google.android.play.core.splitinstall.f
    public final void a(List<Intent> list, com.google.android.play.core.splitinstall.d dVar) {
        if (!SplitCompat.b()) {
            throw new IllegalStateException("Ingestion should only be called in SplitCompat mode.");
        }
        this.d.execute(new as(this, list, dVar));
    }
}

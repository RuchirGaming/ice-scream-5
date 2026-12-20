package com.fyber.inneractive.sdk.player.a;

import android.media.MediaExtractor;
import android.media.MediaPlayer;
import android.os.Build;
import com.fyber.inneractive.sdk.util.IAlog;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class i extends b {
    private final boolean a;

    protected i(boolean z) {
        this.a = z;
    }

    @Override // com.fyber.inneractive.sdk.player.a.b
    public final int a(a aVar) throws Throwable {
        FileInputStream fileInputStream;
        IOException e;
        int i = b.a.c;
        MediaPlayer mediaPlayer = new MediaPlayer();
        int i2 = 0;
        if (aVar.b()) {
            FileInputStream fileInputStream2 = null;
            try {
                fileInputStream = new FileInputStream(aVar.a());
                try {
                    try {
                        mediaPlayer.setDataSource(aVar.a().getAbsolutePath());
                        mediaPlayer.prepare();
                        if (mediaPlayer.getDuration() > 0) {
                            i = b.a.a;
                            if (mediaPlayer.getVideoWidth() > 0 && mediaPlayer.getVideoHeight() > 0) {
                                a("video.width", String.valueOf(mediaPlayer.getVideoWidth()));
                                a("video.height", String.valueOf(mediaPlayer.getVideoHeight()));
                            }
                            a("video.duration", String.valueOf(mediaPlayer.getDuration()));
                        }
                    } catch (IOException e2) {
                        e = e2;
                        IAlog.a("Exception raised while trying to open a cache candidate", e, new Object[0]);
                        if (aVar.c) {
                            i = b.a.b;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    m.a(fileInputStream2);
                    throw th;
                }
            } catch (IOException e3) {
                fileInputStream = null;
                e = e3;
            } catch (Throwable th2) {
                th = th2;
                m.a(fileInputStream2);
                throw th;
            }
            m.a(fileInputStream);
        }
        try {
            mediaPlayer.release();
        } catch (Throwable unused) {
        }
        boolean z = true;
        boolean z2 = !this.a || Build.VERSION.SDK_INT < 16;
        if (!z2 && i == b.a.a) {
            MediaExtractor mediaExtractor = new MediaExtractor();
            try {
                try {
                    mediaExtractor.setDataSource(aVar.a().getAbsolutePath());
                    while (true) {
                        if (i2 >= mediaExtractor.getTrackCount()) {
                            z = z2;
                            break;
                        }
                        String string = mediaExtractor.getTrackFormat(i2).getString("mime");
                        if (string != null && string.startsWith("video/")) {
                            break;
                        }
                        i2++;
                    }
                    try {
                        mediaExtractor.release();
                    } catch (Throwable unused2) {
                    }
                    z2 = z;
                } catch (Throwable unused3) {
                }
            } catch (Throwable unused4) {
                mediaExtractor.release();
            }
        }
        if (i != b.a.a || z2) {
            return i;
        }
        return aVar.c ? b.a.b : b.a.c;
    }
}

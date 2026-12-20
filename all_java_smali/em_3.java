package com.inmobi.media;

import android.media.MediaPlayer;

/* JADX INFO: compiled from: NativeMediaPlayer.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class em extends MediaPlayer {
    private static em e;
    public int a = 0;
    public int b = 0;
    private em c;
    private static final Object d = new Object();
    private static int f = 0;

    public static em a() {
        synchronized (d) {
            if (e != null) {
                em emVar = e;
                e = emVar.c;
                emVar.c = null;
                f--;
                return emVar;
            }
            return new em();
        }
    }

    public final void b() {
        if (3 == this.a) {
            return;
        }
        synchronized (d) {
            if (f < 5) {
                this.c = e;
                e = this;
                f++;
            }
        }
    }
}

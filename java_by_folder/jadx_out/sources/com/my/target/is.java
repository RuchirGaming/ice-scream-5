package com.my.target;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface is {

    public interface a {
        void A();

        void B();

        void C();

        void D();

        void a(float f, float f2);

        void d(float f);

        void e(String str);

        void onVideoCompleted();

        void y();

        void z();
    }

    void M();

    void N();

    void a(Uri uri, Context context);

    void a(fq fqVar);

    void a(a aVar);

    void da();

    void destroy();

    void dl();

    void fm();

    long getPosition();

    Uri getUri();

    boolean isMuted();

    boolean isPaused();

    boolean isPlaying();

    boolean isStarted();

    void pause();

    void resume();

    void seekTo(long j);

    void setVolume(float f);

    void stop();
}

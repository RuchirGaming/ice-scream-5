package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public interface QU {
    void A7l();

    boolean A7x();

    boolean A7y();

    boolean A8T();

    void ACn(boolean z, int i);

    void AEf(int i);

    void AEk(EnumC0835Pj enumC0835Pj, int i);

    void AEr(int i);

    void destroy();

    int getCurrentPosition();

    int getDuration();

    long getInitialBufferTime();

    EnumC0835Pj getStartReason();

    QW getState();

    int getVideoHeight();

    int getVideoWidth();

    View getView();

    float getVolume();

    void seekTo(int i);

    void setBackgroundPlaybackEnabled(boolean z);

    void setControlsAnchorView(View view);

    void setFullScreen(boolean z);

    void setRequestedVolume(float f);

    void setVideoMPD(@Nullable String str);

    void setVideoStateChangeListener(@Nullable QX qx);

    void setup(Uri uri);
}

package com.my.target;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.my.target.instreamads.InstreamAdPlayer;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class fl extends FrameLayout implements InstreamAdPlayer, is.a {
    private final fq gm;
    private InstreamAdPlayer.AdPlayerListener it;
    private boolean iu;
    private boolean iv;
    private iu iw;
    private int placeholderHeight;
    private int placeholderWidth;

    public fl(Context context) {
        this(context, null);
    }

    public fl(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public fl(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, new fq(context));
    }

    fl(Context context, AttributeSet attributeSet, int i, fq fqVar) {
        super(context, attributeSet, i);
        this.gm = fqVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        addView(fqVar, layoutParams);
    }

    @Override // com.my.target.is.a
    public void A() {
        this.iv = true;
        InstreamAdPlayer.AdPlayerListener adPlayerListener = this.it;
        if (adPlayerListener != null) {
            adPlayerListener.onAdVideoPaused();
        }
    }

    @Override // com.my.target.is.a
    public void B() {
        if (this.iv) {
            InstreamAdPlayer.AdPlayerListener adPlayerListener = this.it;
            if (adPlayerListener != null) {
                adPlayerListener.onAdVideoResumed();
            }
            this.iv = false;
        }
    }

    @Override // com.my.target.is.a
    public void C() {
    }

    @Override // com.my.target.is.a
    public void D() {
    }

    @Override // com.my.target.is.a
    public void a(float f, float f2) {
    }

    @Override // com.my.target.is.a
    public void d(float f) {
        InstreamAdPlayer.AdPlayerListener adPlayerListener = this.it;
        if (adPlayerListener != null) {
            adPlayerListener.onVolumeChanged(f);
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public void destroy() {
        iu iuVar = this.iw;
        if (iuVar != null) {
            iuVar.destroy();
        }
    }

    @Override // com.my.target.is.a
    public void e(String str) {
        InstreamAdPlayer.AdPlayerListener adPlayerListener = this.it;
        if (adPlayerListener != null) {
            adPlayerListener.onAdVideoError(str);
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public InstreamAdPlayer.AdPlayerListener getAdPlayerListener() {
        return this.it;
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public float getAdVideoDuration() {
        iu iuVar = this.iw;
        if (iuVar != null) {
            return iuVar.getDuration();
        }
        return 0.0f;
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public float getAdVideoPosition() {
        iu iuVar = this.iw;
        if (iuVar != null) {
            return iuVar.getPosition() / 1000.0f;
        }
        return 0.0f;
    }

    int getPlaceholderHeight() {
        return this.placeholderHeight;
    }

    int getPlaceholderWidth() {
        return this.placeholderWidth;
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public View getView() {
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:27:0x004f A[PHI: r9
      0x004f: PHI (r9v13 int) = (r9v9 int), (r9v9 int), (r9v22 int), (r9v22 int) binds: [B:35:0x0067, B:36:0x0069, B:24:0x0044, B:25:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0082 A[PHI: r9
      0x0082: PHI (r9v10 int) = (r9v6 int), (r9v6 int), (r9v19 int), (r9v19 int) binds: [B:41:0x0076, B:42:0x0078, B:29:0x0057, B:30:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int iRound;
        int iRound2;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode == 0) {
            mode = Integer.MIN_VALUE;
        }
        if (mode2 == 0) {
            mode2 = Integer.MIN_VALUE;
        }
        int i4 = this.placeholderHeight;
        if (i4 == 0 || (i3 = this.placeholderWidth) == 0) {
            super.onMeasure(i, i2);
            return;
        }
        float f = i3 / i4;
        float f2 = size2 != 0 ? size / size2 : 0.0f;
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (mode == Integer.MIN_VALUE && mode2 == Integer.MIN_VALUE) {
                if (f < f2) {
                    iRound2 = Math.round(size2 * f);
                    if (size <= 0 || iRound2 <= size) {
                        size = iRound2;
                    } else {
                        size2 = Math.round(size / f);
                    }
                } else {
                    iRound = Math.round(size / f);
                    if (size2 <= 0 || iRound <= size2) {
                        size2 = iRound;
                    } else {
                        size = Math.round(size2 * f);
                    }
                }
            } else if (mode == Integer.MIN_VALUE && mode2 == 1073741824) {
                iRound2 = Math.round(size2 * f);
                if (size <= 0 || iRound2 <= size) {
                    size = iRound2;
                } else {
                    size2 = Math.round(size / f);
                }
            } else if (mode == 1073741824 && mode2 == Integer.MIN_VALUE) {
                iRound = Math.round(size / f);
                if (size2 <= 0 || iRound <= size2) {
                    size2 = iRound;
                } else {
                    size = Math.round(size2 * f);
                }
            } else {
                size = 0;
                size2 = 0;
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // com.my.target.is.a
    public void onVideoCompleted() {
        InstreamAdPlayer.AdPlayerListener adPlayerListener = this.it;
        if (adPlayerListener != null) {
            adPlayerListener.onAdVideoCompleted();
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public void pauseAdVideo() {
        iu iuVar = this.iw;
        if (iuVar != null) {
            iuVar.pause();
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public void playAdVideo(Uri uri, int i, int i2) {
        this.placeholderWidth = i;
        this.placeholderHeight = i2;
        this.iu = false;
        if (this.iw == null) {
            iu iuVarAg = iu.ag(getContext());
            this.iw = iuVarAg;
            iuVarAg.a(this);
        }
        this.gm.d(i, i2);
        this.iw.a(uri, this.gm);
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public void playAdVideo(Uri uri, int i, int i2, float f) {
        playAdVideo(uri, i, i2);
        iu iuVar = this.iw;
        if (iuVar != null) {
            iuVar.seekTo((long) (f * 1000.0f));
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public void resumeAdVideo() {
        iu iuVar = this.iw;
        if (iuVar != null) {
            iuVar.resume();
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public void setAdPlayerListener(InstreamAdPlayer.AdPlayerListener adPlayerListener) {
        this.it = adPlayerListener;
    }

    void setVideoPlayer(iu iuVar) {
        this.iw = iuVar;
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public void setVolume(float f) {
        iu iuVar = this.iw;
        if (iuVar != null) {
            iuVar.setVolume(f);
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public void stopAdVideo() {
        iu iuVar = this.iw;
        if (iuVar != null) {
            iuVar.stop();
        }
    }

    @Override // com.my.target.is.a
    public void y() {
        InstreamAdPlayer.AdPlayerListener adPlayerListener = this.it;
        if (adPlayerListener != null) {
            adPlayerListener.onAdVideoStopped();
        }
    }

    @Override // com.my.target.is.a
    public void z() {
        InstreamAdPlayer.AdPlayerListener adPlayerListener;
        if (this.iu || (adPlayerListener = this.it) == null) {
            return;
        }
        adPlayerListener.onAdVideoStarted();
        this.iu = true;
    }
}

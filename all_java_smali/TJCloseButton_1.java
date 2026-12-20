package com.tapjoy;

import android.animation.Animator;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class TJCloseButton extends ImageButton {
    private static final String a = TJCloseButton.class.getSimpleName();
    private ClosePosition b;
    private boolean c;
    private boolean d;

    static /* synthetic */ boolean b(TJCloseButton tJCloseButton) {
        tJCloseButton.d = false;
        return false;
    }

    public enum ClosePosition {
        TOP_LEFT(new int[]{10, 9}),
        TOP_CENTER(new int[]{10, 14}),
        TOP_RIGHT(new int[]{10, 11}),
        CENTER(new int[]{13}),
        BOTTOM_LEFT(new int[]{12, 9}),
        BOTTOM_CENTER(new int[]{12, 14}),
        BOTTOM_RIGHT(new int[]{12, 11});

        final RelativeLayout.LayoutParams a;

        ClosePosition(int[] iArr) {
            double deviceScreenDensityScale = TapjoyConnectCore.getDeviceScreenDensityScale();
            Double.isNaN(deviceScreenDensityScale);
            int i = (int) (deviceScreenDensityScale * 75.0d);
            double deviceScreenDensityScale2 = TapjoyConnectCore.getDeviceScreenDensityScale();
            Double.isNaN(deviceScreenDensityScale2);
            this.a = new RelativeLayout.LayoutParams(i, (int) (deviceScreenDensityScale2 * 75.0d));
            for (int i2 : iArr) {
                this.a.addRule(i2);
            }
            int deviceScreenDensityScale3 = (int) (TapjoyConnectCore.getDeviceScreenDensityScale() * (-10.0f));
            this.a.setMargins(0, deviceScreenDensityScale3, deviceScreenDensityScale3, 0);
        }
    }

    public TJCloseButton(Context context) {
        this(context, ClosePosition.TOP_RIGHT);
    }

    public TJCloseButton(Context context, ClosePosition closePosition) {
        super(context);
        this.c = true;
        this.b = closePosition;
        setImageBitmap(TapjoyIcons.getCloseCircularImage(new TapjoyDisplayMetricsUtil(getContext()).getScreenDensityScale()));
        setScaleType(ImageView.ScaleType.FIT_XY);
        setBackgroundColor(ViewCompat.MEASURED_SIZE_MASK);
        setLayoutParams(this.b.a);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        if (Build.VERSION.SDK_INT >= 12) {
            setAlpha(0.0f);
            setVisibility(0);
            this.d = true;
            setClickable(false);
            new Handler().postDelayed(new Runnable() { // from class: com.tapjoy.TJCloseButton.1
                @Override // java.lang.Runnable
                public final void run() {
                    TJCloseButton.this.animate().alpha(1.0f).setDuration(500L).setListener(new Animator.AnimatorListener() { // from class: com.tapjoy.TJCloseButton.1.1
                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            TJCloseButton.this.setClickable(TJCloseButton.this.c);
                            TJCloseButton.b(TJCloseButton.this);
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            TJCloseButton.this.setClickable(TJCloseButton.this.c);
                            TJCloseButton.b(TJCloseButton.this);
                        }
                    });
                }
            }, 2000L);
        }
    }

    void setClickableRequested(boolean z) {
        this.c = z;
        if (this.d) {
            return;
        }
        setClickable(z);
    }
}

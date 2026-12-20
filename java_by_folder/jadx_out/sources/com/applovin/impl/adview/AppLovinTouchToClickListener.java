package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class AppLovinTouchToClickListener implements View.OnTouchListener {
    private final long a;
    private final int b;
    private final int c;
    private final ClickRecognitionState d;
    private long e;
    private PointF f;
    private boolean g;
    private final Context h;
    private final OnClickListener i;

    public enum ClickRecognitionState {
        DISABLED,
        ACTION_DOWN,
        ACTION_POINTER_UP,
        ACTION_UP
    }

    public interface OnClickListener {
        void onClick(View view, PointF pointF);
    }

    public AppLovinTouchToClickListener(com.applovin.impl.sdk.k kVar, Context context, OnClickListener onClickListener) {
        this(kVar, com.applovin.impl.sdk.c.b.aH, context, onClickListener);
    }

    public AppLovinTouchToClickListener(com.applovin.impl.sdk.k kVar, com.applovin.impl.sdk.c.b<Integer> bVar, Context context, OnClickListener onClickListener) {
        this.a = ((Long) kVar.a(com.applovin.impl.sdk.c.b.aF)).longValue();
        this.b = ((Integer) kVar.a(com.applovin.impl.sdk.c.b.aG)).intValue();
        this.c = AppLovinSdkUtils.dpToPx(context, ((Integer) kVar.a(com.applovin.impl.sdk.c.b.aJ)).intValue());
        this.d = ClickRecognitionState.values()[((Integer) kVar.a(bVar)).intValue()];
        this.h = context;
        this.i = onClickListener;
    }

    private float a(float f) {
        return f / this.h.getResources().getDisplayMetrics().density;
    }

    private float a(PointF pointF, PointF pointF2) {
        float f = pointF.x - pointF2.x;
        float f2 = pointF.y - pointF2.y;
        return a((float) Math.sqrt((f * f) + (f2 * f2)));
    }

    private void a(View view, MotionEvent motionEvent) {
        this.i.onClick(view, new PointF(motionEvent.getRawX(), motionEvent.getRawY()));
        this.g = true;
    }

    private boolean a(MotionEvent motionEvent) {
        if (this.c <= 0) {
            return true;
        }
        Point pointA = com.applovin.impl.sdk.utils.f.a(this.h);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int i = this.c;
        return rawX >= ((float) i) && rawY >= ((float) i) && rawX <= ((float) (pointA.x - this.c)) && rawY <= ((float) (pointA.y - this.c));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x006a  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 6 && !this.g && this.d == ClickRecognitionState.ACTION_POINTER_UP) {
                    a(view, motionEvent);
                }
            } else if (!this.g && this.d == ClickRecognitionState.ACTION_UP) {
                a(view, motionEvent);
            } else if (this.d == ClickRecognitionState.DISABLED) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.e;
                float fA = a(this.f, new PointF(motionEvent.getX(), motionEvent.getY()));
                if (!this.g) {
                    long j = this.a;
                    if ((j < 0 || jElapsedRealtime < j) && ((i = this.b) < 0 || fA < i)) {
                        a(view, motionEvent);
                    }
                }
            }
        } else if (this.d != ClickRecognitionState.ACTION_DOWN) {
            this.e = SystemClock.elapsedRealtime();
            this.f = new PointF(motionEvent.getX(), motionEvent.getY());
            this.g = false;
        } else if (a(motionEvent)) {
            a(view, motionEvent);
        }
        return true;
    }
}

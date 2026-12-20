package com.inmobi.media;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.core.view.ViewCompat;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: NativeTimerView.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class bs extends View {
    public long a;
    public long b;
    public ValueAnimator c;
    private Bitmap d;
    private Canvas e;
    private RectF f;
    private RectF g;
    private Rect h;
    private Paint i;
    private Paint j;
    private Paint k;
    private Paint l;
    private Paint m;
    private float n;
    private b o;

    /* JADX INFO: compiled from: NativeTimerView.java */
    public interface b {
        void a();
    }

    public bs(Context context) {
        this(context, (byte) 0);
    }

    private bs(Context context, byte b2) {
        this(context, (char) 0);
    }

    private bs(Context context, char c) {
        super(context, null, 0);
        this.a = 0L;
        Paint paint = new Paint();
        this.i = paint;
        paint.setAntiAlias(true);
        this.i.setColor(-723724);
        Paint paint2 = new Paint();
        this.m = paint2;
        paint2.setAntiAlias(true);
        this.m.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.m.setTextAlign(Paint.Align.CENTER);
        this.m.setAntiAlias(true);
        this.h = new Rect();
        Paint paint3 = new Paint();
        this.j = paint3;
        paint3.setAntiAlias(true);
        this.j.setColor(ViewCompat.MEASURED_STATE_MASK);
        Paint paint4 = new Paint();
        this.k = paint4;
        paint4.setAntiAlias(true);
        this.k.setColor(0);
        this.k.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint5 = new Paint();
        this.l = paint5;
        paint5.setStyle(Paint.Style.STROKE);
        this.l.setAntiAlias(true);
        this.l.setColor(ViewCompat.MEASURED_STATE_MASK);
    }

    public void setTimerEventsListener(b bVar) {
        this.o = bVar;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i != i3 || i2 != i4) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            this.d = bitmapCreateBitmap;
            bitmapCreateBitmap.eraseColor(0);
            this.e = new Canvas(this.d);
        }
        super.onSizeChanged(i, i2, i3, i4);
        float fA = hj.a((int) (getWidth() * 4.0f * 0.007f));
        float fA2 = hj.a((int) (getWidth() * 14.0f * 0.007f));
        float fA3 = hj.a((int) (getWidth() * 5.0f * 0.007f));
        float fA4 = hj.a((int) (getWidth() * 1.5f * 0.007f));
        this.f = new RectF(fA3, fA3, getWidth() - fA3, getHeight() - fA3);
        this.g = new RectF(this.f.left + fA, this.f.top + fA, this.f.right - fA, this.f.bottom - fA);
        this.l.setStrokeWidth(fA4);
        this.m.setTextSize(fA2);
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.e.drawColor(0, PorterDuff.Mode.CLEAR);
        int width = getWidth() / 2;
        int height = getHeight() / 2;
        int iMin = Math.min(width, height);
        int iA = hj.a((int) (getWidth() * 7.0f * 0.007f));
        float f = width;
        float f2 = height;
        canvas.drawCircle(f, f2, iMin, this.i);
        canvas.drawCircle(f, f2, iMin - iA, this.l);
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            int currentPlayTime = (int) (this.a - (valueAnimator.getCurrentPlayTime() / 1000));
            if (((Float) this.c.getAnimatedValue()).floatValue() >= 1.0d) {
                currentPlayTime = 0;
            }
            Paint paint = this.m;
            Rect rect = this.h;
            String strValueOf = String.valueOf(currentPlayTime);
            paint.getTextBounds(strValueOf, 0, strValueOf.length(), rect);
            canvas.drawText(strValueOf, getWidth() / 2, (getHeight() / 2) + (((paint.descent() - paint.ascent()) / 2.0f) - paint.descent()), paint);
            if (((Float) this.c.getAnimatedValue()).floatValue() >= 1.0d) {
                c();
            }
        }
        float f3 = this.n;
        if (f3 > 0.0f) {
            this.e.drawArc(this.f, 270.0f, f3, true, this.j);
            this.e.drawOval(this.g, this.k);
        }
        canvas.drawBitmap(this.d, 0.0f, 0.0f, (Paint) null);
    }

    public void setTimerValue(long j) {
        this.a = j;
    }

    /* JADX INFO: compiled from: NativeTimerView.java */
    public static class a implements ValueAnimator.AnimatorUpdateListener {
        public WeakReference<bs> a;

        public a(bs bsVar) {
            this.a = new WeakReference<>(bsVar);
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            bs bsVar = this.a.get();
            if (bsVar == null) {
                return;
            }
            int visibility = bsVar.getVisibility();
            if (visibility != 4 && visibility != 8) {
                bsVar.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
            } else if (((Float) valueAnimator.getAnimatedValue()).floatValue() >= 1.0d) {
                bsVar.c();
            }
        }
    }

    public final void a() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.c = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(TimeUnit.SECONDS.toMillis(this.a));
        this.c.setInterpolator(new LinearInterpolator());
        this.c.addUpdateListener(new a(this));
        this.c.start();
    }

    public final void b() {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.b = this.c.getCurrentPlayTime();
        this.c.cancel();
    }

    public final void a(float f) {
        this.n = f * 360.0f;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        b bVar = this.o;
        if (bVar != null) {
            bVar.a();
            this.c.cancel();
            this.c = null;
        }
    }
}

package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aas {

    private static final class a {
        static final int a = Color.parseColor("#cc000000");
    }

    public static final class f {
        public static View a(Context context) {
            e eVar = new e(context);
            FrameLayout frameLayout = new FrameLayout(context);
            int iA = fo.a(context, 25.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iA, iA);
            layoutParams.gravity = 17;
            int iA2 = fo.a(context, 10.0f);
            layoutParams.setMargins(iA2, iA2, iA2, iA2);
            frameLayout.addView(eVar, layoutParams);
            eVar.setTag(fn.a("close_button"));
            eVar.g = 1.0f;
            eVar.invalidate();
            return frameLayout;
        }
    }

    public static final class c {
        public static RelativeLayout a(Context context) {
            RelativeLayout relativeLayout = new RelativeLayout(context);
            relativeLayout.setBackgroundColor(0);
            return relativeLayout;
        }
    }

    public static final class d {
        public static RelativeLayout.LayoutParams a(Context context, ar arVar) {
            RelativeLayout.LayoutParams layoutParams;
            if (arVar != null) {
                layoutParams = a(context, arVar.b(context), arVar.a(context));
            } else {
                layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            }
            layoutParams.addRule(13);
            return layoutParams;
        }

        public static RelativeLayout.LayoutParams a(Context context, aa aaVar) {
            RelativeLayout.LayoutParams layoutParamsA = aaVar != null ? a(context, aaVar.t(), aaVar.u()) : new RelativeLayout.LayoutParams(-2, -2);
            layoutParamsA.addRule(13);
            return layoutParamsA;
        }

        public static RelativeLayout.LayoutParams a() {
            return new RelativeLayout.LayoutParams(-1, -1);
        }

        public static RelativeLayout.LayoutParams a(Context context, View view) {
            int iA = fo.a(context, 25.0f);
            int iA2 = fo.a(context, 45.0f);
            int i = iA2 >> 1;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iA2, iA2);
            layoutParams.addRule(7, view.getId());
            layoutParams.addRule(6, view.getId());
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            boolean z = true;
            boolean z2 = layoutParams2.width == -1 || layoutParams2.width + iA >= fo.a(context);
            if (layoutParams2.height != -1 && layoutParams2.height + iA < fo.b(context)) {
                z = false;
            }
            int i2 = (iA >> 1) - ((iA2 - iA) / 2);
            if (!z2 && !z) {
                i2 = -i;
            }
            layoutParams.setMargins(0, i2, i2, 0);
            return layoutParams;
        }

        private static RelativeLayout.LayoutParams a(Context context, int i, int i2) {
            return new RelativeLayout.LayoutParams(fo.a(context, i), fo.a(context, i2));
        }
    }

    static class e extends View {
        Paint a;
        Paint b;
        Paint c;
        int d;
        int e;
        int f;
        float g;
        private final aat h;

        public e(Context context) {
            super(context);
            this.d = a.a;
            this.e = a.a;
            this.f = -1;
            this.g = -1.0f;
            this.h = new aat(context);
            int i = a.a;
            this.e = i;
            a(i);
            Paint paint = new Paint(0);
            this.a = paint;
            paint.setAntiAlias(true);
            this.a.setStyle(Paint.Style.FILL);
            Paint paint2 = new Paint(0);
            this.b = paint2;
            paint2.setAntiAlias(true);
            this.b.setStrokeWidth(2.0f);
            this.b.setStyle(Paint.Style.STROKE);
            Paint paint3 = new Paint(0);
            this.c = paint3;
            paint3.setAntiAlias(true);
            this.c.setStyle(Paint.Style.STROKE);
            a();
        }

        private void a(int i) {
            int iA = fo.a(i, 20.0f);
            this.d = iA;
            if (fo.a(iA)) {
                b();
            } else {
                this.f = ViewCompat.MEASURED_STATE_MASK;
            }
        }

        @Override // android.view.View
        public final void setBackgroundColor(int i) {
            this.e = i;
            a(i);
            a();
            invalidate();
        }

        private void a() {
            this.a.setColor(this.d);
            this.b.setColor(this.f);
            this.c.setColor(this.f);
        }

        @Override // android.view.View
        protected final void onConfigurationChanged(Configuration configuration) {
            super.onConfigurationChanged(configuration);
            b();
            a();
            invalidate();
        }

        @Override // android.view.View
        protected final void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            canvas.drawColor(0);
            float fMin = Math.min(getWidth(), getHeight());
            float f = fMin / 2.0f;
            canvas.drawCircle(f, f, f, this.a);
            float f2 = fMin / 5.0f;
            float f3 = f - f2;
            float f4 = f2 + f;
            canvas.drawLine(f3, f3, f4, f4, this.b);
            canvas.drawLine(f3, f4, f4, f3, this.b);
            float f5 = this.g;
            if (f5 > 0.0f) {
                this.c.setStrokeWidth(f5);
                canvas.drawCircle(f, f, f - this.g, this.c);
            }
        }

        private void b() {
            if (this.h.a()) {
                this.f = -7829368;
            } else {
                this.f = -1;
            }
        }

        private void b(int i) {
            a(i);
            a();
            invalidate();
        }

        @Override // android.view.View
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                b(z.a.a);
            } else if (1 == motionEvent.getAction()) {
                b(this.e);
            }
            return super.onTouchEvent(motionEvent);
        }
    }

    public static final class b {
        public static final GradientDrawable a;
        public static final ColorDrawable b;

        static {
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor("#ff303030"), Color.parseColor("#ff181818"), Color.parseColor("#ff000000")});
            gradientDrawable.setCornerRadius(0.0f);
            a = gradientDrawable;
            b = new ColorDrawable(Color.parseColor("#ff000000"));
        }
    }
}

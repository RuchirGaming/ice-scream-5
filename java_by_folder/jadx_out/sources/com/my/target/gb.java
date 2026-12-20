package com.my.target;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class gb extends View {
    private static final Paint STAR_PAINT = new Paint();
    private static final Path jC = new Path();

    static {
        STAR_PAINT.setAntiAlias(true);
        STAR_PAINT.setStyle(Paint.Style.FILL);
        STAR_PAINT.setColor(-1);
    }

    public gb(Context context) {
        super(context);
    }

    private Path n(float f) {
        jC.reset();
        jC.setFillType(Path.FillType.EVEN_ODD);
        float f2 = 0.45f * f;
        Path path = jC;
        double d = f;
        double dSin = Math.sin(0.0d);
        Double.isNaN(d);
        Double.isNaN(d);
        float f3 = f * 2.0f;
        double dCos = Math.cos(0.0d);
        Double.isNaN(d);
        Double.isNaN(d);
        path.moveTo((float) ((dSin * d) + d), f3 - ((float) ((dCos * d) + d)));
        Path path2 = jC;
        double d2 = f2;
        double dSin2 = Math.sin(0.6283185307179586d);
        Double.isNaN(d2);
        Double.isNaN(d);
        float f4 = (float) ((dSin2 * d2) + d);
        double dCos2 = Math.cos(0.6283185307179586d);
        Double.isNaN(d2);
        Double.isNaN(d);
        path2.lineTo(f4, f3 - ((float) ((dCos2 * d2) + d)));
        for (int i = 1; i < 5; i++) {
            Path path3 = jC;
            double d3 = i;
            Double.isNaN(d3);
            double d4 = 1.2566370614359172d * d3;
            double dSin3 = Math.sin(d4);
            Double.isNaN(d);
            Double.isNaN(d);
            double dCos3 = Math.cos(d4);
            Double.isNaN(d);
            Double.isNaN(d);
            path3.lineTo((float) ((dSin3 * d) + d), f3 - ((float) ((dCos3 * d) + d)));
            Path path4 = jC;
            double d5 = d4 + 0.6283185307179586d;
            double dSin4 = Math.sin(d5);
            Double.isNaN(d2);
            Double.isNaN(d);
            double dCos4 = Math.cos(d5);
            Double.isNaN(d2);
            Double.isNaN(d);
            path4.lineTo((float) ((dSin4 * d2) + d), f3 - ((float) ((dCos4 * d2) + d)));
        }
        jC.close();
        return jC;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.drawPath(n(getMeasuredHeight() / 2.0f), STAR_PAINT);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i);
        if (size != 0 && size2 != 0) {
            size = Math.min(size, size2);
        } else if (size == 0) {
            size = size2;
        }
        setMeasuredDimension(size, size);
    }

    public void setColor(int i) {
        STAR_PAINT.setColor(i);
        invalidate();
    }
}

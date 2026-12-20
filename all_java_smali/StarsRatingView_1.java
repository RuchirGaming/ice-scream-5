package com.my.target.common.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.View;
import com.my.target.ae;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class StarsRatingView extends View {
    private static final float ACCURACY = 0.2f;
    private static final int GRAY = -3355444;
    private static final int ORANGE = -552162;
    private static final float RAY_LENGTH = 0.45f;
    private static final Paint STAR_PAINT;
    private boolean bitmapCreating;
    private float rating;
    private float starPadding;
    private int starSize;
    private Bitmap starsBitmap;

    static {
        Paint paint = new Paint();
        STAR_PAINT = paint;
        paint.setAntiAlias(true);
        STAR_PAINT.setStyle(Paint.Style.FILL);
    }

    public StarsRatingView(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createBitmap() {
        if (this.starSize <= 0) {
            return;
        }
        int iFloor = (int) Math.floor(this.rating);
        int iCeil = (int) Math.ceil(5.0f - this.rating);
        float f = iFloor;
        boolean z = this.rating - f >= ACCURACY;
        try {
            this.starsBitmap = Bitmap.createBitmap((int) ((this.starSize + this.starPadding) * 5.0f), this.starSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.starsBitmap);
            drawStars(0, this.starSize, ORANGE, canvas, iFloor);
            int i = this.starSize;
            int i2 = (int) (0 + ((i + this.starPadding) * f));
            drawStars(i2, i, GRAY, canvas, iCeil);
            if (z) {
                int i3 = this.starSize;
                float f2 = this.rating;
                double d = f2;
                double dFloor = Math.floor(f2);
                Double.isNaN(d);
                drawOrangePartStar(i2, i3, (float) (d - dFloor), canvas);
            }
            invalidate();
            this.bitmapCreating = false;
        } catch (OutOfMemoryError unused) {
            ae.a("Unable to create rating bitmap because of OOME");
        }
    }

    private void drawOrangePartStar(int i, int i2, float f, Canvas canvas) {
        STAR_PAINT.setColor(ORANGE);
        Path pathDrawStarPath = drawStarPath(0, i2 / 2, 1);
        float f2 = i2 * f;
        Rect rect = new Rect(i, 0, (int) (i + f2), i2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) f2, i2, Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCreateBitmap).drawPath(pathDrawStarPath, STAR_PAINT);
        canvas.drawBitmap(bitmapCreateBitmap, (Rect) null, rect, STAR_PAINT);
    }

    private Path drawStarPath(int i, float f, int i2) {
        Path path = new Path();
        path.setFillType(Path.FillType.EVEN_ODD);
        for (int i3 = 0; i3 < i2; i3++) {
            float f2 = i3;
            float f3 = i + f + (f2 * f * 2.0f) + (f2 * this.starPadding);
            float f4 = RAY_LENGTH * f;
            double d = f3;
            double d2 = f;
            double dSin = Math.sin(0.0d);
            Double.isNaN(d2);
            Double.isNaN(d);
            float f5 = 2.0f * f;
            double dCos = Math.cos(0.0d);
            Double.isNaN(d2);
            Double.isNaN(d2);
            path.moveTo((float) (d + (dSin * d2)), f5 - ((float) ((dCos * d2) + d2)));
            double d3 = f4;
            double dSin2 = Math.sin(0.6283185307179586d);
            Double.isNaN(d3);
            Double.isNaN(d);
            float f6 = (float) (d + (dSin2 * d3));
            double dCos2 = Math.cos(0.6283185307179586d);
            Double.isNaN(d3);
            Double.isNaN(d2);
            path.lineTo(f6, f5 - ((float) (d2 + (dCos2 * d3))));
            int i4 = 1;
            while (i4 < 5) {
                double d4 = d3;
                double d5 = i4;
                Double.isNaN(d5);
                double d6 = 1.2566370614359172d * d5;
                double dSin3 = Math.sin(d6);
                Double.isNaN(d2);
                Double.isNaN(d);
                double dCos3 = Math.cos(d6);
                Double.isNaN(d2);
                Double.isNaN(d2);
                path.lineTo((float) ((dSin3 * d2) + d), f5 - ((float) ((dCos3 * d2) + d2)));
                double d7 = d6 + 0.6283185307179586d;
                double dSin4 = Math.sin(d7);
                Double.isNaN(d4);
                Double.isNaN(d);
                double dCos4 = Math.cos(d7);
                Double.isNaN(d4);
                Double.isNaN(d2);
                path.lineTo((float) (d + (dSin4 * d4)), f5 - ((float) ((dCos4 * d4) + d2)));
                i4++;
                d3 = d4;
            }
        }
        path.close();
        return path;
    }

    private void drawStars(int i, int i2, int i3, Canvas canvas, int i4) {
        STAR_PAINT.setColor(i3);
        canvas.drawPath(drawStarPath(i, i2 / 2, i4), STAR_PAINT);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.rating > 0.0f) {
            Bitmap bitmap = this.starsBitmap;
            if (bitmap != null) {
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            } else {
                if (this.starSize <= 0 || this.bitmapCreating) {
                    return;
                }
                this.bitmapCreating = true;
                post(new Runnable() { // from class: com.my.target.common.views.StarsRatingView.1
                    @Override // java.lang.Runnable
                    public void run() {
                        StarsRatingView.this.createBitmap();
                    }
                });
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int size = this.starSize;
        if (size <= 0) {
            size = View.MeasureSpec.getSize(i2);
            this.starSize = size;
        }
        setMeasuredDimension((int) ((size * 5) + (this.starPadding * 4.0f)), size);
    }

    public void setRating(float f) {
        setContentDescription(Float.toString(f));
        if (f > 5.0f || f < 0.0f) {
            ae.a("Rating is out of bounds: " + f);
            this.rating = 0.0f;
        } else {
            this.rating = f;
        }
        invalidate();
    }

    public void setStarSize(int i) {
        this.starSize = i;
    }

    public void setStarsPadding(float f) {
        this.starPadding = f;
    }
}

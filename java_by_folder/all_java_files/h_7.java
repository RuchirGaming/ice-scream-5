package com.yandex.mobile.ads.nativeads.template;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.widget.TextView;
import com.yandex.mobile.ads.impl.fo;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class h extends TextView {
    private Rect a;
    private Paint b;
    private int c;
    private int d;

    public h(Context context) {
        super(context);
        this.a = new Rect();
        this.b = new Paint();
        this.c = fo.a(getContext(), 1.0f);
        this.d = fo.a(getContext(), 4.0f);
    }

    @Override // android.widget.TextView, android.view.View
    protected final void onDraw(Canvas canvas) {
        int iA = fo.a(getCurrentTextColor(), 85.0f);
        Paint paint = this.b;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.c);
        paint.setColor(iA);
        int lineCount = getLineCount();
        Layout layout = getLayout();
        for (int i = 0; i < lineCount; i++) {
            int lineBounds = getLineBounds(i, this.a);
            int lineStart = layout.getLineStart(i);
            int lineEnd = layout.getLineEnd(i);
            float primaryHorizontal = layout.getPrimaryHorizontal(lineStart);
            float primaryHorizontal2 = layout.getPrimaryHorizontal(lineEnd - 1) + (layout.getPrimaryHorizontal(lineStart + 1) - primaryHorizontal);
            int i2 = this.d;
            canvas.drawLine(primaryHorizontal, lineBounds + i2, primaryHorizontal2, lineBounds + i2, paint);
        }
        super.onDraw(canvas);
    }
}

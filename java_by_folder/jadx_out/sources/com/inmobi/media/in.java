package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: BitmapDetector.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class in {
    private static final String b = in.class.getSimpleName();
    public final WeakReference<View> a;
    private final WeakReference<a> c;
    private boolean d = false;
    private boolean e = false;

    /* JADX INFO: compiled from: BitmapDetector.java */
    public interface a {
        void k();

        void l();
    }

    static /* synthetic */ boolean c(in inVar) {
        inVar.d = true;
        return true;
    }

    static /* synthetic */ boolean e(in inVar) {
        inVar.e = true;
        return true;
    }

    public in(View view, a aVar) {
        this.c = new WeakReference<>(aVar);
        this.a = new WeakReference<>(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap b(final View view) throws IllegalStateException {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            throw new IllegalStateException();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        final Canvas canvas = new Canvas(bitmapCreateBitmap);
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        view.post(new Runnable() { // from class: com.inmobi.media.in.3
            @Override // java.lang.Runnable
            public final void run() {
                view.draw(canvas);
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException unused) {
        }
        return bitmapCreateBitmap;
    }
}

package com.inmobi.media;

import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: AnimatedDrawable.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ed implements ef {
    AnimatedImageDrawable a;
    private ef.a b;

    @Override // com.inmobi.media.ef
    public final void a(boolean z) {
    }

    @Override // com.inmobi.media.ef
    public final void e() {
    }

    public ed(String str) throws IOException {
        this.a = (AnimatedImageDrawable) ImageDecoder.decodeDrawable(ImageDecoder.createSource(new File(str)));
    }

    @Override // com.inmobi.media.ef
    public final void a() {
        this.a.registerAnimationCallback(new Animatable2.AnimationCallback() { // from class: com.inmobi.media.ed.1
            @Override // android.graphics.drawable.Animatable2.AnimationCallback
            public final void onAnimationStart(Drawable drawable) {
                super.onAnimationStart(drawable);
            }

            @Override // android.graphics.drawable.Animatable2.AnimationCallback
            public final void onAnimationEnd(Drawable drawable) {
                super.onAnimationEnd(drawable);
                ed.this.a.start();
            }
        });
        this.a.start();
    }

    @Override // com.inmobi.media.ef
    public final int b() {
        return this.a.getIntrinsicWidth();
    }

    @Override // com.inmobi.media.ef
    public final int c() {
        return this.a.getIntrinsicHeight();
    }

    @Override // com.inmobi.media.ef
    public final void a(Canvas canvas, float f, float f2) {
        canvas.translate(f, f2);
        this.a.draw(canvas);
    }

    @Override // com.inmobi.media.ef
    public final boolean d() {
        return this.a.isRunning();
    }

    @Override // com.inmobi.media.ef
    public final void a(ef.a aVar) {
        this.b = aVar;
    }
}

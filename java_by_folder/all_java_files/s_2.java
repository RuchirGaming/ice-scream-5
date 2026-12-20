package com.tapjoy.internal;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class s implements ay<Bitmap> {
    public static final s a = new s();

    @Override // com.tapjoy.internal.ba
    public final /* synthetic */ void a(OutputStream outputStream, Object obj) {
        if (!((Bitmap) obj).compress(Bitmap.CompressFormat.PNG, 100, outputStream)) {
            throw new RuntimeException();
        }
    }

    private s() {
    }

    @Override // com.tapjoy.internal.az
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Bitmap b(final InputStream inputStream) {
        try {
            return (Bitmap) x.a(new aw<Bitmap>() { // from class: com.tapjoy.internal.s.1
                @Override // com.tapjoy.internal.aw, java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    InputStream inputStream2 = inputStream;
                    if (inputStream2 instanceof ax) {
                        return BitmapFactory.decodeStream(inputStream2);
                    }
                    return BitmapFactory.decodeStream(new ax(inputStream));
                }
            });
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }
}

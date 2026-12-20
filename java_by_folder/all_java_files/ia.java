package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.widget.ImageView;
import com.my.target.common.models.ImageData;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ia {
    private static final WeakHashMap<ImageView, ImageData> pn = new WeakHashMap<>();
    private boolean eU;
    private final List<ImageData> po;
    private a pp;

    public interface a {
        void i(boolean z);
    }

    private ia(List<ImageData> list) {
        this.po = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(Bitmap bitmap, ImageView imageView) {
        if (imageView instanceof gc) {
            ((gc) imageView).b(bitmap, true);
        } else {
            imageView.setImageBitmap(bitmap);
        }
    }

    public static void a(ImageData imageData, ImageView imageView) {
        a(imageData, imageView, null);
    }

    public static void a(final ImageData imageData, ImageView imageView, final a aVar) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            ae.b("[ImageLoader] method loadAndDisplay called from worker thread");
            return;
        }
        if (pn.get(imageView) == imageData) {
            return;
        }
        pn.remove(imageView);
        if (imageData.getBitmap() != null) {
            a(imageData.getBitmap(), imageView);
            return;
        }
        pn.put(imageView, imageData);
        final WeakReference weakReference = new WeakReference(imageView);
        b(imageData).a(new a() { // from class: com.my.target.ia.1
            @Override // com.my.target.ia.a
            public void i(boolean z) {
                ImageView imageView2 = (ImageView) weakReference.get();
                if (imageView2 != null) {
                    if (imageData == ((ImageData) ia.pn.get(imageView2))) {
                        ia.pn.remove(imageView2);
                        Bitmap bitmap = imageData.getBitmap();
                        if (bitmap != null) {
                            ia.a(bitmap, imageView2);
                        }
                    }
                }
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.i(imageData.getBitmap() != null);
                }
            }
        }).Z(imageView.getContext());
    }

    public static ia b(ImageData imageData) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(imageData);
        return new ia(arrayList);
    }

    public static void b(ImageData imageData, ImageView imageView) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            ae.b("[ImageLoader] method cancel called from worker thread");
        } else if (pn.get(imageView) == imageData) {
            pn.remove(imageView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finish() {
        if (this.pp == null) {
            return;
        }
        af.c(new Runnable() { // from class: com.my.target.ia.3
            @Override // java.lang.Runnable
            public void run() {
                if (ia.this.pp != null) {
                    ia.this.pp.i(true);
                    ia.this.pp = null;
                }
            }
        });
    }

    public static ia g(List<ImageData> list) {
        return new ia(list);
    }

    public void Z(Context context) {
        if (this.po.isEmpty()) {
            finish();
        } else {
            final Context applicationContext = context.getApplicationContext();
            af.a(new Runnable() { // from class: com.my.target.ia.2
                @Override // java.lang.Runnable
                public void run() {
                    ia.this.aa(applicationContext);
                    ia.this.finish();
                }
            });
        }
    }

    public ia a(a aVar) {
        this.pp = aVar;
        return this;
    }

    public void aa(Context context) {
        Bitmap bitmapF;
        if (af.isMainThread()) {
            ae.b("[ImageLoader] method loadSync called from main thread");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        dc dcVarCG = this.eU ? dc.cG() : dc.cF();
        for (ImageData imageData : this.po) {
            if (imageData.getBitmap() == null && (bitmapF = dcVarCG.f(imageData.getUrl(), applicationContext)) != null) {
                imageData.setData(bitmapF);
                if (imageData.getHeight() == 0 || imageData.getWidth() == 0) {
                    imageData.setHeight(bitmapF.getHeight());
                    imageData.setWidth(bitmapF.getWidth());
                }
            }
        }
    }
}

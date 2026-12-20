package com.bytedance.sdk.openadsdk.j;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.adnet.core.l;
import com.bytedance.sdk.adnet.core.m;
import com.bytedance.sdk.adnet.face.IHttpStack;
import com.bytedance.sdk.openadsdk.core.n;

/* JADX INFO: compiled from: TTNetClient.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class e {
    private static volatile e a;
    private static IHttpStack c;
    private Context b = n.a();
    private volatile l d;
    private com.bytedance.sdk.adnet.b.b e;
    private volatile l f;
    private volatile l g;
    private com.bytedance.sdk.adnet.b.d h;
    private com.bytedance.sdk.openadsdk.j.a.b i;

    public static IHttpStack a() {
        return c;
    }

    public static void a(IHttpStack iHttpStack) {
        c = iHttpStack;
    }

    public static com.bytedance.sdk.adnet.core.e b() {
        return new com.bytedance.sdk.adnet.core.e();
    }

    public static e c() {
        if (a == null) {
            synchronized (e.class) {
                if (a == null) {
                    a = new e();
                }
            }
        }
        return a;
    }

    private e() {
    }

    public void a(String str, com.bytedance.sdk.adnet.b.b.a aVar) {
        if (this.e == null) {
            this.e = new com.bytedance.sdk.adnet.b.b(this.b, d());
        }
        this.e.a(str, aVar);
    }

    public l d() {
        if (this.d == null) {
            synchronized (e.class) {
                if (this.d == null) {
                    this.d = com.bytedance.sdk.adnet.a.a(this.b, a(), 2);
                }
            }
        }
        return this.d;
    }

    public l e() {
        if (this.g == null) {
            synchronized (e.class) {
                if (this.g == null) {
                    this.g = com.bytedance.sdk.adnet.a.a(this.b, (IHttpStack) null, 3);
                }
            }
        }
        return this.g;
    }

    public l f() {
        if (this.f == null) {
            synchronized (e.class) {
                if (this.f == null) {
                    this.f = com.bytedance.sdk.adnet.a.a(this.b, (IHttpStack) null, 2);
                }
            }
        }
        return this.f;
    }

    public com.bytedance.sdk.openadsdk.j.a.b g() {
        i();
        return this.i;
    }

    public com.bytedance.sdk.adnet.b.d h() {
        j();
        return this.h;
    }

    public void a(String str, ImageView imageView) {
        a(str, imageView, a(str, imageView, 0, 0));
    }

    public void a(String str, ImageView imageView, com.bytedance.sdk.adnet.b.d.e eVar) {
        j();
        this.h.a(str, eVar);
    }

    public static a a(String str, ImageView imageView, int i, int i2) {
        return new a(imageView, str, i, i2);
    }

    /* JADX INFO: compiled from: TTNetClient.java */
    static class a implements com.bytedance.sdk.adnet.b.d.e {
        private ImageView a;
        private final String b;
        private final int c;
        private final int d;

        @Override // com.bytedance.sdk.adnet.core.m.a
        public void a(m<Bitmap> mVar) {
        }

        @Override // com.bytedance.sdk.adnet.b.d.e
        public boolean a(byte[] bArr) {
            return false;
        }

        a(ImageView imageView, String str, int i, int i2) {
            this.a = imageView;
            this.b = str;
            this.c = i;
            this.d = i2;
            if (imageView != null) {
                imageView.setTag(1094453505, str);
            }
        }

        @Override // com.bytedance.sdk.adnet.b.d.e
        public void a() {
            int i;
            ImageView imageView = this.a;
            if ((imageView != null && (imageView.getContext() instanceof Activity) && ((Activity) this.a.getContext()).isFinishing()) || this.a == null || !c() || (i = this.c) == 0) {
                return;
            }
            this.a.setImageResource(i);
        }

        @Override // com.bytedance.sdk.adnet.b.d.e
        public void a(com.bytedance.sdk.adnet.b.d.c cVar, boolean z) {
            ImageView imageView = this.a;
            if ((imageView != null && (imageView.getContext() instanceof Activity) && ((Activity) this.a.getContext()).isFinishing()) || this.a == null || !c() || cVar.a() == null) {
                return;
            }
            this.a.setImageBitmap(cVar.a());
        }

        @Override // com.bytedance.sdk.adnet.b.d.e
        public void b() {
            this.a = null;
        }

        @Override // com.bytedance.sdk.adnet.core.m.a
        public void b(m<Bitmap> mVar) {
            ImageView imageView = this.a;
            if ((imageView != null && (imageView.getContext() instanceof Activity) && ((Activity) this.a.getContext()).isFinishing()) || this.a == null || this.d == 0 || !c()) {
                return;
            }
            this.a.setImageResource(this.d);
        }

        private boolean c() {
            Object tag;
            ImageView imageView = this.a;
            return (imageView == null || (tag = imageView.getTag(1094453505)) == null || !tag.equals(this.b)) ? false : true;
        }
    }

    private void i() {
        if (this.i == null) {
            this.i = new com.bytedance.sdk.openadsdk.j.a.b(d());
        }
    }

    private void j() {
        if (this.h == null) {
            this.h = new com.bytedance.sdk.adnet.b.d(d(), com.bytedance.sdk.openadsdk.j.a.a());
        }
    }
}

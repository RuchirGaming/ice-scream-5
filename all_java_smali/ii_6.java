package com.tapjoy.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ii extends ImageView implements Runnable {
    private ie a;
    private Bitmap b;
    private final Handler c;
    private boolean d;
    private boolean e;
    private boolean f;
    private Thread g;
    private b h;
    private long i;
    private a j;
    private final Runnable k;
    private final Runnable l;

    public interface a {
    }

    public interface b {
        Bitmap a();
    }

    static /* synthetic */ Bitmap b(ii iiVar) {
        iiVar.b = null;
        return null;
    }

    static /* synthetic */ ie c(ii iiVar) {
        iiVar.a = null;
        return null;
    }

    static /* synthetic */ Thread d(ii iiVar) {
        iiVar.g = null;
        return null;
    }

    static /* synthetic */ boolean e(ii iiVar) {
        iiVar.f = false;
        return false;
    }

    public ii(Context context) {
        super(context);
        this.c = new Handler(Looper.getMainLooper());
        this.h = null;
        this.i = -1L;
        this.j = null;
        this.k = new Runnable() { // from class: com.tapjoy.internal.ii.1
            @Override // java.lang.Runnable
            public final void run() {
                if (ii.this.b == null || ii.this.b.isRecycled()) {
                    return;
                }
                ii iiVar = ii.this;
                iiVar.setImageBitmap(iiVar.b);
            }
        };
        this.l = new Runnable() { // from class: com.tapjoy.internal.ii.2
            @Override // java.lang.Runnable
            public final void run() {
                ii.b(ii.this);
                ii.c(ii.this);
                ii.d(ii.this);
                ii.e(ii.this);
            }
        };
    }

    public final void a(ig igVar, byte[] bArr) {
        try {
            this.a = new ie(new ij(), igVar, ByteBuffer.wrap(bArr));
            if (this.d) {
                f();
            } else {
                d();
            }
        } catch (Exception unused) {
            this.a = null;
        }
    }

    public final void setBytes(byte[] bArr) {
        ie ieVar = new ie();
        this.a = ieVar;
        try {
            ieVar.a(bArr);
            if (this.d) {
                f();
            } else {
                d();
            }
        } catch (Exception unused) {
            this.a = null;
        }
    }

    public final long getFramesDisplayDuration() {
        return this.i;
    }

    public final void setFramesDisplayDuration(long j) {
        this.i = j;
    }

    public final void a() {
        this.d = true;
        f();
    }

    public final void b() {
        this.d = false;
        Thread thread = this.g;
        if (thread != null) {
            thread.interrupt();
            this.g = null;
        }
    }

    private void d() {
        if (this.a.a == 0 || !this.a.a() || this.d) {
            return;
        }
        this.e = true;
        f();
    }

    public final void c() {
        this.d = false;
        this.e = false;
        this.f = true;
        b();
        this.c.post(this.l);
    }

    private boolean e() {
        return (this.d || this.e) && this.a != null && this.g == null;
    }

    public final int getGifWidth() {
        return this.a.c.f;
    }

    public final int getGifHeight() {
        return this.a.c.g;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0013  */
    @Override // java.lang.Runnable
    public final void run() {
        long jNanoTime;
        do {
            if (!this.d && !this.e) {
                break;
            }
            ie ieVar = this.a;
            int i = -1;
            boolean z = true;
            int i2 = 0;
            if (ieVar.c.c > 0) {
                if (ieVar.a == ieVar.c.c - 1) {
                    ieVar.b++;
                }
                if (ieVar.c.m == -1 || ieVar.b <= ieVar.c.m) {
                    ieVar.a = (ieVar.a + 1) % ieVar.c.c;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            try {
                long jNanoTime2 = System.nanoTime();
                this.b = this.a.b();
                if (this.h != null) {
                    this.b = this.h.a();
                }
                jNanoTime = (System.nanoTime() - jNanoTime2) / 1000000;
                try {
                    this.c.post(this.k);
                } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException unused) {
                }
            } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException unused2) {
                jNanoTime = 0;
            }
            this.e = false;
            if (!this.d || !z) {
                this.d = false;
                break;
            }
            try {
                ie ieVar2 = this.a;
                if (ieVar2.c.c > 0 && ieVar2.a >= 0) {
                    int i3 = ieVar2.a;
                    if (i3 >= 0 && i3 < ieVar2.c.c) {
                        i = ieVar2.c.e.get(i3).i;
                    }
                    i2 = i;
                }
                int i4 = (int) (((long) i2) - jNanoTime);
                if (i4 > 0) {
                    Thread.sleep(this.i > 0 ? this.i : i4);
                }
            } catch (InterruptedException unused3) {
            }
        } while (this.d);
        if (this.f) {
            this.c.post(this.l);
        }
        this.g = null;
    }

    public final b getOnFrameAvailable() {
        return this.h;
    }

    public final void setOnFrameAvailable(b bVar) {
        this.h = bVar;
    }

    public final a getOnAnimationStop() {
        return this.j;
    }

    public final void setOnAnimationStop(a aVar) {
        this.j = aVar;
    }

    @Override // android.widget.ImageView, android.view.View
    protected final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    private void f() {
        if (e()) {
            Thread thread = new Thread(this);
            this.g = thread;
            thread.start();
        }
    }
}

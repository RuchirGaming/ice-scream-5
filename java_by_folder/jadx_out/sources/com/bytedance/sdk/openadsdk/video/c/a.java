package com.bytedance.sdk.openadsdk.video.c;

import android.content.Context;
import android.view.Surface;
import android.view.SurfaceHolder;

/* JADX INFO: compiled from: AbsMediaPlayer.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class a {
    private Surface b;
    private SurfaceHolder c;
    private Context g;
    private boolean d = false;
    private boolean e = false;
    private com.bytedance.sdk.openadsdk.video.b.a f = null;
    protected InterfaceC0084a a = null;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.video.c.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbsMediaPlayer.java */
    public interface InterfaceC0084a {
    }

    public abstract void a();

    public abstract void a(int i);

    public abstract void b();

    public abstract int c();

    public abstract long d();

    public void a(Surface surface) {
        this.b = surface;
    }

    public void a(SurfaceHolder surfaceHolder) {
        this.c = surfaceHolder;
    }

    public void a(boolean z) {
        this.d = z;
    }

    public void b(boolean z) {
        this.e = z;
    }

    public void a(com.bytedance.sdk.openadsdk.video.b.a aVar) {
        this.f = aVar;
    }

    public void a(Context context) {
        this.g = context;
    }

    public void a(InterfaceC0084a interfaceC0084a) {
        this.a = interfaceC0084a;
    }
}

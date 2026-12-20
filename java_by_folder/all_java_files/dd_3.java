package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: ViewableAd.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class dd {
    protected h a;
    a b;
    protected ez c;
    private WeakReference<View> d;

    public abstract View a(View view, ViewGroup viewGroup, boolean z);

    public abstract void a(byte b);

    public abstract void a(Context context, byte b);

    public abstract void a(View... viewArr);

    public View c() {
        return null;
    }

    public abstract void d();

    /* JADX INFO: compiled from: ViewableAd.java */
    public static abstract class a {
        public boolean a;

        public abstract View a(View view, ViewGroup viewGroup, boolean z, n nVar);

        public void a() {
            if (this.a) {
                return;
            }
            this.a = true;
        }
    }

    public dd(h hVar) {
        this.a = hVar;
        this.c = hVar.getAdConfig();
    }

    public a a() {
        return this.b;
    }

    protected final void a(View view) {
        this.d = new WeakReference<>(view);
    }

    public View b() {
        WeakReference<View> weakReference = this.d;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public void e() {
        WeakReference<View> weakReference = this.d;
        if (weakReference != null) {
            weakReference.clear();
        }
    }
}

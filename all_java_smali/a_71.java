package com.bytedance.sdk.openadsdk.component.reward.b;

import android.app.Activity;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.b.e;
import com.bytedance.sdk.openadsdk.core.e.i;

/* JADX INFO: compiled from: RewardFullAdType.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class a {
    protected Activity a;
    protected i b;
    protected int c;
    protected int d;
    protected int e;
    protected float f;
    protected String g;
    protected e h;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.b.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RewardFullAdType.java */
    public interface InterfaceC0056a {
        void a(boolean z);
    }

    public InterfaceC0056a a() {
        return null;
    }

    public abstract void a(FrameLayout frameLayout);

    public abstract void a(com.bytedance.sdk.openadsdk.component.reward.a.c cVar, com.bytedance.sdk.openadsdk.component.reward.view.c cVar2);

    public abstract boolean b();

    public abstract boolean c();

    public a(Activity activity, i iVar, int i, int i2) {
        this.a = activity;
        this.b = iVar;
        this.c = i;
        this.d = i2;
    }

    public final void a(int i) {
        this.e = i;
    }

    public final void a(float f) {
        this.f = f;
    }

    public final void a(String str) {
        this.g = str;
    }

    public final void a(e eVar) {
        this.h = eVar;
    }
}

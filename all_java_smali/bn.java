package com.my.target;

import android.content.Context;
import android.graphics.Rect;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class bn {
    private final Rect de;
    private final Rect df;
    private final Rect dg;
    private final Rect dh;
    private final Rect di;
    private final Rect dj;
    private final Rect dk;
    private final Rect dl;
    private final io uiUtils;

    private bn(Context context) {
        this(io.ae(context));
    }

    bn(io ioVar) {
        this.uiUtils = ioVar;
        this.de = new Rect();
        this.df = new Rect();
        this.dg = new Rect();
        this.dh = new Rect();
        this.di = new Rect();
        this.dj = new Rect();
        this.dk = new Rect();
        this.dl = new Rect();
    }

    private void a(Rect rect, Rect rect2) {
        rect2.set(this.uiUtils.N(rect.left), this.uiUtils.N(rect.top), this.uiUtils.N(rect.right), this.uiUtils.N(rect.bottom));
    }

    public static bn u(Context context) {
        return new bn(context);
    }

    public void a(int i, int i2) {
        this.de.set(0, 0, i, i2);
        a(this.de, this.df);
    }

    public void a(int i, int i2, int i3, int i4) {
        this.di.set(i, i2, i3, i4);
        a(this.di, this.dj);
    }

    public Rect aS() {
        return this.dh;
    }

    public Rect aT() {
        return this.dj;
    }

    public Rect aU() {
        return this.dl;
    }

    public Rect aV() {
        return this.df;
    }

    public void b(int i, int i2, int i3, int i4) {
        this.dg.set(i, i2, i3, i4);
        a(this.dg, this.dh);
    }

    public void c(int i, int i2, int i3, int i4) {
        this.dk.set(i, i2, i3, i4);
        a(this.dk, this.dl);
    }
}

package com.fyber.inneractive.sdk.m;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class g implements View.OnTouchListener {
    private final a a;
    private float b;
    private float c;
    private float d;

    interface a {
        void g();

        void h();

        void i();
    }

    g(a aVar, Context context) {
        this.a = aVar;
        this.d = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.a == null) {
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            this.a.h();
            this.b = motionEvent.getX();
            this.c = motionEvent.getY();
            return false;
        }
        if (motionEvent.getActionMasked() == 3) {
            this.a.i();
            this.c = -1.0f;
            this.b = -1.0f;
            return false;
        }
        if (motionEvent.getActionMasked() != 1) {
            return false;
        }
        float f = this.b;
        if (f < 0.0f || this.c < 0.0f) {
            return false;
        }
        float fRound = Math.round(Math.abs(f - motionEvent.getX()));
        float fRound2 = Math.round(Math.abs(this.c - motionEvent.getY()));
        float f2 = this.d;
        if (fRound < f2 && fRound2 < f2) {
            this.a.g();
        }
        this.b = -1.0f;
        this.c = -1.0f;
        return false;
    }
}

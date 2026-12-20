package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: HackTouchDelegate.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class l extends TouchDelegate {
    private View a;
    private Rect b;
    private Rect c;
    private boolean d;
    private int e;

    public l(Rect rect, View view) {
        super(rect, view);
        this.b = rect;
        this.e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        Rect rect2 = new Rect(rect);
        this.c = rect2;
        int i = this.e;
        rect2.inset(-i, -i);
        this.a = view;
    }

    @Override // android.view.TouchDelegate
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zContains;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z = true;
        if (action != 0) {
            if (action == 1 || action == 2) {
                boolean z2 = this.d;
                if (z2) {
                    zContains = this.c.contains(x, y);
                    z = z2;
                } else {
                    z = z2;
                }
            } else if (action != 3) {
                zContains = true;
                z = false;
            } else {
                boolean z3 = this.d;
                this.d = false;
                z = z3;
            }
            zContains = true;
        } else if (this.b.contains(x, y)) {
            this.d = true;
            zContains = true;
        } else {
            this.d = false;
            zContains = true;
            z = false;
        }
        if (!z) {
            return false;
        }
        View view = this.a;
        if (zContains) {
            motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
        } else {
            float f = -(this.e * 2);
            motionEvent.setLocation(f, f);
        }
        if (view.getVisibility() == 0) {
            return view.dispatchTouchEvent(motionEvent);
        }
        return false;
    }
}

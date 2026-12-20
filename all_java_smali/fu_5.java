package com.my.target;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class fu extends FrameLayout {
    private final int iV;
    private final BitmapDrawable iW;
    private final int iX;
    private final int iY;
    private final int iZ;
    private final Rect ja;
    private final Rect jb;
    private final Rect jc;
    private final Rect jd;
    private a je;
    private boolean jf;
    private boolean jg;
    private int jh;

    public interface a {
        void onClose();
    }

    public fu(Context context) {
        super(context);
        this.ja = new Rect();
        this.jb = new Rect();
        this.jc = new Rect();
        this.jd = new Rect();
        this.jh = 8388661;
        BitmapDrawable bitmapDrawable = new BitmapDrawable(fh.z(io.ae(context).L(30)));
        this.iW = bitmapDrawable;
        bitmapDrawable.setState(EMPTY_STATE_SET);
        this.iW.setCallback(this);
        this.iV = ViewConfiguration.get(context).getScaledTouchSlop();
        this.iX = io.c(50, context);
        this.iY = io.c(30, context);
        this.iZ = io.c(8, context);
        setWillNotDraw(false);
    }

    private void b(int i, Rect rect, Rect rect2) {
        Gravity.apply(this.jh, i, i, rect, rect2);
    }

    private void dV() {
        playSoundEffect(0);
        a aVar = this.je;
        if (aVar != null) {
            aVar.onClose();
        }
    }

    public void a(int i, Rect rect, Rect rect2) {
        int i2 = this.iY;
        Gravity.apply(i, i2, i2, rect, rect2);
    }

    boolean b(int i, int i2, int i3) {
        return i >= this.jb.left - i3 && i2 >= this.jb.top - i3 && i < this.jb.right + i3 && i2 < this.jb.bottom + i3;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.jf) {
            this.jf = false;
            this.ja.set(0, 0, getWidth(), getHeight());
            b(this.iX, this.ja, this.jb);
            this.jd.set(this.jb);
            Rect rect = this.jd;
            int i = this.iZ;
            rect.inset(i, i);
            b(this.iY, this.jd, this.jc);
            this.iW.setBounds(this.jc);
        }
        if (this.iW.isVisible()) {
            this.iW.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return false;
        }
        return b((int) motionEvent.getX(), (int) motionEvent.getY(), 0);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.jf = true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (!this.iW.isVisible() || !b(x, y, this.iV)) {
            super.onTouchEvent(motionEvent);
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.jg = true;
        } else if (action != 1) {
            if (action == 3) {
                this.jg = false;
            }
        } else if (this.jg) {
            dV();
            this.jg = false;
        }
        return true;
    }

    void setCloseBounds(Rect rect) {
        this.jb.set(rect);
    }

    public void setCloseGravity(int i) {
        this.jh = i;
    }

    public void setCloseVisible(boolean z) {
        io.b(this, z ? "close_button" : "closeable_layout");
        if (this.iW.setVisible(z, false)) {
            invalidate(this.jb);
        }
    }

    public void setOnCloseListener(a aVar) {
        this.je = aVar;
    }
}

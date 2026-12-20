package com.tapjoy.internal;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class iq extends RelativeLayout {
    private ht a;
    private a b;
    private z c;
    private int d;
    private int e;
    private ic f;
    private ArrayList<WeakReference<ii>> g;
    private ArrayList<WeakReference<ii>> h;

    public interface a {
        void a();

        void a(ib ibVar);
    }

    public iq(Context context, ht htVar, a aVar) {
        super(context);
        this.c = z.UNSPECIFIED;
        this.d = 0;
        this.e = 0;
        this.f = null;
        this.g = null;
        this.h = null;
        this.a = htVar;
        this.b = aVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.a();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected final void onMeasure(int i, int i2) {
        float f;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size >= size2) {
            if (this.c != z.LANDSCAPE) {
                this.c = z.LANDSCAPE;
                a();
            }
        } else if (this.c != z.PORTRAIT) {
            this.c = z.PORTRAIT;
            a();
        }
        if (this.d != size || this.e != size2) {
            this.d = size;
            this.e = size2;
            float f2 = size;
            float f3 = size2;
            ic icVar = this.f;
            float f4 = 0.0f;
            if (icVar == null || icVar.b == null) {
                f = 0.0f;
            } else {
                float f5 = ((this.f.b.y * f2) / this.f.b.x) / f3;
                if (f5 < 1.0f) {
                    float f6 = (this.f.b.y * f2) / this.f.b.x;
                    f = (f3 - f6) / 2.0f;
                    f3 = f6;
                } else {
                    if (f5 > 1.0f) {
                        float f7 = (this.f.b.x * f3) / this.f.b.y;
                        f4 = (f2 - f7) / 2.0f;
                        f2 = f7;
                    }
                    f = 0.0f;
                }
            }
            for (View view : ab.a(this)) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
                ib ibVar = (ib) view.getTag();
                float fA = ibVar.a.a(f2, f3);
                float fA2 = ibVar.b.a(f2, f3);
                float fA3 = ibVar.c.a(f2, f3);
                float fA4 = ibVar.d.a(f2, f3);
                int i3 = ibVar.e;
                int i4 = ibVar.f;
                if (i3 == 14) {
                    fA += (f2 - fA3) / 2.0f;
                    i3 = 9;
                }
                if (i4 == 15) {
                    fA2 += (f3 - fA4) / 2.0f;
                    i4 = 10;
                }
                layoutParams.addRule(i3, -1);
                layoutParams.addRule(i4, -1);
                layoutParams.width = Math.round(fA3);
                layoutParams.height = Math.round(fA4);
                if (i3 == 9) {
                    layoutParams.leftMargin = Math.round(fA + f4);
                } else if (i3 == 11) {
                    layoutParams.rightMargin = Math.round(fA + f4);
                }
                if (i4 == 10) {
                    layoutParams.topMargin = Math.round(fA2 + f);
                } else if (i4 == 12) {
                    layoutParams.bottomMargin = Math.round(fA2 + f);
                }
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    protected final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            ArrayList<WeakReference<ii>> arrayList = this.h;
            if (arrayList != null) {
                Iterator<WeakReference<ii>> it = arrayList.iterator();
                while (it.hasNext()) {
                    ii iiVar = it.next().get();
                    if (iiVar != null) {
                        iiVar.setVisibility(4);
                        iiVar.b();
                    }
                }
            }
            ArrayList<WeakReference<ii>> arrayList2 = this.g;
            if (arrayList2 != null) {
                Iterator<WeakReference<ii>> it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ii iiVar2 = it2.next().get();
                    if (iiVar2 != null) {
                        iiVar2.setVisibility(0);
                        iiVar2.a();
                    }
                }
                return;
            }
            return;
        }
        ArrayList<WeakReference<ii>> arrayList3 = this.g;
        if (arrayList3 != null) {
            Iterator<WeakReference<ii>> it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                ii iiVar3 = it3.next().get();
                if (iiVar3 != null) {
                    iiVar3.b();
                }
            }
        }
        ArrayList<WeakReference<ii>> arrayList4 = this.h;
        if (arrayList4 != null) {
            Iterator<WeakReference<ii>> it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                ii iiVar4 = it4.next().get();
                if (iiVar4 != null) {
                    iiVar4.b();
                }
            }
        }
    }

    private void a() {
        ic icVar = null;
        for (ic icVar2 : this.a.a) {
            if (icVar2.a == this.c) {
                icVar = icVar2;
                break;
            } else if (icVar2.a == z.UNSPECIFIED) {
                icVar = icVar2;
            }
        }
        removeAllViews();
        ArrayList<WeakReference<ii>> arrayList = this.g;
        if (arrayList != null) {
            Iterator<WeakReference<ii>> it = arrayList.iterator();
            while (it.hasNext()) {
                ii iiVar = it.next().get();
                if (iiVar != null) {
                    iiVar.c();
                }
            }
            this.g.clear();
        }
        ArrayList<WeakReference<ii>> arrayList2 = this.h;
        if (arrayList2 != null) {
            Iterator<WeakReference<ii>> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ii iiVar2 = it2.next().get();
                if (iiVar2 != null) {
                    iiVar2.c();
                }
            }
            this.h.clear();
        }
        if (icVar != null) {
            a(icVar);
        }
    }

    private void a(ic icVar) {
        ii iiVar;
        ii iiVar2;
        this.f = icVar;
        Context context = getContext();
        for (final ib ibVar : icVar.c) {
            final RelativeLayout relativeLayout = new RelativeLayout(context);
            if (ibVar.l.c != null) {
                ii iiVar3 = new ii(context);
                iiVar3.setScaleType(ImageView.ScaleType.FIT_XY);
                iiVar3.a(ibVar.l.d, ibVar.l.c);
                if (this.g == null) {
                    this.g = new ArrayList<>();
                }
                this.g.add(new WeakReference<>(iiVar3));
                iiVar = iiVar3;
            } else {
                iiVar = null;
            }
            if (ibVar.m == null || ibVar.m.c == null) {
                iiVar2 = null;
            } else {
                ii iiVar4 = new ii(context);
                iiVar4.setScaleType(ImageView.ScaleType.FIT_XY);
                iiVar4.a(ibVar.m.d, ibVar.m.c);
                if (this.h == null) {
                    this.h = new ArrayList<>();
                }
                this.h.add(new WeakReference<>(iiVar4));
                iiVar2 = iiVar4;
            }
            ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(0, 0);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            Bitmap bitmap = ibVar.l.b;
            Bitmap bitmap2 = ibVar.m != null ? ibVar.m.b : null;
            final BitmapDrawable bitmapDrawable = bitmap != null ? new BitmapDrawable((Resources) null, bitmap) : null;
            final BitmapDrawable bitmapDrawable2 = bitmap2 != null ? new BitmapDrawable((Resources) null, bitmap2) : null;
            if (bitmapDrawable != null) {
                aa.a(relativeLayout, bitmapDrawable);
            }
            if (iiVar != null) {
                relativeLayout.addView(iiVar, layoutParams2);
                iiVar.a();
            }
            if (iiVar2 != null) {
                relativeLayout.addView(iiVar2, layoutParams2);
                iiVar2.setVisibility(4);
            }
            final ii iiVar5 = iiVar2;
            final ii iiVar6 = iiVar;
            relativeLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.tapjoy.internal.iq.1
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    ii iiVar7;
                    if (motionEvent.getAction() == 0) {
                        if (iiVar5 != null || bitmapDrawable2 != null) {
                            ii iiVar8 = iiVar6;
                            if (iiVar8 != null) {
                                iiVar8.b();
                                iiVar6.setVisibility(4);
                            }
                            aa.a(view, null);
                        }
                        BitmapDrawable bitmapDrawable3 = bitmapDrawable2;
                        if (bitmapDrawable3 != null) {
                            aa.a(view, bitmapDrawable3);
                        } else {
                            ii iiVar9 = iiVar5;
                            if (iiVar9 != null) {
                                iiVar9.setVisibility(0);
                                iiVar5.a();
                            }
                        }
                    } else {
                        boolean z = true;
                        if (motionEvent.getAction() == 1) {
                            float x = motionEvent.getX();
                            float y = motionEvent.getY();
                            if (x >= 0.0f && x < view.getWidth() && y >= 0.0f && y < view.getHeight()) {
                                z = false;
                            }
                            if (z) {
                                BitmapDrawable bitmapDrawable4 = bitmapDrawable;
                                if (bitmapDrawable4 != null) {
                                    aa.a(view, bitmapDrawable4);
                                } else if (bitmapDrawable2 != null) {
                                    aa.a(view, null);
                                }
                            }
                            ii iiVar10 = iiVar5;
                            if (iiVar10 != null) {
                                iiVar10.b();
                                iiVar5.setVisibility(4);
                            }
                            if ((iiVar5 != null || bitmapDrawable2 != null) && (iiVar7 = iiVar6) != null && z) {
                                iiVar7.setVisibility(0);
                                iiVar6.a();
                            }
                        }
                    }
                    return false;
                }
            });
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.tapjoy.internal.iq.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ii iiVar7 = iiVar5;
                    if (iiVar7 != null) {
                        iiVar7.b();
                        relativeLayout.removeView(iiVar5);
                    }
                    ii iiVar8 = iiVar6;
                    if (iiVar8 != null) {
                        iiVar8.b();
                        relativeLayout.removeView(iiVar6);
                    }
                    iq.this.b.a(ibVar);
                }
            });
            relativeLayout.setTag(ibVar);
            addView(relativeLayout, layoutParams);
        }
    }
}

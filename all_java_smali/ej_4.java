package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;

/* JADX INFO: compiled from: NativeDataSource.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ej extends PagerAdapter implements ep {
    private static final String a = ej.class.getSimpleName();
    private static Handler e = new Handler(Looper.getMainLooper());
    private boolean b;
    private final bl c;
    private el d;
    private SparseArray<Runnable> f = new SparseArray<>();

    ej(bl blVar, el elVar) {
        this.c = blVar;
        this.d = elVar;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        Object tag = obj == null ? null : ((View) obj).getTag();
        if (tag instanceof Integer) {
            return ((Integer) tag).intValue();
        }
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.c.c();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        return view.equals(obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(final ViewGroup viewGroup, final int i) {
        final bj bjVarA = this.c.a(i);
        if (bjVarA == null) {
            return null;
        }
        final ViewGroup viewGroupA = this.d.a(viewGroup, bjVarA);
        int iAbs = Math.abs(this.d.a - i);
        Runnable runnable = new Runnable() { // from class: com.inmobi.media.ej.2
            @Override // java.lang.Runnable
            public final void run() {
                if (ej.this.b) {
                    return;
                }
                ej.this.f.remove(i);
                ej.this.d.b(viewGroupA, bjVarA);
            }
        };
        this.f.put(i, runnable);
        e.postDelayed(runnable, iAbs * 50);
        viewGroupA.setLayoutParams(eu.a(bjVarA, viewGroup));
        viewGroupA.setTag(Integer.valueOf(i));
        viewGroup.addView(viewGroupA);
        return viewGroupA;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i, final Object obj) {
        viewGroup.removeView((View) obj);
        Runnable runnable = this.f.get(i);
        if (runnable != null) {
            e.removeCallbacks(runnable);
            eu.class.getSimpleName();
        }
        e.post(new Runnable() { // from class: com.inmobi.media.ej.1
            @Override // java.lang.Runnable
            public final void run() {
                el elVar = ej.this.d;
                elVar.c.a((View) obj);
            }
        });
    }

    @Override // com.inmobi.media.ep
    public final void destroy() {
        this.b = true;
        int size = this.f.size();
        for (int i = 0; i < size; i++) {
            e.removeCallbacks(this.f.get(this.f.keyAt(i)));
        }
        this.f.clear();
    }
}

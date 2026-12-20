package com.yandex.metrica.impl.ob;

import android.graphics.Typeface;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.AbsoluteLayout;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TableLayout;
import android.widget.TextView;
import android.widget.Toolbar;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Ew {
    private static final List<Class> a = new ArrayList();
    private static final List<Class> b = new ArrayList();
    private final TreeSet<Float> c;
    private final List<Sw> d;
    private final C1627kw e;
    private final List<Tw> f;
    private final List<_v> g;
    private final Bx h;
    private final C1386bw i;
    private final C1812rx j;
    private final C1864tx k;
    private final C1655lx l;

    static {
        a.add(ListView.class);
        a.add(GridView.class);
        a(a, "androidx.recyclerview.widget.RecyclerView");
        a(a, "androidx.viewpager.widget.ViewPager");
        a(a, "androidx.viewpager2.widget.ViewPager2");
        a(b, "androidx.coordinatorlayout.widget.CoordinatorLayout");
        a(b, "androidx.drawerlayout.widget.DrawerLayout");
        a(b, "androidx.slidingpanelayout.widget.SlidingPaneLayout");
        a(b, "androidx.swiperefreshlayout.widget.SwipeRefreshLayout");
        a(b, "androidx.core.widget.NestedScrollView");
        a(b, "androidx.constraintlayout.widget.ConstraintLayout");
        a(b, "androidx.appcompat.widget.ContentFrameLayout");
        b.add(AbsoluteLayout.class);
        b.add(FrameLayout.class);
        b.add(LinearLayout.class);
        b.add(RelativeLayout.class);
        b.add(TableLayout.class);
        b.add(ScrollView.class);
        if (C1818sd.a(14)) {
            b.add(GridLayout.class);
        }
    }

    Ew(C1812rx c1812rx, C1864tx c1864tx, C1655lx c1655lx, C1627kw c1627kw) {
        this(c1812rx, new Bx(c1864tx), new C1386bw(c1812rx.c), c1627kw, Collections.singletonList(new C2019zw()), Arrays.asList(new Qw(c1812rx.b)), c1864tx, c1655lx);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0070  */
    private Cw b(C1628kx c1628kx, View view, int i) {
        C1628kx.c cVarA;
        C1628kx.c cVar;
        String name = view.getClass().getName();
        boolean z = c1628kx != null && (c1628kx.e || c1628kx.g == C1628kx.a.LIST);
        String hexString = Integer.toHexString(view.getId());
        C1628kx.d dVarB = b(view);
        C1628kx.a aVarA = a(view);
        C1628kx c1628kxA = null;
        if (view instanceof TextView) {
            try {
                TextView textView = (TextView) view;
                Iterator<Tw> it = this.f.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        cVarA = null;
                        break;
                    }
                    Tw next = it.next();
                    if (next.a(textView)) {
                        cVarA = next.a();
                        break;
                    }
                    this.k.a("ui_parsing_text_view", th);
                    cVar = cVarA;
                }
                if (cVarA == null) {
                    try {
                        CharSequence text = textView.getText();
                        cVarA = this.e.a(text == null ? null : text.toString());
                        cVar = cVarA;
                        if (cVar == null) {
                            try {
                                c1628kxA = a(textView, name, hexString, i, z, aVarA);
                            } catch (Throwable th) {
                                th = th;
                                cVarA = cVar;
                                this.k.a("ui_parsing_text_view", th);
                                cVar = cVarA;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    cVar = cVarA;
                    if (cVar == null) {
                        c1628kxA = a(textView, name, hexString, i, z, aVarA);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                cVarA = null;
            }
        } else {
            boolean z2 = view instanceof WebView;
            cVar = null;
        }
        if (c1628kxA == null) {
            c1628kxA = new C1628kx(name, hexString, cVar, i, z, dVarB, aVarA);
        }
        this.i.a(c1628kxA);
        return new Cw(c1628kxA);
    }

    private boolean c(View view) {
        return (view instanceof TextView) && ((TextView) view).getInputType() != 0;
    }

    private boolean d(View view) {
        return a(b, view);
    }

    private boolean e(View view) {
        return a(a, view);
    }

    private boolean f(View view) {
        if (C1818sd.a(21)) {
            return view instanceof Toolbar;
        }
        return false;
    }

    Cw a(C1628kx c1628kx, View view, int i) {
        try {
            if (this.l.a(view)) {
                return null;
            }
            return b(c1628kx, view, i);
        } catch (Throwable th) {
            this.k.a("ui_parsing_view", th);
            return null;
        }
    }

    private C1628kx a(TextView textView, String str, String str2, int i, boolean z, C1628kx.a aVar) throws Throwable {
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        CharSequence text = textView.getText();
        String string = text == null ? "" : text.toString();
        boolean z2 = textView.getVisibility() == 0;
        try {
            DisplayMetrics displayMetrics = textView.getContext().getResources().getDisplayMetrics();
            fValueOf = Float.valueOf(textView.getTextSize());
            try {
                fValueOf2 = Float.valueOf(fValueOf.floatValue() / displayMetrics.density);
                try {
                    fValueOf3 = Float.valueOf(fValueOf.floatValue() / displayMetrics.scaledDensity);
                } catch (Throwable unused) {
                    fValueOf3 = null;
                }
            } catch (Throwable unused2) {
                fValueOf2 = null;
            }
        } catch (Throwable unused3) {
            fValueOf = null;
            fValueOf2 = null;
        }
        Float f = fValueOf;
        Float f2 = fValueOf2;
        if (f != null && this.j.e) {
            this.c.add(f);
        }
        int iA = this.h.a(textView);
        Sw.a aVarA = Sw.a.a(textView.getEllipsize());
        Typeface typeface = textView.getTypeface();
        if (typeface == null && !C1818sd.a(20)) {
            typeface = Typeface.create(Typeface.DEFAULT, 0);
        }
        if (typeface != null) {
            boolValueOf = Boolean.valueOf(typeface.isBold());
            boolValueOf2 = Boolean.valueOf(typeface.isItalic());
        } else {
            boolValueOf = null;
            boolValueOf2 = null;
        }
        Sw sw = new Sw(str, str2, null, i, z, aVar, string, f, f2, fValueOf3, Integer.toHexString(textView.getCurrentTextColor()), boolValueOf, boolValueOf2, z2, iA, aVarA);
        Iterator<_v> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().a(sw);
        }
        this.d.add(sw);
        return sw;
    }

    Ew(C1812rx c1812rx, Bx bx, C1386bw c1386bw, C1627kw c1627kw, List<Tw> list, List<_v> list2, C1864tx c1864tx, C1655lx c1655lx) {
        this.c = new TreeSet<>();
        this.d = new ArrayList();
        this.j = c1812rx;
        this.h = bx;
        this.i = c1386bw;
        this.e = c1627kw;
        this.f = list;
        this.g = list2;
        this.k = c1864tx;
        this.l = c1655lx;
    }

    final List<Sw> b() {
        return this.d;
    }

    private C1628kx.d b(View view) {
        if (view instanceof ViewGroup) {
            return C1628kx.d.VIEW_CONTAINER;
        }
        return C1628kx.d.VIEW;
    }

    TreeSet<Float> a() {
        return this.c;
    }

    List<View> a(View view, int i) {
        ArrayList arrayList = new ArrayList();
        try {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int iMin = Math.min(this.i.a(i), viewGroup.getChildCount());
                for (int i2 = 0; i2 < iMin; i2++) {
                    arrayList.add(viewGroup.getChildAt(i2));
                }
            }
        } catch (Throwable th) {
            this.k.a("ui_parsing_children", th);
        }
        return arrayList;
    }

    private C1628kx.a a(View view) {
        if (e(view)) {
            return C1628kx.a.LIST;
        }
        if (view instanceof ImageView) {
            return C1628kx.a.IMAGE;
        }
        if (view instanceof WebView) {
            return C1628kx.a.WEBVIEW;
        }
        if (d(view)) {
            return C1628kx.a.CONTAINER;
        }
        if (view instanceof Button) {
            return C1628kx.a.BUTTON;
        }
        if (c(view)) {
            return C1628kx.a.INPUT;
        }
        if (f(view)) {
            return C1628kx.a.TOOLBAR;
        }
        if ((view instanceof TextView) && ((TextView) view).getInputType() == 0) {
            return C1628kx.a.LABEL;
        }
        return C1628kx.a.OTHER;
    }

    private boolean a(List<Class> list, View view) {
        Iterator<Class> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().isInstance(view)) {
                return true;
            }
        }
        return false;
    }

    private static void a(List<Class> list, String str) {
        Class clsB = _c.b(str);
        if (clsB != null) {
            list.add(clsB);
        }
    }
}

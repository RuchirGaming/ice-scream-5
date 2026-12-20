package com.inmobi.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.squareup.picasso.Callback;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Stack;

/* JADX INFO: compiled from: NativeViewFactory.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class eu {
    private static final Map<Class, Byte> c;
    private static volatile WeakReference<eu> e;
    private static WeakReference<Context> f;
    private int b;
    private Map<Byte, d> d;
    private static final String a = eu.class.getSimpleName();
    private static int g = 1;
    private static int h = 1;

    static /* synthetic */ int a(eu euVar) {
        int i = euVar.b;
        euVar.b = i + 1;
        return i;
    }

    static /* synthetic */ int b(eu euVar) {
        int i = euVar.b;
        euVar.b = i - 1;
        return i;
    }

    static {
        HashMap map = new HashMap();
        c = map;
        map.put(en.class, (byte) 0);
        c.put(ex.class, (byte) 1);
        c.put(ew.class, (byte) 2);
        c.put(ei.class, (byte) 3);
        c.put(ImageView.class, (byte) 6);
        c.put(et.class, (byte) 7);
        c.put(b.class, (byte) 4);
        c.put(Button.class, (byte) 5);
        c.put(bs.class, (byte) 8);
        c.put(n.class, (byte) 9);
        c.put(eh.class, (byte) 10);
    }

    /* JADX INFO: compiled from: NativeViewFactory.java */
    abstract class d {
        LinkedList<View> b = new LinkedList<>();
        private int a = 0;
        private int d = 0;

        protected abstract View a(Context context);

        public d() {
        }

        public boolean a(View view) {
            eu.b(view);
            view.setOnClickListener(null);
            this.b.addLast(view);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            eu.a(eu.this);
            return true;
        }

        public final View a(Context context, bh bhVar, ez ezVar) {
            View viewRemoveFirst;
            WeakReference unused = eu.f = new WeakReference(context);
            if (this.b.isEmpty()) {
                this.a++;
                viewRemoveFirst = a(context);
            } else {
                this.d++;
                viewRemoveFirst = this.b.removeFirst();
                eu.b(eu.this);
            }
            if (viewRemoveFirst != null) {
                a(viewRemoveFirst, bhVar, ezVar);
            }
            return viewRemoveFirst;
        }

        public final void a() {
            if (this.b.size() > 0) {
                this.b.removeFirst();
            }
        }

        public String toString() {
            return "Size:" + this.b.size() + " Miss Count:" + this.a + " Hit Count:" + this.d;
        }

        protected void a(View view, bh bhVar, ez ezVar) {
            view.setVisibility(bhVar.x);
            view.setOnClickListener(null);
        }
    }

    static void a(int i) {
        g = i;
    }

    static void b(int i) {
        h = i;
    }

    static int c(int i) {
        int i2;
        Context context = f.get();
        if ((context != null && (context instanceof InMobiAdActivity)) || (i2 = g) == 0) {
            return i;
        }
        double d2 = i;
        double d3 = i2;
        Double.isNaN(d3);
        double d4 = h;
        Double.isNaN(d4);
        Double.isNaN(d2);
        return (int) (d2 * ((d3 * 1.0d) / d4));
    }

    private eu(Context context) {
        f = new WeakReference<>(context);
        this.d = new HashMap();
        this.d.put((byte) 0, new d() { // from class: com.inmobi.media.eu.1
            @Override // com.inmobi.media.eu.d
            protected final View a(Context context2) {
                return new en(context2.getApplicationContext());
            }

            @Override // com.inmobi.media.eu.d
            protected final void a(View view, bh bhVar, ez ezVar) {
                super.a(view, bhVar, ezVar);
                eu.a(view, bhVar.c);
            }
        });
        this.d.put((byte) 3, new d() { // from class: com.inmobi.media.eu.5
            @Override // com.inmobi.media.eu.d
            protected final View a(Context context2) {
                return new ei(context2.getApplicationContext());
            }

            @Override // com.inmobi.media.eu.d
            protected final void a(View view, bh bhVar, ez ezVar) {
                super.a(view, bhVar, ezVar);
                eu.a(view, bhVar.c);
            }
        });
        this.d.put((byte) 1, new d() { // from class: com.inmobi.media.eu.6
            @Override // com.inmobi.media.eu.d
            protected final View a(Context context2) {
                return new ex(context2.getApplicationContext());
            }

            @Override // com.inmobi.media.eu.d
            protected final void a(View view, bh bhVar, ez ezVar) {
                super.a(view, bhVar, ezVar);
                eu.a(view, bhVar.c);
            }

            @Override // com.inmobi.media.eu.d
            public final boolean a(View view) {
                ((ex) view).a = null;
                return super.a(view);
            }
        });
        this.d.put((byte) 2, new d() { // from class: com.inmobi.media.eu.7
            @Override // com.inmobi.media.eu.d
            protected final View a(Context context2) {
                return new ew(context2.getApplicationContext());
            }

            @Override // com.inmobi.media.eu.d
            protected final void a(View view, bh bhVar, ez ezVar) {
                super.a(view, bhVar, ezVar);
                eu.a(view, bhVar.c);
            }
        });
        this.d.put((byte) 6, new d() { // from class: com.inmobi.media.eu.8
            @Override // com.inmobi.media.eu.d
            protected final View a(Context context2) {
                return new ImageView(context2.getApplicationContext());
            }

            @Override // com.inmobi.media.eu.d
            protected final void a(View view, bh bhVar, ez ezVar) {
                super.a(view, bhVar, ezVar);
                eu.a((ImageView) view, bhVar);
            }

            @Override // com.inmobi.media.eu.d
            public final boolean a(View view) {
                if (!(view instanceof ImageView)) {
                    return false;
                }
                ((ImageView) view).setImageDrawable(null);
                return super.a(view);
            }
        });
        this.d.put((byte) 10, new d() { // from class: com.inmobi.media.eu.9
            @Override // com.inmobi.media.eu.d
            protected final View a(Context context2) {
                return new eh(context2.getApplicationContext());
            }

            @Override // com.inmobi.media.eu.d
            protected final void a(View view, bh bhVar, ez ezVar) {
                super.a(view, bhVar, ezVar);
                eu.a((eh) view, bhVar);
            }

            @Override // com.inmobi.media.eu.d
            public final boolean a(View view) {
                if (!(view instanceof eh)) {
                    return false;
                }
                ((eh) view).setGifImpl(null);
                return super.a(view);
            }
        });
        this.d.put((byte) 7, new d() { // from class: com.inmobi.media.eu.10
            @Override // com.inmobi.media.eu.d
            protected final View a(Context context2) {
                return new et(context2.getApplicationContext());
            }

            @Override // com.inmobi.media.eu.d
            protected final void a(View view, bh bhVar, ez ezVar) {
                super.a(view, bhVar, ezVar);
                eu.a((et) view, bhVar);
            }

            @Override // com.inmobi.media.eu.d
            public final boolean a(View view) {
                if (!(view instanceof et)) {
                    return false;
                }
                et etVar = (et) view;
                etVar.getProgressBar().setVisibility(8);
                etVar.getPoster().setImageBitmap(null);
                etVar.getVideoView().a();
                return super.a(view);
            }
        });
        this.d.put((byte) 4, new d() { // from class: com.inmobi.media.eu.11
            @Override // com.inmobi.media.eu.d
            protected final View a(Context context2) {
                return new b(context2.getApplicationContext());
            }

            @Override // com.inmobi.media.eu.d
            protected final void a(View view, bh bhVar, ez ezVar) {
                super.a(view, bhVar, ezVar);
                eu.a((TextView) view, bhVar);
            }

            @Override // com.inmobi.media.eu.d
            public final boolean a(View view) {
                if (!(view instanceof TextView)) {
                    return false;
                }
                eu.a((TextView) view);
                return super.a(view);
            }
        });
        this.d.put((byte) 5, new d() { // from class: com.inmobi.media.eu.12
            @Override // com.inmobi.media.eu.d
            protected final View a(Context context2) {
                return new Button(context2.getApplicationContext());
            }

            @Override // com.inmobi.media.eu.d
            protected final void a(View view, bh bhVar, ez ezVar) {
                super.a(view, bhVar, ezVar);
                eu.a((Button) view, bhVar);
            }

            @Override // com.inmobi.media.eu.d
            public final boolean a(View view) {
                if (!(view instanceof Button)) {
                    return false;
                }
                eu.a((TextView) view);
                return super.a(view);
            }
        });
        this.d.put((byte) 8, new d() { // from class: com.inmobi.media.eu.2
            @Override // com.inmobi.media.eu.d
            protected final View a(Context context2) {
                return new bs(context2.getApplicationContext());
            }

            @Override // com.inmobi.media.eu.d
            protected final void a(View view, bh bhVar, ez ezVar) {
                super.a(view, bhVar, ezVar);
                eu.a(eu.this, (bs) view, bhVar);
            }

            @Override // com.inmobi.media.eu.d
            public final boolean a(View view) {
                return (view instanceof bs) && super.a(view);
            }
        });
        this.d.put((byte) 9, new d() { // from class: com.inmobi.media.eu.3
            @Override // com.inmobi.media.eu.d
            protected final View a(Context context2) {
                n nVar = null;
                try {
                    n nVar2 = new n(context2.getApplicationContext(), (byte) 0, null, null);
                    try {
                        nVar2.setShouldFireRenderBeacon(false);
                        return nVar2;
                    } catch (Exception e2) {
                        e = e2;
                        nVar = nVar2;
                        String unused = eu.a;
                        fq.a().a(new gq(e));
                        return nVar;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            }

            @Override // com.inmobi.media.eu.d
            protected final void a(View view, bh bhVar, ez ezVar) {
                super.a(view, bhVar, ezVar);
                eu.a((n) view, bhVar, ezVar);
            }

            @Override // com.inmobi.media.eu.d
            public final boolean a(View view) {
                return (view instanceof n) && !((n) view).w && super.a(view);
            }
        });
    }

    public static eu a(Context context) {
        eu euVar = null;
        eu euVar2 = e == null ? null : e.get();
        if (euVar2 == null) {
            synchronized (eu.class) {
                if (e != null) {
                    euVar = e.get();
                }
                if (euVar == null) {
                    euVar2 = new eu(context);
                    e = new WeakReference<>(euVar2);
                } else {
                    euVar2 = euVar;
                }
            }
        }
        return euVar2;
    }

    public final View a(Context context, bh bhVar, ez ezVar) {
        d dVar;
        byte bA = a(bhVar);
        if (-1 == bA || (dVar = this.d.get(Byte.valueOf(bA))) == null) {
            return null;
        }
        return dVar.a(context, bhVar, ezVar);
    }

    public final void a(ViewGroup viewGroup) {
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            viewGroup.removeViewAt(childCount);
            a(childAt);
        }
    }

    public final void a(View view) {
        if ((view instanceof en) || (view instanceof ei)) {
            ei eiVar = (ei) view;
            if (eiVar.getChildCount() != 0) {
                Stack stack = new Stack();
                stack.push(eiVar);
                while (!stack.isEmpty()) {
                    ei eiVar2 = (ei) stack.pop();
                    for (int childCount = eiVar2.getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = eiVar2.getChildAt(childCount);
                        eiVar2.removeViewAt(childCount);
                        if (childAt instanceof ei) {
                            stack.push((ei) childAt);
                        } else {
                            c(childAt);
                        }
                    }
                    c(eiVar2);
                }
                return;
            }
        }
        c(view);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:41:0x007c  */
    private static byte a(bh bhVar) {
        if (bhVar instanceof bj) {
            bj bjVar = (bj) bhVar;
            if (bjVar.a()) {
                return (byte) 0;
            }
            if (bjVar.b()) {
                return bjVar.A != 1 ? (byte) 1 : (byte) 2;
            }
            return (byte) 3;
        }
        switch (bhVar.b) {
            case "TEXT":
                return (byte) 4;
            case "IMAGE":
            case "ICON":
                return (byte) 6;
            case "VIDEO":
                return (byte) 7;
            case "CTA":
                return (byte) 5;
            case "TIMER":
                return (byte) 8;
            case "WEBVIEW":
                return (byte) 9;
            case "GIF":
                return (byte) 10;
            default:
                return (byte) -1;
        }
    }

    private void c(View view) {
        d dVar;
        byte bByteValue = c.get(view.getClass()).byteValue();
        if (-1 == bByteValue || (dVar = this.d.get(Integer.valueOf(bByteValue))) == null) {
            return;
        }
        if (this.b >= 300) {
            c();
        }
        dVar.a(view);
    }

    private void c() {
        d dVarD = d();
        if (dVarD != null) {
            dVarD.a();
        }
    }

    private d d() {
        int size = 0;
        d dVar = null;
        for (Map.Entry<Byte, d> entry : this.d.entrySet()) {
            if (entry.getValue().b.size() > size) {
                d value = entry.getValue();
                dVar = value;
                size = value.b.size();
            }
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, ImageView imageView) {
        Bitmap bitmapCreateBitmap;
        if (imageView.getDrawable() == null) {
            float f2 = hj.a().c;
            cc ccVar = new cc(context, f2, (byte) 0);
            if (Build.VERSION.SDK_INT < 28) {
                ccVar.layout(0, 0, (int) (c(40) * f2), (int) (c(40) * f2));
                ccVar.setDrawingCacheEnabled(true);
                ccVar.buildDrawingCache();
                bitmapCreateBitmap = ccVar.getDrawingCache();
            } else {
                ccVar.layout(0, 0, (int) (c(40) * f2), (int) (c(40) * f2));
                bitmapCreateBitmap = Bitmap.createBitmap((int) (c(40) * f2), (int) (c(40) * f2), Bitmap.Config.ARGB_8888);
                ccVar.draw(new Canvas(bitmapCreateBitmap));
            }
            imageView.setImageBitmap(bitmapCreateBitmap);
        }
    }

    /* JADX INFO: compiled from: NativeViewFactory.java */
    static class c implements InvocationHandler {
        private WeakReference<Context> a;
        private WeakReference<ImageView> b;
        private bh c;

        c(Context context, ImageView imageView, bh bhVar) {
            this.a = new WeakReference<>(context);
            this.b = new WeakReference<>(imageView);
            this.c = bhVar;
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) {
            String unused = eu.a;
            if (method == null || !"onError".equalsIgnoreCase(method.getName())) {
                return null;
            }
            eu.a(this.a.get(), this.b.get(), this.c);
            return null;
        }
    }

    /* JADX INFO: compiled from: NativeViewFactory.java */
    static final class a implements Runnable {
        private WeakReference<Context> a;
        private WeakReference<ImageView> b;

        a(Context context, ImageView imageView) {
            this.a = new WeakReference<>(context);
            this.b = new WeakReference<>(imageView);
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context context = this.a.get();
            ImageView imageView = this.b.get();
            if (context == null || imageView == null) {
                return;
            }
            eu.b(context, imageView);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static void a(TextView textView, String[] strArr) {
        int paintFlags = textView.getPaintFlags();
        int i = 0;
        for (String str : strArr) {
            byte b2 = -1;
            switch (str.hashCode()) {
                case -1178781136:
                    if (str.equals(TtmlNode.ITALIC)) {
                        b2 = 1;
                    }
                    break;
                case -1026963764:
                    if (str.equals(TtmlNode.UNDERLINE)) {
                        b2 = 3;
                    }
                    break;
                case -891985998:
                    if (str.equals("strike")) {
                        b2 = 2;
                    }
                    break;
                case 3029637:
                    if (str.equals(TtmlNode.BOLD)) {
                        b2 = 0;
                    }
                    break;
            }
            if (b2 == 0) {
                i |= 1;
            } else if (b2 == 1) {
                i |= 2;
            } else if (b2 == 2) {
                paintFlags |= 16;
            } else if (b2 == 3) {
                paintFlags |= 8;
            }
        }
        textView.setTypeface(Typeface.DEFAULT, i);
        textView.setPaintFlags(paintFlags);
    }

    static void a(View view, bi biVar) {
        int color = Color.parseColor("#00000000");
        try {
            color = Color.parseColor(biVar.e());
        } catch (IllegalArgumentException e2) {
            fq.a().a(new gq(e2));
        }
        view.setBackgroundColor(color);
        if ("line".equals(biVar.a())) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(color);
            if ("curved".equals(biVar.b())) {
                gradientDrawable.setCornerRadius(biVar.c());
            }
            int color2 = Color.parseColor("#ff000000");
            try {
                color2 = Color.parseColor(biVar.d());
            } catch (IllegalArgumentException e3) {
                fq.a().a(new gq(e3));
            }
            gradientDrawable.setStroke(1, color2);
            if (Build.VERSION.SDK_INT < 16) {
                view.setBackgroundDrawable(gradientDrawable);
            } else {
                view.setBackground(gradientDrawable);
            }
        }
    }

    /* JADX INFO: compiled from: NativeViewFactory.java */
    static final class b extends TextView {
        @Override // android.widget.TextView, android.view.View
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        public b(Context context) {
            super(context);
        }

        @Override // android.view.View
        protected final void onSizeChanged(int i, int i2, int i3, int i4) {
            super.onSizeChanged(i, i2, i3, i4);
            int lineHeight = getLineHeight() > 0 ? i2 / getLineHeight() : 0;
            if (lineHeight > 0) {
                setSingleLine(false);
                setLines(lineHeight);
            }
            if (lineHeight == 1) {
                setSingleLine();
            }
        }
    }

    public static ViewGroup.LayoutParams a(bh bhVar, ViewGroup viewGroup) {
        Point point = bhVar.c.a;
        Point point2 = bhVar.c.c;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(c(point.x), c(point.y));
        if (viewGroup instanceof ei) {
            ei.a aVar = new ei.a(c(point.x), c(point.y));
            ei.a aVar2 = aVar;
            int iC = c(point2.x);
            int iC2 = c(point2.y);
            aVar2.a = iC;
            aVar2.b = iC2;
            return aVar;
        }
        if (viewGroup instanceof LinearLayout) {
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(c(point.x), c(point.y));
            layoutParams2.setMargins(c(point2.x), c(point2.y), 0, 0);
            return layoutParams2;
        }
        if (viewGroup instanceof AbsListView) {
            return new AbsListView.LayoutParams(c(point.x), c(point.y));
        }
        if (!(viewGroup instanceof FrameLayout)) {
            return layoutParams;
        }
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(c(point.x), c(point.y));
        layoutParams3.setMargins(c(point2.x), c(point2.y), 0, 0);
        return layoutParams3;
    }

    static /* synthetic */ void b(View view) {
        if (Build.VERSION.SDK_INT < 16) {
            view.setBackgroundDrawable(null);
        } else {
            view.setBackground(null);
        }
    }

    static /* synthetic */ void a(ImageView imageView, bh bhVar) {
        int i;
        int i2;
        int i3;
        String str = (String) bhVar.e;
        if (str != null) {
            int iC = c(bhVar.c.a.x);
            int iC2 = c(bhVar.c.a.y);
            String strF = bhVar.c.f();
            byte b2 = -1;
            int iHashCode = strF.hashCode();
            int i4 = 0;
            if (iHashCode != -1362001767) {
                if (iHashCode == 727618043 && strF.equals("aspectFill")) {
                    b2 = 1;
                }
            } else if (strF.equals("aspectFit")) {
                b2 = 0;
            }
            if (b2 == 0) {
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            } else if (b2 == 1) {
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            } else {
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            }
            Context context = f.get();
            if (context != null && iC > 0 && iC2 > 0 && str.trim().length() != 0) {
                cp.a(context).load(str).into(imageView, (Callback) cp.a(new c(context, imageView, bhVar)));
                if ("cross_button".equalsIgnoreCase(bhVar.d) && bhVar.r.length() == 0) {
                    new Handler().postDelayed(new a(context, imageView), 2000L);
                }
            }
            bh bhVar2 = bhVar.t;
            if (bhVar2 == null || !"line".equals(bhVar2.c.a())) {
                i = 0;
                i2 = 0;
                i3 = 0;
            } else {
                int i5 = bhVar2.c.c.x == bhVar.c.c.x ? 1 : 0;
                i2 = c(bhVar2.c.a.x) == c(bhVar.c.a.x) + bhVar.c.c.x ? 1 : 0;
                i3 = c(bhVar2.c.c.y) == c(bhVar.c.c.y) ? 1 : 0;
                i4 = c(bhVar2.c.a.y) == c(bhVar.c.a.y) + c(bhVar.c.c.y) ? 1 : 0;
                if (c(bhVar2.c.a.x) == c(bhVar.c.a.x)) {
                    i = i4;
                    i2 = 1;
                    i4 = 1;
                } else {
                    i = i4;
                    i4 = i5;
                }
            }
            if (Build.VERSION.SDK_INT < 17) {
                imageView.setPadding(i4, i3, i2, i);
            } else {
                imageView.setPaddingRelative(i4, i3, i2, i);
            }
            a(imageView, bhVar.c);
        }
    }

    static /* synthetic */ void a(eh ehVar, bh bhVar) {
        ehVar.setLayoutParams(new ViewGroup.LayoutParams(c(bhVar.c.a.x), c(bhVar.c.a.y)));
        ehVar.setContentMode(bhVar.c.f());
        ehVar.setGifImpl(((bm) bhVar).z);
        a(ehVar, bhVar.c);
    }

    static /* synthetic */ void a(et etVar, bh bhVar) {
        a(etVar, bhVar.c);
        if (bhVar.w != null) {
            etVar.setPosterImage((Bitmap) bhVar.w);
        }
        etVar.getProgressBar().setVisibility(0);
    }

    static /* synthetic */ void a(TextView textView, bh bhVar) {
        bp.a aVar = (bp.a) bhVar.c;
        textView.setLayoutParams(new ViewGroup.LayoutParams(c(aVar.a.x), c(aVar.a.y)));
        textView.setText((CharSequence) bhVar.e);
        textView.setTypeface(Typeface.DEFAULT);
        byte b2 = aVar.p;
        if (b2 == 1) {
            textView.setGravity(8388629);
        } else if (b2 != 2) {
            textView.setGravity(8388627);
        } else {
            textView.setGravity(17);
        }
        textView.setTextSize(1, c(aVar.h()));
        int color = Color.parseColor("#ff000000");
        try {
            color = Color.parseColor(aVar.i());
        } catch (IllegalArgumentException e2) {
            fq.a().a(new gq(e2));
        }
        textView.setTextColor(color);
        int color2 = Color.parseColor("#00000000");
        try {
            color2 = Color.parseColor(aVar.e());
        } catch (IllegalArgumentException e3) {
            fq.a().a(new gq(e3));
        }
        textView.setBackgroundColor(color2);
        if (Build.VERSION.SDK_INT >= 17) {
            textView.setTextAlignment(1);
        }
        a(textView, aVar.j());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setHorizontallyScrolling(true);
        textView.setFocusable(true);
        textView.setFocusableInTouchMode(true);
        a(textView, aVar);
    }

    static /* synthetic */ void a(TextView textView) {
        textView.setTypeface(Typeface.DEFAULT, 0);
        textView.setPaintFlags(textView.getPaintFlags() & (-17));
        textView.setPaintFlags(textView.getPaintFlags() & (-9));
    }

    static /* synthetic */ void a(Button button, bh bhVar) {
        bk.a aVar = (bk.a) bhVar.c;
        button.setLayoutParams(new ViewGroup.LayoutParams(c(aVar.a.x), c(aVar.a.y)));
        button.setText((CharSequence) bhVar.e);
        button.setTextSize(1, c(aVar.h()));
        int color = Color.parseColor("#ff000000");
        try {
            color = Color.parseColor(aVar.i());
        } catch (IllegalArgumentException e2) {
            fq.a().a(new gq(e2));
        }
        button.setTextColor(color);
        int color2 = Color.parseColor("#00000000");
        try {
            color2 = Color.parseColor(aVar.e());
        } catch (IllegalArgumentException e3) {
            fq.a().a(new gq(e3));
        }
        button.setBackgroundColor(color2);
        if (Build.VERSION.SDK_INT >= 17) {
            button.setTextAlignment(4);
        }
        button.setGravity(17);
        a(button, aVar.j());
        a(button, aVar);
    }

    static /* synthetic */ void a(eu euVar, final bs bsVar, bh bhVar) {
        long jA;
        bsVar.setVisibility(4);
        final br brVar = (br) bhVar;
        bq.a aVar = brVar.A.a;
        bq.a aVar2 = brVar.A.b;
        if (aVar != null) {
            try {
                jA = aVar.a();
            } catch (Exception e2) {
                fq.a().a(new gq(e2));
                return;
            }
        } else {
            jA = 0;
        }
        long jA2 = aVar2 != null ? aVar2.a() : 0L;
        if (jA2 >= 0) {
            bsVar.setTimerValue(jA2);
            new Handler().postDelayed(new Runnable() { // from class: com.inmobi.media.eu.4
                @Override // java.lang.Runnable
                public final void run() {
                    if (eu.f.get() != null) {
                        if (brVar.z) {
                            bsVar.setVisibility(0);
                        }
                        bsVar.a();
                    }
                }
            }, jA * 1000);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    static /* synthetic */ void a(n nVar, bh bhVar, ez ezVar) {
        try {
            bv bvVar = (bv) bhVar;
            byte b2 = 0;
            nVar.a(n.a, ezVar, false, false);
            nVar.i = true;
            String str = (String) bhVar.e;
            String str2 = bvVar.z;
            switch (str2.hashCode()) {
                case -1081286672:
                    if (!str2.equals("REF_IFRAME")) {
                        b2 = -1;
                    } else {
                        b2 = 2;
                    }
                    break;
                case 84303:
                    if (!str2.equals("URL")) {
                        b2 = -1;
                    } else {
                        b2 = 3;
                    }
                    break;
                case 2228139:
                    if (!str2.equals("HTML")) {
                        b2 = -1;
                    } else {
                        b2 = 1;
                    }
                    break;
                case 83774455:
                    if (!str2.equals("REF_HTML")) {
                        b2 = -1;
                    }
                    break;
                default:
                    b2 = -1;
                    break;
            }
            if (b2 == 0 || b2 == 1) {
                nVar.b(str);
            } else {
                nVar.c(str);
            }
        } catch (Exception e2) {
            fq.a().a(new gq(e2));
        }
    }

    static /* synthetic */ void a(Context context, ImageView imageView, bh bhVar) {
        if (context != null && imageView != null) {
            String str = bhVar.r;
            if ("cross_button".equalsIgnoreCase(bhVar.d) && str.trim().length() == 0) {
                b(context, imageView);
            }
        }
        HashMap map = new HashMap();
        map.put("[ERRORCODE]", "603");
        bhVar.a("error", map);
    }
}

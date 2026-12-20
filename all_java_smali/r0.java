package com.adcolony.sdk;

import android.content.Context;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.core.view.GravityCompat;
import androidx.core.view.MotionEventCompat;
import com.tapjoy.TJAdUnitConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class r0 extends Button {
    private com.adcolony.sdk.c A;
    private c0 B;
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;
    private final int h;
    private final int i;
    private final int j;
    private final int k;
    private final int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    private String w;
    private String x;
    private String y;
    private String z;

    class a implements e0 {
        a() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (r0.this.c(c0Var)) {
                r0.this.a(c0Var);
            }
        }
    }

    class b implements e0 {
        b() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (r0.this.c(c0Var)) {
                r0.this.k(c0Var);
            }
        }
    }

    class c implements e0 {
        c() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (r0.this.c(c0Var)) {
                r0.this.e(c0Var);
            }
        }
    }

    class d implements e0 {
        d() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (r0.this.c(c0Var)) {
                r0.this.f(c0Var);
            }
        }
    }

    class e implements e0 {
        e() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (r0.this.c(c0Var)) {
                r0.this.d(c0Var);
            }
        }
    }

    class f implements e0 {
        f() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (r0.this.c(c0Var)) {
                r0.this.j(c0Var);
            }
        }
    }

    class g implements e0 {
        g() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (r0.this.c(c0Var)) {
                r0.this.g(c0Var);
            }
        }
    }

    class h implements e0 {
        h() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (r0.this.c(c0Var)) {
                r0.this.h(c0Var);
            }
        }
    }

    class i implements e0 {
        i() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (r0.this.c(c0Var)) {
                r0.this.b(c0Var);
            }
        }
    }

    class j implements e0 {
        j() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (r0.this.c(c0Var)) {
                r0.this.i(c0Var);
            }
        }
    }

    private r0(Context context) {
        super(context);
        this.a = 0;
        this.b = 1;
        this.c = 2;
        this.d = 3;
        this.e = 1;
        this.f = 2;
        this.g = 3;
        this.h = 0;
        this.i = 1;
        this.j = 2;
        this.k = 1;
        this.l = 2;
    }

    int a(boolean z, int i2) {
        if (i2 == 0) {
            return z ? 1 : 16;
        }
        if (i2 == 1) {
            if (z) {
                return GravityCompat.START;
            }
            return 48;
        }
        if (i2 != 2) {
            return 17;
        }
        if (z) {
            return GravityCompat.END;
        }
        return 80;
    }

    void a(c0 c0Var) {
        JSONObject jSONObjectB = c0Var.b();
        this.u = x.e(jSONObjectB, "x");
        this.v = x.e(jSONObjectB, "y");
        setGravity(a(true, this.u) | a(false, this.v));
    }

    void b(c0 c0Var) {
        JSONObject jSONObjectB = x.b();
        x.a(jSONObjectB, "text", getText().toString());
        c0Var.a(jSONObjectB).d();
    }

    boolean c(c0 c0Var) {
        JSONObject jSONObjectB = c0Var.b();
        return x.e(jSONObjectB, "id") == this.m && x.e(jSONObjectB, "container_id") == this.A.c() && x.i(jSONObjectB, "ad_session_id").equals(this.A.a());
    }

    void d(c0 c0Var) {
        String strI = x.i(c0Var.b(), "background_color");
        this.w = strI;
        setBackgroundColor(s0.f(strI));
    }

    void e(c0 c0Var) {
        JSONObject jSONObjectB = c0Var.b();
        this.n = x.e(jSONObjectB, "x");
        this.o = x.e(jSONObjectB, "y");
        this.p = x.e(jSONObjectB, "width");
        this.q = x.e(jSONObjectB, "height");
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.setMargins(this.n, this.o, 0, 0);
        layoutParams.width = this.p;
        layoutParams.height = this.q;
        setLayoutParams(layoutParams);
    }

    void f(c0 c0Var) {
        String strI = x.i(c0Var.b(), "font_color");
        this.x = strI;
        setTextColor(s0.f(strI));
    }

    void g(c0 c0Var) {
        int iE = x.e(c0Var.b(), "font_size");
        this.t = iE;
        setTextSize(iE);
    }

    void h(c0 c0Var) {
        int iE = x.e(c0Var.b(), "font_style");
        this.r = iE;
        if (iE == 0) {
            setTypeface(getTypeface(), 0);
            return;
        }
        if (iE == 1) {
            setTypeface(getTypeface(), 1);
        } else if (iE == 2) {
            setTypeface(getTypeface(), 2);
        } else {
            if (iE != 3) {
                return;
            }
            setTypeface(getTypeface(), 3);
        }
    }

    void i(c0 c0Var) {
        String strI = x.i(c0Var.b(), "text");
        this.y = strI;
        setText(strI);
    }

    void j(c0 c0Var) {
        int iE = x.e(c0Var.b(), "font_family");
        this.s = iE;
        if (iE == 0) {
            setTypeface(Typeface.DEFAULT);
            return;
        }
        if (iE == 1) {
            setTypeface(Typeface.SERIF);
        } else if (iE == 2) {
            setTypeface(Typeface.SANS_SERIF);
        } else {
            if (iE != 3) {
                return;
            }
            setTypeface(Typeface.MONOSPACE);
        }
    }

    void k(c0 c0Var) {
        if (x.c(c0Var.b(), TJAdUnitConstants.String.VISIBLE)) {
            setVisibility(0);
        } else {
            setVisibility(4);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        com.adcolony.sdk.i iVarC = com.adcolony.sdk.a.c();
        com.adcolony.sdk.d dVarB = iVarC.b();
        int action = motionEvent.getAction() & 255;
        if (action != 0 && action != 1 && action != 3 && action != 2 && action != 5 && action != 6) {
            return false;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        JSONObject jSONObjectB = x.b();
        x.b(jSONObjectB, "view_id", this.m);
        x.a(jSONObjectB, "ad_session_id", this.z);
        x.b(jSONObjectB, "container_x", this.n + x);
        x.b(jSONObjectB, "container_y", this.o + y);
        x.b(jSONObjectB, "view_x", x);
        x.b(jSONObjectB, "view_y", y);
        x.b(jSONObjectB, "id", this.A.getId());
        if (action == 0) {
            new c0("AdContainer.on_touch_began", this.A.k(), jSONObjectB).d();
            return true;
        }
        if (action == 1) {
            if (!this.A.p()) {
                iVarC.a(dVarB.b().get(this.z));
            }
            if (x <= 0 || x >= getWidth() || y <= 0 || y >= getHeight()) {
                new c0("AdContainer.on_touch_cancelled", this.A.k(), jSONObjectB).d();
                return true;
            }
            new c0("AdContainer.on_touch_ended", this.A.k(), jSONObjectB).d();
            return true;
        }
        if (action == 2) {
            new c0("AdContainer.on_touch_moved", this.A.k(), jSONObjectB).d();
            return true;
        }
        if (action == 3) {
            new c0("AdContainer.on_touch_cancelled", this.A.k(), jSONObjectB).d();
            return true;
        }
        if (action == 5) {
            int action2 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
            x.b(jSONObjectB, "container_x", ((int) motionEvent.getX(action2)) + this.n);
            x.b(jSONObjectB, "container_y", ((int) motionEvent.getY(action2)) + this.o);
            x.b(jSONObjectB, "view_x", (int) motionEvent.getX(action2));
            x.b(jSONObjectB, "view_y", (int) motionEvent.getY(action2));
            new c0("AdContainer.on_touch_began", this.A.k(), jSONObjectB).d();
            return true;
        }
        if (action != 6) {
            return true;
        }
        int action3 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
        int x2 = (int) motionEvent.getX(action3);
        int y2 = (int) motionEvent.getY(action3);
        x.b(jSONObjectB, "container_x", ((int) motionEvent.getX(action3)) + this.n);
        x.b(jSONObjectB, "container_y", ((int) motionEvent.getY(action3)) + this.o);
        x.b(jSONObjectB, "view_x", (int) motionEvent.getX(action3));
        x.b(jSONObjectB, "view_y", (int) motionEvent.getY(action3));
        if (!this.A.p()) {
            iVarC.a(dVarB.b().get(this.z));
        }
        if (x2 <= 0 || x2 >= getWidth() || y2 <= 0 || y2 >= getHeight()) {
            new c0("AdContainer.on_touch_cancelled", this.A.k(), jSONObjectB).d();
            return true;
        }
        new c0("AdContainer.on_touch_ended", this.A.k(), jSONObjectB).d();
        return true;
    }

    void a() {
        int iN;
        int iN2;
        JSONObject jSONObjectB = this.B.b();
        this.z = x.i(jSONObjectB, "ad_session_id");
        this.n = x.e(jSONObjectB, "x");
        this.o = x.e(jSONObjectB, "y");
        this.p = x.e(jSONObjectB, "width");
        this.q = x.e(jSONObjectB, "height");
        this.s = x.e(jSONObjectB, "font_family");
        this.r = x.e(jSONObjectB, "font_style");
        this.t = x.e(jSONObjectB, "font_size");
        this.w = x.i(jSONObjectB, "background_color");
        this.x = x.i(jSONObjectB, "font_color");
        this.y = x.i(jSONObjectB, "text");
        this.u = x.e(jSONObjectB, "align_x");
        this.v = x.e(jSONObjectB, "align_y");
        com.adcolony.sdk.i iVarC = com.adcolony.sdk.a.c();
        if (this.y.equals("")) {
            this.y = "Learn More";
        }
        setVisibility(4);
        FrameLayout.LayoutParams layoutParams = x.c(jSONObjectB, "wrap_content") ? new FrameLayout.LayoutParams(-2, -2) : new FrameLayout.LayoutParams(this.p, this.q);
        layoutParams.gravity = 0;
        setText(this.y);
        setTextSize(this.t);
        if (x.c(jSONObjectB, "overlay")) {
            this.n = 0;
            this.o = 0;
            iN = (int) (iVarC.j().n() * 6.0f);
            iN2 = (int) (iVarC.j().n() * 6.0f);
            int iN3 = (int) (iVarC.j().n() * 4.0f);
            setPadding(iN3, iN3, iN3, iN3);
            layoutParams.gravity = 8388693;
        } else {
            iN = 0;
            iN2 = 0;
        }
        layoutParams.setMargins(this.n, this.o, iN, iN2);
        this.A.addView(this, layoutParams);
        int i2 = this.s;
        if (i2 == 0) {
            setTypeface(Typeface.DEFAULT);
        } else if (i2 == 1) {
            setTypeface(Typeface.SERIF);
        } else if (i2 == 2) {
            setTypeface(Typeface.SANS_SERIF);
        } else if (i2 == 3) {
            setTypeface(Typeface.MONOSPACE);
        }
        int i3 = this.r;
        if (i3 == 0) {
            setTypeface(getTypeface(), 0);
        } else if (i3 == 1) {
            setTypeface(getTypeface(), 1);
        } else if (i3 == 2) {
            setTypeface(getTypeface(), 2);
        } else if (i3 == 3) {
            setTypeface(getTypeface(), 3);
        }
        setGravity(a(true, this.u) | a(false, this.v));
        if (!this.w.equals("")) {
            setBackgroundColor(s0.f(this.w));
        }
        if (!this.x.equals("")) {
            setTextColor(s0.f(this.x));
        }
        this.A.i().add(com.adcolony.sdk.a.a("TextView.set_visible", (e0) new b(), true));
        this.A.i().add(com.adcolony.sdk.a.a("TextView.set_bounds", (e0) new c(), true));
        this.A.i().add(com.adcolony.sdk.a.a("TextView.set_font_color", (e0) new d(), true));
        this.A.i().add(com.adcolony.sdk.a.a("TextView.set_background_color", (e0) new e(), true));
        this.A.i().add(com.adcolony.sdk.a.a("TextView.set_typeface", (e0) new f(), true));
        this.A.i().add(com.adcolony.sdk.a.a("TextView.set_font_size", (e0) new g(), true));
        this.A.i().add(com.adcolony.sdk.a.a("TextView.set_font_style", (e0) new h(), true));
        this.A.i().add(com.adcolony.sdk.a.a("TextView.get_text", (e0) new i(), true));
        this.A.i().add(com.adcolony.sdk.a.a("TextView.set_text", (e0) new j(), true));
        this.A.i().add(com.adcolony.sdk.a.a("TextView.align", (e0) new a(), true));
        this.A.j().add("TextView.set_visible");
        this.A.j().add("TextView.set_bounds");
        this.A.j().add("TextView.set_font_color");
        this.A.j().add("TextView.set_background_color");
        this.A.j().add("TextView.set_typeface");
        this.A.j().add("TextView.set_font_size");
        this.A.j().add("TextView.set_font_style");
        this.A.j().add("TextView.get_text");
        this.A.j().add("TextView.set_text");
        this.A.j().add("TextView.align");
    }

    r0(Context context, c0 c0Var, int i2, com.adcolony.sdk.c cVar) {
        super(context);
        this.a = 0;
        this.b = 1;
        this.c = 2;
        this.d = 3;
        this.e = 1;
        this.f = 2;
        this.g = 3;
        this.h = 0;
        this.i = 1;
        this.j = 2;
        this.k = 1;
        this.l = 2;
        this.m = i2;
        this.B = c0Var;
        this.A = cVar;
    }

    r0(Context context, int i2, c0 c0Var, int i3, com.adcolony.sdk.c cVar) {
        super(context, null, i2);
        this.a = 0;
        this.b = 1;
        this.c = 2;
        this.d = 3;
        this.e = 1;
        this.f = 2;
        this.g = 3;
        this.h = 0;
        this.i = 1;
        this.j = 2;
        this.k = 1;
        this.l = 2;
        this.m = i3;
        this.B = c0Var;
        this.A = cVar;
    }
}

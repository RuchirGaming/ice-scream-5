package com.adcolony.sdk;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import com.tapjoy.TJAdUnitConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class o {
    private c0 a;
    private AlertDialog b;
    private boolean c;

    class a implements e0 {
        a() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            if (!com.adcolony.sdk.a.d() || !(com.adcolony.sdk.a.b() instanceof Activity)) {
                new z.a().a("Missing Activity reference, can't build AlertDialog.").a(z.j);
            } else if (x.c(c0Var.b(), "on_resume")) {
                o.this.a = c0Var;
            } else {
                o.this.a(c0Var);
            }
        }
    }

    class b implements DialogInterface.OnClickListener {
        final /* synthetic */ c0 a;

        b(c0 c0Var) {
            this.a = c0Var;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            o.this.b = null;
            dialogInterface.dismiss();
            JSONObject jSONObjectB = x.b();
            x.b(jSONObjectB, "positive", true);
            o.this.c = false;
            this.a.a(jSONObjectB).d();
        }
    }

    class c implements DialogInterface.OnClickListener {
        final /* synthetic */ c0 a;

        c(c0 c0Var) {
            this.a = c0Var;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            o.this.b = null;
            dialogInterface.dismiss();
            JSONObject jSONObjectB = x.b();
            x.b(jSONObjectB, "positive", false);
            o.this.c = false;
            this.a.a(jSONObjectB).d();
        }
    }

    class d implements DialogInterface.OnCancelListener {
        final /* synthetic */ c0 a;

        d(c0 c0Var) {
            this.a = c0Var;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            o.this.b = null;
            o.this.c = false;
            JSONObject jSONObjectB = x.b();
            x.b(jSONObjectB, "positive", false);
            this.a.a(jSONObjectB).d();
        }
    }

    class e implements Runnable {
        final /* synthetic */ AlertDialog.Builder a;

        e(AlertDialog.Builder builder) {
            this.a = builder;
        }

        @Override // java.lang.Runnable
        public void run() {
            o.this.c = true;
            o.this.b = this.a.show();
        }
    }

    o() {
        com.adcolony.sdk.a.a("Alert.show", new a());
    }

    void c() {
        c0 c0Var = this.a;
        if (c0Var != null) {
            a(c0Var);
            this.a = null;
        }
    }

    boolean b() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(c0 c0Var) {
        Context contextB = com.adcolony.sdk.a.b();
        if (contextB == null) {
            return;
        }
        AlertDialog.Builder builder = Build.VERSION.SDK_INT >= 21 ? new AlertDialog.Builder(contextB, R.style.Theme.Material.Dialog.Alert) : new AlertDialog.Builder(contextB, R.style.Theme.DeviceDefault.Dialog);
        JSONObject jSONObjectB = c0Var.b();
        String strI = x.i(jSONObjectB, TJAdUnitConstants.String.MESSAGE);
        String strI2 = x.i(jSONObjectB, "title");
        String strI3 = x.i(jSONObjectB, "positive");
        String strI4 = x.i(jSONObjectB, "negative");
        builder.setMessage(strI);
        builder.setTitle(strI2);
        builder.setPositiveButton(strI3, new b(c0Var));
        if (!strI4.equals("")) {
            builder.setNegativeButton(strI4, new c(c0Var));
        }
        builder.setOnCancelListener(new d(c0Var));
        s0.a(new e(builder));
    }

    AlertDialog a() {
        return this.b;
    }

    void a(AlertDialog alertDialog) {
        this.b = alertDialog;
    }
}

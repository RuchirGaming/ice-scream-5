package com.tapjoy.internal;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TJPlacementManager;
import java.util.HashMap;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class fq extends gv implements Observer {
    private boolean d;
    private final Map<String, Integer> b = new HashMap();
    private final fj c = new fj();
    private final gb<Void> e = new gb<Void>() { // from class: com.tapjoy.internal.fq.1
        @Override // com.tapjoy.internal.gb
        protected final /* bridge */ /* synthetic */ String a(Void r1) {
            return "AppLaunch";
        }

        @Override // com.tapjoy.internal.gb
        protected final boolean a() {
            return super.a() && !hm.c();
        }

        @Override // com.tapjoy.internal.gb
        protected final /* synthetic */ TJPlacement a(Context context, TJPlacementListener tJPlacementListener, Void r4) {
            return TJPlacementManager.createPlacement(context, "AppLaunch", true, tJPlacementListener);
        }
    };

    public static void a() {
    }

    static {
        gv.a = new fq();
    }

    private fq() {
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        ft.a aVar = ft.d;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    @Override // com.tapjoy.internal.gv
    public final void a(Activity activity) {
        Intent intent;
        ComponentName component;
        if (activity == null) {
            if (!this.d) {
                this.e.c(null);
            }
        } else {
            int taskId = activity.getTaskId();
            boolean z = false;
            if (taskId != -1 && (intent = activity.getIntent()) != null) {
                Set<String> categories = intent.getCategories();
                if ((categories != null && categories.contains("android.intent.category.LAUNCHER") && "android.intent.action.MAIN".equals(intent.getAction())) && (component = intent.getComponent()) != null) {
                    Integer numPut = this.b.put(component.getClassName(), Integer.valueOf(taskId));
                    if (numPut == null || numPut.intValue() != taskId) {
                        z = true;
                    }
                }
            }
            if (!z) {
                if (!this.d && this.c.a()) {
                    this.e.c(null);
                }
            } else {
                this.e.c(null);
            }
        }
        this.d = true;
    }
}

package com.inmobi.unifiedId;

import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.media.gr;
import com.inmobi.media.gu;
import com.inmobi.media.iq;
import com.inmobi.media.ir;
import com.inmobi.media.is;
import com.inmobi.media.it;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class InMobiUnifiedIdService {
    private static final String a = InMobiUnifiedIdService.class.getSimpleName();
    private static final AtomicBoolean b = new AtomicBoolean();

    private InMobiUnifiedIdService() {
    }

    public static AtomicBoolean getIsPushCalled() {
        return b;
    }

    public static void push(final InMobiUserDataModel inMobiUserDataModel) {
        if (!gu.a()) {
            throw new SdkNotInitializedException(a);
        }
        gu.a(new Runnable() { // from class: com.inmobi.unifiedId.InMobiUnifiedIdService.1
            @Override // java.lang.Runnable
            public final void run() {
                InMobiUnifiedIdService.a(inMobiUserDataModel);
            }
        });
    }

    public static void fetchUnifiedIds(final InMobiUnifiedIdInterface inMobiUnifiedIdInterface) {
        if (!gu.a()) {
            throw new SdkNotInitializedException(a);
        }
        gu.a(new Runnable() { // from class: com.inmobi.unifiedId.InMobiUnifiedIdService.2
            @Override // java.lang.Runnable
            public final void run() {
                InMobiUnifiedIdService.a(inMobiUnifiedIdInterface);
            }
        });
    }

    public static void a(InMobiUnifiedIdInterface inMobiUnifiedIdInterface) {
        gr.a().a("FetchApiInvoked", new HashMap());
        if (is.c()) {
            is.a(inMobiUnifiedIdInterface, null, new Error(InMobiUnifiedIdInterface.UNIFIED_SERVICE_IS_NOT_ENABLED));
            return;
        }
        if (is.b()) {
            is.a(inMobiUnifiedIdInterface, null, new Error(InMobiUnifiedIdInterface.USER_HAS_OPTED_OUT));
            return;
        }
        synchronized (it.class) {
            if (it.c()) {
                it.a(inMobiUnifiedIdInterface);
            } else {
                JSONObject jSONObjectA = ir.a();
                if (!is.b(jSONObjectA) && is.a(jSONObjectA)) {
                    it.a(inMobiUnifiedIdInterface);
                } else if (inMobiUnifiedIdInterface != null) {
                    if (is.b(jSONObjectA)) {
                        if (b.get()) {
                            it.a(inMobiUnifiedIdInterface);
                        } else {
                            is.a(inMobiUnifiedIdInterface, null, new Error(InMobiUnifiedIdInterface.PUSH_NEEDS_TO_BE_CALLED_FIRST));
                        }
                    } else {
                        is.a(inMobiUnifiedIdInterface, jSONObjectA, null);
                    }
                }
            }
        }
    }

    public static void reset() {
        if (!gu.a()) {
            throw new SdkNotInitializedException(a);
        }
        gu.a(new Runnable() { // from class: com.inmobi.unifiedId.InMobiUnifiedIdService.3
            @Override // java.lang.Runnable
            public final void run() {
                InMobiUnifiedIdService.a();
            }
        });
    }

    static /* synthetic */ void a(InMobiUserDataModel inMobiUserDataModel) {
        if (is.c() || is.b()) {
            return;
        }
        if (iq.b(inMobiUserDataModel) && b.get()) {
            return;
        }
        iq.a(inMobiUserDataModel);
        b.set(true);
        it.a();
    }

    static /* synthetic */ void a() {
        b.set(false);
        iq.a((InMobiUserDataModel) null);
        it.b();
        ir.d();
    }
}

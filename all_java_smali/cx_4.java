package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;

/* JADX INFO: compiled from: VastProcessor.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class cx {
    private static final String b = cx.class.getSimpleName();
    public ExecutorService a;
    private HashMap<String, List<WeakReference<cy>>> c;

    /* JADX INFO: compiled from: VastProcessor.java */
    static final class a {
        static final cx a = new cx(0);
    }

    /* synthetic */ cx(byte b2) {
        this();
    }

    public static cx a() {
        return a.a;
    }

    private cx() {
        this.a = Executors.newCachedThreadPool(new gz(b));
        this.c = new HashMap<>(2);
    }

    private synchronized boolean a(String str, cy cyVar) {
        List<WeakReference<cy>> list = this.c.get(str);
        if (list != null) {
            list.add(new WeakReference<>(cyVar));
            return false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new WeakReference(cyVar));
        this.c.put(str, arrayList);
        return true;
    }

    private synchronized void a(final ai aiVar, final boolean z, final byte b2) {
        List<WeakReference<cy>> listRemove = this.c.remove(aiVar.f());
        if (listRemove != null) {
            Iterator<WeakReference<cy>> it = listRemove.iterator();
            while (it.hasNext()) {
                final cy cyVar = it.next().get();
                if (cyVar != null) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.inmobi.media.cx.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            cyVar.a(aiVar, z, b2);
                        }
                    });
                }
            }
        }
    }

    static /* synthetic */ void a(cx cxVar, ai aiVar, ez ezVar, cy cyVar) throws Throwable {
        try {
            if (cxVar.a(aiVar.f(), cyVar)) {
                ai aiVarA = am.a(aiVar, ezVar);
                if (aiVarA == null) {
                    cxVar.a(aiVar, false, (byte) 75);
                } else {
                    cxVar.a(aiVarA, true, (byte) 0);
                }
            }
        } catch (bf e) {
            int i = e.a;
            if (i == 100) {
                e.b = (byte) 59;
            } else if (i == 101) {
                e.b = (byte) 69;
            } else if (i == 201) {
                e.b = (byte) 71;
            } else if (i == 405) {
                e.b = (byte) 66;
            } else if (i == 900) {
                e.b = (byte) 70;
            } else if (i == 600) {
                e.b = (byte) 61;
            } else if (i == 601) {
                e.b = Ascii.ETB;
            } else if (i == 603) {
                e.b = (byte) 60;
            } else if (i != 604) {
                switch (i) {
                    case 300:
                        e.b = (byte) 63;
                        break;
                    case 301:
                        e.b = (byte) 72;
                        break;
                    case IronSourceConstants.OFFERWALL_AVAILABLE /* 302 */:
                        e.b = (byte) 73;
                        break;
                    case 303:
                        e.b = (byte) 74;
                        break;
                    default:
                        switch (i) {
                            case 400:
                                e.b = (byte) 62;
                                break;
                            case 401:
                                e.b = SignedBytes.MAX_POWER_OF_TWO;
                                break;
                            case 402:
                                e.b = (byte) 65;
                                break;
                            case 403:
                                e.b = (byte) 68;
                                break;
                            default:
                                e.b = (byte) 0;
                                break;
                        }
                        break;
                }
            } else {
                e.b = (byte) 67;
            }
            cxVar.a(aiVar, false, e.b);
        } catch (JSONException unused) {
            cxVar.a(aiVar, false, (byte) 58);
        }
    }
}

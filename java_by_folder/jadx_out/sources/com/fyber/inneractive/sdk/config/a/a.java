package com.fyber.inneractive.sdk.config.a;

import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class a {
    private static final String c = a.class.getSimpleName();
    r a;
    public l b;
    private s d;

    public a(r rVar) {
        this.a = rVar;
    }

    public final void a(s sVar) {
        k next;
        this.d = sVar;
        for (com.fyber.inneractive.sdk.config.a.a.d dVar : sVar.b.values()) {
            l lVar = this.b;
            if (dVar != null && lVar != null) {
                q qVar = lVar.a.get(dVar.a);
                if (qVar != null) {
                    dVar.a(qVar.b());
                    IAlog.b("%s: Feature before variant merge: %s", c, dVar);
                    Map<String, b> map = qVar.b;
                    Iterator<String> it = map.keySet().iterator();
                    while (it.hasNext()) {
                        b bVar = map.get(it.next());
                        if (dVar != null && bVar != null && !a(dVar, bVar)) {
                            if (bVar == null) {
                                next = null;
                                break;
                            }
                            List<k> list = bVar.c;
                            int iA = a();
                            IAlog.b("%s: selectVariant for experiment '%s' generated random number: %d", c, bVar.a, Integer.valueOf(iA));
                            Iterator<k> it2 = list.iterator();
                            int i = 0;
                            while (true) {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                                i += next.b;
                                IAlog.b("%s: selectVariant variant found: %s", c, next);
                                if (i >= iA) {
                                    break;
                                } else {
                                    IAlog.b("%s: selectVariant variant '%s' percentage outside selected range", c, next.a);
                                }
                            }
                            if (next != null) {
                                IAlog.b("%s: experiment '%s' variant selected! %s", c, bVar.a, next);
                            } else {
                                IAlog.b("%s: experiment '%s' no variant was selected! using control group", c, bVar.a);
                            }
                            dVar.b.add(bVar);
                            if (next != null) {
                                dVar.d.put(bVar.a, next);
                            }
                        }
                    }
                }
                IAlog.b("%s: Feature after variant merge: %s", c, dVar);
            }
        }
    }

    private boolean a(com.fyber.inneractive.sdk.config.a.a.d dVar, b bVar) {
        int iA = a();
        if (bVar.b < iA) {
            IAlog.b("%s: Experiment '%s' filtered! rand: %d, with perc: %d", c, bVar.a, Integer.valueOf(iA), Integer.valueOf(bVar.b));
            return true;
        }
        List<d> list = bVar.d;
        if (list != null) {
            for (d dVar2 : list) {
                try {
                    Long lValueOf = Long.valueOf(IAConfigManager.k());
                    e eVar = new e();
                    eVar.b = lValueOf;
                    eVar.c = com.fyber.inneractive.sdk.l.a.a(this.d.a);
                    if (dVar2.a(eVar)) {
                        IAlog.b("%s: Experiment '%s' filtered! with %s", c, bVar.a, dVar2);
                        return true;
                    }
                    continue;
                } catch (NumberFormatException unused) {
                    IAlog.b("%s: invalid publisherId", c);
                }
            }
        }
        if (dVar instanceof com.fyber.inneractive.sdk.config.a.a.f) {
            Iterator<k> it = bVar.c.iterator();
            while (it.hasNext()) {
                if (it.next().a("use_fmp_cache_mechanism") && !IAConfigManager.a(com.fyber.inneractive.sdk.util.r.b.Video, "vid_cache")) {
                    return true;
                }
            }
        }
        IAlog.b("%s: Experiment '%s' NOT filtered! rand: %d, with perc: %d", c, bVar.a, Integer.valueOf(iA), Integer.valueOf(bVar.b));
        return false;
    }

    private static int a() {
        return new Random().nextInt(100) + 1;
    }
}

package com.applovin.impl.a;

import android.net.Uri;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.r;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.p;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class i {
    private static DateFormat a = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);
    private static Random b = new Random(System.currentTimeMillis());

    public static Uri a(String str, long j, Uri uri, d dVar, com.applovin.impl.sdk.k kVar) {
        if (!URLUtil.isValidUrl(str)) {
            kVar.z().e("VastUtils", "Unable to replace macros in invalid URL string.");
            return null;
        }
        try {
            String strReplace = str.replace("[ERRORCODE]", Integer.toString(dVar.a()));
            if (j >= 0) {
                strReplace = strReplace.replace("[CONTENTPLAYHEAD]", a(j));
            }
            if (uri != null) {
                strReplace = strReplace.replace("[ASSETURI]", uri.toString());
            }
            return Uri.parse(strReplace.replace("[CACHEBUSTING]", a()).replace("[TIMESTAMP]", b()));
        } catch (Throwable th) {
            kVar.z().b("VastUtils", "Unable to replace macros in URL string " + str, th);
            return null;
        }
    }

    public static d a(a aVar) {
        if (b(aVar) || c(aVar)) {
            return null;
        }
        return d.GENERAL_WRAPPER_ERROR;
    }

    private static String a() {
        return Integer.toString(b.nextInt(89999999) + 10000000);
    }

    private static String a(long j) {
        if (j <= 0) {
            return "00:00:00.000";
        }
        return String.format(Locale.US, "%02d:%02d:%02d.000", Long.valueOf(TimeUnit.SECONDS.toHours(j)), Long.valueOf(TimeUnit.SECONDS.toMinutes(j) % TimeUnit.MINUTES.toSeconds(1L)), Long.valueOf(j % TimeUnit.MINUTES.toSeconds(1L)));
    }

    public static String a(c cVar) {
        p pVarC;
        if (cVar == null) {
            throw new IllegalArgumentException("Unable to get resolution uri string for fetching the next wrapper or inline response in the chain");
        }
        List<p> listB = cVar.b();
        int size = cVar.b().size();
        if (size <= 0 || (pVarC = listB.get(size - 1).c("VASTAdTagURI")) == null) {
            return null;
        }
        return pVarC.c();
    }

    public static String a(p pVar, String str, String str2) {
        p pVarB = pVar.b(str);
        if (pVarB != null) {
            String strC = pVarB.c();
            if (StringUtils.isValidString(strC)) {
                return strC;
            }
        }
        return str2;
    }

    private static Set<g> a(c cVar, com.applovin.impl.sdk.k kVar) {
        if (cVar == null) {
            return null;
        }
        List<p> listB = cVar.b();
        Set<g> hashSet = new HashSet<>(listB.size());
        for (p pVar : listB) {
            p pVarC = pVar.c("Wrapper");
            if (pVarC == null) {
                pVarC = pVar.c("InLine");
            }
            hashSet = a(hashSet, pVarC != null ? pVarC.a("Error") : pVar.a("Error"), cVar, kVar);
        }
        kVar.z().b("VastUtils", "Retrieved " + hashSet.size() + " top level error trackers: " + hashSet);
        return hashSet;
    }

    private static Set<g> a(Set<g> set, List<p> list, c cVar, com.applovin.impl.sdk.k kVar) {
        if (list != null) {
            Iterator<p> it = list.iterator();
            while (it.hasNext()) {
                g gVarA = g.a(it.next(), cVar, kVar);
                if (gVarA != null) {
                    set.add(gVarA);
                }
            }
        }
        return set;
    }

    public static void a(c cVar, AppLovinAdLoadListener appLovinAdLoadListener, d dVar, int i, com.applovin.impl.sdk.k kVar) {
        if (kVar == null) {
            throw new IllegalArgumentException("Unable to handle failure. No sdk specified.");
        }
        if (appLovinAdLoadListener != null) {
            appLovinAdLoadListener.failedToReceiveAd(i);
        }
        a(a(cVar, kVar), dVar, kVar);
    }

    public static void a(p pVar, Map<String, Set<g>> map, c cVar, com.applovin.impl.sdk.k kVar) {
        List<p> listA;
        r rVarZ;
        String str;
        if (kVar == null) {
            throw new IllegalArgumentException("Unable to render event trackers. No sdk specified.");
        }
        if (pVar == null) {
            rVarZ = kVar.z();
            str = "Unable to render event trackers; null node provided";
        } else {
            if (map != null) {
                p pVarB = pVar.b("TrackingEvents");
                if (pVarB == null || (listA = pVarB.a("Tracking")) == null) {
                    return;
                }
                for (p pVar2 : listA) {
                    String str2 = pVar2.b().get("event");
                    if (StringUtils.isValidString(str2)) {
                        g gVarA = g.a(pVar2, cVar, kVar);
                        if (gVarA != null) {
                            Set<g> set = map.get(str2);
                            if (set != null) {
                                set.add(gVarA);
                            } else {
                                HashSet hashSet = new HashSet();
                                hashSet.add(gVarA);
                                map.put(str2, hashSet);
                            }
                        }
                    } else {
                        kVar.z().e("VastUtils", "Could not find event for tracking node = " + pVar2);
                    }
                }
                return;
            }
            rVarZ = kVar.z();
            str = "Unable to render event trackers; null event trackers provided";
        }
        rVarZ.e("VastUtils", str);
    }

    public static void a(List<p> list, Set<g> set, c cVar, com.applovin.impl.sdk.k kVar) {
        r rVarZ;
        String str;
        if (kVar == null) {
            throw new IllegalArgumentException("Unable to render trackers. No sdk specified.");
        }
        if (list == null) {
            rVarZ = kVar.z();
            str = "Unable to render trackers; null nodes provided";
        } else {
            if (set != null) {
                Iterator<p> it = list.iterator();
                while (it.hasNext()) {
                    g gVarA = g.a(it.next(), cVar, kVar);
                    if (gVarA != null) {
                        set.add(gVarA);
                    }
                }
                return;
            }
            rVarZ = kVar.z();
            str = "Unable to render trackers; null trackers provided";
        }
        rVarZ.e("VastUtils", str);
    }

    public static void a(Set<g> set, long j, Uri uri, d dVar, com.applovin.impl.sdk.k kVar) {
        if (kVar == null) {
            throw new IllegalArgumentException("Unable to fire trackers. No sdk specified.");
        }
        if (set == null || set.isEmpty()) {
            return;
        }
        Iterator<g> it = set.iterator();
        while (it.hasNext()) {
            Uri uriA = a(it.next().b(), j, uri, dVar, kVar);
            if (uriA != null) {
                kVar.S().a(com.applovin.impl.sdk.network.g.o().c(uriA.toString()).a(false).a(), false);
            }
        }
    }

    public static void a(Set<g> set, d dVar, com.applovin.impl.sdk.k kVar) {
        a(set, -1L, (Uri) null, dVar, kVar);
    }

    public static void a(Set<g> set, com.applovin.impl.sdk.k kVar) {
        a(set, -1L, (Uri) null, d.UNSPECIFIED, kVar);
    }

    public static boolean a(p pVar) {
        if (pVar != null) {
            return pVar.c("Wrapper") != null;
        }
        throw new IllegalArgumentException("Unable to check if a given XmlNode contains a wrapper response");
    }

    private static String b() {
        a.setTimeZone(TimeZone.getDefault());
        return a.format(new Date());
    }

    public static boolean b(a aVar) {
        j jVarL;
        List<k> listA;
        return (aVar == null || (jVarL = aVar.l()) == null || (listA = jVarL.a()) == null || listA.isEmpty()) ? false : true;
    }

    public static boolean b(p pVar) {
        if (pVar != null) {
            return pVar.c("InLine") != null;
        }
        throw new IllegalArgumentException("Unable to check if a given XmlNode contains an inline response");
    }

    public static boolean c(a aVar) {
        b bVarN;
        e eVarB;
        if (aVar == null || (bVarN = aVar.n()) == null || (eVarB = bVarN.b()) == null) {
            return false;
        }
        return eVarB.b() != null || StringUtils.isValidString(eVarB.c());
    }
}

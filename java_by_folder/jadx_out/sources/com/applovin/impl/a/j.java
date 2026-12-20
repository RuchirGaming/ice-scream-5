package com.applovin.impl.a;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class j {
    private List<k> a;
    private List<String> b;
    private int c;
    private Uri d;
    private final Set<g> e;
    private final Map<String, Set<g>> f;

    public enum a {
        UNSPECIFIED,
        LOW,
        MEDIUM,
        HIGH
    }

    private j() {
        this.a = Collections.EMPTY_LIST;
        this.b = Collections.EMPTY_LIST;
        this.e = new HashSet();
        this.f = new HashMap();
    }

    private j(c cVar) {
        this.a = Collections.EMPTY_LIST;
        this.b = Collections.EMPTY_LIST;
        this.e = new HashSet();
        this.f = new HashMap();
        this.b = cVar.g();
    }

    private static int a(String str, com.applovin.impl.sdk.k kVar) {
        try {
            List<String> listExplode = CollectionUtils.explode(str, ":");
            if (listExplode.size() == 3) {
                return (int) (TimeUnit.HOURS.toSeconds(StringUtils.parseInt(listExplode.get(0))) + TimeUnit.MINUTES.toSeconds(StringUtils.parseInt(listExplode.get(1))) + ((long) StringUtils.parseInt(listExplode.get(2))));
            }
        } catch (Throwable unused) {
            kVar.z().e("VastVideoCreative", "Unable to parse duration from \"" + str + "\"");
        }
        return 0;
    }

    public static j a(p pVar, j jVar, c cVar, com.applovin.impl.sdk.k kVar) {
        p pVarB;
        List<k> listA;
        p pVarB2;
        int iA;
        if (pVar == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (cVar == null) {
            throw new IllegalArgumentException("No context specified.");
        }
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        if (jVar == null) {
            try {
                jVar = new j(cVar);
            } catch (Throwable th) {
                kVar.z().b("VastVideoCreative", "Error occurred while initializing", th);
                return null;
            }
        }
        if (jVar.c == 0 && (pVarB2 = pVar.b("Duration")) != null && (iA = a(pVarB2.c(), kVar)) > 0) {
            jVar.c = iA;
        }
        p pVarB3 = pVar.b("MediaFiles");
        if (pVarB3 != null && (listA = a(pVarB3, kVar)) != null && listA.size() > 0) {
            if (jVar.a != null) {
                listA.addAll(jVar.a);
            }
            jVar.a = listA;
        }
        p pVarB4 = pVar.b("VideoClicks");
        if (pVarB4 != null) {
            if (jVar.d == null && (pVarB = pVarB4.b("ClickThrough")) != null) {
                String strC = pVarB.c();
                if (StringUtils.isValidString(strC)) {
                    jVar.d = Uri.parse(strC);
                }
            }
            i.a(pVarB4.a("ClickTracking"), jVar.e, cVar, kVar);
        }
        i.a(pVar, jVar.f, cVar, kVar);
        return jVar;
    }

    private static List<k> a(p pVar, com.applovin.impl.sdk.k kVar) {
        List<p> listA = pVar.a("MediaFile");
        ArrayList arrayList = new ArrayList(listA.size());
        List<String> listExplode = CollectionUtils.explode((String) kVar.a(com.applovin.impl.sdk.c.b.eh));
        List<String> listExplode2 = CollectionUtils.explode((String) kVar.a(com.applovin.impl.sdk.c.b.eg));
        Iterator<p> it = listA.iterator();
        while (it.hasNext()) {
            k kVarA = k.a(it.next(), kVar);
            if (kVarA != null) {
                try {
                    String strC = kVarA.c();
                    if (!StringUtils.isValidString(strC) || listExplode.contains(strC)) {
                        if (((Boolean) kVar.a(com.applovin.impl.sdk.c.b.ei)).booleanValue()) {
                            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(kVarA.b().toString());
                            if (!StringUtils.isValidString(fileExtensionFromUrl) || listExplode2.contains(fileExtensionFromUrl)) {
                            }
                        }
                        kVar.z().d("VastVideoCreative", "Video file not supported: " + kVarA);
                    }
                    arrayList.add(kVarA);
                } catch (Throwable th) {
                    kVar.z().b("VastVideoCreative", "Failed to validate video file: " + kVarA, th);
                }
            }
        }
        return arrayList;
    }

    public k a(a aVar) {
        List<k> list = this.a;
        if (list == null || list.size() == 0) {
            return null;
        }
        List arrayList = new ArrayList(3);
        for (String str : this.b) {
            for (k kVar : this.a) {
                String strC = kVar.c();
                if (StringUtils.isValidString(strC) && str.equalsIgnoreCase(strC)) {
                    arrayList.add(kVar);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = this.a;
        }
        if (com.applovin.impl.sdk.utils.f.c()) {
            Collections.sort(arrayList, new Comparator<k>() { // from class: com.applovin.impl.a.j.1
                @Override // java.util.Comparator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public int compare(k kVar2, k kVar3) {
                    return Integer.compare(kVar2.d(), kVar3.d());
                }
            });
        }
        return (k) arrayList.get(aVar == a.LOW ? 0 : aVar == a.MEDIUM ? arrayList.size() / 2 : arrayList.size() - 1);
    }

    public List<k> a() {
        return this.a;
    }

    public int b() {
        return this.c;
    }

    public Uri c() {
        return this.d;
    }

    public Set<g> d() {
        return this.e;
    }

    public Map<String, Set<g>> e() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (this.c != jVar.c) {
            return false;
        }
        List<k> list = this.a;
        if (list == null ? jVar.a != null : !list.equals(jVar.a)) {
            return false;
        }
        Uri uri = this.d;
        if (uri == null ? jVar.d != null : !uri.equals(jVar.d)) {
            return false;
        }
        Set<g> set = this.e;
        if (set == null ? jVar.e != null : !set.equals(jVar.e)) {
            return false;
        }
        Map<String, Set<g>> map = this.f;
        Map<String, Set<g>> map2 = jVar.f;
        if (map != null) {
            return map.equals(map2);
        }
        return map2 == null;
    }

    public int hashCode() {
        List<k> list = this.a;
        int iHashCode = (((list != null ? list.hashCode() : 0) * 31) + this.c) * 31;
        Uri uri = this.d;
        int iHashCode2 = (iHashCode + (uri != null ? uri.hashCode() : 0)) * 31;
        Set<g> set = this.e;
        int iHashCode3 = (iHashCode2 + (set != null ? set.hashCode() : 0)) * 31;
        Map<String, Set<g>> map = this.f;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "VastVideoCreative{videoFiles=" + this.a + ", durationSeconds=" + this.c + ", destinationUri=" + this.d + ", clickTrackers=" + this.e + ", eventTrackers=" + this.f + '}';
    }
}

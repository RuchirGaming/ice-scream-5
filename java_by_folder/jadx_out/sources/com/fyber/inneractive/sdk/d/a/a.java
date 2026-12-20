package com.fyber.inneractive.sdk.d.a;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.g.a.g;
import com.fyber.inneractive.sdk.g.a.h;
import com.fyber.inneractive.sdk.g.a.i;
import com.fyber.inneractive.sdk.g.a.j;
import com.fyber.inneractive.sdk.g.a.m;
import com.fyber.inneractive.sdk.g.a.n;
import com.fyber.inneractive.sdk.g.a.o;
import com.fyber.inneractive.sdk.g.a.q;
import com.fyber.inneractive.sdk.g.a.r;
import com.fyber.inneractive.sdk.g.a.s;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.l;
import com.fyber.inneractive.sdk.util.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class a {
    public int a = -1;
    public int b = -1;
    public int c = -1;
    public boolean d = false;
    public boolean e = false;
    public Map<m, c> f = new LinkedHashMap();
    public List<com.fyber.inneractive.sdk.g.a.f> g = new ArrayList();

    public final com.fyber.inneractive.sdk.g.a.a a(com.fyber.inneractive.sdk.g.a.c cVar, List<com.fyber.inneractive.sdk.g.a.c> list) throws e {
        IAlog.b("%sprocess started", "VastProcessor: ");
        if (cVar == null || cVar.c == null) {
            IAlog.b("%sno inline found", "VastProcessor: ");
            throw new e("ErrorNoMediaFiles", "Empty inline ad found");
        }
        int iX = l.x();
        int iW = l.w();
        com.fyber.inneractive.sdk.g.a.a aVar = new com.fyber.inneractive.sdk.g.a.a(new d(this.c, iX, iW), new b(iX, iW));
        aVar.a = cVar.a;
        List<j> list2 = cVar.c.d;
        if (list2 == null || list2.isEmpty()) {
            throw new e("ErrorNoMediaFiles", "Empty inline with no creatives");
        }
        if (list != null) {
            Iterator<com.fyber.inneractive.sdk.g.a.c> it = list.iterator();
            while (it.hasNext()) {
                s sVar = it.next().b;
                if (sVar != null) {
                    a(aVar, sVar);
                }
            }
        }
        a(aVar, cVar.c);
        if (aVar.e.size() == 0) {
            if (this.f.size() == 0) {
                throw new e("ErrorNoMediaFiles", "No media files exist after merge");
            }
            throw new e("ErrorNoCompatibleMediaFile", "No compatible media files after filtering");
        }
        if (IAlog.a == 2) {
            IAlog.a("%sLogging merged model media files: ", "VastProcessor: ");
            Iterator<m> it2 = aVar.b().iterator();
            int i = 0;
            while (it2.hasNext()) {
                IAlog.a("%s(%d) %s", "VastProcessor: ", Integer.valueOf(i), it2.next());
                i++;
            }
        }
        if (IAlog.a == 2) {
            IAlog.a("%sLogging merged model companion ads: ", "VastProcessor: ");
            ArrayList arrayList = new ArrayList(aVar.f);
            if (arrayList.size() > 0) {
                Iterator it3 = arrayList.iterator();
                int i2 = 0;
                while (it3.hasNext()) {
                    IAlog.a("%s(%d) %s", "VastProcessor: ", Integer.valueOf(i2), ((com.fyber.inneractive.sdk.g.a.b) it3.next()).a());
                    i2++;
                }
            } else {
                IAlog.a("%sNo companion ads found!", "VastProcessor: ");
            }
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:50:0x0114  */
    /* JADX WARN: Code duplicated, block: B:52:0x0118  */
    /* JADX WARN: Code duplicated, block: B:57:0x012e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0136  */
    /* JADX WARN: Code duplicated, block: B:60:0x013e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0146  */
    /* JADX WARN: Code duplicated, block: B:63:0x014e  */
    private void a(com.fyber.inneractive.sdk.g.a.a aVar, com.fyber.inneractive.sdk.g.a.d dVar) {
        com.fyber.inneractive.sdk.g.a.f fVar;
        List<q> list;
        boolean z;
        c cVar;
        int i = 1;
        IAlog.b("%sprocessing ad element: %s", "VastProcessor: ", dVar);
        List<String> list2 = dVar.c;
        if (list2 != null) {
            for (String str : list2) {
                IAlog.b("%sadding impression url: %s", "VastProcessor: ", str);
                a(aVar, r.EVENT_IMPRESSION, str);
            }
        }
        String str2 = dVar.b;
        if (!TextUtils.isEmpty(str2)) {
            IAlog.b("%sadding error url: %s", "VastProcessor: ", str2);
            aVar.a(r.EVENT_ERROR, str2);
        }
        for (j jVar : dVar.d) {
            com.fyber.inneractive.sdk.g.a.l lVar = jVar.d;
            if (lVar != null) {
                List<m> list3 = lVar.a;
                if (list3 != null) {
                    aVar.i = list3.size();
                    for (m mVar : list3) {
                        if (!mVar.a.equals(n.progressive.c)) {
                            cVar = new c(c.a.UNSUPPORTED_DELIVERY, n.progressive.c);
                        } else if ((this.b >= 0) && mVar.f != null && mVar.f.intValue() != 0) {
                            if (mVar.f.intValue() < this.a) {
                                cVar = new c(c.a.BITRATE_NOT_IN_RANGE, Integer.valueOf(this.a));
                            } else if (mVar.f.intValue() > this.b) {
                                cVar = new c(c.a.BITRATE_NOT_IN_RANGE, Integer.valueOf(this.b));
                            } else {
                                if (o.a(mVar.d) != o.UNKNOWN) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (!z) {
                                    cVar = new c(c.a.UNSUPPORTED_MIME_TYPE);
                                } else if (!this.d) {
                                    if (mVar.g == null) {
                                        if (TextUtils.isEmpty(mVar.j)) {
                                            cVar = new c(c.a.NO_CONTENT);
                                        } else if (u.f(mVar.j)) {
                                            cVar = null;
                                        } else {
                                            cVar = new c(c.a.UNSECURED_VIDEO_URL);
                                        }
                                    } else if (TextUtils.isEmpty(mVar.j)) {
                                        cVar = new c(c.a.NO_CONTENT);
                                    } else if (u.f(mVar.j)) {
                                        cVar = new c(c.a.UNSECURED_VIDEO_URL);
                                    } else {
                                        cVar = null;
                                    }
                                } else if (mVar.g == null) {
                                    if (TextUtils.isEmpty(mVar.j)) {
                                        cVar = new c(c.a.NO_CONTENT);
                                    } else if (u.f(mVar.j)) {
                                        cVar = new c(c.a.UNSECURED_VIDEO_URL);
                                    } else {
                                        cVar = null;
                                    }
                                } else if (TextUtils.isEmpty(mVar.j)) {
                                    cVar = new c(c.a.NO_CONTENT);
                                } else if (u.f(mVar.j)) {
                                    cVar = new c(c.a.UNSECURED_VIDEO_URL);
                                } else {
                                    cVar = null;
                                }
                            }
                        } else {
                            if (o.a(mVar.d) != o.UNKNOWN) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                cVar = new c(c.a.UNSUPPORTED_MIME_TYPE);
                            } else if (!this.d && mVar.b.intValue() >= mVar.c.intValue()) {
                                cVar = new c(c.a.VERTICAL_VIDEO_EXPECTED);
                            } else if (mVar.g == null && this.e && mVar.g.equalsIgnoreCase("VPAID")) {
                                cVar = new c(c.a.FILTERED_BY_APP_OR_UNIT);
                            } else if (TextUtils.isEmpty(mVar.j)) {
                                cVar = new c(c.a.NO_CONTENT);
                            } else if (u.f(mVar.j)) {
                                cVar = new c(c.a.UNSECURED_VIDEO_URL);
                            } else {
                                cVar = null;
                            }
                        }
                        if (cVar != null) {
                            Object[] objArr = new Object[2];
                            objArr[0] = "VastProcessor: ";
                            objArr[i] = mVar;
                            IAlog.b("%smedia file filtered!: %s", objArr);
                            Object[] objArr2 = new Object[2];
                            objArr2[0] = "VastProcessor: ";
                            objArr2[i] = mVar;
                            IAlog.b("%s-- %s", objArr2);
                            Object[] objArr3 = new Object[2];
                            objArr3[0] = "VastProcessor: ";
                            objArr3[i] = cVar;
                            IAlog.b("%s-- %s", objArr3);
                            this.f.put(mVar, cVar);
                        } else {
                            Object[] objArr4 = new Object[2];
                            objArr4[0] = "VastProcessor: ";
                            objArr4[i] = mVar;
                            IAlog.b("%sadding media file: %s", objArr4);
                            aVar.e.add(mVar);
                            aVar.h += i;
                        }
                    }
                }
                List<String> list4 = lVar.d;
                if (list4 != null) {
                    Iterator<String> it = list4.iterator();
                    while (it.hasNext()) {
                        a(aVar, r.EVENT_CLICK, it.next());
                    }
                }
                List<q> list5 = lVar.b;
                if (list5 != null) {
                    for (q qVar : list5) {
                        r rVarA = r.a(qVar.a);
                        if (rVarA != r.UNKNOWN) {
                            aVar.a(rVarA, qVar.b);
                        }
                    }
                }
                aVar.b = lVar.c;
                aVar.c = a(lVar.e);
            }
            List<com.fyber.inneractive.sdk.g.a.f> list6 = jVar.e;
            if (list6 != null) {
                for (com.fyber.inneractive.sdk.g.a.f fVar2 : list6) {
                    try {
                        String str3 = fVar2.f;
                        if (!u.f(str3)) {
                            throw new C0087a("Found non secure click through url: " + str3, 0);
                        }
                        List<String> list7 = fVar2.g;
                        if (list7 != null) {
                            Iterator<String> it2 = list7.iterator();
                            while (it2.hasNext()) {
                                if (!u.f(it2.next())) {
                                    throw new C0087a("Found non secure click tracking url for companion: " + fVar2, 0);
                                }
                            }
                        }
                        Integer num = fVar2.a;
                        Integer num2 = fVar2.b;
                        if (!(num != null && num2 != null && num.intValue() >= 100 && num2.intValue() >= 100)) {
                            throw new C0087a("Incompatible size: " + num + "," + num2, 16);
                        }
                        List<q> list8 = fVar2.i;
                        if (list8 != null) {
                            for (q qVar2 : list8) {
                                if (!u.f(qVar2.b)) {
                                    throw new C0087a("Found non secure tracking event: " + qVar2, 0);
                                }
                            }
                        }
                        if (!((TextUtils.isEmpty(fVar2.d) && TextUtils.isEmpty(fVar2.e) && fVar2.c == null) ? false : true)) {
                            throw new C0087a("None sources of companion avaliable", 0);
                        }
                        String str4 = fVar2.d;
                        if (!u.f(str4)) {
                            throw new C0087a("Found non secure iframe url:" + str4, 0);
                        }
                        i iVar = fVar2.c;
                        if (iVar != null) {
                            h hVarA = h.a(iVar.a);
                            if (hVarA == null) {
                                throw new C0087a("Found invalid creative type:" + iVar.a, 0);
                            }
                            list = list8;
                            fVar = fVar2;
                            try {
                                a(aVar, g.Static, num.intValue(), num2.intValue(), str3, list7, list, iVar.b, hVarA);
                            } catch (C0087a e) {
                                e = e;
                                IAlog.b("Failed processing companion ad: %s error = %s", fVar, e.getMessage());
                                fVar.h = e;
                                this.g.add(fVar);
                            }
                        } else {
                            list = list8;
                            fVar = fVar2;
                        }
                        if (!TextUtils.isEmpty(str4)) {
                            a(aVar, g.Iframe, num.intValue(), num2.intValue(), str3, list7, list, str4, null);
                        }
                        String str5 = fVar.e;
                        if (!TextUtils.isEmpty(str5)) {
                            a(aVar, g.Html, num.intValue(), num2.intValue(), str3, list7, list, str5, null);
                        }
                    } catch (C0087a e2) {
                        e = e2;
                        fVar = fVar2;
                    }
                }
            }
            i = 1;
        }
    }

    private static void a(com.fyber.inneractive.sdk.j.i iVar, r rVar, String str) throws e {
        if (!u.f(str)) {
            throw new e("VastErrorUnsecure", "found unsecure tracking event: " + rVar.w);
        }
        iVar.a(rVar, str);
    }

    private static void a(com.fyber.inneractive.sdk.g.a.a aVar, g gVar, int i, int i2, String str, List<String> list, List<q> list2, String str2, h hVar) {
        com.fyber.inneractive.sdk.g.a.b bVar = new com.fyber.inneractive.sdk.g.a.b(gVar, i, i2);
        bVar.f = str;
        if (list2 != null) {
            for (q qVar : list2) {
                bVar.a(r.a(qVar.a), qVar.b);
            }
        }
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                bVar.a(r.EVENT_CLICK, it.next());
            }
        }
        bVar.e = str2;
        bVar.b = hVar;
        aVar.f.add(bVar);
    }

    private static int a(String str) {
        String[] strArrSplit;
        int i;
        int i2;
        if (TextUtils.isEmpty(str) || (strArrSplit = str.split(":")) == null || strArrSplit.length > 3) {
            return 0;
        }
        if (strArrSplit.length == 1) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                return 0;
            }
        }
        if (strArrSplit.length == 2) {
            try {
                i = Integer.parseInt(strArrSplit[1]);
                i2 = Integer.parseInt(strArrSplit[0]) * 60;
            } catch (NumberFormatException unused2) {
                return 0;
            }
        } else {
            try {
                i = Integer.parseInt(strArrSplit[2]) + (Integer.parseInt(strArrSplit[1]) * 60);
                i2 = Integer.parseInt(strArrSplit[0]) * 3600;
            } catch (NumberFormatException unused3) {
                return 0;
            }
        }
        return i + i2;
    }

    /* JADX INFO: renamed from: com.fyber.inneractive.sdk.d.a.a$a, reason: collision with other inner class name */
    public class C0087a extends Exception {
        public int a;

        C0087a(String str, int i) {
            super(str);
            this.a = i;
        }
    }
}

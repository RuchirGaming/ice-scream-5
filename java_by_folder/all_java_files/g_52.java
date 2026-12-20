package com.fyber.inneractive.sdk.j;

import com.fyber.inneractive.sdk.config.a.s;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.g.a.m;
import com.fyber.inneractive.sdk.h.l;
import com.fyber.inneractive.sdk.h.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class g extends e {
    com.fyber.inneractive.sdk.d.a.e D;
    public com.fyber.inneractive.sdk.g.a.a E;
    String H;
    public long a;
    public Map<m, com.fyber.inneractive.sdk.d.a.c> F = new LinkedHashMap();
    public List<com.fyber.inneractive.sdk.g.a.f> G = new ArrayList();
    LinkedHashMap<String, String> I = new LinkedHashMap<>();

    @Override // com.fyber.inneractive.sdk.j.e
    public final InneractiveErrorCode a() {
        return a(null, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026 A[PHI: r0 r1
      0x0026: PHI (r0v9 com.fyber.inneractive.sdk.external.InneractiveErrorCode) = 
      (r0v4 com.fyber.inneractive.sdk.external.InneractiveErrorCode)
      (r0v5 com.fyber.inneractive.sdk.external.InneractiveErrorCode)
      (r0v6 com.fyber.inneractive.sdk.external.InneractiveErrorCode)
      (r0v8 com.fyber.inneractive.sdk.external.InneractiveErrorCode)
      (r0v11 com.fyber.inneractive.sdk.external.InneractiveErrorCode)
     binds: [B:24:0x007f, B:21:0x0072, B:18:0x0065, B:11:0x0036, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]
      0x0026: PHI (r1v17 com.fyber.inneractive.sdk.h.l) = 
      (r1v12 com.fyber.inneractive.sdk.h.l)
      (r1v13 com.fyber.inneractive.sdk.h.l)
      (r1v14 com.fyber.inneractive.sdk.h.l)
      (r1v16 com.fyber.inneractive.sdk.h.l)
      (r1v29 com.fyber.inneractive.sdk.h.l)
     binds: [B:24:0x007f, B:21:0x0072, B:18:0x0065, B:11:0x0036, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.fyber.inneractive.sdk.j.e
    public final InneractiveErrorCode a(InneractiveAdRequest inneractiveAdRequest, s sVar) {
        InneractiveErrorCode inneractiveErrorCode;
        l lVar;
        n.b bVarA;
        new com.fyber.inneractive.sdk.d.a.f();
        String str = this.l;
        if ("VastErrorInvalidFile".equals(str)) {
            inneractiveErrorCode = InneractiveErrorCode.SERVER_INVALID_RESPONSE;
            lVar = l.VAST_ERROR_INVALID_RESPONSE;
            if (this.m != null) {
                bVarA = new n.b().a("exception", this.m);
            } else {
                bVarA = null;
            }
        } else if ("ErrorNoCompatibleMediaFile".equals(str)) {
            inneractiveErrorCode = InneractiveErrorCode.SERVER_INVALID_RESPONSE;
            lVar = l.VAST_ERROR_NO_COMPATIBLE_MEDIA_FILE;
            Map<m, com.fyber.inneractive.sdk.d.a.c> map = this.F;
            if (map != null) {
                bVarA = com.fyber.inneractive.sdk.d.a.f.a(map);
            } else {
                bVarA = null;
            }
        } else if ("VastErrorTooManyWrappers".equals(str)) {
            inneractiveErrorCode = InneractiveErrorCode.SERVER_INVALID_RESPONSE;
            lVar = l.VAST_ERROR_TOO_MANY_WRAPPERS;
            bVarA = new n.b().a("max", Integer.valueOf(com.fyber.inneractive.sdk.config.a.c()));
        } else {
            if ("ErrorNoMediaFiles".equals(str)) {
                inneractiveErrorCode = InneractiveErrorCode.SERVER_INVALID_RESPONSE;
                lVar = l.VAST_ERROR_NO_MEDIA_FILES;
            } else if ("ErrorConfigurationMismatch".equals(str)) {
                inneractiveErrorCode = InneractiveErrorCode.ERROR_CONFIGURATION_MISMATCH;
                lVar = l.INTERNAL_CONFIG_MISMATCH;
            } else if ("VastErrorUnsecure".equals(str)) {
                inneractiveErrorCode = InneractiveErrorCode.SERVER_INVALID_RESPONSE;
                lVar = l.VAST_ERROR_UNSECURE_URL;
            } else {
                inneractiveErrorCode = null;
                lVar = null;
                bVarA = null;
            }
            bVarA = null;
        }
        if (lVar != null) {
            n.a aVar = new n.a(lVar, inneractiveAdRequest, this, sVar == null ? null : sVar.b());
            if (bVarA != null) {
                aVar.a(bVarA);
            }
            aVar.b(null);
        }
        List<com.fyber.inneractive.sdk.g.a.f> list = this.G;
        if (list != null && list.size() > 0) {
            n.a aVar2 = new n.a(com.fyber.inneractive.sdk.h.m.VAST_EVENT_COMPANION_FILTERED, inneractiveAdRequest, this, sVar == null ? null : sVar.b());
            n.b bVar = new n.b();
            JSONArray jSONArray = new JSONArray();
            Iterator<com.fyber.inneractive.sdk.g.a.f> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().a());
            }
            bVar.a("companion_data", jSONArray);
            aVar2.a(bVar);
            aVar2.b(null);
        }
        com.fyber.inneractive.sdk.g.a.a aVar3 = this.E;
        int size = aVar3 != null ? aVar3.f.size() : 0;
        List<com.fyber.inneractive.sdk.g.a.f> list2 = this.G;
        int size2 = list2 != null ? list2.size() : 0;
        n.a aVar4 = new n.a(com.fyber.inneractive.sdk.h.m.NUMBER_OF_COMPANIONS, inneractiveAdRequest, this, sVar == null ? null : sVar.b());
        n.b bVar2 = new n.b();
        bVar2.a("number_of_endcards", Integer.valueOf(size + size2));
        aVar4.a(bVar2);
        aVar4.b(null);
        return inneractiveErrorCode;
    }
}

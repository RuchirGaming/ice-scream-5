package com.fyber.inneractive.sdk.j;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.config.t;
import com.fyber.inneractive.sdk.g.a.m;
import com.fyber.inneractive.sdk.g.a.s;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.p;
import com.fyber.inneractive.sdk.util.u;
import com.fyber.inneractive.sdk.util.z;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class d extends b {
    g c;
    t d;
    com.fyber.inneractive.sdk.g.a.c e;
    List<com.fyber.inneractive.sdk.g.a.c> f = new ArrayList();
    int g;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.j.b
    public final boolean b() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fyber.inneractive.sdk.j.b
    public final e a() {
        this.a = new g();
        this.c = (g) this.a;
        return this.a;
    }

    @Override // com.fyber.inneractive.sdk.j.b
    public final void a(String str, t tVar) throws Exception {
        this.d = tVar;
        if (tVar == null || tVar.f == null) {
            this.a.l = "ErrorConfigurationMismatch";
            return;
        }
        this.c.a = System.currentTimeMillis();
        this.g = com.fyber.inneractive.sdk.config.a.c();
        this.c.H = str;
        while (true) {
            try {
                try {
                    List<com.fyber.inneractive.sdk.g.a.c> list = b(str).a;
                    if (list == null || list.size() == 0) {
                        break;
                    }
                    com.fyber.inneractive.sdk.g.a.c cVar = list.get(0);
                    s sVar = cVar.b;
                    if (sVar != null) {
                        IAlog.b("Vast response parser: found VAST wrapper #%d", Integer.valueOf(this.f.size()));
                        if (this.f.size() >= this.g) {
                            IAlog.b("Vast response parser: too many vast wrappers! Only %dallowed. stopping", Integer.valueOf(this.g));
                            throw new com.fyber.inneractive.sdk.d.a.e("VastErrorTooManyWrappers", "More than " + this.g + " found");
                        }
                        this.f.add(cVar);
                        String str2 = sVar.e;
                        if (TextUtils.isEmpty(str2)) {
                            IAlog.b("Vast response parser: found an empty tag uri in wrapper! aborting!", new Object[0]);
                            throw new com.fyber.inneractive.sdk.d.a.e("VastErrorInvalidFile", "No ad tag URI for wrapper");
                        }
                        if (!u.f(str2)) {
                            IAlog.b("Vast response parser: Unsecure Wrapper URL. Aborting! url: %s", str2);
                            throw new com.fyber.inneractive.sdk.d.a.e("VastErrorUnsecure", "Unsecure ad tag URI for wrapper");
                        }
                        String strA = p.a(str2, z.b, z.a, 5);
                        if (TextUtils.isEmpty(strA)) {
                            throw new com.fyber.inneractive.sdk.d.a.e("VastErrorInvalidFile", "Failed getting data from ad tag URI");
                        }
                        this.c.I.put(str2, strA);
                        str = strA;
                    } else {
                        if (cVar.c != null) {
                            this.e = cVar;
                            List<com.fyber.inneractive.sdk.g.a.c> list2 = this.f;
                            com.fyber.inneractive.sdk.d.a.a aVar = new com.fyber.inneractive.sdk.d.a.a();
                            int iIntValue = this.d.f.c.intValue();
                            int iIntValue2 = this.d.f.b.intValue();
                            int iIntValue3 = this.d.f.g.intValue();
                            aVar.a = iIntValue;
                            aVar.b = iIntValue2;
                            aVar.c = iIntValue3;
                            if (UnitDisplayType.VERTICAL.equals(this.d.f.j)) {
                                aVar.d = true;
                            }
                            if (this.d.f.k.contains(2)) {
                                aVar.e = true;
                            }
                            try {
                                this.c.E = aVar.a(cVar, list2);
                            } catch (com.fyber.inneractive.sdk.d.a.e e) {
                                g gVar = this.c;
                                gVar.D = e;
                                gVar.l = e.getMessage();
                            }
                            g gVar2 = this.c;
                            Map<m, com.fyber.inneractive.sdk.d.a.c> map = aVar.f;
                            if (map != null) {
                                gVar2.F.putAll(map);
                            }
                            g gVar3 = this.c;
                            List<com.fyber.inneractive.sdk.g.a.f> list3 = aVar.g;
                            if (list3 != null) {
                                gVar3.G.addAll(list3);
                            }
                            if (IAlog.a == 2) {
                                Map<m, com.fyber.inneractive.sdk.d.a.c> map2 = aVar.f;
                                if (map2.size() > 0) {
                                    IAlog.a(" VParser: Unsupported media files:", new Object[0]);
                                    for (m mVar : map2.keySet()) {
                                        IAlog.a("VParser: %s", mVar);
                                        IAlog.a("VParser: reason = %s", map2.get(mVar));
                                    }
                                    return;
                                }
                                IAlog.a("VParser: Unsupported media files: none", new Object[0]);
                                return;
                            }
                            return;
                        }
                        throw new com.fyber.inneractive.sdk.d.a.e("VastErrorInvalidFile", "A top level ad with no wrapper on inline found!");
                    }
                } catch (com.fyber.inneractive.sdk.d.a.e e2) {
                    this.c.l = e2.getMessage();
                    this.c.m = e2.getCause().getMessage();
                    return;
                }
            } catch (InterruptedException e3) {
                throw e3;
            } catch (Exception e4) {
                this.c.m = String.format("%s", e4.getMessage());
                this.c.l = "VastErrorInvalidFile";
                this.c.B = e4;
                if (IAlog.a == 2) {
                    e4.printStackTrace();
                    return;
                }
                return;
            }
        }
        IAlog.b("Vast response parser: no ads found in model. aborting", new Object[0]);
        throw new com.fyber.inneractive.sdk.d.a.e("ErrorNoMediaFiles", "No ads found in model. Empty Vast?");
    }

    private static com.fyber.inneractive.sdk.g.a.p b(String str) throws com.fyber.inneractive.sdk.d.a.e {
        try {
            String strReplaceFirst = str.replaceFirst("<\\?.*\\?>", "");
            DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
            documentBuilderFactoryNewInstance.setCoalescing(true);
            Document document = documentBuilderFactoryNewInstance.newDocumentBuilder().parse(new InputSource(new StringReader(strReplaceFirst)));
            if (document == null) {
                return null;
            }
            Node firstChild = document.getFirstChild();
            if (firstChild.getNodeName().equalsIgnoreCase("VAST")) {
                return com.fyber.inneractive.sdk.g.a.p.a(firstChild);
            }
            IAlog.b("XML does not contain a VAST tag as its first child!", new Object[0]);
            throw new Exception("XML does not contain a VAST tag as its first child!");
        } catch (Exception e) {
            IAlog.b("Failed parsing Vast file! parsing error = %s", e.getMessage());
            throw new com.fyber.inneractive.sdk.d.a.e("VastErrorInvalidFile", e.getMessage());
        }
    }
}

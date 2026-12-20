package com.fyber.inneractive.sdk.g.a;

import com.fyber.inneractive.sdk.util.ap;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class p {
    public List<c> a;
    private String b;

    private p() {
    }

    public static p a(Node node) {
        if (node == null) {
            return null;
        }
        p pVar = new p();
        pVar.b = ap.c(node, MediationMetaData.KEY_VERSION);
        List<Node> listB = ap.b(node, "Ad");
        if (!listB.isEmpty()) {
            pVar.a = new ArrayList();
            Iterator<Node> it = listB.iterator();
            while (it.hasNext()) {
                pVar.a.add(c.a(it.next()));
            }
        }
        return pVar;
    }

    public final String toString() {
        return new StringBuilder("Vast: version - " + this.b + "\nAds: ").toString();
    }
}

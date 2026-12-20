package com.fyber.inneractive.sdk.g.a;

import com.fyber.inneractive.sdk.util.ap;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class c {
    private static String d = "Wrapper";
    private static String e = "InLine";
    private static String f = "id";
    public String a;
    public s b;
    public k c;

    private c() {
    }

    public static c a(Node node) {
        if (node == null) {
            return null;
        }
        c cVar = new c();
        cVar.a = ap.c(node, f);
        Node nodeA = ap.a(node, d);
        if (nodeA != null) {
            cVar.b = s.b(nodeA);
        }
        Node nodeA2 = ap.a(node, e);
        if (nodeA2 != null) {
            cVar.c = k.b(nodeA2);
        }
        return cVar;
    }

    public final String toString() {
        return "Ad: id = " + this.a + "\n";
    }
}

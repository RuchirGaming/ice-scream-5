package com.fyber.inneractive.sdk.g.a;

import com.fyber.inneractive.sdk.util.ap;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class s extends d {
    public String e;

    private s() {
    }

    static s b(Node node) {
        if (node == null) {
            return null;
        }
        s sVar = new s();
        sVar.a(node);
        return sVar;
    }

    @Override // com.fyber.inneractive.sdk.g.a.d
    protected final void a(Node node) {
        super.a(node);
        this.e = ap.a(ap.a(node, "VASTAdTagURI"));
    }
}

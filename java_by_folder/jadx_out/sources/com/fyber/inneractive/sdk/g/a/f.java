package com.fyber.inneractive.sdk.g.a;

import android.text.TextUtils;
import com.applovin.sdk.AppLovinEventTypes;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.ap;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class f {
    public Integer a;
    public Integer b;
    public i c;
    public String d;
    public String e;
    public String f;
    public List<String> g;
    public com.fyber.inneractive.sdk.d.a.a.C0087a h;
    public List<q> i;
    private String j;
    private String k;
    private Integer l;
    private Integer m;

    f() {
    }

    final void a(Node node) {
        i iVar;
        this.a = ap.d(node, "width");
        this.b = ap.d(node, "height");
        this.j = ap.c(node, "id");
        this.k = ap.c(node, "apiFramework");
        this.l = ap.d(node, "expandedWidth");
        this.m = ap.d(node, "expandedHeight");
        Node nodeA = ap.a(node, "StaticResource");
        if (nodeA != null) {
            if (nodeA == null) {
                iVar = null;
            } else {
                i iVar2 = new i();
                iVar2.a = ap.c(nodeA, "creativeType");
                iVar2.b = ap.a(nodeA);
                iVar = iVar2;
            }
            if (iVar != null) {
                this.c = iVar;
            }
        }
        Node nodeA2 = ap.a(node, "HTMLResource");
        if (nodeA2 != null) {
            this.e = ap.a(nodeA2);
        }
        Node nodeA3 = ap.a(node, "IFrameResource");
        if (nodeA3 != null) {
            this.d = ap.a(nodeA3);
        }
        Node nodeA4 = ap.a(node, "CompanionClickThrough");
        if (nodeA4 != null) {
            this.f = ap.a(nodeA4);
        }
        List<Node> listB = ap.b(node, "CompanionClickTracking");
        if (listB.size() > 0) {
            this.g = new ArrayList();
            Iterator<Node> it = listB.iterator();
            while (it.hasNext()) {
                String strA = ap.a(it.next());
                if (!TextUtils.isEmpty(strA)) {
                    this.g.add(strA);
                }
            }
        }
        Node nodeA5 = ap.a(node, "TrackingEvents");
        if (nodeA5 != null) {
            List<Node> listB2 = ap.b(nodeA5, "Tracking");
            if (listB2.isEmpty()) {
                return;
            }
            this.i = new ArrayList();
            Iterator<Node> it2 = listB2.iterator();
            while (it2.hasNext()) {
                q qVarA = q.a(it2.next());
                if (qVarA != null) {
                    this.i.add(qVarA);
                }
            }
        }
    }

    public final JSONObject a() {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("w", this.a);
            jSONObject.put("h", this.b);
            jSONObject.put("ctr", this.f);
            jSONObject.put("clt", this.g);
            if (this.e != null) {
                jSONObject.put(AppLovinEventTypes.USER_VIEWED_CONTENT, this.e);
                str = "HTMLResource";
            } else {
                str = null;
            }
            if (this.c != null) {
                jSONObject.put(AppLovinEventTypes.USER_VIEWED_CONTENT, this.c.b);
                jSONObject.put("creativeType", this.c.a);
                str = "StaticResource";
            }
            if (!TextUtils.isEmpty(this.d)) {
                jSONObject.put(AppLovinEventTypes.USER_VIEWED_CONTENT, this.d);
                str = "iFrameResource";
            }
            if (str != null) {
                jSONObject.put("type", str);
            }
            if (this.h != null) {
                jSONObject.put(IronSourceConstants.EVENTS_ERROR_REASON, this.h.a);
            }
            return jSONObject;
        } catch (JSONException e) {
            IAlog.b("Failed creating Companion json object: %s", e.getMessage());
            return null;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Companion:  w:");
        sb.append(this.a);
        sb.append(" h:");
        sb.append(this.b);
        sb.append(" ctr:");
        sb.append(this.f);
        sb.append(" clt:");
        sb.append(this.g);
        if (!TextUtils.isEmpty(this.e)) {
            sb.append(" html:");
            sb.append(this.e);
        }
        if (this.c != null) {
            sb.append(" static:");
            sb.append(this.c.b);
            sb.append("creative:");
            sb.append(this.c.a);
        }
        if (!TextUtils.isEmpty(this.d)) {
            sb.append(" iframe:");
            sb.append(this.d);
        }
        sb.append(" events:");
        sb.append(this.i);
        if (this.h != null) {
            sb.append(" reason:");
            sb.append(this.h.a);
        }
        return sb.toString();
    }
}

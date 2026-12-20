package com.fyber.inneractive.sdk.g.a;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.util.ap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class d {
    e a;
    public String b;
    public List<String> c = new ArrayList();
    public List<j> d = new ArrayList();

    protected d() {
    }

    protected void a(Node node) {
        f fVar;
        l lVar;
        m mVar;
        if (node == null) {
            return;
        }
        Node nodeA = ap.a(node, "AdSystem");
        if (nodeA != null) {
            this.a = e.a(nodeA);
        }
        Node nodeA2 = ap.a(node, "Error");
        if (nodeA2 != null) {
            String strA = ap.a(nodeA2);
            if (!TextUtils.isEmpty(strA)) {
                this.b = strA;
            }
        }
        Iterator<Node> it = ap.b(node, "Impression").iterator();
        while (it.hasNext()) {
            String strA2 = ap.a(it.next());
            if (!TextUtils.isEmpty(strA2)) {
                this.c.add(strA2);
            }
        }
        Node nodeA3 = ap.a(node, "Creatives");
        if (nodeA3 != null) {
            for (Node node2 : ap.b(nodeA3, "Creative")) {
                j jVar = null;
                if (node2 != null) {
                    j jVar2 = new j();
                    jVar2.a = ap.c(node2, "AdID");
                    jVar2.b = ap.c(node2, "id");
                    jVar2.c = ap.d(node2, "sequence");
                    Node nodeA4 = ap.a(node2, "Linear");
                    if (nodeA4 != null) {
                        if (nodeA4 == null) {
                            lVar = null;
                        } else {
                            lVar = new l();
                            Node nodeA5 = ap.a(nodeA4, "MediaFiles");
                            if (nodeA5 != null) {
                                List<Node> listB = ap.b(nodeA5, "MediaFile");
                                if (!listB.isEmpty()) {
                                    lVar.a = new ArrayList();
                                    for (Node node3 : listB) {
                                        if (node3 == null) {
                                            mVar = null;
                                        } else {
                                            mVar = new m();
                                            mVar.a = ap.c(node3, "delivery");
                                            mVar.b = ap.d(node3, "width");
                                            mVar.c = ap.d(node3, "height");
                                            mVar.d = ap.c(node3, "type");
                                            mVar.e = ap.c(node3, "id");
                                            mVar.g = ap.c(node3, "apiFramework");
                                            mVar.f = ap.d(node3, "bitrate");
                                            mVar.h = ap.e(node3, "maintainAspectRatio");
                                            mVar.i = ap.e(node3, "scalable");
                                            mVar.j = ap.a(node3);
                                        }
                                        if (mVar != null) {
                                            lVar.a.add(mVar);
                                        }
                                    }
                                }
                            }
                            Node nodeA6 = ap.a(nodeA4, "VideoClicks");
                            if (nodeA6 != null) {
                                lVar.c = ap.a(ap.a(nodeA6, "ClickThrough"));
                                List<Node> listB2 = ap.b(nodeA6, "ClickTracking");
                                if (!listB2.isEmpty()) {
                                    lVar.d = new ArrayList();
                                    Iterator<Node> it2 = listB2.iterator();
                                    while (it2.hasNext()) {
                                        String strA3 = ap.a(it2.next());
                                        if (!TextUtils.isEmpty(strA3)) {
                                            lVar.d.add(strA3);
                                        }
                                    }
                                }
                            }
                            Node nodeA7 = ap.a(nodeA4, "TrackingEvents");
                            if (nodeA7 != null) {
                                List<Node> listB3 = ap.b(nodeA7, "Tracking");
                                if (!listB3.isEmpty()) {
                                    lVar.b = new ArrayList();
                                    Iterator<Node> it3 = listB3.iterator();
                                    while (it3.hasNext()) {
                                        q qVarA = q.a(it3.next());
                                        if (qVarA != null) {
                                            lVar.b.add(qVarA);
                                        }
                                    }
                                }
                            }
                            Node nodeA8 = ap.a(nodeA4, "Duration");
                            if (nodeA8 != null) {
                                lVar.e = ap.a(nodeA8);
                            }
                        }
                        jVar2.d = lVar;
                    }
                    Node nodeA9 = ap.a(node2, "CompanionAds");
                    if (nodeA9 != null) {
                        List<Node> listB4 = ap.b(nodeA9, "Companion");
                        jVar2.e = new ArrayList();
                        for (Node node4 : listB4) {
                            if (node4 == null) {
                                fVar = null;
                            } else {
                                fVar = new f();
                                fVar.a(node4);
                            }
                            if (fVar != null) {
                                jVar2.e.add(fVar);
                            }
                        }
                    }
                    jVar = jVar2;
                }
                if (jVar != null) {
                    this.d.add(jVar);
                }
            }
        }
    }
}

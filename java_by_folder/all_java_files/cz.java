package com.my.target;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class cz {
    private final Set<cy> eO = new HashSet();
    private final Set<cx> eP = new HashSet();
    private final ArrayList<cw> eQ = new ArrayList<>();
    private final ArrayList<cv> eR = new ArrayList<>();

    private cz() {
    }

    public static cz cx() {
        return new cz();
    }

    public ArrayList<cy> K(String str) {
        ArrayList<cy> arrayList = new ArrayList<>();
        for (cy cyVar : this.eO) {
            if (str.equals(cyVar.getType())) {
                arrayList.add(cyVar);
            }
        }
        return arrayList;
    }

    public void a(cz czVar, float f) {
        this.eO.addAll(czVar.cB());
        this.eR.addAll(czVar.cz());
        if (f <= 0.0f) {
            this.eP.addAll(czVar.cA());
            this.eQ.addAll(czVar.cy());
            return;
        }
        for (cx cxVar : czVar.cA()) {
            float fCv = cxVar.cv();
            if (fCv >= 0.0f) {
                cxVar.l((fCv * f) / 100.0f);
                cxVar.m(-1.0f);
            }
            b(cxVar);
        }
        for (cw cwVar : czVar.cy()) {
            float fCv2 = cwVar.cv();
            if (fCv2 >= 0.0f) {
                cwVar.l((fCv2 * f) / 100.0f);
                cwVar.m(-1.0f);
            }
            b(cwVar);
        }
    }

    public void b(cy cyVar) {
        Set set;
        ArrayList arrayList;
        da daVar;
        if (!(cyVar instanceof cx)) {
            if (cyVar instanceof cw) {
                daVar = (cw) cyVar;
                if (!this.eQ.isEmpty()) {
                    int size = this.eQ.size();
                    while (size > 0 && this.eQ.get(size - 1).cu() < daVar.cu()) {
                        size--;
                    }
                    this.eQ.add(size, (cw) daVar);
                    return;
                }
                arrayList = this.eQ;
            } else if (cyVar instanceof cv) {
                arrayList = this.eR;
                daVar = (cv) cyVar;
            } else {
                set = this.eO;
            }
            arrayList.add(daVar);
            return;
        }
        set = this.eP;
        cyVar = (cx) cyVar;
        set.add(cyVar);
    }

    public void c(List<cx> list) {
        list.addAll(this.eP);
        Collections.sort(list, new Comparator<cx>() { // from class: com.my.target.cz.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(cx cxVar, cx cxVar2) {
                return (int) (cxVar2.cu() - cxVar.cu());
            }
        });
    }

    public Set<cx> cA() {
        return new HashSet(this.eP);
    }

    public Set<cy> cB() {
        return new HashSet(this.eO);
    }

    public boolean cC() {
        return (this.eO.isEmpty() && this.eP.isEmpty() && this.eQ.isEmpty() && this.eR.isEmpty()) ? false : true;
    }

    public ArrayList<cw> cy() {
        return new ArrayList<>(this.eQ);
    }

    public ArrayList<cv> cz() {
        return new ArrayList<>(this.eR);
    }

    public void e(ArrayList<cy> arrayList) {
        Iterator<cy> it = arrayList.iterator();
        while (it.hasNext()) {
            b(it.next());
        }
    }

    public void f(ArrayList<cx> arrayList) {
        this.eP.addAll(arrayList);
    }
}

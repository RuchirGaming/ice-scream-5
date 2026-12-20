package com.my.target;

import com.my.target.bt;
import com.my.target.common.models.AudioData;
import com.my.target.common.models.VideoData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class cr<T extends bt> extends cn {
    private final String name;
    private final ArrayList<cf<T>> banners = new ArrayList<>();
    private final ArrayList<bp> ew = new ArrayList<>();
    private final ArrayList<bp> ex = new ArrayList<>();
    private final ArrayList<bp> ey = new ArrayList<>();
    private int ez = 10;
    private int eA = -1;

    private cr(String str) {
        this.name = str;
    }

    public static cr<VideoData> x(String str) {
        return z(str);
    }

    public static cr<AudioData> y(String str) {
        return z(str);
    }

    private static <T extends bt> cr<T> z(String str) {
        return new cr<>(str);
    }

    public void a(cf<T> cfVar, int i) {
        int size = this.banners.size();
        if (i < 0 || i > size) {
            return;
        }
        this.banners.add(i, cfVar);
        for (bp bpVar : this.ey) {
            int position = bpVar.getPosition();
            if (position >= i) {
                bpVar.setPosition(position + 1);
            }
        }
    }

    public void b(cr<T> crVar) {
        this.banners.addAll(crVar.banners);
        this.ew.addAll(crVar.ew);
        this.ex.addAll(crVar.ex);
    }

    public int bY() {
        return this.ez;
    }

    public int bZ() {
        return this.eA;
    }

    public void c(bp bpVar) {
        ArrayList<bp> arrayList;
        if (bpVar.ba()) {
            arrayList = this.ex;
        } else {
            arrayList = bpVar.aY() ? this.ew : this.ey;
        }
        arrayList.add(bpVar);
    }

    public List<cf<T>> ca() {
        return new ArrayList(this.banners);
    }

    public ArrayList<bp> cb() {
        return new ArrayList<>(this.ex);
    }

    public bp cc() {
        if (this.ew.size() > 0) {
            return this.ew.remove(0);
        }
        return null;
    }

    public void cd() {
        this.ey.clear();
    }

    public boolean ce() {
        return (this.ex.isEmpty() && this.ew.isEmpty()) ? false : true;
    }

    public void g(cf<T> cfVar) {
        this.banners.add(cfVar);
    }

    @Override // com.my.target.cn
    public int getBannersCount() {
        return this.banners.size();
    }

    public String getName() {
        return this.name;
    }

    public ArrayList<bp> j(float f) {
        ArrayList<bp> arrayList = new ArrayList<>();
        for (bp bpVar : this.ex) {
            if (bpVar.getPoint() == f) {
                arrayList.add(bpVar);
            }
        }
        if (arrayList.size() > 0) {
            this.ex.removeAll(arrayList);
        }
        return arrayList;
    }

    public void s(int i) {
        this.ez = i;
    }

    public void t(int i) {
        this.eA = i;
    }
}

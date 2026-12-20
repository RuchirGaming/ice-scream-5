package com.my.target;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ct extends cn {
    private boolean dx;
    private JSONObject eD;
    private String eE;
    private String eF;
    private String eG;
    private String eH;
    private String eI;
    private final String name;
    private String title;
    private final ArrayList<cj> banners = new ArrayList<>();
    private final ArrayList<Pair<String, String>> eC = new ArrayList<>();

    private ct(String str) {
        this.name = str;
    }

    public static ct A(String str) {
        return new ct(str);
    }

    public void B(String str) {
        this.eE = str;
    }

    public void C(String str) {
        this.eF = str;
    }

    public void D(String str) {
        this.eG = str;
    }

    public void E(String str) {
        this.eH = str;
    }

    public void F(String str) {
        this.eI = str;
    }

    public String G(String str) {
        for (Pair<String, String> pair : this.eC) {
            if (str.equals(pair.first)) {
                return (String) pair.second;
            }
        }
        return null;
    }

    public void a(cj cjVar) {
        this.banners.add(cjVar);
    }

    public void c(JSONObject jSONObject) {
        this.eD = jSONObject;
    }

    public List<cj> ca() {
        return new ArrayList(this.banners);
    }

    public JSONObject ci() {
        return this.eD;
    }

    public ArrayList<Pair<String, String>> cj() {
        return this.eC;
    }

    public String ck() {
        return this.eE;
    }

    public String cl() {
        return this.eF;
    }

    public String cm() {
        return this.eG;
    }

    public String cn() {
        return this.eH;
    }

    public String co() {
        return this.eI;
    }

    @Override // com.my.target.cn
    public int getBannersCount() {
        return this.banners.size();
    }

    public String getName() {
        return this.name;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isCached() {
        return this.dx;
    }

    public void s(boolean z) {
        this.dx = z;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}

package com.inmobi.media;

import com.ironsource.environment.TokenConstants;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeAsset.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class bh {
    private static final String z = bh.class.getSimpleName();
    String a;
    public String b;
    public bi c;
    public String d;
    public Object e;
    JSONObject f;
    String g;
    public boolean h;
    public byte i;
    public String j;
    public byte k;
    public byte l;
    public byte m;
    byte n;
    public int o;
    public int p;
    String q;
    public String r;
    public String s;
    public bh t;
    public List<bt> u;
    public Map<String, Object> v;
    public Object w;
    public int x;
    public bh y;

    public bh() {
        this("", TokenConstants.MINIMIZED_IS_ROOT_DEVICE, "CONTAINER", new bi());
    }

    public bh(String str, String str2, String str3, bi biVar) {
        this(str, str2, str3, biVar, new LinkedList());
    }

    public bh(String str, String str2, String str3, bi biVar, List<bt> list) {
        this.a = str;
        this.d = str2;
        this.b = str3;
        this.c = biVar;
        this.e = null;
        this.g = "";
        this.h = false;
        this.i = (byte) 0;
        this.j = "";
        this.l = (byte) 0;
        this.k = (byte) 0;
        this.m = (byte) 0;
        this.n = (byte) 2;
        this.x = 0;
        this.o = -1;
        this.q = "";
        this.r = "";
        this.f = new JSONObject();
        LinkedList linkedList = new LinkedList();
        this.u = linkedList;
        linkedList.addAll(list);
        this.v = new HashMap();
    }

    public final void a(String str, Map<String, String> map) {
        if (this.u.size() == 0) {
            return;
        }
        for (bt btVar : this.u) {
            if (str.equals(btVar.d)) {
                a(btVar, map);
            }
        }
    }

    public final void a(List<bt> list) {
        this.u.addAll(list);
    }

    public final void a(String str) {
        this.r = str.trim();
    }

    public final void b(String str) {
        this.s = str.trim();
    }

    public static void a(bt btVar, Map<String, String> map) {
        ay.a().a(hb.a(btVar.b, map), btVar.e, true);
    }
}

package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
@Deprecated
public class Ao extends Bo {
    private final Io g;
    private final Io h;
    private final Io i;
    private final Io j;

    public Ao(Context context, String str) {
        super(context, str);
        this.g = new Io("init_event_pref_key", b());
        this.h = new Io("init_event_pref_key");
        this.i = new Io("first_event_pref_key", b());
        this.j = new Io("fitst_event_description_key", b());
    }

    private void a(Io io) {
        this.d.edit().remove(io.a()).apply();
    }

    static String b(String str) {
        return new Io("init_event_pref_key", str).a();
    }

    @Override // com.yandex.metrica.impl.ob.Bo
    protected String c() {
        return "_initpreferences";
    }

    @Deprecated
    public String c(String str) {
        return this.d.getString(this.h.a(), str);
    }

    public String d(String str) {
        return this.d.getString(this.j.a(), str);
    }

    public String e(String str) {
        return this.d.getString(this.i.a(), str);
    }

    public String f(String str) {
        return this.d.getString(this.g.a(), str);
    }

    @Deprecated
    public void g(String str) {
        a(new Io("init_event_pref_key", str));
    }

    public void h() {
        a(this.i);
    }

    public void i() {
        a(this.g);
    }

    public void j() {
        a(this.g.a(), "DONE").a();
    }

    static String h(String str) {
        return str.replace("init_event_pref_key", "");
    }

    Map<String, ?> e() {
        return this.d.getAll();
    }

    @Deprecated
    public void f() {
        a(this.h);
    }

    public void g() {
        a(this.j);
    }
}

package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
abstract class oy {
    protected final op a;

    protected abstract boolean a(yk ykVar) throws lk;

    protected abstract boolean a(yk ykVar, long j) throws lk;

    public static final class a extends lk {
        public a(String str) {
            super(str);
        }
    }

    protected oy(op opVar) {
        this.a = opVar;
    }

    public final boolean b(yk ykVar, long j) throws lk {
        return a(ykVar) && a(ykVar, j);
    }
}

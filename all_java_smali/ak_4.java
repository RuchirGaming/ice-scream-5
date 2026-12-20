package com.inmobi.media;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: AdAssetBatch.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ak {
    Set<bb> b;
    int d;
    int e;
    public String f;
    public String g;
    private String h;
    private String i;
    private final WeakReference<av> j;
    public List<aj> a = new ArrayList();
    Set<String> c = new HashSet();

    public ak(String str, String str2, Set<bb> set, av avVar) {
        this.h = str;
        this.i = str2;
        this.b = set;
        this.j = new WeakReference<>(avVar);
    }

    public ak(String str, Set<bb> set, av avVar, String str2) {
        this.h = str;
        this.g = str2;
        this.b = set;
        this.j = new WeakReference<>(avVar);
    }

    public final av a() {
        return this.j.get();
    }

    public final String toString() {
        return "AdAssetBatch{mRawAssets=" + this.b + ", mBatchDownloadSuccessCount=" + this.d + ", mBatchDownloadFailureCount=" + this.e + '}';
    }
}

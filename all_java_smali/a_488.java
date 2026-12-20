package com.bytedance.sdk.openadsdk.video.b;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.video.d.b;

/* JADX INFO: compiled from: VideoInfoModel.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class a {
    private String a;
    private String b;
    private int c = 204800;

    public String a() {
        return this.a;
    }

    public void a(String str) {
        this.a = str;
    }

    public String b() {
        if (TextUtils.isEmpty(this.b)) {
            this.b = b.a(this.a);
        }
        return this.b;
    }

    public void b(String str) {
        this.b = str;
    }

    public int c() {
        return this.c;
    }

    public void a(int i) {
        this.c = i;
    }
}

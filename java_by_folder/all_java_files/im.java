package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class im {
    private static final im pW = new im();

    im() {
    }

    public static void a(cy cyVar, Context context) {
        pW.b(cyVar, context);
    }

    public static void a(List<cy> list, Context context) {
        pW.b(list, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(cy cyVar) {
        String string;
        StringBuilder sb;
        if (cyVar instanceof cx) {
            string = "tracking progress stat value:" + ((cx) cyVar).cu() + " url:" + cyVar.getUrl();
        } else {
            if (cyVar instanceof cw) {
                cw cwVar = (cw) cyVar;
                int iCD = cwVar.cD();
                float fCu = cwVar.cu();
                boolean zCt = cwVar.ct();
                sb = new StringBuilder();
                sb.append("tracking ovv stat percent:");
                sb.append(iCD);
                sb.append(" value:");
                sb.append(fCu);
                sb.append(" ovv:");
                sb.append(zCt);
            } else if (cyVar instanceof cv) {
                cv cvVar = (cv) cyVar;
                int iCD2 = cvVar.cD();
                float fCu2 = cvVar.cu();
                float duration = cvVar.getDuration();
                sb = new StringBuilder();
                sb.append("tracking mrc stat percent: value:");
                sb.append(fCu2);
                sb.append(" percent ");
                sb.append(iCD2);
                sb.append(" duration:");
                sb.append(duration);
            } else {
                string = "tracking stat type:" + cyVar.getType() + " url:" + cyVar.getUrl();
            }
            sb.append(" url:");
            sb.append(cyVar.getUrl());
            string = sb.toString();
        }
        ae.a(string);
    }

    public static void o(String str, Context context) {
        pW.p(str, context);
    }

    String a(String str, boolean z) {
        if (z) {
            str = ip.decode(str);
        }
        if (URLUtil.isNetworkUrl(str)) {
            return str;
        }
        ae.a("invalid stat url: " + str);
        return null;
    }

    String am(String str) {
        return a(str, true);
    }

    void b(final cy cyVar, Context context) {
        if (cyVar != null) {
            final Context applicationContext = context.getApplicationContext();
            af.b(new Runnable() { // from class: com.my.target.im.1
                @Override // java.lang.Runnable
                public void run() {
                    im.this.c(cyVar);
                    String strA = im.this.a(cyVar.getUrl(), cyVar.cw());
                    if (strA != null) {
                        df.cL().f(strA, applicationContext);
                    }
                }
            });
        }
    }

    void b(final List<cy> list, Context context) {
        if (list == null || list.size() <= 0) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        af.b(new Runnable() { // from class: com.my.target.im.2
            @Override // java.lang.Runnable
            public void run() {
                df dfVarCL = df.cL();
                for (cy cyVar : list) {
                    im.this.c(cyVar);
                    String strA = im.this.a(cyVar.getUrl(), cyVar.cw());
                    if (strA != null) {
                        dfVarCL.f(strA, applicationContext);
                    }
                }
            }
        });
    }

    void p(final String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        af.b(new Runnable() { // from class: com.my.target.im.3
            @Override // java.lang.Runnable
            public void run() {
                String strAm = im.this.am(str);
                if (strAm != null) {
                    df.cL().f(strAm, applicationContext);
                }
            }
        });
    }
}

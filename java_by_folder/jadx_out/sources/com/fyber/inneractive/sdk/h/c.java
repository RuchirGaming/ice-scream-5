package com.fyber.inneractive.sdk.h;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class c implements com.fyber.inneractive.sdk.util.ah {
    public Handler c;
    public int d;
    final BlockingQueue<JSONObject> a = new LinkedBlockingQueue();
    private JSONArray g = new JSONArray();
    public boolean e = false;
    public boolean f = false;
    public final HandlerThread b = new HandlerThread("EventCollectorHandlerThread", 0);

    @Override // com.fyber.inneractive.sdk.util.ah
    public final void a(Message message) {
        String string;
        if (message.what == 12312329 || message.what == 20150330) {
            if (this.e && this.a.size() > 0) {
                while (true) {
                    JSONObject jSONObjectPoll = null;
                    string = null;
                    if (this.a.size() <= 0) {
                        break;
                    }
                    try {
                        jSONObjectPoll = this.a.poll();
                    } catch (Throwable unused) {
                    }
                    if (jSONObjectPoll != null) {
                        this.g.put(jSONObjectPoll);
                    }
                }
                if (this.g.length() > 0) {
                    final JSONArray jSONArray = this.g;
                    final String strA = com.fyber.inneractive.sdk.config.a.a();
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        string = jSONArray.toString();
                    } catch (Throwable unused2) {
                    }
                    if (string != null) {
                        IAConfigManager.h().a(new ad(new r<String>() { // from class: com.fyber.inneractive.sdk.h.c.2
                            @Override // com.fyber.inneractive.sdk.h.r
                            public final /* synthetic */ void a(String str, Exception exc, boolean z) {
                                String str2 = str;
                                IAlog.b("Event Request: Hitting URL finished: %s, body: %s", strA, jSONArray);
                                if (exc == null) {
                                    IAlog.b("Event Request: Hitting URL response code: %s", str2);
                                } else {
                                    IAlog.b("Event Request: Hitting URL failed: %s", exc);
                                }
                                IAlog.b("Event Request: Url hit took %s millis", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                            }
                        }, strA, string));
                    }
                    this.g = new JSONArray();
                }
            }
            Handler handler = this.c;
            if (handler != null) {
                handler.removeMessages(12312329);
                this.c.sendEmptyMessageDelayed(12312329, this.d * 1000);
            }
        }
    }

    public final void a() {
        Handler handler = this.c;
        if (handler == null || !handler.hasMessages(12312329)) {
            return;
        }
        this.c.removeMessages(12312329);
    }

    static JSONObject a(h hVar) {
        JSONObject jSONObject = new JSONObject();
        if (hVar != null) {
            Map<String, Object> map = hVar.a;
            for (String str : map.keySet()) {
                Object obj = map.get(str);
                if (obj != null) {
                    try {
                        jSONObject.put(str, obj);
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        String strC = hVar != null ? hVar.c() : null;
        if (strC != null) {
            int length = strC.length();
            if (length > 51200) {
                int iIndexOf = strC.indexOf("iawrapper");
                if (iIndexOf == -1) {
                    iIndexOf = 0;
                }
                strC = strC.substring(iIndexOf, 51199);
                IAlog.b("Sdk event dispatcher: message size %d is too long! trimming message to %d Characters", Integer.valueOf(length), 51200);
            }
            try {
                jSONObject.put("ad", strC);
            } catch (JSONException e) {
                IAlog.a("Failed inserting ad body to json", e, new Object[0]);
            }
        }
        if (IAlog.a == IAlog.b) {
            try {
                IAlog.a(IAlog.b, "%s, Event: %s", "SDK_EVENT", jSONObject.toString());
            } catch (Throwable unused2) {
            }
        }
        return jSONObject;
    }
}

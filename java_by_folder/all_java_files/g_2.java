package com.my.target;

import android.content.Context;
import com.my.target.common.models.VideoData;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class g extends c<co> {
    private g() {
    }

    private void a(bp bpVar, dl dlVar, JSONObject jSONObject, cr crVar, ArrayList<bp> arrayList, ArrayList<bp> arrayList2) {
        bp bpVarD = dlVar.d(jSONObject);
        if (bpVarD == null) {
            return;
        }
        bpVarD.r(crVar.getName());
        if (bpVarD.aZ() != -1) {
            arrayList2.add(bpVarD);
            return;
        }
        arrayList.add(bpVarD);
        if (!bpVarD.ba() && !bpVarD.aY()) {
            bpVar.b(bpVarD);
            int position = bpVar.getPosition();
            if (position < 0) {
                position = crVar.getBannersCount();
            }
            bpVarD.setPosition(position);
        }
        crVar.c(bpVarD);
    }

    private void a(ec<VideoData> ecVar, cr<VideoData> crVar, bp bpVar) {
        int position = bpVar.getPosition();
        for (cf<T> cfVar : ecVar.cU()) {
            Boolean boolBg = bpVar.bg();
            if (boolBg != null) {
                cfVar.setAllowClose(boolBg.booleanValue());
            }
            float allowCloseDelay = bpVar.getAllowCloseDelay();
            if (allowCloseDelay > 0.0f) {
                cfVar.setAllowCloseDelay(allowCloseDelay);
            }
            Boolean boolBh = bpVar.bh();
            if (boolBh != null) {
                cfVar.setAllowPause(boolBh.booleanValue());
            }
            Boolean boolBm = bpVar.bm();
            if (boolBm != null) {
                cfVar.setDirectLink(boolBm.booleanValue());
            }
            Boolean boolBn = bpVar.bn();
            if (boolBn != null) {
                cfVar.setOpenInBrowser(boolBn.booleanValue());
            }
            Boolean boolBo = bpVar.bo();
            if (boolBo != null) {
                cfVar.setAllowReplay(boolBo.booleanValue());
            }
            cfVar.setCloseActionText("Close");
            cfVar.setPoint(bpVar.getPoint());
            cfVar.setPointP(bpVar.getPointP());
            if (position >= 0) {
                crVar.a(cfVar, position);
                position++;
            } else {
                crVar.g(cfVar);
            }
        }
    }

    private void a(ArrayList<bp> arrayList, ArrayList<bp> arrayList2) {
        for (bp bpVar : arrayList2) {
            for (bp bpVar2 : arrayList) {
                if (bpVar.aZ() == bpVar2.getId()) {
                    bpVar2.a(bpVar);
                    break;
                }
            }
        }
    }

    private void a(JSONObject jSONObject, dl dlVar, cr<VideoData> crVar, Cdo cdo, bp bpVar) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(crVar.getName());
        if (jSONArrayOptJSONArray == null) {
            return;
        }
        int position = bpVar.getPosition();
        ArrayList<bp> arrayList = new ArrayList<>();
        ArrayList<bp> arrayList2 = new ArrayList<>();
        int i = position;
        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
            if (jSONObjectOptJSONObject != null) {
                if ("additionalData".equals(jSONObjectOptJSONObject.optString("type"))) {
                    a(bpVar, dlVar, jSONObjectOptJSONObject, crVar, arrayList2, arrayList);
                } else {
                    cf<VideoData> cfVarNewVideoBanner = cf.newVideoBanner();
                    if (cdo.a(jSONObjectOptJSONObject, cfVarNewVideoBanner)) {
                        float point = bpVar.getPoint();
                        if (point >= 0.0f) {
                            cfVarNewVideoBanner.setPoint(point);
                        }
                        float pointP = bpVar.getPointP();
                        if (pointP >= 0.0f) {
                            cfVarNewVideoBanner.setPointP(pointP);
                        }
                        if (i >= 0) {
                            crVar.a(cfVarNewVideoBanner, i);
                            i++;
                        } else {
                            crVar.g(cfVarNewVideoBanner);
                        }
                    }
                }
            }
        }
        a(arrayList2, arrayList);
    }

    private co b(String str, bp bpVar, co coVar, a aVar, Context context) {
        ec<VideoData> ecVarA = ec.a(aVar, bpVar, context);
        ecVarA.S(str);
        String strBf = bpVar.bf();
        if (strBf == null) {
            strBf = "preroll";
        }
        if (coVar == null) {
            coVar = co.bR();
        }
        cr<VideoData> crVarV = coVar.v(strBf);
        if (crVarV == null) {
            return coVar;
        }
        if (ecVarA.cU().isEmpty()) {
            bp bpVarCV = ecVarA.cV();
            if (bpVarCV != null) {
                bpVarCV.r(crVarV.getName());
                int position = bpVar.getPosition();
                if (position < 0) {
                    position = crVarV.getBannersCount();
                }
                bpVarCV.setPosition(position);
                crVarV.c(bpVarCV);
            }
        } else {
            a(ecVarA, crVarV, bpVar);
        }
        return coVar;
    }

    private co c(String str, bp bpVar, co coVar, a aVar, Context context) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectA = a(str, context);
        if (jSONObjectA == null || (jSONObjectOptJSONObject = jSONObjectA.optJSONObject(aVar.getFormat())) == null) {
            return coVar;
        }
        if (coVar == null) {
            coVar = co.bR();
        }
        dp.cR().a(jSONObjectOptJSONObject, coVar);
        dl dlVarA = dl.a(bpVar, aVar, context);
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("sections");
        if (jSONObjectOptJSONObject2 != null) {
            String strBf = bpVar.bf();
            if (strBf != null) {
                cr<VideoData> crVarV = coVar.v(strBf);
                if (crVarV != null) {
                    a(jSONObjectOptJSONObject2, dlVarA, crVarV, Cdo.c(bpVar, aVar, context), bpVar);
                }
            } else {
                Iterator<cr<VideoData>> it = coVar.bS().iterator();
                while (it.hasNext()) {
                    a(jSONObjectOptJSONObject2, dlVarA, it.next(), Cdo.c(bpVar, aVar, context), bpVar);
                }
            }
        }
        return coVar;
    }

    public static c<co> f() {
        return new g();
    }

    @Override // com.my.target.c
    public co a(String str, bp bpVar, co coVar, a aVar, Context context) {
        return isVast(str) ? b(str, bpVar, coVar, aVar, context) : c(str, bpVar, coVar, aVar, context);
    }
}

package com.my.target;

import android.content.Context;
import com.my.target.common.models.AudioData;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class j extends c<cp> {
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

    private void a(ec<AudioData> ecVar, cr<AudioData> crVar, bp bpVar) {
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
            Boolean boolBi = bpVar.bi();
            if (boolBi != null) {
                cfVar.setAllowSeek(boolBi.booleanValue());
            }
            Boolean boolBj = bpVar.bj();
            if (boolBj != null) {
                cfVar.setAllowSkip(boolBj.booleanValue());
            }
            Boolean boolBk = bpVar.bk();
            if (boolBk != null) {
                cfVar.setAllowTrackChange(boolBk.booleanValue());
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
            float point = bpVar.getPoint();
            if (point >= 0.0f) {
                cfVar.setPoint(point);
            }
            float pointP = bpVar.getPointP();
            if (pointP >= 0.0f) {
                cfVar.setPointP(pointP);
            }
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

    private void a(JSONObject jSONObject, dl dlVar, cr<AudioData> crVar, dm dmVar, bp bpVar) {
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
                    cf<AudioData> cfVarNewAudioBanner = cf.newAudioBanner();
                    if (dmVar.a(jSONObjectOptJSONObject, cfVarNewAudioBanner)) {
                        if (bpVar.ba()) {
                            cfVarNewAudioBanner.setPoint(bpVar.getPoint());
                            cfVarNewAudioBanner.setPointP(bpVar.getPointP());
                        }
                        if (i >= 0) {
                            crVar.a(cfVarNewAudioBanner, i);
                            i++;
                        } else {
                            crVar.g(cfVarNewAudioBanner);
                        }
                    }
                }
            }
        }
        a(arrayList2, arrayList);
    }

    private cp b(String str, bp bpVar, cp cpVar, a aVar, Context context) {
        ec<AudioData> ecVarA = ec.a(aVar, bpVar, context);
        ecVarA.S(str);
        String strBf = bpVar.bf();
        if (strBf == null) {
            strBf = "preroll";
        }
        if (cpVar == null) {
            cpVar = cp.bU();
        }
        cr<AudioData> crVarW = cpVar.w(strBf);
        if (crVarW == null) {
            return cpVar;
        }
        if (ecVarA.cU().isEmpty()) {
            bp bpVarCV = ecVarA.cV();
            if (bpVarCV != null) {
                bpVarCV.r(crVarW.getName());
                int position = bpVar.getPosition();
                if (position < 0) {
                    position = crVarW.getBannersCount();
                }
                bpVarCV.setPosition(position);
                crVarW.c(bpVarCV);
            }
        } else {
            a(ecVarA, crVarW, bpVar);
        }
        return cpVar;
    }

    private cp c(String str, bp bpVar, cp cpVar, a aVar, Context context) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectA = a(str, context);
        if (jSONObjectA == null || (jSONObjectOptJSONObject = jSONObjectA.optJSONObject(aVar.getFormat())) == null) {
            return cpVar;
        }
        if (cpVar == null) {
            cpVar = cp.bU();
        }
        dq.cS().a(jSONObjectOptJSONObject, cpVar);
        dl dlVarA = dl.a(bpVar, aVar, context);
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("sections");
        if (jSONObjectOptJSONObject2 != null) {
            String strBf = bpVar.bf();
            if (strBf != null) {
                cr<AudioData> crVarW = cpVar.w(strBf);
                if (crVarW != null) {
                    a(jSONObjectOptJSONObject2, dlVarA, crVarW, dm.a(crVarW, bpVar, aVar, context), bpVar);
                }
            } else {
                for (cr<AudioData> crVar : cpVar.bV()) {
                    a(jSONObjectOptJSONObject2, dlVarA, crVar, dm.a(crVar, bpVar, aVar, context), bpVar);
                }
            }
        }
        return cpVar;
    }

    public static c<cp> f() {
        return new j();
    }

    @Override // com.my.target.c
    public cp a(String str, bp bpVar, cp cpVar, a aVar, Context context) {
        return isVast(str) ? b(str, bpVar, cpVar, aVar, context) : c(str, bpVar, cpVar, aVar, context);
    }
}

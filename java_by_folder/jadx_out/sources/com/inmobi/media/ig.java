package com.inmobi.media;

import android.content.Context;
import android.location.LocationManager;
import android.os.Build;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: compiled from: CellularInfoUtil.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ig {
    private static final String a = ig.class.getSimpleName();

    private static boolean a(int i, int i2) {
        return (i & i2) == i2;
    }

    public static Map<String, String> a(String str) {
        String str2;
        HashMap map = new HashMap();
        Context contextC = gu.c();
        if (contextC == null) {
            return map;
        }
        id.a();
        String strM = gu.m();
        ik ikVarB = im.b();
        String str3 = null;
        String strE = ikVarB != null ? ikVarB.e() : null;
        if (!((strM == null || id.a(strM).c.oe) && (strE == null || ikVarB.c()) && (!(ikVarB != null && ikVarB.d()) || id.a(strE).c.oe))) {
            return map;
        }
        String strG = "InMobi".equals(str) ? gu.g() : gu.h();
        id.a();
        int i = id.a(strG).c.cof;
        boolean zA = a(i, 2);
        boolean zA2 = a(i, 1);
        ie ieVar = new ie();
        TelephonyManager telephonyManager = (TelephonyManager) contextC.getSystemService("phone");
        if (!zA) {
            int[] iArrB = b(telephonyManager.getNetworkOperator());
            ieVar.a = iArrB[0];
            ieVar.b = iArrB[1];
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (networkCountryIso != null) {
                ieVar.e = networkCountryIso.toLowerCase(Locale.ENGLISH);
            }
        }
        if (!zA2) {
            int[] iArrB2 = b(telephonyManager.getSimOperator());
            ieVar.c = iArrB2[0];
            ieVar.d = iArrB2[1];
        }
        if (ieVar.c == -1 && ieVar.d == -1) {
            str2 = null;
        } else {
            str2 = ieVar.c + "_" + ieVar.d;
        }
        map.put("s-ho", str2);
        if (ieVar.a != -1 || ieVar.b != -1) {
            str3 = ieVar.a + "_" + ieVar.b;
        }
        map.put("s-co", str3);
        map.put("s-iso", ieVar.e);
        map.put("s-cn", hi.a(contextC));
        return map;
    }

    private static int[] b(String str) {
        int[] iArr = {-1, -1};
        if (str != null && !"".equals(str)) {
            try {
                int i = Integer.parseInt(str.substring(0, 3));
                int i2 = Integer.parseInt(str.substring(3));
                iArr[0] = i;
                iArr[1] = i2;
            } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            }
        }
        return iArr;
    }

    private static boolean c() {
        if (Build.VERSION.SDK_INT < 28) {
            return true;
        }
        LocationManager locationManager = (LocationManager) gu.c().getSystemService("location");
        return locationManager != null && locationManager.isLocationEnabled();
    }

    private static boolean d() {
        if (!gu.a()) {
            return false;
        }
        boolean zA = hc.a(gu.c(), "android.permission.READ_PHONE_STATE");
        boolean zA2 = hc.a(gu.c(), "android.permission.ACCESS_FINE_LOCATION");
        if (Build.VERSION.SDK_INT == 29) {
            return zA2;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            return zA2 && zA;
        }
        return hc.a(gu.c(), "android.permission.ACCESS_COARSE_LOCATION") || zA2;
    }

    private static int a(TelephonyManager telephonyManager) {
        if (Build.VERSION.SDK_INT >= 30) {
            return telephonyManager.getDataNetworkType();
        }
        return telephonyManager.getNetworkType();
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ee  */
    public static Map<String, String> a() {
        Context contextC;
        CellLocation cellLocation;
        List<CellInfo> allCellInfo;
        id.a();
        String strM = gu.m();
        ik ikVarB = im.b();
        Cif cif = null;
        String strE = ikVarB != null ? ikVarB.e() : null;
        if (((strM == null || id.a(strM).c.cce) && (strE == null || ikVarB.c()) && (!(ikVarB != null && ikVarB.d()) || id.a(strE).c.cce)) && d() && c() && (contextC = gu.c()) != null) {
            TelephonyManager telephonyManager = (TelephonyManager) contextC.getSystemService("phone");
            int[] iArrB = b(telephonyManager.getNetworkOperator());
            String strValueOf = String.valueOf(iArrB[0]);
            String strValueOf2 = String.valueOf(iArrB[1]);
            if (Build.VERSION.SDK_INT >= 17 && (allCellInfo = telephonyManager.getAllCellInfo()) != null) {
                CellInfo cellInfo = null;
                for (int i = 0; i < allCellInfo.size(); i++) {
                    cellInfo = allCellInfo.get(i);
                    if (cellInfo.isRegistered()) {
                        break;
                    }
                }
                if (cellInfo != null) {
                    cif = new Cif(cellInfo, strValueOf, strValueOf2, a(telephonyManager));
                } else {
                    cellLocation = telephonyManager.getCellLocation();
                    if (cellLocation != null) {
                        cif = new Cif();
                        if (cellLocation instanceof CdmaCellLocation) {
                            CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) cellLocation;
                            cif.b = Integer.MAX_VALUE;
                            cif.c = a(telephonyManager);
                            cif.a = Cif.a(strValueOf, cdmaCellLocation.getSystemId(), cdmaCellLocation.getNetworkId(), cdmaCellLocation.getBaseStationId());
                        } else {
                            GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
                            cif.b = Integer.MAX_VALUE;
                            cif.c = a(telephonyManager);
                            cif.a = Cif.a(strValueOf, strValueOf2, gsmCellLocation.getLac(), gsmCellLocation.getCid(), gsmCellLocation.getPsc(), Integer.MAX_VALUE);
                        }
                    }
                }
            } else {
                cellLocation = telephonyManager.getCellLocation();
                if (cellLocation != null && iArrB[0] != -1) {
                    cif = new Cif();
                    if (cellLocation instanceof CdmaCellLocation) {
                        CdmaCellLocation cdmaCellLocation2 = (CdmaCellLocation) cellLocation;
                        cif.b = Integer.MAX_VALUE;
                        cif.c = a(telephonyManager);
                        cif.a = Cif.a(strValueOf, cdmaCellLocation2.getSystemId(), cdmaCellLocation2.getNetworkId(), cdmaCellLocation2.getBaseStationId());
                    } else {
                        GsmCellLocation gsmCellLocation2 = (GsmCellLocation) cellLocation;
                        cif.b = Integer.MAX_VALUE;
                        cif.c = a(telephonyManager);
                        cif.a = Cif.a(strValueOf, strValueOf2, gsmCellLocation2.getLac(), gsmCellLocation2.getCid(), gsmCellLocation2.getPsc(), Integer.MAX_VALUE);
                    }
                }
            }
        }
        HashMap map = new HashMap();
        if (cif != null) {
            map.put("c-sc", cif.a().toString());
        }
        return map;
    }

    public static Map<String, String> b() {
        ArrayList arrayList;
        Context contextC;
        List<CellInfo> allCellInfo;
        if (gu.a() && d() && c()) {
            id.a();
            String strM = gu.m();
            ik ikVarB = im.b();
            String strE = ikVarB != null ? ikVarB.e() : null;
            if (!((strM == null || id.a(strM).c.vce) && (strE == null || ikVarB.c()) && (!(ikVarB != null && ikVarB.d()) || id.a(strE).c.vce)) || (contextC = gu.c()) == null) {
                arrayList = new ArrayList();
            } else {
                TelephonyManager telephonyManager = (TelephonyManager) contextC.getSystemService("phone");
                ArrayList arrayList2 = new ArrayList();
                int[] iArrB = b(telephonyManager.getNetworkOperator());
                String strValueOf = String.valueOf(iArrB[0]);
                String strValueOf2 = String.valueOf(iArrB[1]);
                if (Build.VERSION.SDK_INT >= 17 && (allCellInfo = telephonyManager.getAllCellInfo()) != null) {
                    for (CellInfo cellInfo : allCellInfo) {
                        if (!cellInfo.isRegistered()) {
                            arrayList2.add(new Cif(cellInfo, strValueOf, strValueOf2, a(telephonyManager)));
                        }
                    }
                }
                arrayList = arrayList2;
            }
        } else {
            arrayList = new ArrayList();
        }
        HashMap map = new HashMap();
        if (!arrayList.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(((Cif) arrayList.get(arrayList.size() - 1)).a());
            map.put("v-sc", jSONArray.toString());
        }
        return map;
    }
}

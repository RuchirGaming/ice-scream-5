package com.my.target;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.CellSignalStrengthCdma;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthWcdma;
import android.telephony.TelephonyManager;
import android.telephony.gsm.GsmCellLocation;
import com.vungle.warren.VungleApiClient;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class fa extends fb {
    private volatile boolean hD = true;
    private volatile boolean hE = true;

    static class a {
        private ArrayList<b> hG;

        a(Context context) {
            this.hG = null;
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return;
            }
            try {
                if ((Build.VERSION.SDK_INT >= 17 && Build.VERSION.SDK_INT < 29 && fb.checkPermission("android.permission.ACCESS_COARSE_LOCATION", context)) || fb.checkPermission("android.permission.ACCESS_FINE_LOCATION", context)) {
                    this.hG = b(telephonyManager);
                }
                if (this.hG == null || this.hG.isEmpty()) {
                    if ((Build.VERSION.SDK_INT >= 29 || !fb.checkPermission("android.permission.ACCESS_COARSE_LOCATION", context)) && !fb.checkPermission("android.permission.ACCESS_FINE_LOCATION", context)) {
                        return;
                    }
                    this.hG = a(telephonyManager);
                }
            } catch (Throwable th) {
                ae.a("Environment provider error " + th.getMessage());
            }
        }

        private ArrayList<b> a(TelephonyManager telephonyManager) {
            CellLocation cellLocation = telephonyManager.getCellLocation();
            if (!(cellLocation instanceof GsmCellLocation)) {
                return null;
            }
            ArrayList<b> arrayList = new ArrayList<>();
            GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
            b bVar = new b("gsm");
            arrayList.add(bVar);
            bVar.hH = gsmCellLocation.getCid();
            bVar.hI = gsmCellLocation.getLac();
            String networkOperator = telephonyManager.getNetworkOperator();
            if (networkOperator != null && networkOperator.length() != 0) {
                try {
                    bVar.mcc = Integer.parseInt(networkOperator.substring(0, 3));
                    bVar.mnc = Integer.parseInt(networkOperator.substring(3));
                } catch (Throwable unused) {
                    ae.a("unable to substring network operator " + networkOperator);
                }
            }
            ae.a("current cell: " + bVar.hH + "," + bVar.hI + "," + bVar.mcc + "," + bVar.mnc);
            return arrayList;
        }

        private ArrayList<b> b(TelephonyManager telephonyManager) {
            b bVar;
            int psc;
            List<CellInfo> allCellInfo = telephonyManager.getAllCellInfo();
            if (allCellInfo == null) {
                return null;
            }
            ArrayList<b> arrayList = new ArrayList<>();
            for (CellInfo cellInfo : allCellInfo) {
                if (cellInfo.isRegistered()) {
                    if (cellInfo instanceof CellInfoLte) {
                        bVar = new b("lte");
                        CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                        CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
                        CellSignalStrengthLte cellSignalStrength = cellInfoLte.getCellSignalStrength();
                        bVar.hH = cellIdentity.getCi();
                        bVar.hI = Integer.MAX_VALUE;
                        bVar.mcc = cellIdentity.getMcc();
                        bVar.mnc = cellIdentity.getMnc();
                        bVar.level = cellSignalStrength.getLevel();
                        bVar.hJ = cellSignalStrength.getDbm();
                        bVar.hK = cellSignalStrength.getAsuLevel();
                        bVar.hL = cellSignalStrength.getTimingAdvance();
                        if (Build.VERSION.SDK_INT >= 24) {
                            bVar.hM = cellIdentity.getEarfcn();
                        }
                        bVar.hN = Integer.MAX_VALUE;
                        bVar.hO = Integer.MAX_VALUE;
                        bVar.hP = cellIdentity.getTac();
                    } else {
                        if (cellInfo instanceof CellInfoGsm) {
                            bVar = new b("gsm");
                            CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
                            CellIdentityGsm cellIdentity2 = cellInfoGsm.getCellIdentity();
                            CellSignalStrengthGsm cellSignalStrength2 = cellInfoGsm.getCellSignalStrength();
                            bVar.hH = cellIdentity2.getCid();
                            bVar.hI = cellIdentity2.getLac();
                            bVar.mcc = cellIdentity2.getMcc();
                            bVar.mnc = cellIdentity2.getMnc();
                            bVar.level = cellSignalStrength2.getLevel();
                            bVar.hJ = cellSignalStrength2.getDbm();
                            bVar.hK = cellSignalStrength2.getAsuLevel();
                            if (Build.VERSION.SDK_INT >= 26) {
                                bVar.hL = cellSignalStrength2.getTimingAdvance();
                            } else {
                                bVar.hL = Integer.MAX_VALUE;
                            }
                            bVar.hM = Integer.MAX_VALUE;
                            if (Build.VERSION.SDK_INT >= 24) {
                                bVar.hN = cellIdentity2.getBsic();
                            }
                            psc = cellIdentity2.getPsc();
                        } else if (Build.VERSION.SDK_INT >= 18 && (cellInfo instanceof CellInfoWcdma)) {
                            bVar = new b(VungleApiClient.ConnectionTypeDetail.WCDMA);
                            CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
                            CellIdentityWcdma cellIdentity3 = cellInfoWcdma.getCellIdentity();
                            CellSignalStrengthWcdma cellSignalStrength3 = cellInfoWcdma.getCellSignalStrength();
                            bVar.hH = cellIdentity3.getCid();
                            bVar.hI = cellIdentity3.getLac();
                            bVar.mcc = cellIdentity3.getMcc();
                            bVar.mnc = cellIdentity3.getMnc();
                            bVar.level = cellSignalStrength3.getLevel();
                            bVar.hJ = cellSignalStrength3.getDbm();
                            bVar.hK = cellSignalStrength3.getAsuLevel();
                            bVar.hL = Integer.MAX_VALUE;
                            if (Build.VERSION.SDK_INT >= 24) {
                                bVar.hM = cellIdentity3.getUarfcn();
                            }
                            bVar.hN = Integer.MAX_VALUE;
                            psc = cellIdentity3.getPsc();
                        } else if (cellInfo instanceof CellInfoCdma) {
                            bVar = new b("cdma");
                            CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                            CellIdentityCdma cellIdentity4 = cellInfoCdma.getCellIdentity();
                            CellSignalStrengthCdma cellSignalStrength4 = cellInfoCdma.getCellSignalStrength();
                            bVar.hQ = cellIdentity4.getNetworkId();
                            bVar.hR = cellIdentity4.getSystemId();
                            bVar.hS = cellIdentity4.getBasestationId();
                            bVar.hT = cellIdentity4.getLatitude();
                            bVar.hU = cellIdentity4.getLongitude();
                            bVar.hV = cellSignalStrength4.getCdmaLevel();
                            bVar.level = cellSignalStrength4.getLevel();
                            bVar.hW = cellSignalStrength4.getEvdoLevel();
                            bVar.hK = cellSignalStrength4.getAsuLevel();
                            bVar.hX = cellSignalStrength4.getCdmaDbm();
                            bVar.hJ = cellSignalStrength4.getDbm();
                            bVar.hY = cellSignalStrength4.getEvdoDbm();
                            bVar.hZ = cellSignalStrength4.getEvdoEcio();
                            bVar.ia = cellSignalStrength4.getCdmaEcio();
                            bVar.ib = cellSignalStrength4.getEvdoSnr();
                        }
                        bVar.hO = psc;
                        bVar.hP = Integer.MAX_VALUE;
                    }
                    arrayList.add(bVar);
                }
            }
            return arrayList;
        }
    }

    static class b {
        public final String type;
        int hH = Integer.MAX_VALUE;
        int hI = Integer.MAX_VALUE;
        int mcc = Integer.MAX_VALUE;
        int mnc = Integer.MAX_VALUE;
        int level = Integer.MAX_VALUE;
        int hJ = Integer.MAX_VALUE;
        int hK = Integer.MAX_VALUE;
        int hL = Integer.MAX_VALUE;
        int hM = Integer.MAX_VALUE;
        int hN = Integer.MAX_VALUE;
        int hO = Integer.MAX_VALUE;
        int hP = Integer.MAX_VALUE;
        int hQ = Integer.MAX_VALUE;
        int hR = Integer.MAX_VALUE;
        int hS = Integer.MAX_VALUE;
        int hT = Integer.MAX_VALUE;
        int hU = Integer.MAX_VALUE;
        int hV = Integer.MAX_VALUE;
        int hW = Integer.MAX_VALUE;
        int hX = Integer.MAX_VALUE;
        int hY = Integer.MAX_VALUE;
        int hZ = Integer.MAX_VALUE;
        int ia = Integer.MAX_VALUE;
        int ib = Integer.MAX_VALUE;

        b(String str) {
            this.type = str;
        }
    }

    static class c {
        WifiInfo ic;
        List<ScanResult> ie;

        c(Context context) {
            try {
                WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
                if (wifiManager != null && wifiManager.isWifiEnabled()) {
                    this.ic = wifiManager.getConnectionInfo();
                    if (Build.VERSION.SDK_INT < 24 || fa.H(context)) {
                        this.ie = wifiManager.getScanResults();
                    }
                    if (this.ie != null) {
                        Collections.sort(this.ie, new Comparator<ScanResult>() { // from class: com.my.target.fa.c.1
                            @Override // java.util.Comparator
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public int compare(ScanResult scanResult, ScanResult scanResult2) {
                                if (scanResult.level < scanResult2.level) {
                                    return 1;
                                }
                                return scanResult.level > scanResult2.level ? -1 : 0;
                            }
                        });
                    }
                }
            } catch (Throwable unused) {
                ae.a("No permissions for access to wifi state");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean H(Context context) {
        return checkPermission("android.permission.ACCESS_FINE_LOCATION", context) || checkPermission("android.permission.ACCESS_COARSE_LOCATION", context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(Context context) {
        if (!this.hD) {
            removeAll();
            return;
        }
        HashMap map = new HashMap();
        a(context, map);
        b(context, map);
        c(context, map);
        synchronized (this) {
            removeAll();
            addParams(map);
        }
    }

    private void a(Context context, Map<String, String> map) {
        if (checkPermission("android.permission.ACCESS_FINE_LOCATION", context) || checkPermission("android.permission.ACCESS_COARSE_LOCATION", context)) {
            float f = Float.MAX_VALUE;
            long j = 0;
            LocationManager locationManager = (LocationManager) context.getSystemService("location");
            if (locationManager == null) {
                return;
            }
            Location location = null;
            String str = null;
            for (String str2 : locationManager.getAllProviders()) {
                try {
                    Location lastKnownLocation = locationManager.getLastKnownLocation(str2);
                    if (lastKnownLocation != null) {
                        ae.a("locationProvider: " + str2);
                        float accuracy = lastKnownLocation.getAccuracy();
                        long time = lastKnownLocation.getTime();
                        if (location == null || (time > j && accuracy < f)) {
                            str = str2;
                            location = lastKnownLocation;
                            f = accuracy;
                            j = time;
                        }
                    }
                } catch (Throwable unused) {
                    ae.a("No permissions for get geo data");
                }
            }
            if (location != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(location.getLatitude());
                sb.append(",");
                sb.append(location.getLongitude());
                sb.append(",");
                sb.append(location.getAccuracy());
                sb.append(",");
                sb.append(location.getSpeed());
                sb.append(",");
                long j2 = j / 1000;
                sb.append(j2);
                map.put("location", sb.toString());
                map.put("location_provider", str);
                ae.a("location: " + location.getLatitude() + ", " + location.getLongitude() + " accuracy = " + location.getAccuracy() + " speed = " + location.getSpeed() + " time = " + j2 + "  provider: " + str);
            }
        }
    }

    private void b(Context context, Map<String, String> map) {
        if (this.hE && checkPermission("android.permission.ACCESS_WIFI_STATE", context)) {
            c cVar = new c(context);
            if (cVar.ic != null) {
                WifiInfo wifiInfo = cVar.ic;
                String bssid = wifiInfo.getBSSID();
                if (bssid == null) {
                    bssid = "";
                }
                int linkSpeed = wifiInfo.getLinkSpeed();
                int networkId = wifiInfo.getNetworkId();
                int rssi = wifiInfo.getRssi();
                String ssid = wifiInfo.getSSID();
                if (ssid == null) {
                    ssid = "";
                }
                map.put("wifi", bssid + "," + ssid + "," + rssi + "," + networkId + "," + linkSpeed);
                StringBuilder sb = new StringBuilder();
                sb.append("mac: ");
                sb.append(wifiInfo.getMacAddress());
                ae.a(sb.toString());
                StringBuilder sb2 = new StringBuilder();
                sb2.append("ip: ");
                sb2.append(wifiInfo.getIpAddress());
                ae.a(sb2.toString());
                ae.a("wifi: " + bssid + "," + ssid + "," + rssi + "," + networkId + "," + linkSpeed);
            }
            if (cVar.ie != null) {
                int i = 1;
                for (ScanResult scanResult : cVar.ie) {
                    if (i < 6) {
                        ae.a(scanResult.level + "");
                        String str = scanResult.BSSID;
                        if (str == null) {
                            str = "";
                        }
                        String str2 = scanResult.SSID;
                        if (str2 == null) {
                            str2 = "";
                        }
                        map.put("wifi" + i, str + "," + str2 + "," + scanResult.level);
                        ae.a("wifi" + i + ": " + str + "," + str2 + "," + scanResult.level);
                        i++;
                    }
                }
            }
        }
    }

    private void c(Context context, Map<String, String> map) {
        int i;
        if (this.hE && checkPermission("android.permission.ACCESS_COARSE_LOCATION", context)) {
            a aVar = new a(context);
            if (aVar.hG != null) {
                int i2 = 0;
                while (i2 < aVar.hG.size()) {
                    StringBuilder sb = new StringBuilder();
                    b bVar = (b) aVar.hG.get(i2);
                    if ("cdma".equals(bVar.type)) {
                        sb.append(bVar.hQ);
                        sb.append(",");
                        sb.append(bVar.hR);
                        sb.append(",");
                        sb.append(bVar.hS);
                        sb.append(",");
                        sb.append(bVar.hT);
                        sb.append(",");
                        sb.append(bVar.hU);
                        sb.append(",");
                        sb.append(bVar.hV);
                        sb.append(",");
                        sb.append(bVar.level);
                        sb.append(",");
                        sb.append(bVar.hW);
                        sb.append(",");
                        sb.append(bVar.hK);
                        sb.append(",");
                        sb.append(bVar.hX);
                        sb.append(",");
                        sb.append(bVar.hJ);
                        sb.append(",");
                        sb.append(bVar.hY);
                        sb.append(",");
                        sb.append(bVar.hZ);
                        sb.append(",");
                        sb.append(bVar.ia);
                        sb.append(",");
                        i = bVar.ib;
                    } else {
                        sb.append(bVar.type);
                        sb.append(",");
                        sb.append(bVar.hH);
                        sb.append(",");
                        sb.append(bVar.hI);
                        sb.append(",");
                        sb.append(bVar.mcc);
                        sb.append(",");
                        sb.append(bVar.mnc);
                        sb.append(",");
                        sb.append(bVar.level);
                        sb.append(",");
                        sb.append(bVar.hJ);
                        sb.append(",");
                        sb.append(bVar.hK);
                        sb.append(",");
                        sb.append(bVar.hL);
                        sb.append(",");
                        sb.append(bVar.hM);
                        sb.append(",");
                        sb.append(bVar.hN);
                        sb.append(",");
                        sb.append(bVar.hO);
                        sb.append(",");
                        i = bVar.hP;
                    }
                    sb.append(i);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("cell");
                    sb2.append(i2 != 0 ? Integer.valueOf(i2) : "");
                    map.put(sb2.toString(), sb.toString());
                    i2++;
                }
            }
        }
    }

    public void A(boolean z) {
        this.hE = z;
    }

    public void B(boolean z) {
        this.hD = z;
    }

    @Override // com.my.target.fb
    public void collectData(final Context context) {
        af.b(new Runnable() { // from class: com.my.target.fa.1
            @Override // java.lang.Runnable
            public void run() {
                fa.this.I(context);
            }
        });
    }
}

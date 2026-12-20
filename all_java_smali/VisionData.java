package com.vungle.warren.model;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class VisionData {
    public String advertiser;
    public String campaign;
    public String creative;
    public long timestamp;

    public VisionData(long j, String str, String str2, String str3) {
        this.timestamp = j;
        this.creative = str;
        this.campaign = str2;
        this.advertiser = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VisionData visionData = (VisionData) obj;
        if (this.timestamp != visionData.timestamp) {
            return false;
        }
        String str = this.creative;
        if (str == null ? visionData.creative != null : !str.equals(visionData.creative)) {
            return false;
        }
        String str2 = this.campaign;
        if (str2 == null ? visionData.campaign != null : !str2.equals(visionData.campaign)) {
            return false;
        }
        String str3 = this.advertiser;
        String str4 = visionData.advertiser;
        if (str3 != null) {
            return str3.equals(str4);
        }
        return str4 == null;
    }

    public int hashCode() {
        long j = this.timestamp;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.creative;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.campaign;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.advertiser;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }
}

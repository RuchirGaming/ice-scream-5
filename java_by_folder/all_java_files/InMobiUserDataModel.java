package com.inmobi.unifiedId;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class InMobiUserDataModel {
    private final InMobiUserDataTypes a;
    private final InMobiUserDataTypes b;
    private final HashMap<String, String> c;

    /* synthetic */ InMobiUserDataModel(InMobiUserDataTypes inMobiUserDataTypes, InMobiUserDataTypes inMobiUserDataTypes2, HashMap map, byte b) {
        this(inMobiUserDataTypes, inMobiUserDataTypes2, map);
    }

    private InMobiUserDataModel(InMobiUserDataTypes inMobiUserDataTypes, InMobiUserDataTypes inMobiUserDataTypes2, HashMap<String, String> map) {
        this.a = inMobiUserDataTypes;
        this.b = inMobiUserDataTypes2;
        this.c = map;
    }

    public final InMobiUserDataTypes getPhoneNumber() {
        return this.a;
    }

    public final InMobiUserDataTypes getEmailId() {
        return this.b;
    }

    public final HashMap<String, String> getExtras() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        InMobiUserDataTypes inMobiUserDataTypes;
        InMobiUserDataTypes inMobiUserDataTypes2;
        HashMap<String, String> map;
        boolean z = false;
        if (obj == null || !(obj instanceof InMobiUserDataModel)) {
            return false;
        }
        InMobiUserDataModel inMobiUserDataModel = (InMobiUserDataModel) obj;
        boolean z2 = ((this.a == null && inMobiUserDataModel.getPhoneNumber() == null) || ((inMobiUserDataTypes = this.a) != null && inMobiUserDataTypes.equals(inMobiUserDataModel.getPhoneNumber()))) & true & ((this.b == null && inMobiUserDataModel.getEmailId() == null) || ((inMobiUserDataTypes2 = this.b) != null && inMobiUserDataTypes2.equals(inMobiUserDataModel.getEmailId())));
        if ((this.c == null && inMobiUserDataModel.getExtras() == null) || ((map = this.c) != null && map.equals(inMobiUserDataModel.getExtras()))) {
            z = true;
        }
        return z2 & z;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{getPhoneNumber(), getEmailId(), getExtras()});
    }

    public static class Builder {
        private InMobiUserDataTypes a;
        private InMobiUserDataTypes b;
        private HashMap<String, String> c;

        public Builder phoneNumber(InMobiUserDataTypes inMobiUserDataTypes) {
            this.a = inMobiUserDataTypes;
            return this;
        }

        public Builder emailId(InMobiUserDataTypes inMobiUserDataTypes) {
            this.b = inMobiUserDataTypes;
            return this;
        }

        public Builder extras(HashMap<String, String> map) {
            this.c = map;
            return this;
        }

        public InMobiUserDataModel build() {
            return new InMobiUserDataModel(this.a, this.b, this.c, (byte) 0);
        }
    }
}

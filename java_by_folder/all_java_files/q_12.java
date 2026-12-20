package com.bytedance.sdk.openadsdk.preload.a;

import java.math.BigInteger;

/* JADX INFO: compiled from: JsonPrimitive.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class q extends l {
    private final Object a;

    public q(Boolean bool) {
        this.a = com.bytedance.sdk.openadsdk.preload.a.b.a.a(bool);
    }

    public q(Number number) {
        this.a = com.bytedance.sdk.openadsdk.preload.a.b.a.a(number);
    }

    public q(String str) {
        this.a = com.bytedance.sdk.openadsdk.preload.a.b.a.a(str);
    }

    public boolean n() {
        return this.a instanceof Boolean;
    }

    @Override // com.bytedance.sdk.openadsdk.preload.a.l
    public boolean f() {
        if (n()) {
            return ((Boolean) this.a).booleanValue();
        }
        return Boolean.parseBoolean(b());
    }

    public boolean o() {
        return this.a instanceof Number;
    }

    @Override // com.bytedance.sdk.openadsdk.preload.a.l
    public Number a() {
        Object obj = this.a;
        return obj instanceof String ? new com.bytedance.sdk.openadsdk.preload.a.b.g((String) this.a) : (Number) obj;
    }

    public boolean p() {
        return this.a instanceof String;
    }

    @Override // com.bytedance.sdk.openadsdk.preload.a.l
    public String b() {
        if (o()) {
            return a().toString();
        }
        if (n()) {
            return ((Boolean) this.a).toString();
        }
        return (String) this.a;
    }

    @Override // com.bytedance.sdk.openadsdk.preload.a.l
    public double c() {
        return o() ? a().doubleValue() : Double.parseDouble(b());
    }

    @Override // com.bytedance.sdk.openadsdk.preload.a.l
    public long d() {
        return o() ? a().longValue() : Long.parseLong(b());
    }

    @Override // com.bytedance.sdk.openadsdk.preload.a.l
    public int e() {
        return o() ? a().intValue() : Integer.parseInt(b());
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.a == null) {
            return 31;
        }
        if (a(this)) {
            jDoubleToLongBits = a().longValue();
        } else {
            Object obj = this.a;
            if (obj instanceof Number) {
                jDoubleToLongBits = Double.doubleToLongBits(a().doubleValue());
            } else {
                return obj.hashCode();
            }
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        q qVar = (q) obj;
        if (this.a == null) {
            return qVar.a == null;
        }
        if (a(this) && a(qVar)) {
            return a().longValue() == qVar.a().longValue();
        }
        if ((this.a instanceof Number) && (qVar.a instanceof Number)) {
            double dDoubleValue = a().doubleValue();
            double dDoubleValue2 = qVar.a().doubleValue();
            if (dDoubleValue != dDoubleValue2) {
                return Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2);
            }
            return true;
        }
        return this.a.equals(qVar.a);
    }

    private static boolean a(q qVar) {
        Object obj = qVar.a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }
}

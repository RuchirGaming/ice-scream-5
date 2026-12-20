package com.yodo1.android.ops.utils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface Yodo1OpsCallback {

    public enum ResultCode {
        Success("成功", 1),
        Failed("失败", 0),
        Cancel("取消", 2),
        Payment_Omissive("漏单", 4);

        private String a;
        private int b;

        ResultCode(String str, int i) {
            this.a = str;
            this.b = i;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.a;
        }

        public int value() {
            return this.b;
        }
    }

    void onResult(ResultCode resultCode, String str);
}

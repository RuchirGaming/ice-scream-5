package com.bytedance.sdk.openadsdk.preload.b;

/* JADX INFO: compiled from: InterceptorFactory.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public interface e {
    <T> T a(Class<T> cls);

    /* JADX INFO: compiled from: InterceptorFactory.java */
    public static class a implements e {
        @Override // com.bytedance.sdk.openadsdk.preload.b.e
        public <T> T a(Class<T> cls) {
            try {
                return cls.newInstance();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }
}

package androidx.work.impl.model;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public interface SystemIdInfoDao {
    SystemIdInfo getSystemIdInfo(String str);

    void insertSystemIdInfo(SystemIdInfo systemIdInfo);

    void removeSystemIdInfo(String str);
}

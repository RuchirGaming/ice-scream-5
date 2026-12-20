package androidx.work.impl.model;

import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public interface WorkNameDao {
    List<String> getWorkSpecIdsWithName(String str);

    void insert(WorkName workName);
}

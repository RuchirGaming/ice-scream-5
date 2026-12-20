package androidx.work.impl.constraints;

import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public interface WorkConstraintsCallback {
    void onAllConstraintsMet(List<String> list);

    void onAllConstraintsNotMet(List<String> list);
}

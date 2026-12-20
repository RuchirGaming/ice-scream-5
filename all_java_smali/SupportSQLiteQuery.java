package androidx.sqlite.db;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public interface SupportSQLiteQuery {
    void bindTo(SupportSQLiteProgram supportSQLiteProgram);

    int getArgCount();

    String getSql();
}

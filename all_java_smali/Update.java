package androidx.room;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public @interface Update {
    int onConflict() default 3;
}

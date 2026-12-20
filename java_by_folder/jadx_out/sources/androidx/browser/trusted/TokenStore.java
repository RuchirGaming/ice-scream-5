package androidx.browser.trusted;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public interface TokenStore {
    Token load();

    void store(Token token);
}

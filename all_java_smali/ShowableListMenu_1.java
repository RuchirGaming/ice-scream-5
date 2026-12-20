package androidx.appcompat.view.menu;

import android.widget.ListView;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public interface ShowableListMenu {
    void dismiss();

    ListView getListView();

    boolean isShowing();

    void show();
}

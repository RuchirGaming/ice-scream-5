package com.yandex.metrica.impl.ob;

import android.text.Layout;
import android.text.TextUtils;
import android.widget.TextView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Bx {
    private final C1864tx a;

    public Bx(C1864tx c1864tx) {
        this.a = c1864tx;
    }

    public int a(TextView textView) {
        int length = 0;
        try {
            if (TextUtils.isEmpty(textView.getText()) || textView.getVisibility() != 0) {
                return 0;
            }
            String string = textView.getText().toString();
            Layout layout = textView.getLayout();
            length = string.length();
            if (layout == null) {
                return length;
            }
            int lineCount = textView.getLineCount() - 1;
            return a(lineCount, textView.getEllipsize()) ? length - layout.getEllipsisCount(lineCount) : length;
        } catch (Throwable th) {
            this.a.a("ui_parsing_visibility", th);
            return length;
        }
    }

    private boolean a(int i, TextUtils.TruncateAt truncateAt) {
        return truncateAt != null && i >= 0 && (i == 0 || truncateAt == TextUtils.TruncateAt.END);
    }
}

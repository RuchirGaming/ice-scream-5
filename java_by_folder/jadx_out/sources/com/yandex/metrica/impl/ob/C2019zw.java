package com.yandex.metrica.impl.ob;

import android.os.Build;
import android.widget.CheckBox;
import android.widget.Chronometer;
import android.widget.DigitalClock;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextClock;
import android.widget.TextView;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C2019zw implements Tw {
    private final Set<Class> a;

    public C2019zw() {
        HashSet hashSet = new HashSet();
        this.a = hashSet;
        hashSet.add(EditText.class);
        this.a.add(Chronometer.class);
        this.a.add(DigitalClock.class);
        if (Build.VERSION.SDK_INT >= 17) {
            this.a.add(TextClock.class);
        }
        this.a.add(RadioButton.class);
        this.a.add(CheckBox.class);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1994yx
    public boolean a(TextView textView) {
        Iterator<Class> it = this.a.iterator();
        while (it.hasNext()) {
            if (it.next().isInstance(textView)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1994yx
    public C1628kx.c a() {
        return C1628kx.c.IRRELEVANT_CLASS;
    }
}

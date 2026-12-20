package com.my.target;

import java.util.ArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class cl {
    private final ArrayList<cm> en = new ArrayList<>();
    private int eo = 60;

    private cl() {
    }

    public static final cl bI() {
        return new cl();
    }

    public void b(cm cmVar) {
        int size = this.en.size();
        for (int i = 0; i < size; i++) {
            if (cmVar.bO() > this.en.get(i).bO()) {
                this.en.add(i, cmVar);
                return;
            }
        }
        this.en.add(cmVar);
    }

    public int bJ() {
        return this.eo;
    }

    public cm bK() {
        if (this.en.isEmpty()) {
            return null;
        }
        return this.en.remove(0);
    }

    public boolean bL() {
        return !this.en.isEmpty();
    }

    public void r(int i) {
        this.eo = i;
    }
}

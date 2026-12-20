package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.ListIterator;

/* JADX INFO: compiled from: ParseAdResponseWorker.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class af extends ag<Boolean> {
    private final WeakReference<r> a;
    private final ai b;
    private final ap c;
    private final boolean d;
    private InMobiAdRequestStatus e;

    af(r rVar, ai aiVar, ap apVar, boolean z, InMobiAdRequestStatus inMobiAdRequestStatus) {
        super(rVar, (byte) 1);
        this.a = new WeakReference<>(rVar);
        this.b = aiVar;
        this.c = apVar;
        this.d = z;
        this.e = inMobiAdRequestStatus;
    }

    @Override // com.inmobi.media.t
    public final void b() {
        super.b();
        this.e = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY);
        a(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.inmobi.media.ag
    public void a(Boolean bool) {
        r rVar = this.a.get();
        if (rVar != null) {
            if (this.d) {
                rVar.b(bool.booleanValue(), this.e);
            } else {
                rVar.a(bool.booleanValue(), this.e);
            }
        }
    }

    @Override // com.inmobi.media.t
    public final void a() {
        r rVar = this.a.get();
        if (rVar == null) {
            b(Boolean.FALSE);
            return;
        }
        if (this.c.d()) {
            LinkedList<ai> linkedListB = this.c.b();
            if (rVar.a(linkedListB.getFirst(), 0)) {
                ListIterator<ai> listIterator = linkedListB.listIterator(1);
                while (listIterator.hasNext()) {
                    ai next = listIterator.next();
                    if (!rVar.a(next, linkedListB.indexOf(next))) {
                        listIterator.remove();
                    }
                }
                b(Boolean.TRUE);
                return;
            }
            b(Boolean.FALSE);
            return;
        }
        b(Boolean.valueOf(rVar.a(this.b, 0)));
    }
}

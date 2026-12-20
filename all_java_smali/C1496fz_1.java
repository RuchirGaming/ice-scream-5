package com.yandex.metrica.impl.ob;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1496fz<T> extends AbstractC1469ez<List<T>, Uy> {
    private final InterfaceC1576iz<T, Sy> b;

    public C1496fz(int i) {
        this(i, null);
    }

    protected int b(T t) {
        throw null;
    }

    public C1496fz(int i, InterfaceC1576iz<T, Sy> interfaceC1576iz) {
        super(i);
        this.b = interfaceC1576iz;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.yandex.metrica.impl.ob.InterfaceC1576iz
    public C1442dz<List<T>, Uy> a(List<T> list) {
        int iB;
        int i = 0;
        if (list == null || (list.size() <= a() && this.b == null)) {
            iB = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            iB = 0;
            int i2 = 0;
            for (T t : list) {
                if (i2 < a()) {
                    InterfaceC1576iz<T, Sy> interfaceC1576iz = this.b;
                    if (interfaceC1576iz != null) {
                        C1442dz c1442dzA = interfaceC1576iz.a(t);
                        Object obj = c1442dzA.a;
                        iB += c1442dzA.a();
                        t = (T) obj;
                    }
                    arrayList.add(t);
                } else {
                    i++;
                    iB += b(t);
                }
                i2++;
            }
            list = arrayList;
        }
        return new C1442dz<>(list, new Uy(i, iB));
    }
}

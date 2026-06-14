package com.explorestack.protobuf;

import com.explorestack.protobuf.GeneratedMessageLite;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ExtensionRegistryLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f14021b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f14022c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile ExtensionRegistryLite f14023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final ExtensionRegistryLite f14024e = new ExtensionRegistryLite(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f14025a;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Class f14026a = a();

        static Class a() {
            return Extension.class;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f14027a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f14028b;

        b(Object obj, int i10) {
            this.f14027a = obj;
            this.f14028b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f14027a == bVar.f14027a && this.f14028b == bVar.f14028b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f14027a) * 65535) + this.f14028b;
        }
    }

    ExtensionRegistryLite() {
        this.f14025a = new HashMap();
    }

    public static ExtensionRegistryLite getEmptyRegistry() {
        ExtensionRegistryLite extensionRegistryLiteCreateEmpty = f14023d;
        if (extensionRegistryLiteCreateEmpty == null) {
            synchronized (ExtensionRegistryLite.class) {
                try {
                    extensionRegistryLiteCreateEmpty = f14023d;
                    if (extensionRegistryLiteCreateEmpty == null) {
                        extensionRegistryLiteCreateEmpty = f14022c ? ExtensionRegistryFactory.createEmpty() : f14024e;
                        f14023d = extensionRegistryLiteCreateEmpty;
                    }
                } finally {
                }
            }
        }
        return extensionRegistryLiteCreateEmpty;
    }

    public static boolean isEagerlyParseMessageSets() {
        return f14021b;
    }

    public static ExtensionRegistryLite newInstance() {
        return f14022c ? ExtensionRegistryFactory.create() : new ExtensionRegistryLite();
    }

    public static void setEagerlyParseMessageSets(boolean z10) {
        f14021b = z10;
    }

    public final void add(GeneratedMessageLite.e eVar) {
        this.f14025a.put(new b(eVar.getContainingTypeDefaultInstance(), eVar.getNumber()), eVar);
    }

    public <ContainingType extends MessageLite> GeneratedMessageLite.e findLiteExtensionByNumber(ContainingType containingtype, int i10) {
        return (GeneratedMessageLite.e) this.f14025a.get(new b(containingtype, i10));
    }

    public ExtensionRegistryLite getUnmodifiable() {
        return new ExtensionRegistryLite(this);
    }

    ExtensionRegistryLite(ExtensionRegistryLite extensionRegistryLite) {
        if (extensionRegistryLite == f14024e) {
            this.f14025a = Collections.emptyMap();
        } else {
            this.f14025a = Collections.unmodifiableMap(extensionRegistryLite.f14025a);
        }
    }

    public final void add(q qVar) {
        if (GeneratedMessageLite.e.class.isAssignableFrom(qVar.getClass())) {
            add((GeneratedMessageLite.e) qVar);
        }
        if (f14022c && ExtensionRegistryFactory.b(this)) {
            try {
                getClass().getMethod(ProductAction.ACTION_ADD, a.f14026a).invoke(this, qVar);
            } catch (Exception e10) {
                throw new IllegalArgumentException(String.format("Could not invoke ExtensionRegistry#add for %s", qVar), e10);
            }
        }
    }

    ExtensionRegistryLite(boolean z10) {
        this.f14025a = Collections.emptyMap();
    }
}

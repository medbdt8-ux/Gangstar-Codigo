package com.explorestack.protobuf;

import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.Extension;
import com.explorestack.protobuf.GeneratedMessage;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class ExtensionRegistry extends ExtensionRegistryLite {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final ExtensionRegistry f14010j = new ExtensionRegistry(true);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f14011f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f14012g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f14013h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f14014i;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14015a;

        static {
            int[] iArr = new int[Extension.ExtensionType.values().length];
            f14015a = iArr;
            try {
                iArr[Extension.ExtensionType.IMMUTABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14015a[Extension.ExtensionType.MUTABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Descriptors.Descriptor f14016a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f14017b;

        b(Descriptors.Descriptor descriptor, int i10) {
            this.f14016a = descriptor;
            this.f14017b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f14016a == bVar.f14016a && this.f14017b == bVar.f14017b;
        }

        public int hashCode() {
            return (this.f14016a.hashCode() * 65535) + this.f14017b;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Descriptors.FieldDescriptor f14018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Message f14019b;

        /* synthetic */ c(Descriptors.FieldDescriptor fieldDescriptor, Message message, a aVar) {
            this(fieldDescriptor, message);
        }

        private c(Descriptors.FieldDescriptor fieldDescriptor, Message message) {
            this.f14018a = fieldDescriptor;
            this.f14019b = message;
        }
    }

    private ExtensionRegistry() {
        this.f14011f = new HashMap();
        this.f14012g = new HashMap();
        this.f14013h = new HashMap();
        this.f14014i = new HashMap();
    }

    private void a(c cVar, Extension.ExtensionType extensionType) {
        Map map;
        Map map2;
        if (!cVar.f14018a.isExtension()) {
            throw new IllegalArgumentException("ExtensionRegistry.add() was given a FieldDescriptor for a regular (non-extension) field.");
        }
        int i10 = a.f14015a[extensionType.ordinal()];
        if (i10 == 1) {
            map = this.f14011f;
            map2 = this.f14013h;
        } else {
            if (i10 != 2) {
                return;
            }
            map = this.f14012g;
            map2 = this.f14014i;
        }
        map.put(cVar.f14018a.getFullName(), cVar);
        map2.put(new b(cVar.f14018a.getContainingType(), cVar.f14018a.getNumber()), cVar);
        Descriptors.FieldDescriptor fieldDescriptor = cVar.f14018a;
        if (fieldDescriptor.getContainingType().getOptions().getMessageSetWireFormat() && fieldDescriptor.getType() == Descriptors.FieldDescriptor.Type.MESSAGE && fieldDescriptor.isOptional() && fieldDescriptor.getExtensionScope() == fieldDescriptor.getMessageType()) {
            map.put(fieldDescriptor.getMessageType().getFullName(), cVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static c b(Extension extension) {
        a aVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (extension.getDescriptor().getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE) {
            return new c(extension.getDescriptor(), objArr2 == true ? 1 : 0, objArr == true ? 1 : 0);
        }
        if (extension.getMessageDefaultInstance() != null) {
            return new c(extension.getDescriptor(), extension.getMessageDefaultInstance(), aVar);
        }
        throw new IllegalStateException("Registered message-type extension had null default instance: " + extension.getDescriptor().getFullName());
    }

    public static ExtensionRegistry getEmptyRegistry() {
        return f14010j;
    }

    public static ExtensionRegistry newInstance() {
        return new ExtensionRegistry();
    }

    public void add(Extension extension) {
        if (extension.c() == Extension.ExtensionType.IMMUTABLE || extension.c() == Extension.ExtensionType.MUTABLE) {
            a(b(extension), extension.c());
        }
    }

    @Deprecated
    public c findExtensionByName(String str) {
        return findImmutableExtensionByName(str);
    }

    @Deprecated
    public c findExtensionByNumber(Descriptors.Descriptor descriptor, int i10) {
        return findImmutableExtensionByNumber(descriptor, i10);
    }

    public c findImmutableExtensionByName(String str) {
        return (c) this.f14011f.get(str);
    }

    public c findImmutableExtensionByNumber(Descriptors.Descriptor descriptor, int i10) {
        return (c) this.f14013h.get(new b(descriptor, i10));
    }

    public c findMutableExtensionByName(String str) {
        return (c) this.f14012g.get(str);
    }

    public c findMutableExtensionByNumber(Descriptors.Descriptor descriptor, int i10) {
        return (c) this.f14014i.get(new b(descriptor, i10));
    }

    public Set<c> getAllImmutableExtensionsByExtendedType(String str) {
        HashSet hashSet = new HashSet();
        for (b bVar : this.f14013h.keySet()) {
            if (bVar.f14016a.getFullName().equals(str)) {
                hashSet.add(this.f14013h.get(bVar));
            }
        }
        return hashSet;
    }

    public Set<c> getAllMutableExtensionsByExtendedType(String str) {
        HashSet hashSet = new HashSet();
        for (b bVar : this.f14014i.keySet()) {
            if (bVar.f14016a.getFullName().equals(str)) {
                hashSet.add(this.f14014i.get(bVar));
            }
        }
        return hashSet;
    }

    @Override // com.explorestack.protobuf.ExtensionRegistryLite
    public ExtensionRegistry getUnmodifiable() {
        return new ExtensionRegistry(this);
    }

    public void add(GeneratedMessage.k kVar) {
        add((Extension) kVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void add(Descriptors.FieldDescriptor fieldDescriptor) {
        if (fieldDescriptor.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE) {
            c cVar = new c(fieldDescriptor, null, 0 == true ? 1 : 0);
            a(cVar, Extension.ExtensionType.IMMUTABLE);
            a(cVar, Extension.ExtensionType.MUTABLE);
            return;
        }
        throw new IllegalArgumentException("ExtensionRegistry.add() must be provided a default instance when adding an embedded message extension.");
    }

    private ExtensionRegistry(ExtensionRegistry extensionRegistry) {
        super(extensionRegistry);
        this.f14011f = Collections.unmodifiableMap(extensionRegistry.f14011f);
        this.f14012g = Collections.unmodifiableMap(extensionRegistry.f14012g);
        this.f14013h = Collections.unmodifiableMap(extensionRegistry.f14013h);
        this.f14014i = Collections.unmodifiableMap(extensionRegistry.f14014i);
    }

    public void add(Descriptors.FieldDescriptor fieldDescriptor, Message message) {
        if (fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
            a(new c(fieldDescriptor, message, null), Extension.ExtensionType.IMMUTABLE);
            return;
        }
        throw new IllegalArgumentException("ExtensionRegistry.add() provided a default instance for a non-message extension.");
    }

    ExtensionRegistry(boolean z10) {
        super(ExtensionRegistryLite.f14024e);
        this.f14011f = Collections.emptyMap();
        this.f14012g = Collections.emptyMap();
        this.f14013h = Collections.emptyMap();
        this.f14014i = Collections.emptyMap();
    }
}

package com.explorestack.protobuf;

import com.explorestack.protobuf.Descriptors;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class TypeRegistry {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f14491b = Logger.getLogger(TypeRegistry.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f14492a;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set f14493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f14494b;

        private void a(Descriptors.FileDescriptor fileDescriptor) {
            if (this.f14493a.add(fileDescriptor.getFullName())) {
                Iterator<Descriptors.FileDescriptor> it = fileDescriptor.getDependencies().iterator();
                while (it.hasNext()) {
                    a(it.next());
                }
                Iterator<Descriptors.Descriptor> it2 = fileDescriptor.getMessageTypes().iterator();
                while (it2.hasNext()) {
                    b(it2.next());
                }
            }
        }

        private void b(Descriptors.Descriptor descriptor) {
            Iterator<Descriptors.Descriptor> it = descriptor.getNestedTypes().iterator();
            while (it.hasNext()) {
                b(it.next());
            }
            if (!this.f14494b.containsKey(descriptor.getFullName())) {
                this.f14494b.put(descriptor.getFullName(), descriptor);
                return;
            }
            TypeRegistry.f14491b.warning("Type " + descriptor.getFullName() + " is added multiple times.");
        }

        public b add(Descriptors.Descriptor descriptor) {
            if (this.f14494b == null) {
                throw new IllegalStateException("A TypeRegistry.Builder can only be used once.");
            }
            a(descriptor.getFile());
            return this;
        }

        public TypeRegistry build() {
            TypeRegistry typeRegistry = new TypeRegistry(this.f14494b);
            this.f14494b = null;
            return typeRegistry;
        }

        private b() {
            this.f14493a = new HashSet();
            this.f14494b = new HashMap();
        }

        public b add(Iterable<Descriptors.Descriptor> iterable) {
            if (this.f14494b != null) {
                Iterator<Descriptors.Descriptor> it = iterable.iterator();
                while (it.hasNext()) {
                    a(it.next().getFile());
                }
                return this;
            }
            throw new IllegalStateException("A TypeRegistry.Builder can only be used once.");
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final TypeRegistry f14495a = new TypeRegistry(Collections.emptyMap());
    }

    TypeRegistry(Map map) {
        this.f14492a = map;
    }

    private static String b(String str) throws InvalidProtocolBufferException {
        String[] strArrSplit = str.split("/");
        if (strArrSplit.length != 1) {
            return strArrSplit[strArrSplit.length - 1];
        }
        throw new InvalidProtocolBufferException("Invalid type url found: " + str);
    }

    public static TypeRegistry getEmptyTypeRegistry() {
        return c.f14495a;
    }

    public static b newBuilder() {
        return new b();
    }

    public Descriptors.Descriptor find(String str) {
        return (Descriptors.Descriptor) this.f14492a.get(str);
    }

    public final Descriptors.Descriptor getDescriptorForTypeUrl(String str) throws InvalidProtocolBufferException {
        return find(b(str));
    }
}

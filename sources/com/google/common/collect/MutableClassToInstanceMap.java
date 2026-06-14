package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Primitives;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class MutableClassToInstanceMap<B> extends h3 implements l, Serializable {
    private final Map<Class<? extends B>, B> delegate;

    private static final class SerializedForm<B> implements Serializable {
        private static final long serialVersionUID = 0;
        private final Map<Class<? extends B>, B> backingMap;

        SerializedForm(Map map) {
            this.backingMap = map;
        }

        Object readResolve() {
            return MutableClassToInstanceMap.create(this.backingMap);
        }
    }

    class a extends i3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map.Entry f27020a;

        a(Map.Entry entry) {
            this.f27020a = entry;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m3
        public Map.Entry d() {
            return this.f27020a;
        }

        @Override // com.google.common.collect.i3, java.util.Map.Entry
        public Object setValue(Object obj) {
            MutableClassToInstanceMap.c((Class) getKey(), obj);
            return super.setValue(obj);
        }
    }

    class b extends o3 {

        class a extends w5 {
            a(Iterator it) {
                super(it);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.w5
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry a(Map.Entry entry) {
                return MutableClassToInstanceMap.d(entry);
            }
        }

        b() {
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<Class<? extends B>, B>> iterator() {
            return new a(d().iterator());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m3
        /* JADX INFO: renamed from: j */
        public Set d() {
            return MutableClassToInstanceMap.this.d().entrySet();
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return h();
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) i(tArr);
        }
    }

    private MutableClassToInstanceMap(Map map) {
        this.delegate = (Map) Preconditions.checkNotNull(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object c(Class cls, Object obj) {
        return Primitives.wrap(cls).cast(obj);
    }

    public static <B> MutableClassToInstanceMap<B> create() {
        return new MutableClassToInstanceMap<>(new HashMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map.Entry d(Map.Entry entry) {
        return new a(entry);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    private Object writeReplace() {
        return new SerializedForm(d());
    }

    @Override // com.google.common.collect.h3, java.util.Map
    public Set<Map.Entry<Class<? extends B>, B>> entrySet() {
        return new b();
    }

    @Override // com.google.common.collect.l
    public <T extends B> T getInstance(Class<T> cls) {
        return (T) c(cls, get(cls));
    }

    @Override // com.google.common.collect.h3, java.util.Map, com.google.common.collect.k
    public void putAll(Map<? extends Class<? extends B>, ? extends B> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        for (Map.Entry<Object, Object> entry : linkedHashMap.entrySet()) {
            c((Class) entry.getKey(), entry.getValue());
        }
        super.putAll(linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.l
    public <T extends B> T putInstance(Class<T> cls, T t10) {
        return (T) c(cls, put((Class<? extends T>) cls, t10));
    }

    public static <B> MutableClassToInstanceMap<B> create(Map<Class<? extends B>, B> map) {
        return new MutableClassToInstanceMap<>(map);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.m3
    /* JADX INFO: renamed from: delegate */
    public Map d() {
        return this.delegate;
    }

    @Override // com.google.common.collect.h3, java.util.Map, com.google.common.collect.k
    public B put(Class<? extends B> cls, B b10) {
        c(cls, b10);
        return (B) super.put((Object) cls, (Object) b10);
    }
}

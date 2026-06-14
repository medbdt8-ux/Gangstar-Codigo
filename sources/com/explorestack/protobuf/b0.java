package com.explorestack.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class b0 extends LazyFieldLite {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final MessageLite f14639f;

    static class b implements Map.Entry {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map.Entry f14640a;

        public b0 getField() {
            return (b0) this.f14640a.getValue();
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f14640a.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            b0 b0Var = (b0) this.f14640a.getValue();
            if (b0Var == null) {
                return null;
            }
            return b0Var.getValue();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj instanceof MessageLite) {
                return ((b0) this.f14640a.getValue()).setValue((MessageLite) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        private b(Map.Entry entry) {
            this.f14640a = entry;
        }
    }

    static class c implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterator f14641a;

        public c(Iterator<Map.Entry<Object, Object>> it) {
            this.f14641a = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f14641a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f14641a.remove();
        }

        @Override // java.util.Iterator
        public Map.Entry<Object, Object> next() {
            Map.Entry<Object, Object> entry = (Map.Entry) this.f14641a.next();
            return entry.getValue() instanceof b0 ? new b(entry) : entry;
        }
    }

    public b0(MessageLite messageLite, ExtensionRegistryLite extensionRegistryLite, ByteString byteString) {
        super(extensionRegistryLite, byteString);
        this.f14639f = messageLite;
    }

    @Override // com.explorestack.protobuf.LazyFieldLite
    public boolean containsDefaultInstance() {
        return super.containsDefaultInstance() || this.f14331c == this.f14639f;
    }

    @Override // com.explorestack.protobuf.LazyFieldLite
    public boolean equals(Object obj) {
        return getValue().equals(obj);
    }

    public MessageLite getValue() {
        return getValue(this.f14639f);
    }

    @Override // com.explorestack.protobuf.LazyFieldLite
    public int hashCode() {
        return getValue().hashCode();
    }

    public String toString() {
        return getValue().toString();
    }
}

package com.google.firebase.encoders;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class FieldDescriptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f29630b;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f29631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f29632b = null;

        Builder(String str) {
            this.f29631a = str;
        }

        @NonNull
        public FieldDescriptor build() {
            return new FieldDescriptor(this.f29631a, this.f29632b == null ? Collections.emptyMap() : Collections.unmodifiableMap(new HashMap(this.f29632b)));
        }

        @NonNull
        public <T extends Annotation> Builder withProperty(@NonNull T t10) {
            if (this.f29632b == null) {
                this.f29632b = new HashMap();
            }
            this.f29632b.put(t10.annotationType(), t10);
            return this;
        }
    }

    @NonNull
    public static Builder builder(@NonNull String str) {
        return new Builder(str);
    }

    @NonNull
    public static FieldDescriptor of(@NonNull String str) {
        return new FieldDescriptor(str, Collections.emptyMap());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FieldDescriptor)) {
            return false;
        }
        FieldDescriptor fieldDescriptor = (FieldDescriptor) obj;
        return this.f29629a.equals(fieldDescriptor.f29629a) && this.f29630b.equals(fieldDescriptor.f29630b);
    }

    @NonNull
    public String getName() {
        return this.f29629a;
    }

    @Nullable
    public <T extends Annotation> T getProperty(@NonNull Class<T> cls) {
        return (T) this.f29630b.get(cls);
    }

    public int hashCode() {
        return (this.f29629a.hashCode() * 31) + this.f29630b.hashCode();
    }

    @NonNull
    public String toString() {
        return "FieldDescriptor{name=" + this.f29629a + ", properties=" + this.f29630b.values() + "}";
    }

    private FieldDescriptor(String str, Map map) {
        this.f29629a = str;
        this.f29630b = map;
    }
}

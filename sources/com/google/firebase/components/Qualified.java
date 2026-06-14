package com.google.firebase.components;

import androidx.annotation.NonNull;
import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes5.dex */
public final class Qualified<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f28582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f28583b;

    private @interface Unqualified {
    }

    public Qualified(Class<? extends Annotation> cls, Class<T> cls2) {
        this.f28582a = cls;
        this.f28583b = cls2;
    }

    @NonNull
    public static <T> Qualified<T> qualified(Class<? extends Annotation> cls, Class<T> cls2) {
        return new Qualified<>(cls, cls2);
    }

    @NonNull
    public static <T> Qualified<T> unqualified(Class<T> cls) {
        return new Qualified<>(Unqualified.class, cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Qualified.class != obj.getClass()) {
            return false;
        }
        Qualified qualified = (Qualified) obj;
        if (this.f28583b.equals(qualified.f28583b)) {
            return this.f28582a.equals(qualified.f28582a);
        }
        return false;
    }

    public int hashCode() {
        return (this.f28583b.hashCode() * 31) + this.f28582a.hashCode();
    }

    public String toString() {
        if (this.f28582a == Unqualified.class) {
            return this.f28583b.getName();
        }
        return "@" + this.f28582a.getName() + " " + this.f28583b.getName();
    }
}

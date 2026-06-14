package com.google.firebase.components;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class Component<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f28532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f28533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f28534d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f28535e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ComponentFactory f28536f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set f28537g;

    public static <T> Builder<T> builder(Class<T> cls) {
        return new Builder<>(cls, new Class[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object f(Object obj, ComponentContainer componentContainer) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object g(Object obj, ComponentContainer componentContainer) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object h(Object obj, ComponentContainer componentContainer) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object i(Object obj, ComponentContainer componentContainer) {
        return obj;
    }

    public static <T> Component<T> intoSet(final T t10, Class<T> cls) {
        return intoSetBuilder(cls).factory(new ComponentFactory() { // from class: com.google.firebase.components.c
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return Component.f(t10, componentContainer);
            }
        }).build();
    }

    public static <T> Builder<T> intoSetBuilder(Class<T> cls) {
        return builder(cls).b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object j(Object obj, ComponentContainer componentContainer) {
        return obj;
    }

    @Deprecated
    public static <T> Component<T> of(Class<T> cls, final T t10) {
        return builder(cls).factory(new ComponentFactory() { // from class: com.google.firebase.components.d
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return Component.h(t10, componentContainer);
            }
        }).build();
    }

    public Set<Dependency> getDependencies() {
        return this.f28533c;
    }

    public ComponentFactory<T> getFactory() {
        return this.f28536f;
    }

    @Nullable
    public String getName() {
        return this.f28531a;
    }

    public Set<Qualified<? super T>> getProvidedInterfaces() {
        return this.f28532b;
    }

    public Set<Class<?>> getPublishedEvents() {
        return this.f28537g;
    }

    public boolean isAlwaysEager() {
        return this.f28534d == 1;
    }

    public boolean isEagerInDefaultApp() {
        return this.f28534d == 2;
    }

    public boolean isLazy() {
        return this.f28534d == 0;
    }

    public boolean isValue() {
        return this.f28535e == 0;
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f28532b.toArray()) + ">{" + this.f28534d + ", type=" + this.f28535e + ", deps=" + Arrays.toString(this.f28533c.toArray()) + "}";
    }

    public Component<T> withFactory(ComponentFactory<T> componentFactory) {
        return new Component<>(this.f28531a, this.f28532b, this.f28533c, this.f28534d, this.f28535e, componentFactory, this.f28537g);
    }

    public static class Builder<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f28538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set f28539b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set f28540c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f28541d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f28542e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ComponentFactory f28543f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Set f28544g;

        /* JADX INFO: Access modifiers changed from: private */
        public Builder b() {
            this.f28542e = 1;
            return this;
        }

        private Builder c(int i10) {
            Preconditions.checkState(this.f28541d == 0, "Instantiation type has already been set.");
            this.f28541d = i10;
            return this;
        }

        private void d(Qualified qualified) {
            Preconditions.checkArgument(!this.f28539b.contains(qualified), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public Builder<T> add(Dependency dependency) {
            Preconditions.checkNotNull(dependency, "Null dependency");
            d(dependency.getInterface());
            this.f28540c.add(dependency);
            return this;
        }

        public Builder<T> alwaysEager() {
            return c(1);
        }

        public Component<T> build() {
            Preconditions.checkState(this.f28543f != null, "Missing required property: factory.");
            return new Component<>(this.f28538a, new HashSet(this.f28539b), new HashSet(this.f28540c), this.f28541d, this.f28542e, this.f28543f, this.f28544g);
        }

        public Builder<T> eagerInDefaultApp() {
            return c(2);
        }

        public Builder<T> factory(ComponentFactory<T> componentFactory) {
            this.f28543f = (ComponentFactory) Preconditions.checkNotNull(componentFactory, "Null factory");
            return this;
        }

        public Builder<T> name(@NonNull String str) {
            this.f28538a = str;
            return this;
        }

        public Builder<T> publishes(Class<?> cls) {
            this.f28544g.add(cls);
            return this;
        }

        private Builder(Class cls, Class... clsArr) {
            this.f28538a = null;
            HashSet hashSet = new HashSet();
            this.f28539b = hashSet;
            this.f28540c = new HashSet();
            this.f28541d = 0;
            this.f28542e = 0;
            this.f28544g = new HashSet();
            Preconditions.checkNotNull(cls, "Null interface");
            hashSet.add(Qualified.unqualified(cls));
            for (Class cls2 : clsArr) {
                Preconditions.checkNotNull(cls2, "Null interface");
                this.f28539b.add(Qualified.unqualified(cls2));
            }
        }

        private Builder(Qualified qualified, Qualified... qualifiedArr) {
            this.f28538a = null;
            HashSet hashSet = new HashSet();
            this.f28539b = hashSet;
            this.f28540c = new HashSet();
            this.f28541d = 0;
            this.f28542e = 0;
            this.f28544g = new HashSet();
            Preconditions.checkNotNull(qualified, "Null interface");
            hashSet.add(qualified);
            for (Qualified qualified2 : qualifiedArr) {
                Preconditions.checkNotNull(qualified2, "Null interface");
            }
            Collections.addAll(this.f28539b, qualifiedArr);
        }
    }

    private Component(String str, Set set, Set set2, int i10, int i11, ComponentFactory componentFactory, Set set3) {
        this.f28531a = str;
        this.f28532b = Collections.unmodifiableSet(set);
        this.f28533c = Collections.unmodifiableSet(set2);
        this.f28534d = i10;
        this.f28535e = i11;
        this.f28536f = componentFactory;
        this.f28537g = Collections.unmodifiableSet(set3);
    }

    @SafeVarargs
    public static <T> Builder<T> builder(Class<T> cls, Class<? super T>... clsArr) {
        return new Builder<>(cls, clsArr);
    }

    public static <T> Component<T> intoSet(final T t10, Qualified<T> qualified) {
        return intoSetBuilder(qualified).factory(new ComponentFactory() { // from class: com.google.firebase.components.b
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return Component.g(t10, componentContainer);
            }
        }).build();
    }

    public static <T> Builder<T> intoSetBuilder(Qualified<T> qualified) {
        return builder(qualified).b();
    }

    @SafeVarargs
    public static <T> Component<T> of(final T t10, Class<T> cls, Class<? super T>... clsArr) {
        return builder(cls, clsArr).factory(new ComponentFactory() { // from class: com.google.firebase.components.e
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return Component.i(t10, componentContainer);
            }
        }).build();
    }

    public static <T> Builder<T> builder(Qualified<T> qualified) {
        return new Builder<>(qualified, new Qualified[0]);
    }

    @SafeVarargs
    public static <T> Component<T> of(final T t10, Qualified<T> qualified, Qualified<? super T>... qualifiedArr) {
        return builder(qualified, qualifiedArr).factory(new ComponentFactory() { // from class: com.google.firebase.components.a
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return Component.j(t10, componentContainer);
            }
        }).build();
    }

    @SafeVarargs
    public static <T> Builder<T> builder(Qualified<T> qualified, Qualified<? super T>... qualifiedArr) {
        return new Builder<>(qualified, qualifiedArr);
    }
}

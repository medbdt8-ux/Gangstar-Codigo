package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.MoreCollectors;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes6.dex */
public final class MoreCollectors {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Collector f26944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f26945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Collector f26946c;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f26947a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List f26948b = Collections.emptyList();

        a() {
        }

        void a(Object obj) {
            Preconditions.checkNotNull(obj);
            if (this.f26947a == null) {
                this.f26947a = obj;
                return;
            }
            if (this.f26948b.isEmpty()) {
                ArrayList arrayList = new ArrayList(4);
                this.f26948b = arrayList;
                arrayList.add(obj);
            } else {
                if (this.f26948b.size() >= 4) {
                    throw e(true);
                }
                this.f26948b.add(obj);
            }
        }

        a b(a aVar) {
            if (this.f26947a == null) {
                return aVar;
            }
            if (aVar.f26947a == null) {
                return this;
            }
            if (this.f26948b.isEmpty()) {
                this.f26948b = new ArrayList();
            }
            this.f26948b.add(aVar.f26947a);
            this.f26948b.addAll(aVar.f26948b);
            if (this.f26948b.size() <= 4) {
                return this;
            }
            List list = this.f26948b;
            list.subList(4, list.size()).clear();
            throw e(true);
        }

        Object c() {
            if (this.f26947a == null) {
                throw new NoSuchElementException();
            }
            if (this.f26948b.isEmpty()) {
                return this.f26947a;
            }
            throw e(false);
        }

        Optional d() {
            if (this.f26948b.isEmpty()) {
                return Optional.ofNullable(this.f26947a);
            }
            throw e(false);
        }

        IllegalArgumentException e(boolean z10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("expected one element but was: <");
            sb2.append(this.f26947a);
            for (Object obj : this.f26948b) {
                sb2.append(", ");
                sb2.append(obj);
            }
            if (z10) {
                sb2.append(", ...");
            }
            sb2.append('>');
            throw new IllegalArgumentException(sb2.toString());
        }
    }

    static {
        Supplier supplier = new Supplier() { // from class: com.google.common.collect.g4
            @Override // java.util.function.Supplier
            public final Object get() {
                return new MoreCollectors.a();
            }
        };
        BiConsumer biConsumer = new BiConsumer() { // from class: com.google.common.collect.h4
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((MoreCollectors.a) obj).a(obj2);
            }
        };
        BinaryOperator binaryOperator = new BinaryOperator() { // from class: com.google.common.collect.i4
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((MoreCollectors.a) obj).b((MoreCollectors.a) obj2);
            }
        };
        Function function = new Function() { // from class: com.google.common.collect.j4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((MoreCollectors.a) obj).d();
            }
        };
        Collector.Characteristics characteristics = Collector.Characteristics.UNORDERED;
        f26944a = Collector.of(supplier, biConsumer, binaryOperator, function, characteristics);
        f26945b = new Object();
        f26946c = Collector.of(new Supplier() { // from class: com.google.common.collect.g4
            @Override // java.util.function.Supplier
            public final Object get() {
                return new MoreCollectors.a();
            }
        }, new BiConsumer() { // from class: com.google.common.collect.k4
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                MoreCollectors.c((MoreCollectors.a) obj, obj2);
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.i4
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((MoreCollectors.a) obj).b((MoreCollectors.a) obj2);
            }
        }, new Function() { // from class: com.google.common.collect.l4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MoreCollectors.d((MoreCollectors.a) obj);
            }
        }, characteristics);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(a aVar, Object obj) {
        if (obj == null) {
            obj = f26945b;
        }
        aVar.a(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object d(a aVar) {
        Object objC = aVar.c();
        if (objC == f26945b) {
            return null;
        }
        return objC;
    }

    public static <T> Collector<T, ?, T> onlyElement() {
        return f26946c;
    }

    public static <T> Collector<T, ?, Optional<T>> toOptional() {
        return f26944a;
    }
}

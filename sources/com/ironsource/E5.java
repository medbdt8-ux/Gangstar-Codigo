package com.ironsource;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface E5<T> {

    public static final class a<T> implements E5<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final ArrayList<T> f34686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final ArrayList<T> f34687b;

        public a(@NotNull ArrayList<T> a10, @NotNull ArrayList<T> b10) {
            Intrinsics.checkNotNullParameter(a10, "a");
            Intrinsics.checkNotNullParameter(b10, "b");
            this.f34686a = a10;
            this.f34687b = b10;
        }

        @Override // com.ironsource.E5
        public boolean contains(T t10) {
            return this.f34686a.contains(t10) || this.f34687b.contains(t10);
        }

        @Override // com.ironsource.E5
        public int size() {
            return this.f34686a.size() + this.f34687b.size();
        }

        @Override // com.ironsource.E5
        @NotNull
        public List<T> value() {
            return kotlin.collections.b0.plus((Collection) this.f34686a, (Iterable) this.f34687b);
        }
    }

    public static final class b<T> implements E5<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final E5<T> f34688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final Comparator<T> f34689b;

        public b(@NotNull E5<T> collection, @NotNull Comparator<T> comparator) {
            Intrinsics.checkNotNullParameter(collection, "collection");
            Intrinsics.checkNotNullParameter(comparator, "comparator");
            this.f34688a = collection;
            this.f34689b = comparator;
        }

        @Override // com.ironsource.E5
        public boolean contains(T t10) {
            return this.f34688a.contains(t10);
        }

        @Override // com.ironsource.E5
        public int size() {
            return this.f34688a.size();
        }

        @Override // com.ironsource.E5
        @NotNull
        public List<T> value() {
            return kotlin.collections.b0.sortedWith(this.f34688a.value(), this.f34689b);
        }
    }

    public static final class c<T> implements E5<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f34690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final List<T> f34691b;

        public c(@NotNull E5<T> collection, int i10) {
            Intrinsics.checkNotNullParameter(collection, "collection");
            this.f34690a = i10;
            this.f34691b = collection.value();
        }

        @NotNull
        public final List<T> a() {
            int size = this.f34691b.size();
            int i10 = this.f34690a;
            if (size <= i10) {
                return kotlin.collections.b0.emptyList();
            }
            List<T> list = this.f34691b;
            return list.subList(i10, list.size());
        }

        @NotNull
        public final List<T> b() {
            List<T> list = this.f34691b;
            return list.subList(0, kotlin.ranges.m.coerceAtMost(list.size(), this.f34690a));
        }

        @Override // com.ironsource.E5
        public boolean contains(T t10) {
            return this.f34691b.contains(t10);
        }

        @Override // com.ironsource.E5
        public int size() {
            return this.f34691b.size();
        }

        @Override // com.ironsource.E5
        @NotNull
        public List<T> value() {
            return this.f34691b;
        }
    }

    boolean contains(T t10);

    int size();

    @NotNull
    List<T> value();
}

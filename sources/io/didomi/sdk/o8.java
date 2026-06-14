package io.didomi.sdk;

import io.didomi.iabtcf.decoder.utils.IntIterable;
import io.didomi.iabtcf.decoder.utils.IntIterator;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class o8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final o8 f67025a = new o8();

    public static final class a extends IntIterable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final Set<Integer> f67026a;

        public a(@NotNull Set<Integer> intSet) {
            Intrinsics.checkNotNullParameter(intSet, "intSet");
            this.f67026a = kotlin.collections.b0.toMutableSet(intSet);
        }

        @Override // io.didomi.iabtcf.decoder.utils.IntIterable
        public boolean contains(int i10) {
            return this.f67026a.contains(Integer.valueOf(i10));
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof IntIterable) {
                return Intrinsics.areEqual(this.f67026a, ((IntIterable) obj).toSet());
            }
            return false;
        }

        public int hashCode() {
            return this.f67026a.hashCode();
        }

        @Override // io.didomi.iabtcf.decoder.utils.IntIterable
        @NotNull
        public b intIterator() {
            return new b(this.f67026a);
        }
    }

    public static final class b implements IntIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final Iterator<Integer> f67027a;

        public b(@NotNull Set<Integer> intSet) {
            Intrinsics.checkNotNullParameter(intSet, "intSet");
            this.f67027a = kotlin.collections.b0.toMutableList((Collection) intSet).iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f67027a.hasNext();
        }

        @Override // io.didomi.iabtcf.decoder.utils.OfInt
        public int nextInt() {
            return this.f67027a.next().intValue();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f67027a.remove();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        @NotNull
        public Integer next() {
            return this.f67027a.next();
        }
    }

    private o8() {
    }

    @NotNull
    public final IntIterable a(@NotNull Set<Integer> intSet) {
        Intrinsics.checkNotNullParameter(intSet, "intSet");
        return new a(intSet);
    }
}

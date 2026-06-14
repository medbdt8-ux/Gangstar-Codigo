package io.didomi.sdk;

import io.didomi.iabtcf.decoder.utils.IntIterable;
import io.didomi.iabtcf.decoder.utils.IntIterator;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class p8 {

    public static final class a extends IntIterable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List<Integer> f67219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f67220b;

        a(List<Integer> list, b bVar) {
            this.f67219a = list;
            this.f67220b = bVar;
        }

        @Override // io.didomi.iabtcf.decoder.utils.IntIterable
        public boolean contains(int i10) {
            return this.f67219a.contains(Integer.valueOf(i10));
        }

        @Override // io.didomi.iabtcf.decoder.utils.IntIterable
        @NotNull
        public b intIterator() {
            return this.f67220b;
        }
    }

    public static final class b implements IntIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final Iterator<Integer> f67221a;

        b(List<Integer> list) {
            this.f67221a = kotlin.collections.b0.toMutableList((Collection) list).iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f67221a.hasNext();
        }

        @Override // io.didomi.iabtcf.decoder.utils.OfInt
        public int nextInt() {
            return this.f67221a.next().intValue();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f67221a.remove();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        @NotNull
        public Integer next() {
            return this.f67221a.next();
        }
    }

    @NotNull
    public static final IntIterable a(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return new a(list, new b(list));
    }
}

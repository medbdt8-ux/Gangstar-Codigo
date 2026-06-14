package kotlin.streams.jdk8;

import java.util.Iterator;
import java.util.List;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.f;
import kotlin.streams.jdk8.StreamsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class StreamsKt {

    public static final class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Stream f78143a;

        public a(Stream stream) {
            this.f78143a = stream;
        }

        @Override // kotlin.sequences.f
        public Iterator<T> iterator() {
            Iterator<T> it = this.f78143a.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            return it;
        }
    }

    public static final class b implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IntStream f78144a;

        public b(IntStream intStream) {
            this.f78144a = intStream;
        }

        @Override // kotlin.sequences.f
        public Iterator<Integer> iterator() {
            Iterator<Integer> it = this.f78144a.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            return it;
        }
    }

    public static final class c implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LongStream f78145a;

        public c(LongStream longStream) {
            this.f78145a = longStream;
        }

        @Override // kotlin.sequences.f
        public Iterator<Long> iterator() {
            Iterator<Long> it = this.f78145a.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            return it;
        }
    }

    public static final class d implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DoubleStream f78146a;

        public d(DoubleStream doubleStream) {
            this.f78146a = doubleStream;
        }

        @Override // kotlin.sequences.f
        public Iterator<Double> iterator() {
            Iterator<Double> it = this.f78146a.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            return it;
        }
    }

    @NotNull
    public static final <T> f asSequence(@NotNull Stream<T> stream) {
        Intrinsics.checkNotNullParameter(stream, "<this>");
        return new a(stream);
    }

    @NotNull
    public static final <T> Stream<T> asStream(@NotNull final f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Stream<T> stream = StreamSupport.stream(new Supplier() { // from class: sc.a
            @Override // java.util.function.Supplier
            public final Object get() {
                return StreamsKt.b(fVar);
            }
        }, 16, false);
        Intrinsics.checkNotNullExpressionValue(stream, "stream(...)");
        return stream;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Spliterator b(f fVar) {
        return Spliterators.spliteratorUnknownSize(fVar.iterator(), 16);
    }

    @NotNull
    public static final <T> List<T> toList(@NotNull Stream<T> stream) {
        Intrinsics.checkNotNullParameter(stream, "<this>");
        Object objCollect = stream.collect(Collectors.toList());
        Intrinsics.checkNotNullExpressionValue(objCollect, "collect(...)");
        return (List) objCollect;
    }

    @NotNull
    public static final f asSequence(@NotNull IntStream intStream) {
        Intrinsics.checkNotNullParameter(intStream, "<this>");
        return new b(intStream);
    }

    @NotNull
    public static final List<Integer> toList(@NotNull IntStream intStream) {
        Intrinsics.checkNotNullParameter(intStream, "<this>");
        int[] array = intStream.toArray();
        Intrinsics.checkNotNullExpressionValue(array, "toArray(...)");
        return n.asList(array);
    }

    @NotNull
    public static final f asSequence(@NotNull LongStream longStream) {
        Intrinsics.checkNotNullParameter(longStream, "<this>");
        return new c(longStream);
    }

    @NotNull
    public static final List<Long> toList(@NotNull LongStream longStream) {
        Intrinsics.checkNotNullParameter(longStream, "<this>");
        long[] array = longStream.toArray();
        Intrinsics.checkNotNullExpressionValue(array, "toArray(...)");
        return n.asList(array);
    }

    @NotNull
    public static final f asSequence(@NotNull DoubleStream doubleStream) {
        Intrinsics.checkNotNullParameter(doubleStream, "<this>");
        return new d(doubleStream);
    }

    @NotNull
    public static final List<Double> toList(@NotNull DoubleStream doubleStream) {
        Intrinsics.checkNotNullParameter(doubleStream, "<this>");
        double[] array = doubleStream.toArray();
        Intrinsics.checkNotNullExpressionValue(array, "toArray(...)");
        return n.asList(array);
    }
}

package coil;

import coil.decode.d;
import coil.fetch.SourceResult;
import coil.fetch.h;
import coil.request.Options;
import coil.util.Collections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ComponentRegistry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f5301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f5302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f5303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f5304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f5305e;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f5306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f5307b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f5308c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f5309d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List f5310e;

        public a() {
            this.f5306a = new ArrayList();
            this.f5307b = new ArrayList();
            this.f5308c = new ArrayList();
            this.f5309d = new ArrayList();
            this.f5310e = new ArrayList();
        }

        @NotNull
        public final a add(@NotNull coil.intercept.b bVar) {
            this.f5306a.add(bVar);
            return this;
        }

        @NotNull
        public final ComponentRegistry build() {
            return new ComponentRegistry(Collections.toImmutableList(this.f5306a), Collections.toImmutableList(this.f5307b), Collections.toImmutableList(this.f5308c), Collections.toImmutableList(this.f5309d), Collections.toImmutableList(this.f5310e), null);
        }

        @NotNull
        public final List<d.a> getDecoderFactories$coil_base_release() {
            return this.f5310e;
        }

        @NotNull
        public final List<Pair<h.a, Class<? extends Object>>> getFetcherFactories$coil_base_release() {
            return this.f5309d;
        }

        @NotNull
        public final List<coil.intercept.b> getInterceptors$coil_base_release() {
            return this.f5306a;
        }

        @NotNull
        public final List<Pair<i.b, Class<? extends Object>>> getKeyers$coil_base_release() {
            return this.f5308c;
        }

        @NotNull
        public final List<Pair<j.d, Class<? extends Object>>> getMappers$coil_base_release() {
            return this.f5307b;
        }

        public final /* synthetic */ <T> a add(j.d dVar) {
            Intrinsics.reifiedOperationMarker(4, "T");
            return add(dVar, Object.class);
        }

        @NotNull
        public final <T> a add(@NotNull j.d dVar, @NotNull Class<T> cls) {
            this.f5307b.add(TuplesKt.to(dVar, cls));
            return this;
        }

        public final /* synthetic */ <T> a add(i.b bVar) {
            Intrinsics.reifiedOperationMarker(4, "T");
            return add(bVar, Object.class);
        }

        @NotNull
        public final <T> a add(@NotNull i.b bVar, @NotNull Class<T> cls) {
            this.f5308c.add(TuplesKt.to(bVar, cls));
            return this;
        }

        public final /* synthetic */ <T> a add(h.a aVar) {
            Intrinsics.reifiedOperationMarker(4, "T");
            return add(aVar, Object.class);
        }

        public a(@NotNull ComponentRegistry componentRegistry) {
            this.f5306a = b0.toMutableList((Collection) componentRegistry.getInterceptors());
            this.f5307b = b0.toMutableList((Collection) componentRegistry.getMappers());
            this.f5308c = b0.toMutableList((Collection) componentRegistry.getKeyers());
            this.f5309d = b0.toMutableList((Collection) componentRegistry.getFetcherFactories());
            this.f5310e = b0.toMutableList((Collection) componentRegistry.getDecoderFactories());
        }

        @NotNull
        public final <T> a add(@NotNull h.a aVar, @NotNull Class<T> cls) {
            this.f5309d.add(TuplesKt.to(aVar, cls));
            return this;
        }

        @NotNull
        public final a add(@NotNull d.a aVar) {
            this.f5310e.add(aVar);
            return this;
        }
    }

    public /* synthetic */ ComponentRegistry(List list, List list2, List list3, List list4, List list5, l lVar) {
        this(list, list2, list3, list4, list5);
    }

    public static /* synthetic */ Pair newDecoder$default(ComponentRegistry componentRegistry, SourceResult sourceResult, Options options, ImageLoader imageLoader, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            i10 = 0;
        }
        return componentRegistry.newDecoder(sourceResult, options, imageLoader, i10);
    }

    public static /* synthetic */ Pair newFetcher$default(ComponentRegistry componentRegistry, Object obj, Options options, ImageLoader imageLoader, int i10, int i11, Object obj2) {
        if ((i11 & 8) != 0) {
            i10 = 0;
        }
        return componentRegistry.newFetcher(obj, options, imageLoader, i10);
    }

    @NotNull
    public final List<d.a> getDecoderFactories() {
        return this.f5305e;
    }

    @NotNull
    public final List<Pair<h.a, Class<? extends Object>>> getFetcherFactories() {
        return this.f5304d;
    }

    @NotNull
    public final List<coil.intercept.b> getInterceptors() {
        return this.f5301a;
    }

    @NotNull
    public final List<Pair<i.b, Class<? extends Object>>> getKeyers() {
        return this.f5303c;
    }

    @NotNull
    public final List<Pair<j.d, Class<? extends Object>>> getMappers() {
        return this.f5302b;
    }

    @Nullable
    public final String key(@NotNull Object obj, @NotNull Options options) {
        List list = this.f5303c;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Pair pair = (Pair) list.get(i10);
            i.b bVar = (i.b) pair.component1();
            if (((Class) pair.component2()).isAssignableFrom(obj.getClass())) {
                Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type coil.key.Keyer<kotlin.Any>");
                String strKey = bVar.key(obj, options);
                if (strKey != null) {
                    return strKey;
                }
            }
        }
        return null;
    }

    @NotNull
    public final Object map(@NotNull Object obj, @NotNull Options options) {
        List list = this.f5302b;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Pair pair = (Pair) list.get(i10);
            j.d dVar = (j.d) pair.component1();
            if (((Class) pair.component2()).isAssignableFrom(obj.getClass())) {
                Intrinsics.checkNotNull(dVar, "null cannot be cast to non-null type coil.map.Mapper<kotlin.Any, *>");
                Object map = dVar.map(obj, options);
                if (map != null) {
                    obj = map;
                }
            }
        }
        return obj;
    }

    @NotNull
    public final a newBuilder() {
        return new a(this);
    }

    @Nullable
    public final Pair<d, Integer> newDecoder(@NotNull SourceResult sourceResult, @NotNull Options options, @NotNull ImageLoader imageLoader) {
        return newDecoder$default(this, sourceResult, options, imageLoader, 0, 8, null);
    }

    @Nullable
    public final Pair<h, Integer> newFetcher(@NotNull Object obj, @NotNull Options options, @NotNull ImageLoader imageLoader) {
        return newFetcher$default(this, obj, options, imageLoader, 0, 8, null);
    }

    private ComponentRegistry(List list, List list2, List list3, List list4, List list5) {
        this.f5301a = list;
        this.f5302b = list2;
        this.f5303c = list3;
        this.f5304d = list4;
        this.f5305e = list5;
    }

    @Nullable
    public final Pair<d, Integer> newDecoder(@NotNull SourceResult sourceResult, @NotNull Options options, @NotNull ImageLoader imageLoader, int i10) {
        int size = this.f5305e.size();
        while (i10 < size) {
            d dVarCreate = ((d.a) this.f5305e.get(i10)).create(sourceResult, options, imageLoader);
            if (dVarCreate != null) {
                return TuplesKt.to(dVarCreate, Integer.valueOf(i10));
            }
            i10++;
        }
        return null;
    }

    @Nullable
    public final Pair<h, Integer> newFetcher(@NotNull Object obj, @NotNull Options options, @NotNull ImageLoader imageLoader, int i10) {
        int size = this.f5304d.size();
        while (i10 < size) {
            Pair pair = (Pair) this.f5304d.get(i10);
            h.a aVar = (h.a) pair.component1();
            if (((Class) pair.component2()).isAssignableFrom(obj.getClass())) {
                Intrinsics.checkNotNull(aVar, "null cannot be cast to non-null type coil.fetch.Fetcher.Factory<kotlin.Any>");
                h hVarCreate = aVar.create(obj, options, imageLoader);
                if (hVarCreate != null) {
                    return TuplesKt.to(hVarCreate, Integer.valueOf(i10));
                }
            }
            i10++;
        }
        return null;
    }

    public ComponentRegistry() {
        this(b0.emptyList(), b0.emptyList(), b0.emptyList(), b0.emptyList(), b0.emptyList());
    }
}

package v9;

import io.bidmachine.rendering.model.AdPhaseParams;
import io.bidmachine.rendering.model.CacheType;
import io.bidmachine.rendering.model.Orientation;
import io.bidmachine.util.UtilsKt;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v9.f0;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CacheType f82882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Queue f82883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f0 f82884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AdPhaseParams f82885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Orientation f82886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f82887f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f82888g;

    /* JADX INFO: renamed from: v9.a$a, reason: collision with other inner class name */
    public static final class C1123a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue f82889a = new LinkedList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f82890b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CacheType f82891c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private AdPhaseParams f82892d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private f0 f82893e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Orientation f82894f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private c f82895g;

        @NotNull
        public final C1123a addAdPhaseParams(@NotNull AdPhaseParams adPhaseParams) {
            Intrinsics.checkNotNullParameter(adPhaseParams, "adPhaseParams");
            this.f82889a.add(adPhaseParams);
            return this;
        }

        @NotNull
        public final a build() {
            c cVar = this.f82895g;
            CacheType cacheTypeB = this.f82891c;
            if (cacheTypeB == null) {
                cacheTypeB = io.bidmachine.rendering.internal.h.f63985a.b();
            }
            CacheType cacheType = cacheTypeB;
            Queue queue = this.f82889a;
            f0 f0VarBuild = this.f82893e;
            if (f0VarBuild == null) {
                f0VarBuild = new f0.a().build();
            }
            return new a(cacheType, queue, f0VarBuild, this.f82892d, this.f82894f, cVar, this.f82890b);
        }

        @NotNull
        public final C1123a setAdPhaseParamsQueue(@Nullable Queue<AdPhaseParams> queue) {
            UtilsKt.setSafely(this.f82889a, queue);
            return this;
        }

        @NotNull
        public final C1123a setBackground(@Nullable c cVar) {
            this.f82895g = cVar;
            return this;
        }

        @NotNull
        public final C1123a setCacheType(@NotNull CacheType cacheType) {
            Intrinsics.checkNotNullParameter(cacheType, "cacheType");
            this.f82891c = cacheType;
            return this;
        }

        @NotNull
        public final C1123a setCustomParams(@Nullable Map<String, String> map) {
            UtilsKt.setSafely(this.f82890b, map);
            return this;
        }

        @NotNull
        public final C1123a setOrientation(@Nullable Orientation orientation) {
            this.f82894f = orientation;
            return this;
        }

        @NotNull
        public final C1123a setPlaceholderParams(@Nullable AdPhaseParams adPhaseParams) {
            this.f82892d = adPhaseParams;
            return this;
        }

        @NotNull
        public final C1123a setVisibilityParams(@Nullable f0 f0Var) {
            this.f82893e = f0Var;
            return this;
        }
    }

    public a(@NotNull CacheType cacheType, @NotNull Queue<AdPhaseParams> adPhaseParamsQueue, @NotNull f0 visibilityParams, @Nullable AdPhaseParams adPhaseParams, @Nullable Orientation orientation, @Nullable c cVar, @NotNull Map<String, String> customParams) {
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        Intrinsics.checkNotNullParameter(adPhaseParamsQueue, "adPhaseParamsQueue");
        Intrinsics.checkNotNullParameter(visibilityParams, "visibilityParams");
        Intrinsics.checkNotNullParameter(customParams, "customParams");
        this.f82882a = cacheType;
        this.f82883b = adPhaseParamsQueue;
        this.f82884c = visibilityParams;
        this.f82885d = adPhaseParams;
        this.f82886e = orientation;
        this.f82887f = cVar;
        this.f82888g = customParams;
    }

    @NotNull
    public final Queue<AdPhaseParams> getAdPhaseParamsQueue() {
        return this.f82883b;
    }

    @Nullable
    public final c getBackground() {
        return this.f82887f;
    }

    @NotNull
    public final CacheType getCacheType() {
        return this.f82882a;
    }

    @Nullable
    public final String getCustomParam(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (String) this.f82888g.get(key);
    }

    @NotNull
    public final Map<String, String> getCustomParams() {
        return this.f82888g;
    }

    @Nullable
    public final Orientation getOrientation() {
        return this.f82886e;
    }

    @Nullable
    public final AdPhaseParams getPlaceholderParams() {
        return this.f82885d;
    }

    @NotNull
    public final f0 getVisibilityParams() {
        return this.f82884c;
    }

    public /* synthetic */ a(CacheType cacheType, Queue queue, f0 f0Var, AdPhaseParams adPhaseParams, Orientation orientation, c cVar, Map map, int i10, kotlin.jvm.internal.l lVar) {
        this(cacheType, queue, f0Var, (i10 & 8) != 0 ? null : adPhaseParams, (i10 & 16) != 0 ? null : orientation, (i10 & 32) != 0 ? null : cVar, map);
    }
}

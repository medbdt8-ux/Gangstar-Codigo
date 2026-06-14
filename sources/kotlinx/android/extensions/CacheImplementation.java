package kotlinx.android.extensions;

import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class CacheImplementation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f78362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final CacheImplementation f78363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CacheImplementation f78364c = new CacheImplementation("SPARSE_ARRAY", 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final CacheImplementation f78365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final CacheImplementation f78366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ CacheImplementation[] f78367g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ kc.a f78368h;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final CacheImplementation getDEFAULT() {
            return CacheImplementation.f78363b;
        }

        private a() {
        }
    }

    static {
        CacheImplementation cacheImplementation = new CacheImplementation("HASH_MAP", 1);
        f78365e = cacheImplementation;
        f78366f = new CacheImplementation("NO_CACHE", 2);
        CacheImplementation[] cacheImplementationArrD = d();
        f78367g = cacheImplementationArrD;
        f78368h = EnumEntriesKt.enumEntries(cacheImplementationArrD);
        f78362a = new a(null);
        f78363b = cacheImplementation;
    }

    private CacheImplementation(String str, int i10) {
    }

    private static final /* synthetic */ CacheImplementation[] d() {
        return new CacheImplementation[]{f78364c, f78365e, f78366f};
    }

    @NotNull
    public static kc.a getEntries() {
        return f78368h;
    }

    public static CacheImplementation valueOf(String str) {
        return (CacheImplementation) Enum.valueOf(CacheImplementation.class, str);
    }

    public static CacheImplementation[] values() {
        return (CacheImplementation[]) f78367g.clone();
    }
}

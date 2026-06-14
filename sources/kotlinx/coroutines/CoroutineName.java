package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class CoroutineName extends kotlin.coroutines.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f78393f = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f78394e;

    public static final class a implements CoroutineContext.a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public CoroutineName(@NotNull String str) {
        super(f78393f);
        this.f78394e = str;
    }

    public static /* synthetic */ CoroutineName copy$default(CoroutineName coroutineName, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = coroutineName.f78394e;
        }
        return coroutineName.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.f78394e;
    }

    @NotNull
    public final CoroutineName copy(@NotNull String str) {
        return new CoroutineName(str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CoroutineName) && Intrinsics.areEqual(this.f78394e, ((CoroutineName) obj).f78394e);
    }

    @NotNull
    public final String getName() {
        return this.f78394e;
    }

    public int hashCode() {
        return this.f78394e.hashCode();
    }

    @NotNull
    public String toString() {
        return "CoroutineName(" + this.f78394e + ')';
    }
}

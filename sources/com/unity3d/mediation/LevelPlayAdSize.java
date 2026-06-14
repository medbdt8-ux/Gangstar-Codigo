package com.unity3d.mediation;

import android.content.Context;
import com.ironsource.C3459e1;
import com.ironsource.C3559k0;
import com.ironsource.mediationsdk.l;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class LevelPlayAdSize {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f53954f = 320;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f53955g = 50;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f53956h = 320;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f53957i = 90;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f53958j = 300;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f53959k = 250;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f53960l = 728;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f53961m = 90;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f53962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f53963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f53964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f53965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final LevelPlayAdSize f53966e;

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final LevelPlayAdSize BANNER = new LevelPlayAdSize(320, 50, l.f38098a, false, null, 16, null);

    @NotNull
    public static final LevelPlayAdSize MEDIUM_RECTANGLE = new LevelPlayAdSize(300, 250, l.f38104g, false, null, 16, null);

    @NotNull
    public static final LevelPlayAdSize LEADERBOARD = new LevelPlayAdSize(728, 90, l.f38101d, false, null, 16, null);

    @NotNull
    public static final LevelPlayAdSize LARGE = new LevelPlayAdSize(320, 90, l.f38099b, false, null, 16, null);

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.l lVar) {
            this();
        }

        public static /* synthetic */ LevelPlayAdSize createAdaptiveAdSize$default(Companion companion, Context context, Integer num, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                num = null;
            }
            return companion.createAdaptiveAdSize(context, num);
        }

        @NotNull
        public final LevelPlayAdSize createAdSize$mediationsdk_release(@NotNull String adSize) {
            Intrinsics.checkNotNullParameter(adSize, "adSize");
            int iHashCode = adSize.hashCode();
            if (iHashCode != -96588539) {
                if (iHashCode != 72205083) {
                    if (iHashCode != 446888797) {
                        if (iHashCode == 1951953708 && adSize.equals(l.f38098a)) {
                            return LevelPlayAdSize.BANNER;
                        }
                    } else if (adSize.equals(l.f38101d)) {
                        return LevelPlayAdSize.LEADERBOARD;
                    }
                } else if (adSize.equals(l.f38099b)) {
                    return LevelPlayAdSize.LARGE;
                }
            } else if (adSize.equals(l.f38104g)) {
                return LevelPlayAdSize.MEDIUM_RECTANGLE;
            }
            throw new IllegalArgumentException("Wrong Ad Size");
        }

        @Nullable
        public final LevelPlayAdSize createAdaptiveAdSize(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createAdaptiveAdSize$default(this, context, null, 2, null);
        }

        @NotNull
        public final LevelPlayAdSize createCustomSize(int i10, int i11) {
            return new LevelPlayAdSize(i10, i11, "CUSTOM", false, null, 16, null);
        }

        private Companion() {
        }

        @Nullable
        public final LevelPlayAdSize createAdaptiveAdSize(@NotNull Context context, @Nullable Integer num) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new C3459e1(new C3559k0()).a(context, num);
        }
    }

    public LevelPlayAdSize(int i10, int i11, @Nullable String str, boolean z10, @Nullable LevelPlayAdSize levelPlayAdSize) {
        this.f53962a = i10;
        this.f53963b = i11;
        this.f53964c = str;
        this.f53965d = z10;
        this.f53966e = levelPlayAdSize;
    }

    @Nullable
    public static final LevelPlayAdSize createAdaptiveAdSize(@NotNull Context context) {
        return Companion.createAdaptiveAdSize(context);
    }

    @NotNull
    public static final LevelPlayAdSize createCustomSize(int i10, int i11) {
        return Companion.createCustomSize(i10, i11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(LevelPlayAdSize.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.unity3d.mediation.LevelPlayAdSize");
        LevelPlayAdSize levelPlayAdSize = (LevelPlayAdSize) obj;
        return this.f53962a == levelPlayAdSize.f53962a && this.f53963b == levelPlayAdSize.f53963b && Intrinsics.areEqual(this.f53964c, levelPlayAdSize.f53964c);
    }

    @NotNull
    public final String getDescription() {
        return String.valueOf(this.f53964c);
    }

    @Nullable
    public final LevelPlayAdSize getFallbackAdSize$mediationsdk_release() {
        return this.f53966e;
    }

    public final int getHeight() {
        return this.f53963b;
    }

    public final int getWidth() {
        return this.f53962a;
    }

    public int hashCode() {
        int i10 = ((this.f53962a * 31) + this.f53963b) * 31;
        String str = this.f53964c;
        return i10 + (str != null ? str.hashCode() : 0);
    }

    public final boolean isAdaptive() {
        return this.f53965d;
    }

    @NotNull
    public String toString() {
        return this.f53964c + " " + this.f53962a + "x" + this.f53963b;
    }

    @Nullable
    public static final LevelPlayAdSize createAdaptiveAdSize(@NotNull Context context, @Nullable Integer num) {
        return Companion.createAdaptiveAdSize(context, num);
    }

    public /* synthetic */ LevelPlayAdSize(int i10, int i11, String str, boolean z10, LevelPlayAdSize levelPlayAdSize, int i12, kotlin.jvm.internal.l lVar) {
        this(i10, i11, (i12 & 4) != 0 ? null : str, z10, (i12 & 16) != 0 ? null : levelPlayAdSize);
    }
}

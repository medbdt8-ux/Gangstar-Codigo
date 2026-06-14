package com.moloco.sdk.internal.publisher;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f48521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f48522b;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48523a;

        static {
            int[] iArr = new int[s.values().length];
            try {
                iArr[s.f48892a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[s.f48893b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[s.f48894c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[s.f48897g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[s.f48898h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[s.f48896f.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[s.f48895e.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f48523a = iArr;
        }
    }

    public /* synthetic */ c(Map map, long j10, kotlin.jvm.internal.l lVar) {
        this(map, j10);
    }

    @NotNull
    public final Map<s, Duration> a() {
        return this.f48521a;
    }

    public final long b() {
        return this.f48522b;
    }

    @NotNull
    public final Map<s, Duration> c() {
        return this.f48521a;
    }

    public final long d() {
        return this.f48522b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f48521a, cVar.f48521a) && Duration.m8703equalsimpl0(this.f48522b, cVar.f48522b);
    }

    public int hashCode() {
        return (this.f48521a.hashCode() * 31) + Duration.m8716hashCodeimpl(this.f48522b);
    }

    @NotNull
    public String toString() {
        return "AdCreatorConfiguration(adTimeouts=" + this.f48521a + ", defaultTimeoutDuration=" + ((Object) Duration.m8733toStringimpl(this.f48522b)) + ')';
    }

    public c(Map<s, Duration> adTimeouts, long j10) {
        Intrinsics.checkNotNullParameter(adTimeouts, "adTimeouts");
        this.f48521a = adTimeouts;
        this.f48522b = j10;
    }

    @NotNull
    public final c a(@NotNull Map<s, Duration> adTimeouts, long j10) {
        Intrinsics.checkNotNullParameter(adTimeouts, "adTimeouts");
        return new c(adTimeouts, j10, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ c a(c cVar, Map map, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = cVar.f48521a;
        }
        if ((i10 & 2) != 0) {
            j10 = cVar.f48522b;
        }
        return cVar.a(map, j10);
    }

    public /* synthetic */ c(Map map, long j10, int i10, kotlin.jvm.internal.l lVar) {
        long duration;
        if ((i10 & 1) != 0) {
            s[] sVarArrValues = s.values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.m.coerceAtLeast(kotlin.collections.o0.mapCapacity(sVarArrValues.length), 16));
            for (s sVar : sVarArrValues) {
                switch (a.f48523a[sVar.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                        duration = DurationKt.toDuration(5, DurationUnit.f78321e);
                        break;
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        duration = DurationKt.toDuration(15, DurationUnit.f78321e);
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                linkedHashMap.put(sVar, Duration.m8696boximpl(duration));
            }
            map = linkedHashMap;
        }
        this(map, (i10 & 2) != 0 ? DurationKt.toDuration(5, DurationUnit.f78321e) : j10, null);
    }
}

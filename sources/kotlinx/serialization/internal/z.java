package kotlinx.serialization.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f79430e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long[] f79431f = new long[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SerialDescriptor f79432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final oc.p f79433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f79434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long[] f79435d;

    private static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public z(@NotNull SerialDescriptor descriptor, @NotNull oc.p readIfAbsent) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(readIfAbsent, "readIfAbsent");
        this.f79432a = descriptor;
        this.f79433b = readIfAbsent;
        int elementsCount = descriptor.getElementsCount();
        if (elementsCount <= 64) {
            this.f79434c = elementsCount != 64 ? (-1) << elementsCount : 0L;
            this.f79435d = f79431f;
        } else {
            this.f79434c = 0L;
            this.f79435d = c(elementsCount);
        }
    }

    private final void a(int i10) {
        int i11 = (i10 >>> 6) - 1;
        long[] jArr = this.f79435d;
        jArr[i11] = jArr[i11] | (1 << (i10 & 63));
    }

    private final int b() {
        int length = this.f79435d.length;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            int i12 = i11 * 64;
            long j10 = this.f79435d[i10];
            while (j10 != -1) {
                int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j10);
                j10 |= 1 << iNumberOfTrailingZeros;
                int i13 = iNumberOfTrailingZeros + i12;
                if (((Boolean) this.f79433b.invoke(this.f79432a, Integer.valueOf(i13))).booleanValue()) {
                    this.f79435d[i10] = j10;
                    return i13;
                }
            }
            this.f79435d[i10] = j10;
            i10 = i11;
        }
        return -1;
    }

    private final long[] c(int i10) {
        long[] jArr = new long[(i10 - 1) >>> 6];
        if ((i10 & 63) != 0) {
            jArr[kotlin.collections.n.getLastIndex(jArr)] = (-1) << i10;
        }
        return jArr;
    }

    public final void mark(int i10) {
        if (i10 < 64) {
            this.f79434c |= 1 << i10;
        } else {
            a(i10);
        }
    }

    public final int nextUnmarkedIndex() {
        int iNumberOfTrailingZeros;
        int elementsCount = this.f79432a.getElementsCount();
        do {
            long j10 = this.f79434c;
            if (j10 == -1) {
                if (elementsCount > 64) {
                    return b();
                }
                return -1;
            }
            iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j10);
            this.f79434c |= 1 << iNumberOfTrailingZeros;
        } while (!((Boolean) this.f79433b.invoke(this.f79432a, Integer.valueOf(iNumberOfTrailingZeros))).booleanValue());
        return iNumberOfTrailingZeros;
    }
}

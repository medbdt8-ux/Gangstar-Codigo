package ld;

import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f79857c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f79858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f79859b = new int[10];

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public final void clear() {
        this.f79858a = 0;
        n.fill$default(this.f79859b, 0, 0, 0, 6, (Object) null);
    }

    public final int get(int i10) {
        return this.f79859b[i10];
    }

    public final boolean getEnablePush(boolean z10) {
        return (this.f79858a & 4) != 0 ? this.f79859b[2] == 1 : z10;
    }

    public final int getHeaderTableSize() {
        if ((this.f79858a & 2) != 0) {
            return this.f79859b[1];
        }
        return -1;
    }

    public final int getInitialWindowSize() {
        if ((this.f79858a & 128) != 0) {
            return this.f79859b[7];
        }
        return 65535;
    }

    public final int getMaxConcurrentStreams() {
        if ((this.f79858a & 16) != 0) {
            return this.f79859b[4];
        }
        return Integer.MAX_VALUE;
    }

    public final int getMaxFrameSize(int i10) {
        return (this.f79858a & 32) != 0 ? this.f79859b[5] : i10;
    }

    public final int getMaxHeaderListSize(int i10) {
        return (this.f79858a & 64) != 0 ? this.f79859b[6] : i10;
    }

    public final boolean isSet(int i10) {
        return ((1 << i10) & this.f79858a) != 0;
    }

    public final void merge(@NotNull g other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int i10 = 0;
        while (i10 < 10) {
            int i11 = i10 + 1;
            if (other.isSet(i10)) {
                set(i10, other.get(i10));
            }
            i10 = i11;
        }
    }

    @NotNull
    public final g set(int i10, int i11) {
        if (i10 >= 0) {
            int[] iArr = this.f79859b;
            if (i10 < iArr.length) {
                this.f79858a = (1 << i10) | this.f79858a;
                iArr[i10] = i11;
            }
        }
        return this;
    }

    public final int size() {
        return Integer.bitCount(this.f79858a);
    }
}

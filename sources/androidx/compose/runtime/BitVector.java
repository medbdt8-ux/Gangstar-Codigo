package androidx.compose.runtime;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class BitVector {
    public static final int $stable = 8;
    private long first;

    @Nullable
    private long[] others;
    private long second;

    public final boolean get(int i10) {
        int i11;
        if (i10 < 0 || i10 >= getSize()) {
            throw new IllegalStateException(("Index " + i10 + " out of bound").toString());
        }
        if (i10 < 64) {
            return ((1 << i10) & this.first) != 0;
        }
        if (i10 < 128) {
            return ((1 << (i10 - 64)) & this.second) != 0;
        }
        long[] jArr = this.others;
        if (jArr != null && (i10 / 64) - 2 < jArr.length) {
            return ((1 << (i10 % 64)) & jArr[i11]) != 0;
        }
        return false;
    }

    public final int getSize() {
        long[] jArr = this.others;
        if (jArr != null) {
            return (jArr.length + 2) * 64;
        }
        return 128;
    }

    public final int nextClear(int i10) {
        int size = getSize();
        while (i10 < size) {
            if (!get(i10)) {
                return i10;
            }
            i10++;
        }
        return Integer.MAX_VALUE;
    }

    public final int nextSet(int i10) {
        int size = getSize();
        while (i10 < size) {
            if (get(i10)) {
                return i10;
            }
            i10++;
        }
        return Integer.MAX_VALUE;
    }

    public final void set(int i10, boolean z10) {
        if (i10 < 64) {
            long j10 = 1 << i10;
            this.first = z10 ? this.first | j10 : this.first & (~j10);
            return;
        }
        if (i10 < 128) {
            long j11 = 1 << (i10 - 64);
            this.second = z10 ? this.second | j11 : this.second & (~j11);
            return;
        }
        int i11 = i10 / 64;
        int i12 = i11 - 2;
        long j12 = 1 << (i10 % 64);
        long[] jArrCopyOf = this.others;
        if (jArrCopyOf == null) {
            jArrCopyOf = new long[i11 - 1];
            this.others = jArrCopyOf;
        }
        if (i12 >= jArrCopyOf.length) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i11 - 1);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            this.others = jArrCopyOf;
        }
        long j13 = jArrCopyOf[i12];
        jArrCopyOf[i12] = z10 ? j12 | j13 : (~j12) & j13;
    }

    public final void setRange(int i10, int i11) {
        while (i10 < i11) {
            set(i10, true);
            i10++;
        }
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("BitVector [");
        int size = getSize();
        boolean z10 = true;
        for (int i10 = 0; i10 < size; i10++) {
            if (get(i10)) {
                if (!z10) {
                    sb2.append(", ");
                }
                sb2.append(i10);
                z10 = false;
            }
        }
        sb2.append(']');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}

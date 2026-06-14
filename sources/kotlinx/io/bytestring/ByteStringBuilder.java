package kotlinx.io.bytestring;

import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ByteStringBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f79199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f79200b;

    public ByteStringBuilder() {
        this(0, 1, null);
    }

    private final void a(int i10) {
        byte[] bArr = this.f79199a;
        if (bArr.length >= i10) {
            return;
        }
        byte[] bArr2 = new byte[Math.max(bArr.length == 0 ? 16 : (int) (((double) bArr.length) * 1.5d), i10)];
        n.copyInto$default(this.f79199a, bArr2, 0, 0, 0, 14, (Object) null);
        this.f79199a = bArr2;
    }

    public static /* synthetic */ void append$default(ByteStringBuilder byteStringBuilder, byte[] bArr, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length;
        }
        byteStringBuilder.append(bArr, i10, i11);
    }

    public final void append(byte b10) {
        a(getSize() + 1);
        byte[] bArr = this.f79199a;
        int i10 = this.f79200b;
        this.f79200b = i10 + 1;
        bArr[i10] = b10;
    }

    public final int getCapacity() {
        return this.f79199a.length;
    }

    public final int getSize() {
        return this.f79200b;
    }

    @NotNull
    public final ByteString toByteString() {
        return getSize() == 0 ? ByteStringKt.ByteString() : this.f79199a.length == getSize() ? ByteString.f79194c.wrap$kotlinx_io_bytestring(this.f79199a) : new ByteString(this.f79199a, 0, getSize());
    }

    public ByteStringBuilder(int i10) {
        this.f79199a = new byte[i10];
    }

    public final void append(@NotNull byte[] array, int i10, int i11) {
        Intrinsics.checkNotNullParameter(array, "array");
        if (i10 <= i11) {
            if (i10 < 0 || i11 > array.length) {
                throw new IndexOutOfBoundsException("startIndex (" + i10 + ") and endIndex (" + i11 + ") represents an interval out of array's bounds [0.." + array.length + ").");
            }
            a((this.f79200b + i11) - i10);
            n.copyInto(array, this.f79199a, this.f79200b, i10, i11);
            this.f79200b += i11 - i10;
            return;
        }
        throw new IllegalArgumentException(("startIndex (" + i10 + ") > endIndex (" + i11 + ')').toString());
    }

    public /* synthetic */ ByteStringBuilder(int i10, int i11, l lVar) {
        this((i11 & 1) != 0 ? 0 : i10);
    }
}

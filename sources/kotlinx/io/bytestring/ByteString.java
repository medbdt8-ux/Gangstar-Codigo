package kotlinx.io.bytestring;

import java.util.Arrays;
import kotlin.UByte;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ByteString implements Comparable<ByteString> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f79194c = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ByteString f79195e = new ByteString(new byte[0], null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final char[] f79196f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f79197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f79198b;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final ByteString getEMPTY$kotlinx_io_bytestring() {
            return ByteString.f79195e;
        }

        @NotNull
        public final ByteString wrap$kotlinx_io_bytestring(@NotNull byte[] byteArray) {
            Intrinsics.checkNotNullParameter(byteArray, "byteArray");
            l lVar = null;
            return new ByteString(byteArray, lVar, lVar);
        }

        private a() {
        }
    }

    static {
        char[] charArray = "0123456789abcdef".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        f79196f = charArray;
    }

    public /* synthetic */ ByteString(byte[] bArr, Object obj, l lVar) {
        this(bArr, obj);
    }

    public static /* synthetic */ void copyInto$default(ByteString byteString, byte[] bArr, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = byteString.getSize();
        }
        byteString.copyInto(bArr, i10, i11, i12);
    }

    public static /* synthetic */ ByteString substring$default(ByteString byteString, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = byteString.getSize();
        }
        return byteString.substring(i10, i11);
    }

    public static /* synthetic */ byte[] toByteArray$default(ByteString byteString, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = byteString.getSize();
        }
        return byteString.toByteArray(i10, i11);
    }

    public final void copyInto(@NotNull byte[] destination, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (i11 <= i12) {
            n.copyInto(this.f79197a, destination, i10, i11, i12);
            return;
        }
        throw new IllegalArgumentException(("startIndex (" + i11 + ") > endIndex (" + i12 + ')').toString());
    }

    public boolean equals(@Nullable Object obj) {
        int i10;
        if (this == obj) {
            return true;
        }
        if (obj == null || ByteString.class != obj.getClass()) {
            return false;
        }
        ByteString byteString = (ByteString) obj;
        byte[] bArr = byteString.f79197a;
        int length = bArr.length;
        byte[] bArr2 = this.f79197a;
        if (length != bArr2.length) {
            return false;
        }
        int i11 = byteString.f79198b;
        if (i11 == 0 || (i10 = this.f79198b) == 0 || i11 == i10) {
            return Arrays.equals(bArr2, bArr);
        }
        return false;
    }

    public final byte get(int i10) {
        if (i10 >= 0 && i10 < getSize()) {
            return this.f79197a[i10];
        }
        throw new IndexOutOfBoundsException("index (" + i10 + ") is out of byte string bounds: [0.." + getSize() + ')');
    }

    @NotNull
    public final byte[] getBackingArrayReference() {
        return this.f79197a;
    }

    public final int getSize() {
        return this.f79197a.length;
    }

    public int hashCode() {
        int i10 = this.f79198b;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = Arrays.hashCode(this.f79197a);
        this.f79198b = iHashCode;
        return iHashCode;
    }

    @NotNull
    public final ByteString substring(int i10, int i11) {
        return i10 == i11 ? f79195e : new ByteString(this.f79197a, i10, i11);
    }

    @NotNull
    public final byte[] toByteArray(int i10, int i11) {
        if (i10 <= i11) {
            return n.copyOfRange(this.f79197a, i10, i11);
        }
        throw new IllegalArgumentException(("startIndex (" + i10 + ") > endIndex (" + i11 + ')').toString());
    }

    @NotNull
    public String toString() {
        if (ByteStringKt.isEmpty(this)) {
            return "ByteString(size=0)";
        }
        String strValueOf = String.valueOf(getSize());
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 22 + (getSize() * 2));
        sb2.append("ByteString(size=");
        sb2.append(strValueOf);
        sb2.append(" hex=");
        byte[] bArr = this.f79197a;
        int size = getSize();
        for (int i10 = 0; i10 < size; i10++) {
            byte b10 = bArr[i10];
            char[] cArr = f79196f;
            sb2.append(cArr[(b10 >>> 4) & 15]);
            sb2.append(cArr[b10 & 15]);
        }
        sb2.append(')');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private ByteString(byte[] bArr, Object obj) {
        this.f79197a = bArr;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull ByteString other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other == this) {
            return 0;
        }
        byte[] bArr = this.f79197a;
        byte[] bArr2 = other.f79197a;
        int iMin = Math.min(getSize(), other.getSize());
        for (int i10 = 0; i10 < iMin; i10++) {
            int iCompare = Intrinsics.compare(UByte.m8241constructorimpl(bArr[i10]) & 255, UByte.m8241constructorimpl(bArr2[i10]) & 255);
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return Intrinsics.compare(getSize(), other.getSize());
    }

    public /* synthetic */ ByteString(byte[] bArr, int i10, int i11, int i12, l lVar) {
        this(bArr, (i12 & 2) != 0 ? 0 : i10, (i12 & 4) != 0 ? bArr.length : i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ByteString(@NotNull byte[] data, int i10, int i11) {
        this(n.copyOfRange(data, i10, i11), null);
        Intrinsics.checkNotNullParameter(data, "data");
    }
}

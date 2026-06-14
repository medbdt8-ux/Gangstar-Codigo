package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class UCollectionsKt___UCollectionsKt {
    public static final int sumOfUByte(@NotNull Iterable<UByte> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Iterator<UByte> it = iterable.iterator();
        int iM8266constructorimpl = 0;
        while (it.hasNext()) {
            iM8266constructorimpl = UInt.m8266constructorimpl(iM8266constructorimpl + UInt.m8266constructorimpl(it.next().m8246unboximpl() & 255));
        }
        return iM8266constructorimpl;
    }

    public static final int sumOfUInt(@NotNull Iterable<UInt> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Iterator<UInt> it = iterable.iterator();
        int iM8266constructorimpl = 0;
        while (it.hasNext()) {
            iM8266constructorimpl = UInt.m8266constructorimpl(iM8266constructorimpl + it.next().m8271unboximpl());
        }
        return iM8266constructorimpl;
    }

    public static final long sumOfULong(@NotNull Iterable<ULong> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Iterator<ULong> it = iterable.iterator();
        long jM8291constructorimpl = 0;
        while (it.hasNext()) {
            jM8291constructorimpl = ULong.m8291constructorimpl(jM8291constructorimpl + it.next().m8296unboximpl());
        }
        return jM8291constructorimpl;
    }

    public static final int sumOfUShort(@NotNull Iterable<UShort> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Iterator<UShort> it = iterable.iterator();
        int iM8266constructorimpl = 0;
        while (it.hasNext()) {
            iM8266constructorimpl = UInt.m8266constructorimpl(iM8266constructorimpl + UInt.m8266constructorimpl(it.next().m8321unboximpl() & 65535));
        }
        return iM8266constructorimpl;
    }

    @NotNull
    public static final byte[] toUByteArray(@NotNull Collection<UByte> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        byte[] bArrM8248constructorimpl = UByteArray.m8248constructorimpl(collection.size());
        Iterator<UByte> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            UByteArray.m8259setVurrAj0(bArrM8248constructorimpl, i10, it.next().m8246unboximpl());
            i10++;
        }
        return bArrM8248constructorimpl;
    }

    @NotNull
    public static final int[] toUIntArray(@NotNull Collection<UInt> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        int[] iArrM8273constructorimpl = UIntArray.m8273constructorimpl(collection.size());
        Iterator<UInt> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            UIntArray.m8284setVXSXFK8(iArrM8273constructorimpl, i10, it.next().m8271unboximpl());
            i10++;
        }
        return iArrM8273constructorimpl;
    }

    @NotNull
    public static final long[] toULongArray(@NotNull Collection<ULong> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        long[] jArrM8298constructorimpl = ULongArray.m8298constructorimpl(collection.size());
        Iterator<ULong> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            ULongArray.m8309setk8EXiF4(jArrM8298constructorimpl, i10, it.next().m8296unboximpl());
            i10++;
        }
        return jArrM8298constructorimpl;
    }

    @NotNull
    public static final short[] toUShortArray(@NotNull Collection<UShort> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        short[] sArrM8323constructorimpl = UShortArray.m8323constructorimpl(collection.size());
        Iterator<UShort> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            UShortArray.m8334set01HTLdE(sArrM8323constructorimpl, i10, it.next().m8321unboximpl());
            i10++;
        }
        return sArrM8323constructorimpl;
    }
}

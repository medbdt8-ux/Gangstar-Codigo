package kotlin.sequences;

import java.util.Iterator;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class USequencesKt___USequencesKt {
    public static final int sumOfUByte(@NotNull f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        int iM8266constructorimpl = 0;
        while (it.hasNext()) {
            iM8266constructorimpl = UInt.m8266constructorimpl(iM8266constructorimpl + UInt.m8266constructorimpl(((UByte) it.next()).m8246unboximpl() & 255));
        }
        return iM8266constructorimpl;
    }

    public static final int sumOfUInt(@NotNull f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        int iM8266constructorimpl = 0;
        while (it.hasNext()) {
            iM8266constructorimpl = UInt.m8266constructorimpl(iM8266constructorimpl + ((UInt) it.next()).m8271unboximpl());
        }
        return iM8266constructorimpl;
    }

    public static final long sumOfULong(@NotNull f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        long jM8291constructorimpl = 0;
        while (it.hasNext()) {
            jM8291constructorimpl = ULong.m8291constructorimpl(jM8291constructorimpl + ((ULong) it.next()).m8296unboximpl());
        }
        return jM8291constructorimpl;
    }

    public static final int sumOfUShort(@NotNull f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Iterator<Object> it = fVar.iterator();
        int iM8266constructorimpl = 0;
        while (it.hasNext()) {
            iM8266constructorimpl = UInt.m8266constructorimpl(iM8266constructorimpl + UInt.m8266constructorimpl(((UShort) it.next()).m8321unboximpl() & 65535));
        }
        return iM8266constructorimpl;
    }
}

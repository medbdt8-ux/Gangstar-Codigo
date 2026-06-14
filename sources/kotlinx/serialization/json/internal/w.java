package kotlinx.serialization.json.internal;

import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class w extends o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f79629c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(@NotNull a0 writer, boolean z10) {
        super(writer);
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.f79629c = z10;
    }

    @Override // kotlinx.serialization.json.internal.o
    public void print(int i10) {
        boolean z10 = this.f79629c;
        int iM8266constructorimpl = UInt.m8266constructorimpl(i10);
        if (z10) {
            printQuoted(Long.toString(((long) iM8266constructorimpl) & 4294967295L, 10));
        } else {
            print(Long.toString(((long) iM8266constructorimpl) & 4294967295L, 10));
        }
    }

    @Override // kotlinx.serialization.json.internal.o
    public void print(long j10) {
        boolean z10 = this.f79629c;
        long jM8291constructorimpl = ULong.m8291constructorimpl(j10);
        if (z10) {
            printQuoted(u.a(jM8291constructorimpl, 10));
        } else {
            print(v.a(jM8291constructorimpl, 10));
        }
    }

    @Override // kotlinx.serialization.json.internal.o
    public void print(byte b10) {
        boolean z10 = this.f79629c;
        String strM8245toStringimpl = UByte.m8245toStringimpl(UByte.m8241constructorimpl(b10));
        if (z10) {
            printQuoted(strM8245toStringimpl);
        } else {
            print(strM8245toStringimpl);
        }
    }

    @Override // kotlinx.serialization.json.internal.o
    public void print(short s10) {
        boolean z10 = this.f79629c;
        String strM8320toStringimpl = UShort.m8320toStringimpl(UShort.m8316constructorimpl(s10));
        if (z10) {
            printQuoted(strM8320toStringimpl);
        } else {
            print(strM8320toStringimpl);
        }
    }
}

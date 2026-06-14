package kotlin.coroutines.jvm.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class Boxing {
    @NotNull
    public static final Boolean boxBoolean(boolean z10) {
        return Boolean.valueOf(z10);
    }

    @NotNull
    public static final Byte boxByte(byte b10) {
        return Byte.valueOf(b10);
    }

    @NotNull
    public static final Character boxChar(char c10) {
        return new Character(c10);
    }

    @NotNull
    public static final Double boxDouble(double d10) {
        return new Double(d10);
    }

    @NotNull
    public static final Float boxFloat(float f10) {
        return new Float(f10);
    }

    @NotNull
    public static final Integer boxInt(int i10) {
        return new Integer(i10);
    }

    @NotNull
    public static final Long boxLong(long j10) {
        return new Long(j10);
    }

    @NotNull
    public static final Short boxShort(short s10) {
        return new Short(s10);
    }
}

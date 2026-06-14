package io.ktor.util.date;

import io.ktor.util.date.GMTDate;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.d;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.y0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.n;
import kotlinx.serialization.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@n
public final class GMTDate implements Comparable<GMTDate> {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final f[] f69857k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final GMTDate f69858l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f69859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f69860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f69861c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final WeekDay f69862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f69863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f69864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Month f69865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f69866i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f69867j;

    public /* synthetic */ class a implements GeneratedSerializer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f69868a;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            f69868a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("io.ktor.util.date.GMTDate", aVar, 9);
            pluginGeneratedSerialDescriptor.addElement("seconds", false);
            pluginGeneratedSerialDescriptor.addElement("minutes", false);
            pluginGeneratedSerialDescriptor.addElement("hours", false);
            pluginGeneratedSerialDescriptor.addElement("dayOfWeek", false);
            pluginGeneratedSerialDescriptor.addElement("dayOfMonth", false);
            pluginGeneratedSerialDescriptor.addElement("dayOfYear", false);
            pluginGeneratedSerialDescriptor.addElement("month", false);
            pluginGeneratedSerialDescriptor.addElement("year", false);
            pluginGeneratedSerialDescriptor.addElement("timestamp", false);
            descriptor = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer[] childSerializers() {
            f[] fVarArr = GMTDate.f69857k;
            o0 o0Var = o0.f79366a;
            return new KSerializer[]{o0Var, o0Var, o0Var, fVarArr[3].getValue(), o0Var, o0Var, fVarArr[6].getValue(), o0Var, y0.f79425a};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        public final GMTDate deserialize(@NotNull Decoder decoder) {
            int i10;
            Month month;
            WeekDay weekDay;
            int iDecodeIntElement;
            int i11;
            int i12;
            int i13;
            int i14;
            int i15;
            long jDecodeLongElement;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
            f[] fVarArr = GMTDate.f69857k;
            int i16 = 7;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                int iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 0);
                int iDecodeIntElement3 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 1);
                int iDecodeIntElement4 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 2);
                WeekDay weekDay2 = (WeekDay) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, (d) fVarArr[3].getValue(), null);
                int iDecodeIntElement5 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 4);
                int iDecodeIntElement6 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 5);
                month = (Month) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, (d) fVarArr[6].getValue(), null);
                i10 = iDecodeIntElement2;
                iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 7);
                i11 = iDecodeIntElement6;
                i12 = 511;
                i13 = iDecodeIntElement5;
                i14 = iDecodeIntElement4;
                weekDay = weekDay2;
                i15 = iDecodeIntElement3;
                jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 8);
            } else {
                boolean z10 = true;
                int iDecodeIntElement7 = 0;
                int iDecodeIntElement8 = 0;
                int iDecodeIntElement9 = 0;
                int iDecodeIntElement10 = 0;
                Month month2 = null;
                long jDecodeLongElement2 = 0;
                int iDecodeIntElement11 = 0;
                int i17 = 0;
                WeekDay weekDay3 = null;
                int iDecodeIntElement12 = 0;
                while (z10) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    switch (iDecodeElementIndex) {
                        case -1:
                            z10 = false;
                            i16 = 7;
                            break;
                        case 0:
                            i17 |= 1;
                            iDecodeIntElement7 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 0);
                            i16 = 7;
                            break;
                        case 1:
                            iDecodeIntElement10 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 1);
                            i17 |= 2;
                            i16 = 7;
                            break;
                        case 2:
                            iDecodeIntElement9 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 2);
                            i17 |= 4;
                            break;
                        case 3:
                            weekDay3 = (WeekDay) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, (d) fVarArr[3].getValue(), weekDay3);
                            i17 |= 8;
                            break;
                        case 4:
                            iDecodeIntElement8 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 4);
                            i17 |= 16;
                            break;
                        case 5:
                            iDecodeIntElement11 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 5);
                            i17 |= 32;
                            break;
                        case 6:
                            month2 = (Month) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, (d) fVarArr[6].getValue(), month2);
                            i17 |= 64;
                            break;
                        case 7:
                            iDecodeIntElement12 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, i16);
                            i17 |= 128;
                            break;
                        case 8:
                            jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 8);
                            i17 |= 256;
                            break;
                        default:
                            throw new UnknownFieldException(iDecodeElementIndex);
                    }
                }
                i10 = iDecodeIntElement7;
                month = month2;
                weekDay = weekDay3;
                iDecodeIntElement = iDecodeIntElement12;
                i11 = iDecodeIntElement11;
                i12 = i17;
                i13 = iDecodeIntElement8;
                i14 = iDecodeIntElement9;
                i15 = iDecodeIntElement10;
                jDecodeLongElement = jDecodeLongElement2;
            }
            compositeDecoderBeginStructure.endStructure(serialDescriptor);
            return new GMTDate(i12, i10, i15, i14, weekDay, i13, i11, month, iDecodeIntElement, jDecodeLongElement, null);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        public final void serialize(@NotNull Encoder encoder, @NotNull GMTDate value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
            GMTDate.write$Self$ktor_utils(value, compositeEncoderBeginStructure, serialDescriptor);
            compositeEncoderBeginStructure.endStructure(serialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public /* bridge */ /* synthetic */ KSerializer[] typeParametersSerializers() {
            return super.typeParametersSerializers();
        }
    }

    public static final class b {
        public /* synthetic */ b(l lVar) {
            this();
        }

        @NotNull
        public final GMTDate getSTART() {
            return GMTDate.f69858l;
        }

        @NotNull
        public final KSerializer serializer() {
            return a.f69868a;
        }

        private b() {
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.f77505b;
        f69857k = new f[]{null, null, null, g.lazy(lazyThreadSafetyMode, new oc.a() { // from class: ta.a
            @Override // oc.a
            public final Object invoke() {
                return GMTDate.c();
            }
        }), null, null, g.lazy(lazyThreadSafetyMode, new oc.a() { // from class: ta.b
            @Override // oc.a
            public final Object invoke() {
                return GMTDate.d();
            }
        }), null, null};
        f69858l = DateJvmKt.GMTDate(0L);
    }

    public /* synthetic */ GMTDate(int i10, int i11, int i12, int i13, WeekDay weekDay, int i14, int i15, Month month, int i16, long j10, z1 z1Var) {
        if (511 != (i10 & 511)) {
            PluginExceptionsKt.throwMissingFieldException(i10, 511, a.f69868a.getDescriptor());
        }
        this.f69859a = i11;
        this.f69860b = i12;
        this.f69861c = i13;
        this.f69862e = weekDay;
        this.f69863f = i14;
        this.f69864g = i15;
        this.f69865h = month;
        this.f69866i = i16;
        this.f69867j = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer c() {
        return EnumsKt.createSimpleEnumSerializer("io.ktor.util.date.WeekDay", WeekDay.values());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer d() {
        return EnumsKt.createSimpleEnumSerializer("io.ktor.util.date.Month", Month.values());
    }

    public static final /* synthetic */ void write$Self$ktor_utils(GMTDate gMTDate, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        f[] fVarArr = f69857k;
        compositeEncoder.encodeIntElement(serialDescriptor, 0, gMTDate.f69859a);
        compositeEncoder.encodeIntElement(serialDescriptor, 1, gMTDate.f69860b);
        compositeEncoder.encodeIntElement(serialDescriptor, 2, gMTDate.f69861c);
        compositeEncoder.encodeSerializableElement(serialDescriptor, 3, (o) fVarArr[3].getValue(), gMTDate.f69862e);
        compositeEncoder.encodeIntElement(serialDescriptor, 4, gMTDate.f69863f);
        compositeEncoder.encodeIntElement(serialDescriptor, 5, gMTDate.f69864g);
        compositeEncoder.encodeSerializableElement(serialDescriptor, 6, (o) fVarArr[6].getValue(), gMTDate.f69865h);
        compositeEncoder.encodeIntElement(serialDescriptor, 7, gMTDate.f69866i);
        compositeEncoder.encodeLongElement(serialDescriptor, 8, gMTDate.f69867j);
    }

    public final int component1() {
        return this.f69859a;
    }

    public final int component2() {
        return this.f69860b;
    }

    public final int component3() {
        return this.f69861c;
    }

    @NotNull
    public final WeekDay component4() {
        return this.f69862e;
    }

    public final int component5() {
        return this.f69863f;
    }

    public final int component6() {
        return this.f69864g;
    }

    @NotNull
    public final Month component7() {
        return this.f69865h;
    }

    public final int component8() {
        return this.f69866i;
    }

    public final long component9() {
        return this.f69867j;
    }

    @NotNull
    public final GMTDate copy(int i10, int i11, int i12, @NotNull WeekDay dayOfWeek, int i13, int i14, @NotNull Month month, int i15, long j10) {
        Intrinsics.checkNotNullParameter(dayOfWeek, "dayOfWeek");
        Intrinsics.checkNotNullParameter(month, "month");
        return new GMTDate(i10, i11, i12, dayOfWeek, i13, i14, month, i15, j10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GMTDate)) {
            return false;
        }
        GMTDate gMTDate = (GMTDate) obj;
        return this.f69859a == gMTDate.f69859a && this.f69860b == gMTDate.f69860b && this.f69861c == gMTDate.f69861c && this.f69862e == gMTDate.f69862e && this.f69863f == gMTDate.f69863f && this.f69864g == gMTDate.f69864g && this.f69865h == gMTDate.f69865h && this.f69866i == gMTDate.f69866i && this.f69867j == gMTDate.f69867j;
    }

    public final int getDayOfMonth() {
        return this.f69863f;
    }

    @NotNull
    public final WeekDay getDayOfWeek() {
        return this.f69862e;
    }

    public final int getDayOfYear() {
        return this.f69864g;
    }

    public final int getHours() {
        return this.f69861c;
    }

    public final int getMinutes() {
        return this.f69860b;
    }

    @NotNull
    public final Month getMonth() {
        return this.f69865h;
    }

    public final int getSeconds() {
        return this.f69859a;
    }

    public final long getTimestamp() {
        return this.f69867j;
    }

    public final int getYear() {
        return this.f69866i;
    }

    public int hashCode() {
        return (((((((((((((((Integer.hashCode(this.f69859a) * 31) + Integer.hashCode(this.f69860b)) * 31) + Integer.hashCode(this.f69861c)) * 31) + this.f69862e.hashCode()) * 31) + Integer.hashCode(this.f69863f)) * 31) + Integer.hashCode(this.f69864g)) * 31) + this.f69865h.hashCode()) * 31) + Integer.hashCode(this.f69866i)) * 31) + Long.hashCode(this.f69867j);
    }

    @NotNull
    public String toString() {
        return "GMTDate(seconds=" + this.f69859a + ", minutes=" + this.f69860b + ", hours=" + this.f69861c + ", dayOfWeek=" + this.f69862e + ", dayOfMonth=" + this.f69863f + ", dayOfYear=" + this.f69864g + ", month=" + this.f69865h + ", year=" + this.f69866i + ", timestamp=" + this.f69867j + ')';
    }

    public GMTDate(int i10, int i11, int i12, @NotNull WeekDay dayOfWeek, int i13, int i14, @NotNull Month month, int i15, long j10) {
        Intrinsics.checkNotNullParameter(dayOfWeek, "dayOfWeek");
        Intrinsics.checkNotNullParameter(month, "month");
        this.f69859a = i10;
        this.f69860b = i11;
        this.f69861c = i12;
        this.f69862e = dayOfWeek;
        this.f69863f = i13;
        this.f69864g = i14;
        this.f69865h = month;
        this.f69866i = i15;
        this.f69867j = j10;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull GMTDate other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return Intrinsics.compare(this.f69867j, other.f69867j);
    }

    @NotNull
    public final GMTDate copy() {
        return DateJvmKt.GMTDate$default(null, 1, null);
    }
}

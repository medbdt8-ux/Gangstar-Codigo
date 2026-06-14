package io.ktor.http;

import io.ktor.http.Cookie;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.JvmSerializable_jvmKt;
import java.io.Serializable;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.d2;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.s0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.n;
import kotlinx.serialization.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@n
public final class Cookie implements Serializable {

    @NotNull
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f[] f69327a;

    @Nullable
    private final String domain;

    @NotNull
    private final CookieEncoding encoding;

    @Nullable
    private final GMTDate expires;

    @NotNull
    private final Map<String, String> extensions;
    private final boolean httpOnly;

    @Nullable
    private final Integer maxAge;

    @NotNull
    private final String name;

    @Nullable
    private final String path;
    private final boolean secure;

    @NotNull
    private final String value;

    public /* synthetic */ class a implements GeneratedSerializer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f69328a;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            f69328a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("io.ktor.http.Cookie", aVar, 10);
            pluginGeneratedSerialDescriptor.addElement("name", false);
            pluginGeneratedSerialDescriptor.addElement("value", false);
            pluginGeneratedSerialDescriptor.addElement("encoding", true);
            pluginGeneratedSerialDescriptor.addElement("maxAge", true);
            pluginGeneratedSerialDescriptor.addElement("expires", true);
            pluginGeneratedSerialDescriptor.addElement("domain", true);
            pluginGeneratedSerialDescriptor.addElement("path", true);
            pluginGeneratedSerialDescriptor.addElement("secure", true);
            pluginGeneratedSerialDescriptor.addElement("httpOnly", true);
            pluginGeneratedSerialDescriptor.addElement("extensions", true);
            descriptor = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public final KSerializer[] childSerializers() {
            f[] fVarArr = Cookie.f69327a;
            d2 d2Var = d2.f79301a;
            kotlinx.serialization.internal.f fVar = kotlinx.serialization.internal.f.f79309a;
            return new KSerializer[]{d2Var, d2Var, fVarArr[2].getValue(), BuiltinSerializersKt.getNullable(o0.f79366a), BuiltinSerializersKt.getNullable(GMTDate.a.f69868a), BuiltinSerializersKt.getNullable(d2Var), BuiltinSerializersKt.getNullable(d2Var), fVar, fVar, fVarArr[9].getValue()};
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.d
        @NotNull
        public final Cookie deserialize(@NotNull Decoder decoder) {
            boolean z10;
            Map map;
            String str;
            String str2;
            GMTDate gMTDate;
            Integer num;
            CookieEncoding cookieEncoding;
            boolean z11;
            int i10;
            String str3;
            String str4;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
            f[] fVarArr = Cookie.f69327a;
            int i11 = 7;
            if (compositeDecoderBeginStructure.decodeSequentially()) {
                String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
                CookieEncoding cookieEncoding2 = (CookieEncoding) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, (kotlinx.serialization.d) fVarArr[2].getValue(), null);
                Integer num2 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, o0.f79366a, null);
                GMTDate gMTDate2 = (GMTDate) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, GMTDate.a.f69868a, null);
                d2 d2Var = d2.f79301a;
                String str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, d2Var, null);
                String str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, d2Var, null);
                boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
                boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 8);
                map = (Map) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 9, (kotlinx.serialization.d) fVarArr[9].getValue(), null);
                str3 = strDecodeStringElement;
                z10 = zDecodeBooleanElement;
                str2 = str6;
                str = str5;
                num = num2;
                z11 = zDecodeBooleanElement2;
                gMTDate = gMTDate2;
                i10 = 1023;
                cookieEncoding = cookieEncoding2;
                str4 = strDecodeStringElement2;
            } else {
                boolean z12 = true;
                boolean zDecodeBooleanElement3 = false;
                int i12 = 0;
                Map map2 = null;
                String str7 = null;
                String str8 = null;
                GMTDate gMTDate3 = null;
                Integer num3 = null;
                String strDecodeStringElement3 = null;
                String strDecodeStringElement4 = null;
                CookieEncoding cookieEncoding3 = null;
                boolean zDecodeBooleanElement4 = false;
                while (z12) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    switch (iDecodeElementIndex) {
                        case -1:
                            z12 = false;
                            i11 = 7;
                            break;
                        case 0:
                            strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                            i12 |= 1;
                            i11 = 7;
                            break;
                        case 1:
                            strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
                            i12 |= 2;
                            i11 = 7;
                            break;
                        case 2:
                            cookieEncoding3 = (CookieEncoding) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, (kotlinx.serialization.d) fVarArr[2].getValue(), cookieEncoding3);
                            i12 |= 4;
                            i11 = 7;
                            break;
                        case 3:
                            num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, o0.f79366a, num3);
                            i12 |= 8;
                            i11 = 7;
                            break;
                        case 4:
                            gMTDate3 = (GMTDate) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, GMTDate.a.f69868a, gMTDate3);
                            i12 |= 16;
                            i11 = 7;
                            break;
                        case 5:
                            str7 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, d2.f79301a, str7);
                            i12 |= 32;
                            i11 = 7;
                            break;
                        case 6:
                            str8 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, d2.f79301a, str8);
                            i12 |= 64;
                            i11 = 7;
                            break;
                        case 7:
                            zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, i11);
                            i12 |= 128;
                            break;
                        case 8:
                            zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 8);
                            i12 |= 256;
                            break;
                        case 9:
                            map2 = (Map) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 9, (kotlinx.serialization.d) fVarArr[9].getValue(), map2);
                            i12 |= 512;
                            break;
                        default:
                            throw new UnknownFieldException(iDecodeElementIndex);
                    }
                }
                z10 = zDecodeBooleanElement3;
                map = map2;
                str = str7;
                str2 = str8;
                gMTDate = gMTDate3;
                num = num3;
                cookieEncoding = cookieEncoding3;
                z11 = zDecodeBooleanElement4;
                i10 = i12;
                str3 = strDecodeStringElement3;
                str4 = strDecodeStringElement4;
            }
            compositeDecoderBeginStructure.endStructure(serialDescriptor);
            return new Cookie(i10, str3, str4, cookieEncoding, num, gMTDate, str, str2, z10, z11, map, (z1) null);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
        @NotNull
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer, kotlinx.serialization.KSerializer, kotlinx.serialization.o
        public final void serialize(@NotNull Encoder encoder, @NotNull Cookie value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
            Cookie.write$Self$ktor_http(value, compositeEncoderBeginStructure, serialDescriptor);
            compositeEncoderBeginStructure.endStructure(serialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        @NotNull
        public /* bridge */ /* synthetic */ KSerializer[] typeParametersSerializers() {
            return super.typeParametersSerializers();
        }
    }

    public static final class b {
        private b() {
        }

        @NotNull
        public final KSerializer serializer() {
            return a.f69328a;
        }

        public /* synthetic */ b(l lVar) {
            this();
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.f77505b;
        f69327a = new f[]{null, null, g.lazy(lazyThreadSafetyMode, new oc.a() { // from class: na.e
            @Override // oc.a
            public final Object invoke() {
                return Cookie.h();
            }
        }), null, null, null, null, null, null, g.lazy(lazyThreadSafetyMode, new oc.a() { // from class: na.f
            @Override // oc.a
            public final Object invoke() {
                return Cookie.i();
            }
        })};
    }

    public /* synthetic */ Cookie(int i10, String str, String str2, CookieEncoding cookieEncoding, Integer num, GMTDate gMTDate, String str3, String str4, boolean z10, boolean z11, Map map, z1 z1Var) {
        if (3 != (i10 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i10, 3, a.f69328a.getDescriptor());
        }
        this.name = str;
        this.value = str2;
        if ((i10 & 4) == 0) {
            this.encoding = CookieEncoding.f69331c;
        } else {
            this.encoding = cookieEncoding;
        }
        if ((i10 & 8) == 0) {
            this.maxAge = null;
        } else {
            this.maxAge = num;
        }
        if ((i10 & 16) == 0) {
            this.expires = null;
        } else {
            this.expires = gMTDate;
        }
        if ((i10 & 32) == 0) {
            this.domain = null;
        } else {
            this.domain = str3;
        }
        if ((i10 & 64) == 0) {
            this.path = null;
        } else {
            this.path = str4;
        }
        if ((i10 & 128) == 0) {
            this.secure = false;
        } else {
            this.secure = z10;
        }
        if ((i10 & 256) == 0) {
            this.httpOnly = false;
        } else {
            this.httpOnly = z11;
        }
        if ((i10 & 512) == 0) {
            this.extensions = kotlin.collections.o0.emptyMap();
        } else {
            this.extensions = map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer h() {
        return EnumsKt.createSimpleEnumSerializer("io.ktor.http.CookieEncoding", CookieEncoding.values());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer i() {
        d2 d2Var = d2.f79301a;
        return new s0(d2Var, BuiltinSerializersKt.getNullable(d2Var));
    }

    public static final /* synthetic */ void write$Self$ktor_http(Cookie cookie, CompositeEncoder compositeEncoder, SerialDescriptor serialDescriptor) {
        f[] fVarArr = f69327a;
        compositeEncoder.encodeStringElement(serialDescriptor, 0, cookie.name);
        compositeEncoder.encodeStringElement(serialDescriptor, 1, cookie.value);
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 2) || cookie.encoding != CookieEncoding.f69331c) {
            compositeEncoder.encodeSerializableElement(serialDescriptor, 2, (o) fVarArr[2].getValue(), cookie.encoding);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 3) || cookie.maxAge != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 3, o0.f79366a, cookie.maxAge);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 4) || cookie.expires != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 4, GMTDate.a.f69868a, cookie.expires);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 5) || cookie.domain != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 5, d2.f79301a, cookie.domain);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 6) || cookie.path != null) {
            compositeEncoder.encodeNullableSerializableElement(serialDescriptor, 6, d2.f79301a, cookie.path);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 7) || cookie.secure) {
            compositeEncoder.encodeBooleanElement(serialDescriptor, 7, cookie.secure);
        }
        if (compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 8) || cookie.httpOnly) {
            compositeEncoder.encodeBooleanElement(serialDescriptor, 8, cookie.httpOnly);
        }
        if (!compositeEncoder.shouldEncodeElementDefault(serialDescriptor, 9) && Intrinsics.areEqual(cookie.extensions, kotlin.collections.o0.emptyMap())) {
            return;
        }
        compositeEncoder.encodeSerializableElement(serialDescriptor, 9, (o) fVarArr[9].getValue(), cookie.extensions);
    }

    private final Object writeReplace() {
        return JvmSerializable_jvmKt.JvmSerializerReplacement(CookieJvmSerializer.f69335a, this);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final Map<String, String> component10() {
        return this.extensions;
    }

    @NotNull
    public final String component2() {
        return this.value;
    }

    @NotNull
    public final CookieEncoding component3() {
        return this.encoding;
    }

    @Nullable
    public final Integer component4() {
        return this.maxAge;
    }

    @Nullable
    public final GMTDate component5() {
        return this.expires;
    }

    @Nullable
    public final String component6() {
        return this.domain;
    }

    @Nullable
    public final String component7() {
        return this.path;
    }

    public final boolean component8() {
        return this.secure;
    }

    public final boolean component9() {
        return this.httpOnly;
    }

    @NotNull
    public final Cookie copy(@NotNull String name, @NotNull String value, @NotNull CookieEncoding encoding, @Nullable Integer num, @Nullable GMTDate gMTDate, @Nullable String str, @Nullable String str2, boolean z10, boolean z11, @NotNull Map<String, String> extensions) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(encoding, "encoding");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        return new Cookie(name, value, encoding, num, gMTDate, str, str2, z10, z11, extensions);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Cookie)) {
            return false;
        }
        Cookie cookie = (Cookie) obj;
        return Intrinsics.areEqual(this.name, cookie.name) && Intrinsics.areEqual(this.value, cookie.value) && this.encoding == cookie.encoding && Intrinsics.areEqual(this.maxAge, cookie.maxAge) && Intrinsics.areEqual(this.expires, cookie.expires) && Intrinsics.areEqual(this.domain, cookie.domain) && Intrinsics.areEqual(this.path, cookie.path) && this.secure == cookie.secure && this.httpOnly == cookie.httpOnly && Intrinsics.areEqual(this.extensions, cookie.extensions);
    }

    @Nullable
    public final String getDomain() {
        return this.domain;
    }

    @NotNull
    public final CookieEncoding getEncoding() {
        return this.encoding;
    }

    @Nullable
    public final GMTDate getExpires() {
        return this.expires;
    }

    @NotNull
    public final Map<String, String> getExtensions() {
        return this.extensions;
    }

    public final boolean getHttpOnly() {
        return this.httpOnly;
    }

    @Nullable
    public final Integer getMaxAgeInt() {
        return this.maxAge;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getPath() {
        return this.path;
    }

    public final boolean getSecure() {
        return this.secure;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = ((((this.name.hashCode() * 31) + this.value.hashCode()) * 31) + this.encoding.hashCode()) * 31;
        Integer num = this.maxAge;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        GMTDate gMTDate = this.expires;
        int iHashCode3 = (iHashCode2 + (gMTDate == null ? 0 : gMTDate.hashCode())) * 31;
        String str = this.domain;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.path;
        return ((((((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.secure)) * 31) + Boolean.hashCode(this.httpOnly)) * 31) + this.extensions.hashCode();
    }

    @NotNull
    public String toString() {
        return "Cookie(name=" + this.name + ", value=" + this.value + ", encoding=" + this.encoding + ", maxAge=" + this.maxAge + ", expires=" + this.expires + ", domain=" + this.domain + ", path=" + this.path + ", secure=" + this.secure + ", httpOnly=" + this.httpOnly + ", extensions=" + this.extensions + ')';
    }

    public Cookie(@NotNull String name, @NotNull String value, @NotNull CookieEncoding encoding, @Nullable Integer num, @Nullable GMTDate gMTDate, @Nullable String str, @Nullable String str2, boolean z10, boolean z11, @NotNull Map<String, String> extensions) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(encoding, "encoding");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        this.name = name;
        this.value = value;
        this.encoding = encoding;
        this.maxAge = num;
        this.expires = gMTDate;
        this.domain = str;
        this.path = str2;
        this.secure = z10;
        this.httpOnly = z11;
        this.extensions = extensions;
    }

    public /* synthetic */ Cookie(String str, String str2, CookieEncoding cookieEncoding, Integer num, GMTDate gMTDate, String str3, String str4, boolean z10, boolean z11, Map map, int i10, l lVar) {
        this(str, str2, (i10 & 4) != 0 ? CookieEncoding.f69331c : cookieEncoding, (i10 & 8) != 0 ? null : num, (i10 & 16) != 0 ? null : gMTDate, (i10 & 32) != 0 ? null : str3, (i10 & 64) != 0 ? null : str4, (i10 & 128) != 0 ? false : z10, (i10 & 256) != 0 ? false : z11, (i10 & 512) != 0 ? kotlin.collections.o0.emptyMap() : map);
    }
}

package kotlinx.serialization.json;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class JsonConfiguration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f79477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f79478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f79479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f79480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f79481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f79482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f79483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f79484h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f79485i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f79486j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f79487k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f79488l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final JsonNamingStrategy f79489m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f79490n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f79491o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f79492p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ClassDiscriminatorMode f79493q;

    public JsonConfiguration() {
        this(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, false, null, 131071, null);
    }

    public static /* synthetic */ void getAllowComments$annotations() {
    }

    public static /* synthetic */ void getAllowTrailingComma$annotations() {
    }

    public static /* synthetic */ void getClassDiscriminatorMode$annotations() {
    }

    public static /* synthetic */ void getDecodeEnumsCaseInsensitive$annotations() {
    }

    public static /* synthetic */ void getNamingStrategy$annotations() {
    }

    public static /* synthetic */ void getPrettyPrintIndent$annotations() {
    }

    public final boolean getAllowComments() {
        return this.f79492p;
    }

    public final boolean getAllowSpecialFloatingPointValues() {
        return this.f79487k;
    }

    public final boolean getAllowStructuredMapKeys() {
        return this.f79480d;
    }

    public final boolean getAllowTrailingComma() {
        return this.f79491o;
    }

    @NotNull
    public final String getClassDiscriminator() {
        return this.f79486j;
    }

    @NotNull
    public final ClassDiscriminatorMode getClassDiscriminatorMode() {
        return this.f79493q;
    }

    public final boolean getCoerceInputValues() {
        return this.f79484h;
    }

    public final boolean getDecodeEnumsCaseInsensitive() {
        return this.f79490n;
    }

    public final boolean getEncodeDefaults() {
        return this.f79477a;
    }

    public final boolean getExplicitNulls() {
        return this.f79482f;
    }

    public final boolean getIgnoreUnknownKeys() {
        return this.f79478b;
    }

    @Nullable
    public final JsonNamingStrategy getNamingStrategy() {
        return this.f79489m;
    }

    public final boolean getPrettyPrint() {
        return this.f79481e;
    }

    @NotNull
    public final String getPrettyPrintIndent() {
        return this.f79483g;
    }

    public final boolean getUseAlternativeNames() {
        return this.f79488l;
    }

    public final boolean getUseArrayPolymorphism() {
        return this.f79485i;
    }

    public final boolean isLenient() {
        return this.f79479c;
    }

    public final void setClassDiscriminatorMode(@NotNull ClassDiscriminatorMode classDiscriminatorMode) {
        Intrinsics.checkNotNullParameter(classDiscriminatorMode, "<set-?>");
        this.f79493q = classDiscriminatorMode;
    }

    @NotNull
    public String toString() {
        return "JsonConfiguration(encodeDefaults=" + this.f79477a + ", ignoreUnknownKeys=" + this.f79478b + ", isLenient=" + this.f79479c + ", allowStructuredMapKeys=" + this.f79480d + ", prettyPrint=" + this.f79481e + ", explicitNulls=" + this.f79482f + ", prettyPrintIndent='" + this.f79483g + "', coerceInputValues=" + this.f79484h + ", useArrayPolymorphism=" + this.f79485i + ", classDiscriminator='" + this.f79486j + "', allowSpecialFloatingPointValues=" + this.f79487k + ", useAlternativeNames=" + this.f79488l + ", namingStrategy=" + this.f79489m + ", decodeEnumsCaseInsensitive=" + this.f79490n + ", allowTrailingComma=" + this.f79491o + ", allowComments=" + this.f79492p + ", classDiscriminatorMode=" + this.f79493q + ')';
    }

    public JsonConfiguration(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, @NotNull String prettyPrintIndent, boolean z16, boolean z17, @NotNull String classDiscriminator, boolean z18, boolean z19, @Nullable JsonNamingStrategy jsonNamingStrategy, boolean z20, boolean z21, boolean z22, @NotNull ClassDiscriminatorMode classDiscriminatorMode) {
        Intrinsics.checkNotNullParameter(prettyPrintIndent, "prettyPrintIndent");
        Intrinsics.checkNotNullParameter(classDiscriminator, "classDiscriminator");
        Intrinsics.checkNotNullParameter(classDiscriminatorMode, "classDiscriminatorMode");
        this.f79477a = z10;
        this.f79478b = z11;
        this.f79479c = z12;
        this.f79480d = z13;
        this.f79481e = z14;
        this.f79482f = z15;
        this.f79483g = prettyPrintIndent;
        this.f79484h = z16;
        this.f79485i = z17;
        this.f79486j = classDiscriminator;
        this.f79487k = z18;
        this.f79488l = z19;
        this.f79489m = jsonNamingStrategy;
        this.f79490n = z20;
        this.f79491o = z21;
        this.f79492p = z22;
        this.f79493q = classDiscriminatorMode;
    }

    public /* synthetic */ JsonConfiguration(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, String str, boolean z16, boolean z17, String str2, boolean z18, boolean z19, JsonNamingStrategy jsonNamingStrategy, boolean z20, boolean z21, boolean z22, ClassDiscriminatorMode classDiscriminatorMode, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? false : z13, (i10 & 16) != 0 ? false : z14, (i10 & 32) != 0 ? true : z15, (i10 & 64) != 0 ? "    " : str, (i10 & 128) != 0 ? false : z16, (i10 & 256) != 0 ? false : z17, (i10 & 512) != 0 ? "type" : str2, (i10 & 1024) != 0 ? false : z18, (i10 & 2048) == 0 ? z19 : true, (i10 & 4096) != 0 ? null : jsonNamingStrategy, (i10 & 8192) != 0 ? false : z20, (i10 & 16384) != 0 ? false : z21, (i10 & 32768) != 0 ? false : z22, (i10 & 65536) != 0 ? ClassDiscriminatorMode.f79441c : classDiscriminatorMode);
    }
}

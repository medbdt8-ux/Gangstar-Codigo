package kotlinx.serialization.json;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.modules.SerializersModule;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class JsonBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f79459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f79460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f79461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f79462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f79463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f79464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f79465g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f79466h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ClassDiscriminatorMode f79467i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f79468j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private JsonNamingStrategy f79469k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f79470l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f79471m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f79472n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f79473o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f79474p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f79475q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private SerializersModule f79476r;

    public JsonBuilder(@NotNull Json json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.f79459a = json.getConfiguration().getEncodeDefaults();
        this.f79460b = json.getConfiguration().getExplicitNulls();
        this.f79461c = json.getConfiguration().getIgnoreUnknownKeys();
        this.f79462d = json.getConfiguration().isLenient();
        this.f79463e = json.getConfiguration().getPrettyPrint();
        this.f79464f = json.getConfiguration().getPrettyPrintIndent();
        this.f79465g = json.getConfiguration().getCoerceInputValues();
        this.f79466h = json.getConfiguration().getClassDiscriminator();
        this.f79467i = json.getConfiguration().getClassDiscriminatorMode();
        this.f79468j = json.getConfiguration().getUseAlternativeNames();
        this.f79469k = json.getConfiguration().getNamingStrategy();
        this.f79470l = json.getConfiguration().getDecodeEnumsCaseInsensitive();
        this.f79471m = json.getConfiguration().getAllowTrailingComma();
        this.f79472n = json.getConfiguration().getAllowComments();
        this.f79473o = json.getConfiguration().getAllowSpecialFloatingPointValues();
        this.f79474p = json.getConfiguration().getAllowStructuredMapKeys();
        this.f79475q = json.getConfiguration().getUseArrayPolymorphism();
        this.f79476r = json.getSerializersModule();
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

    @NotNull
    public final JsonConfiguration build$kotlinx_serialization_json() {
        if (this.f79475q) {
            if (!Intrinsics.areEqual(this.f79466h, "type")) {
                throw new IllegalArgumentException("Class discriminator should not be specified when array polymorphism is specified");
            }
            if (this.f79467i != ClassDiscriminatorMode.f79441c) {
                throw new IllegalArgumentException("useArrayPolymorphism option can only be used if classDiscriminatorMode in a default POLYMORPHIC state.");
            }
        }
        if (this.f79463e) {
            if (!Intrinsics.areEqual(this.f79464f, "    ")) {
                String str = this.f79464f;
                for (int i10 = 0; i10 < str.length(); i10++) {
                    char cCharAt = str.charAt(i10);
                    if (cCharAt != ' ' && cCharAt != '\t' && cCharAt != '\r' && cCharAt != '\n') {
                        throw new IllegalArgumentException(("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had " + this.f79464f).toString());
                    }
                }
            }
        } else if (!Intrinsics.areEqual(this.f79464f, "    ")) {
            throw new IllegalArgumentException("Indent should not be specified when default printing mode is used");
        }
        return new JsonConfiguration(this.f79459a, this.f79461c, this.f79462d, this.f79474p, this.f79463e, this.f79460b, this.f79464f, this.f79465g, this.f79475q, this.f79466h, this.f79473o, this.f79468j, this.f79469k, this.f79470l, this.f79471m, this.f79472n, this.f79467i);
    }

    public final boolean getAllowComments() {
        return this.f79472n;
    }

    public final boolean getAllowSpecialFloatingPointValues() {
        return this.f79473o;
    }

    public final boolean getAllowStructuredMapKeys() {
        return this.f79474p;
    }

    public final boolean getAllowTrailingComma() {
        return this.f79471m;
    }

    @NotNull
    public final String getClassDiscriminator() {
        return this.f79466h;
    }

    @NotNull
    public final ClassDiscriminatorMode getClassDiscriminatorMode() {
        return this.f79467i;
    }

    public final boolean getCoerceInputValues() {
        return this.f79465g;
    }

    public final boolean getDecodeEnumsCaseInsensitive() {
        return this.f79470l;
    }

    public final boolean getEncodeDefaults() {
        return this.f79459a;
    }

    public final boolean getExplicitNulls() {
        return this.f79460b;
    }

    public final boolean getIgnoreUnknownKeys() {
        return this.f79461c;
    }

    @Nullable
    public final JsonNamingStrategy getNamingStrategy() {
        return this.f79469k;
    }

    public final boolean getPrettyPrint() {
        return this.f79463e;
    }

    @NotNull
    public final String getPrettyPrintIndent() {
        return this.f79464f;
    }

    @NotNull
    public final SerializersModule getSerializersModule() {
        return this.f79476r;
    }

    public final boolean getUseAlternativeNames() {
        return this.f79468j;
    }

    public final boolean getUseArrayPolymorphism() {
        return this.f79475q;
    }

    public final boolean isLenient() {
        return this.f79462d;
    }

    public final void setAllowComments(boolean z10) {
        this.f79472n = z10;
    }

    public final void setAllowSpecialFloatingPointValues(boolean z10) {
        this.f79473o = z10;
    }

    public final void setAllowStructuredMapKeys(boolean z10) {
        this.f79474p = z10;
    }

    public final void setAllowTrailingComma(boolean z10) {
        this.f79471m = z10;
    }

    public final void setClassDiscriminator(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f79466h = str;
    }

    public final void setClassDiscriminatorMode(@NotNull ClassDiscriminatorMode classDiscriminatorMode) {
        Intrinsics.checkNotNullParameter(classDiscriminatorMode, "<set-?>");
        this.f79467i = classDiscriminatorMode;
    }

    public final void setCoerceInputValues(boolean z10) {
        this.f79465g = z10;
    }

    public final void setDecodeEnumsCaseInsensitive(boolean z10) {
        this.f79470l = z10;
    }

    public final void setEncodeDefaults(boolean z10) {
        this.f79459a = z10;
    }

    public final void setExplicitNulls(boolean z10) {
        this.f79460b = z10;
    }

    public final void setIgnoreUnknownKeys(boolean z10) {
        this.f79461c = z10;
    }

    public final void setLenient(boolean z10) {
        this.f79462d = z10;
    }

    public final void setNamingStrategy(@Nullable JsonNamingStrategy jsonNamingStrategy) {
        this.f79469k = jsonNamingStrategy;
    }

    public final void setPrettyPrint(boolean z10) {
        this.f79463e = z10;
    }

    public final void setPrettyPrintIndent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f79464f = str;
    }

    public final void setSerializersModule(@NotNull SerializersModule serializersModule) {
        Intrinsics.checkNotNullParameter(serializersModule, "<set-?>");
        this.f79476r = serializersModule;
    }

    public final void setUseAlternativeNames(boolean z10) {
        this.f79468j = z10;
    }

    public final void setUseArrayPolymorphism(boolean z10) {
        this.f79475q = z10;
    }
}

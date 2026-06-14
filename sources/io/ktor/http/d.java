package io.ktor.http;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import na.h0;
import na.x0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f69646k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Url f69647l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f69648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f69649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f69650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private URLProtocol f69651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f69652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f69653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f69654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List f69655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private h0 f69656i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private h0 f69657j;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    static {
        a aVar = new a(null);
        f69646k = aVar;
        f69647l = URLUtilsKt.Url(URLBuilderJvmKt.getOrigin(aVar));
    }

    public d() {
        this(null, null, 0, null, null, null, null, null, false, 511, null);
    }

    private final void a() {
        if (this.f69648a.length() <= 0 && !Intrinsics.areEqual(getProtocol().getName(), "file")) {
            Url url = f69647l;
            this.f69648a = url.getHost();
            if (this.f69651d == null) {
                this.f69651d = url.getProtocolOrNull();
            }
            if (this.f69650c == 0) {
                setPort(url.getSpecifiedPort());
            }
        }
    }

    @NotNull
    public final Url build() {
        a();
        return new Url(this.f69651d, this.f69648a, this.f69650c, getPathSegments(), this.f69657j.build(), getFragment(), getUser(), getPassword(), this.f69649b, buildString());
    }

    @NotNull
    public final String buildString() {
        a();
        String string = ((StringBuilder) URLBuilderKt.e(this, new StringBuilder(256))).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public final String getEncodedFragment() {
        return this.f69654g;
    }

    @NotNull
    public final h0 getEncodedParameters() {
        return this.f69656i;
    }

    @Nullable
    public final String getEncodedPassword() {
        return this.f69653f;
    }

    @NotNull
    public final List<String> getEncodedPathSegments() {
        return this.f69655h;
    }

    @Nullable
    public final String getEncodedUser() {
        return this.f69652e;
    }

    @NotNull
    public final String getFragment() {
        return CodecsKt.decodeURLQueryComponent$default(this.f69654g, 0, 0, false, null, 15, null);
    }

    @NotNull
    public final String getHost() {
        return this.f69648a;
    }

    @NotNull
    public final h0 getParameters() {
        return this.f69657j;
    }

    @Nullable
    public final String getPassword() {
        String str = this.f69653f;
        if (str != null) {
            return CodecsKt.decodeURLPart$default(str, 0, 0, null, 7, null);
        }
        return null;
    }

    @NotNull
    public final List<String> getPathSegments() {
        List list = this.f69655h;
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(CodecsKt.decodeURLPart$default((String) it.next(), 0, 0, null, 7, null));
        }
        return arrayList;
    }

    public final int getPort() {
        return this.f69650c;
    }

    @NotNull
    public final URLProtocol getProtocol() {
        URLProtocol uRLProtocol = this.f69651d;
        return uRLProtocol == null ? URLProtocol.f69490a.getHTTP() : uRLProtocol;
    }

    @Nullable
    public final URLProtocol getProtocolOrNull() {
        return this.f69651d;
    }

    public final boolean getTrailingQuery() {
        return this.f69649b;
    }

    @Nullable
    public final String getUser() {
        String str = this.f69652e;
        if (str != null) {
            return CodecsKt.decodeURLPart$default(str, 0, 0, null, 7, null);
        }
        return null;
    }

    public final void setEncodedFragment(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f69654g = str;
    }

    public final void setEncodedParameters(@NotNull h0 value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f69656i = value;
        this.f69657j = new x0(value);
    }

    public final void setEncodedPassword(@Nullable String str) {
        this.f69653f = str;
    }

    public final void setEncodedPathSegments(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f69655h = list;
    }

    public final void setEncodedUser(@Nullable String str) {
        this.f69652e = str;
    }

    public final void setFragment(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f69654g = CodecsKt.encodeURLQueryComponent$default(value, false, false, null, 7, null);
    }

    public final void setHost(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f69648a = str;
    }

    public final void setPassword(@Nullable String str) {
        this.f69653f = str != null ? CodecsKt.encodeURLParameter$default(str, false, 1, null) : null;
    }

    public final void setPathSegments(@NotNull List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        List<String> list = value;
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(CodecsKt.encodeURLPathPart((String) it.next()));
        }
        this.f69655h = arrayList;
    }

    public final void setPort(int i10) {
        if (i10 >= 0 && i10 < 65536) {
            this.f69650c = i10;
            return;
        }
        throw new IllegalArgumentException(("Port must be between 0 and 65535, or 0 if not set. Provided: " + i10).toString());
    }

    public final void setProtocol(@NotNull URLProtocol value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f69651d = value;
    }

    public final void setProtocolOrNull(@Nullable URLProtocol uRLProtocol) {
        this.f69651d = uRLProtocol;
    }

    public final void setTrailingQuery(boolean z10) {
        this.f69649b = z10;
    }

    public final void setUser(@Nullable String str) {
        this.f69652e = str != null ? CodecsKt.encodeURLParameter$default(str, false, 1, null) : null;
    }

    @NotNull
    public String toString() {
        String string = ((StringBuilder) URLBuilderKt.e(this, new StringBuilder(256))).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public d(@Nullable URLProtocol uRLProtocol, @NotNull String host, int i10, @Nullable String str, @Nullable String str2, @NotNull List<String> pathSegments, @NotNull Parameters parameters, @NotNull String fragment, boolean z10) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(pathSegments, "pathSegments");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f69648a = host;
        this.f69649b = z10;
        this.f69650c = i10;
        this.f69651d = uRLProtocol;
        this.f69652e = str != null ? CodecsKt.encodeURLParameter$default(str, false, 1, null) : null;
        this.f69653f = str2 != null ? CodecsKt.encodeURLParameter$default(str2, false, 1, null) : null;
        this.f69654g = CodecsKt.encodeURLQueryComponent$default(fragment, false, false, null, 7, null);
        List<String> list = pathSegments;
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(CodecsKt.encodeURLPathPart((String) it.next()));
        }
        this.f69655h = arrayList;
        h0 h0VarEncodeParameters = UrlDecodedParametersBuilderKt.encodeParameters(parameters);
        this.f69656i = h0VarEncodeParameters;
        this.f69657j = new x0(h0VarEncodeParameters);
    }

    public /* synthetic */ d(URLProtocol uRLProtocol, String str, int i10, String str2, String str3, List list, Parameters parameters, String str4, boolean z10, int i11, l lVar) {
        this((i11 & 1) != 0 ? null : uRLProtocol, (i11 & 2) != 0 ? "" : str, (i11 & 4) != 0 ? 0 : i10, (i11 & 8) != 0 ? null : str2, (i11 & 16) == 0 ? str3 : null, (i11 & 32) != 0 ? b0.emptyList() : list, (i11 & 64) != 0 ? Parameters.f69480b.getEmpty() : parameters, (i11 & 128) == 0 ? str4 : "", (i11 & 256) == 0 ? z10 : false);
    }
}

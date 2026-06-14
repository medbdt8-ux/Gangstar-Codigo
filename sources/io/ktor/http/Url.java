package io.ktor.http;

import io.ktor.http.Url;
import io.ktor.utils.io.JvmSerializable_jvmKt;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.b0;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.j;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.n;
import na.y0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@n(with = y0.class)
public final class Url implements Serializable {

    @NotNull
    public static final a Companion = new a(null);

    @NotNull
    private final f encodedFragment$delegate;

    @NotNull
    private final f encodedPassword$delegate;

    @NotNull
    private final f encodedPath$delegate;

    @NotNull
    private final f encodedPathAndQuery$delegate;

    @NotNull
    private final f encodedQuery$delegate;

    @NotNull
    private final f encodedUser$delegate;

    @NotNull
    private final String fragment;

    @NotNull
    private final String host;

    @NotNull
    private final Parameters parameters;

    @Nullable
    private final String password;

    @NotNull
    private final List<String> pathSegments;

    @NotNull
    private final URLProtocol protocol;

    @Nullable
    private final URLProtocol protocolOrNull;

    @NotNull
    private final List<String> rawSegments;

    @NotNull
    private final f segments$delegate;
    private final int specifiedPort;
    private final boolean trailingQuery;

    @NotNull
    private final String urlString;

    @Nullable
    private final String user;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return y0.f80071a;
        }

        private a() {
        }
    }

    public Url(@Nullable URLProtocol uRLProtocol, @NotNull String host, int i10, @NotNull final List<String> pathSegments, @NotNull Parameters parameters, @NotNull String fragment, @Nullable String str, @Nullable String str2, boolean z10, @NotNull String urlString) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(pathSegments, "pathSegments");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        this.host = host;
        this.specifiedPort = i10;
        this.parameters = parameters;
        this.fragment = fragment;
        this.user = str;
        this.password = str2;
        this.trailingQuery = z10;
        this.urlString = urlString;
        if (i10 < 0 || i10 >= 65536) {
            throw new IllegalArgumentException(("Port must be between 0 and 65535, or 0 if not set. Provided: " + i10).toString());
        }
        this.pathSegments = pathSegments;
        this.rawSegments = pathSegments;
        this.segments$delegate = g.lazy(new oc.a() { // from class: na.q0
            @Override // oc.a
            public final Object invoke() {
                return Url.n(pathSegments);
            }
        });
        this.protocolOrNull = uRLProtocol;
        this.protocol = uRLProtocol == null ? URLProtocol.f69490a.getHTTP() : uRLProtocol;
        this.encodedPath$delegate = g.lazy(new oc.a() { // from class: na.r0
            @Override // oc.a
            public final Object invoke() {
                return Url.k(pathSegments, this);
            }
        });
        this.encodedQuery$delegate = g.lazy(new oc.a() { // from class: na.s0
            @Override // oc.a
            public final Object invoke() {
                return Url.l(this.f80064a);
            }
        });
        this.encodedPathAndQuery$delegate = g.lazy(new oc.a() { // from class: na.t0
            @Override // oc.a
            public final Object invoke() {
                return Url.j(this.f80065a);
            }
        });
        this.encodedUser$delegate = g.lazy(new oc.a() { // from class: na.u0
            @Override // oc.a
            public final Object invoke() {
                return Url.m(this.f80066a);
            }
        });
        this.encodedPassword$delegate = g.lazy(new oc.a() { // from class: na.v0
            @Override // oc.a
            public final Object invoke() {
                return Url.i(this.f80067a);
            }
        });
        this.encodedFragment$delegate = g.lazy(new oc.a() { // from class: na.w0
            @Override // oc.a
            public final Object invoke() {
                return Url.h(this.f80068a);
            }
        });
    }

    public static /* synthetic */ void getPathSegments$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String h(Url url) {
        int iIndexOf$default = j.indexOf$default((CharSequence) url.urlString, '#', 0, false, 6, (Object) null) + 1;
        if (iIndexOf$default == 0) {
            return "";
        }
        String strSubstring = url.urlString.substring(iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String i(Url url) {
        String str = url.password;
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return "";
        }
        String strSubstring = url.urlString.substring(j.indexOf$default((CharSequence) url.urlString, ':', url.protocol.getName().length() + 3, false, 4, (Object) null) + 1, j.indexOf$default((CharSequence) url.urlString, '@', 0, false, 6, (Object) null));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String j(Url url) {
        int iIndexOf$default = j.indexOf$default((CharSequence) url.urlString, '/', url.protocol.getName().length() + 3, false, 4, (Object) null);
        if (iIndexOf$default == -1) {
            return "";
        }
        int iIndexOf$default2 = j.indexOf$default((CharSequence) url.urlString, '#', iIndexOf$default, false, 4, (Object) null);
        if (iIndexOf$default2 == -1) {
            String strSubstring = url.urlString.substring(iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        String strSubstring2 = url.urlString.substring(iIndexOf$default, iIndexOf$default2);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String k(List list, Url url) {
        int iIndexOf$default;
        if (list.isEmpty() || (iIndexOf$default = j.indexOf$default((CharSequence) url.urlString, '/', url.protocol.getName().length() + 3, false, 4, (Object) null)) == -1) {
            return "";
        }
        int iIndexOfAny$default = j.indexOfAny$default((CharSequence) url.urlString, new char[]{'?', '#'}, iIndexOf$default, false, 4, (Object) null);
        if (iIndexOfAny$default == -1) {
            String strSubstring = url.urlString.substring(iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        String strSubstring2 = url.urlString.substring(iIndexOf$default, iIndexOfAny$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String l(Url url) {
        int iIndexOf$default = j.indexOf$default((CharSequence) url.urlString, '?', 0, false, 6, (Object) null) + 1;
        if (iIndexOf$default == 0) {
            return "";
        }
        int iIndexOf$default2 = j.indexOf$default((CharSequence) url.urlString, '#', iIndexOf$default, false, 4, (Object) null);
        if (iIndexOf$default2 == -1) {
            String strSubstring = url.urlString.substring(iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        String strSubstring2 = url.urlString.substring(iIndexOf$default, iIndexOf$default2);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String m(Url url) {
        String str = url.user;
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return "";
        }
        int length = url.protocol.getName().length() + 3;
        String strSubstring = url.urlString.substring(length, j.indexOfAny$default((CharSequence) url.urlString, new char[]{':', '@'}, length, false, 4, (Object) null));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List n(List list) {
        if (list.isEmpty()) {
            return b0.emptyList();
        }
        return list.subList((((CharSequence) b0.first(list)).length() != 0 || list.size() <= 1) ? 0 : 1, ((CharSequence) b0.last(list)).length() == 0 ? b0.getLastIndex(list) : 1 + b0.getLastIndex(list));
    }

    private final Object writeReplace() {
        return JvmSerializable_jvmKt.JvmSerializerReplacement(UrlJvmSerializer.f69497a, this);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Url.class != obj.getClass()) {
            return false;
        }
        return Intrinsics.areEqual(this.urlString, ((Url) obj).urlString);
    }

    @NotNull
    public final String getEncodedFragment() {
        return (String) this.encodedFragment$delegate.getValue();
    }

    @Nullable
    public final String getEncodedPassword() {
        return (String) this.encodedPassword$delegate.getValue();
    }

    @NotNull
    public final String getEncodedPath() {
        return (String) this.encodedPath$delegate.getValue();
    }

    @NotNull
    public final String getEncodedPathAndQuery() {
        return (String) this.encodedPathAndQuery$delegate.getValue();
    }

    @NotNull
    public final String getEncodedQuery() {
        return (String) this.encodedQuery$delegate.getValue();
    }

    @Nullable
    public final String getEncodedUser() {
        return (String) this.encodedUser$delegate.getValue();
    }

    @NotNull
    public final String getFragment() {
        return this.fragment;
    }

    @NotNull
    public final String getHost() {
        return this.host;
    }

    @NotNull
    public final Parameters getParameters() {
        return this.parameters;
    }

    @Nullable
    public final String getPassword() {
        return this.password;
    }

    @NotNull
    public final List<String> getPathSegments() {
        return this.pathSegments;
    }

    public final int getPort() {
        Integer numValueOf = Integer.valueOf(this.specifiedPort);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : this.protocol.getDefaultPort();
    }

    @NotNull
    public final URLProtocol getProtocol() {
        return this.protocol;
    }

    @Nullable
    public final URLProtocol getProtocolOrNull() {
        return this.protocolOrNull;
    }

    @NotNull
    public final List<String> getRawSegments() {
        return this.rawSegments;
    }

    @NotNull
    public final List<String> getSegments() {
        return (List) this.segments$delegate.getValue();
    }

    public final int getSpecifiedPort() {
        return this.specifiedPort;
    }

    public final boolean getTrailingQuery() {
        return this.trailingQuery;
    }

    @Nullable
    public final String getUser() {
        return this.user;
    }

    public int hashCode() {
        return this.urlString.hashCode();
    }

    @NotNull
    public String toString() {
        return this.urlString;
    }
}

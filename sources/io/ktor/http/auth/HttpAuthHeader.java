package io.ktor.http.auth;

import com.ironsource.D5;
import com.mbridge.msdk.foundation.tools.SameMD5;
import io.ktor.http.CodecsKt;
import io.ktor.http.HeaderValueParam;
import io.ktor.http.HeaderValueWithParametersKt;
import io.ktor.http.auth.HttpAuthHeader;
import io.ktor.http.parsing.ParseException;
import io.ktor.util.CryptoKt;
import io.ktor.util.r;
import io.ktor.utils.io.charsets.CharsetJVMKt;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class HttpAuthHeader {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f69504b = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f69505a;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        public static /* synthetic */ HttpAuthHeader bearerAuthChallenge$default(Companion companion, String str, String str2, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            return companion.bearerAuthChallenge(str, str2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ a digestAuthChallenge$default(Companion companion, String str, String str2, List list, String str3, Boolean bool, String str4, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str2 = CryptoKt.generateNonce();
            }
            String str5 = str2;
            if ((i10 & 4) != 0) {
                list = b0.emptyList();
            }
            List list2 = list;
            String str6 = (i10 & 8) != 0 ? null : str3;
            Boolean bool2 = (i10 & 16) != 0 ? null : bool;
            if ((i10 & 32) != 0) {
                str4 = SameMD5.TAG;
            }
            return companion.digestAuthChallenge(str, str5, list2, str6, bool2, str4);
        }

        @NotNull
        public final a basicAuthChallenge(@NotNull String realm, @Nullable Charset charset) {
            Intrinsics.checkNotNullParameter(realm, "realm");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("realm", realm);
            if (charset != null) {
                linkedHashMap.put(D5.M, CharsetJVMKt.getName(charset));
            }
            return new a("Basic", linkedHashMap, (HeaderValueEncoding) null, 4, (l) null);
        }

        @NotNull
        public final HttpAuthHeader bearerAuthChallenge(@NotNull String scheme, @Nullable String str) {
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            return new a(scheme, str == null ? o0.emptyMap() : o0.mapOf(TuplesKt.to("realm", str)), (HeaderValueEncoding) null, 4, (l) null);
        }

        @NotNull
        public final a digestAuthChallenge(@NotNull String realm, @NotNull String nonce, @NotNull List<String> domain, @Nullable String str, @Nullable Boolean bool, @NotNull String algorithm) {
            Intrinsics.checkNotNullParameter(realm, "realm");
            Intrinsics.checkNotNullParameter(nonce, "nonce");
            Intrinsics.checkNotNullParameter(domain, "domain");
            Intrinsics.checkNotNullParameter(algorithm, "algorithm");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("realm", HeaderValueWithParametersKt.quote(realm));
            linkedHashMap.put("nonce", HeaderValueWithParametersKt.quote(nonce));
            if (!domain.isEmpty()) {
                linkedHashMap.put("domain", HeaderValueWithParametersKt.quote(b0.joinToString$default(domain, " ", null, null, 0, null, null, 62, null)));
            }
            if (str != null) {
                linkedHashMap.put("opaque", HeaderValueWithParametersKt.quote(str));
            }
            if (bool != null) {
                linkedHashMap.put("stale", bool.toString());
            }
            linkedHashMap.put("algorithm", algorithm);
            return new a("Digest", linkedHashMap, HeaderValueEncoding.f69499a);
        }

        private Companion() {
        }
    }

    public static final class b extends HttpAuthHeader {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f69508c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String authScheme, @NotNull String blob) {
            super(authScheme, null);
            Intrinsics.checkNotNullParameter(authScheme, "authScheme");
            Intrinsics.checkNotNullParameter(blob, "blob");
            this.f69508c = blob;
            if (!HttpAuthHeaderKt.f69511c.matches(blob)) {
                throw new ParseException("Invalid blob value: it should be token68", null, 2, null);
            }
        }

        public boolean equals(@Nullable Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return j.equals(bVar.getAuthScheme(), getAuthScheme(), true) && j.equals(bVar.f69508c, this.f69508c, true);
        }

        @NotNull
        public final String getBlob() {
            return this.f69508c;
        }

        public int hashCode() {
            r rVar = r.f69993a;
            String authScheme = getAuthScheme();
            Locale locale = Locale.ROOT;
            String lowerCase = authScheme.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String lowerCase2 = this.f69508c.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            return rVar.combine(lowerCase, lowerCase2);
        }

        @Override // io.ktor.http.auth.HttpAuthHeader
        @NotNull
        public String render() {
            return getAuthScheme() + ' ' + this.f69508c;
        }

        @Override // io.ktor.http.auth.HttpAuthHeader
        @NotNull
        public String render(@NotNull HeaderValueEncoding encoding) {
            Intrinsics.checkNotNullParameter(encoding, "encoding");
            return render();
        }
    }

    public /* synthetic */ HttpAuthHeader(String str, l lVar) {
        this(str);
    }

    @NotNull
    public final String getAuthScheme() {
        return this.f69505a;
    }

    @NotNull
    public abstract String render();

    @NotNull
    public abstract String render(@NotNull HeaderValueEncoding headerValueEncoding);

    @NotNull
    public String toString() {
        return render();
    }

    public static final class a extends HttpAuthHeader {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f69506c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final HeaderValueEncoding f69507d;

        /* JADX INFO: renamed from: io.ktor.http.auth.HttpAuthHeader$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0934a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[HeaderValueEncoding.values().length];
                try {
                    iArr[HeaderValueEncoding.f69499a.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[HeaderValueEncoding.f69500b.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[HeaderValueEncoding.f69501c.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ a(String str, List list, HeaderValueEncoding headerValueEncoding, int i10, l lVar) {
            this(str, (List<HeaderValueParam>) list, (i10 & 4) != 0 ? HeaderValueEncoding.f69499a : headerValueEncoding);
        }

        private final String b(String str, HeaderValueEncoding headerValueEncoding) {
            int i10 = C0934a.$EnumSwitchMapping$0[headerValueEncoding.ordinal()];
            if (i10 == 1) {
                return HeaderValueWithParametersKt.escapeIfNeeded(str);
            }
            if (i10 == 2) {
                return HeaderValueWithParametersKt.quote(str);
            }
            if (i10 == 3) {
                return CodecsKt.encodeURLParameter$default(str, false, 1, null);
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence c(a aVar, HeaderValueEncoding headerValueEncoding, HeaderValueParam it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getName() + D5.T + aVar.b(it.getValue(), headerValueEncoding);
        }

        public boolean equals(@Nullable Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return j.equals(aVar.getAuthScheme(), getAuthScheme(), true) && Intrinsics.areEqual(aVar.f69506c, this.f69506c);
        }

        @NotNull
        public final HeaderValueEncoding getEncoding() {
            return this.f69507d;
        }

        @NotNull
        public final List<HeaderValueParam> getParameters() {
            return this.f69506c;
        }

        public int hashCode() {
            r rVar = r.f69993a;
            String lowerCase = getAuthScheme().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return rVar.combine(lowerCase, this.f69506c);
        }

        @Nullable
        public final String parameter(@NotNull String name) {
            Object next;
            Intrinsics.checkNotNullParameter(name, "name");
            Iterator it = this.f69506c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((HeaderValueParam) next).getName(), name)) {
                    break;
                }
            }
            HeaderValueParam headerValueParam = (HeaderValueParam) next;
            if (headerValueParam != null) {
                return headerValueParam.getValue();
            }
            return null;
        }

        @Override // io.ktor.http.auth.HttpAuthHeader
        @NotNull
        public String render(@NotNull final HeaderValueEncoding encoding) {
            Intrinsics.checkNotNullParameter(encoding, "encoding");
            if (this.f69506c.isEmpty()) {
                return getAuthScheme();
            }
            return b0.joinToString$default(this.f69506c, ", ", getAuthScheme() + ' ', null, 0, null, new oc.l() { // from class: oa.a
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return HttpAuthHeader.a.c(this.f80115a, encoding, (HeaderValueParam) obj);
                }
            }, 28, null);
        }

        @NotNull
        public final a withParameter(@NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            return new a(getAuthScheme(), (List<HeaderValueParam>) b0.plus((Collection<? extends HeaderValueParam>) this.f69506c, new HeaderValueParam(name, value)), this.f69507d);
        }

        @NotNull
        public final a withReplacedParameter(@NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            Iterator it = this.f69506c.iterator();
            boolean z10 = false;
            int i10 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i10 = -1;
                    break;
                }
                if (Intrinsics.areEqual(((HeaderValueParam) it.next()).getName(), name)) {
                    break;
                }
                i10++;
            }
            if (i10 == -1) {
                return withParameter(name, value);
            }
            List<HeaderValueParam> list = this.f69506c;
            ArrayList arrayList = new ArrayList();
            for (HeaderValueParam headerValueParam : list) {
                if (Intrinsics.areEqual(headerValueParam.getName(), name)) {
                    if (z10) {
                        headerValueParam = null;
                    } else {
                        headerValueParam = new HeaderValueParam(name, value);
                        z10 = true;
                    }
                }
                if (headerValueParam != null) {
                    arrayList.add(headerValueParam);
                }
            }
            return new a(getAuthScheme(), arrayList, this.f69507d);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String authScheme, @NotNull List<HeaderValueParam> parameters, @NotNull HeaderValueEncoding encoding) {
            super(authScheme, null);
            Intrinsics.checkNotNullParameter(authScheme, "authScheme");
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            Intrinsics.checkNotNullParameter(encoding, "encoding");
            this.f69506c = parameters;
            this.f69507d = encoding;
            Iterator<T> it = parameters.iterator();
            while (it.hasNext()) {
                if (!HttpAuthHeaderKt.f69511c.matches(((HeaderValueParam) it.next()).getName())) {
                    throw new ParseException("Parameter name should be a token", null, 2, null);
                }
            }
        }

        @Override // io.ktor.http.auth.HttpAuthHeader
        @NotNull
        public String render() {
            return render(this.f69507d);
        }

        public /* synthetic */ a(String str, Map map, HeaderValueEncoding headerValueEncoding, int i10, l lVar) {
            this(str, (Map<String, String>) map, (i10 & 4) != 0 ? HeaderValueEncoding.f69499a : headerValueEncoding);
        }

        public a(@NotNull String authScheme, @NotNull Map<String, String> parameters, @NotNull HeaderValueEncoding encoding) {
            Intrinsics.checkNotNullParameter(authScheme, "authScheme");
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            Intrinsics.checkNotNullParameter(encoding, "encoding");
            Set<Map.Entry<String, String>> setEntrySet = parameters.entrySet();
            ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(setEntrySet, 10));
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                arrayList.add(new HeaderValueParam((String) entry.getKey(), (String) entry.getValue()));
            }
            this(authScheme, arrayList, encoding);
        }
    }

    private HttpAuthHeader(String str) {
        this.f69505a = str;
        if (HttpAuthHeaderKt.f69511c.matches(str)) {
            return;
        }
        throw new ParseException("Invalid authScheme value: it should be token, but instead it is " + str, null, 2, null);
    }
}

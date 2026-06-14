package io.ktor.http;

import androidx.webkit.ProxyConfig;
import com.tapjoy.TJAdUnitConstants;
import io.ktor.http.c;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ContentType extends io.ktor.http.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f69273f = new b(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ContentType f69274g = new ContentType(ProxyConfig.MATCH_ALL_SCHEMES, ProxyConfig.MATCH_ALL_SCHEMES, null, 4, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f69275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f69276e;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f69277a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final ContentType f69278b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final ContentType f69279c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final ContentType f69280d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final ContentType f69281e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final ContentType f69282f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final ContentType f69283g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final ContentType f69284h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final ContentType f69285i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final ContentType f69286j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final ContentType f69287k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final ContentType f69288l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final ContentType f69289m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final ContentType f69290n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final ContentType f69291o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final ContentType f69292p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final ContentType f69293q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final ContentType f69294r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final ContentType f69295s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final ContentType f69296t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final ContentType f69297u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final ContentType f69298v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final ContentType f69299w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final ContentType f69300x;

        static {
            int i10 = 4;
            l lVar = null;
            List list = null;
            f69278b = new ContentType("application", ProxyConfig.MATCH_ALL_SCHEMES, list, i10, lVar);
            int i11 = 4;
            l lVar2 = null;
            List list2 = null;
            f69279c = new ContentType("application", "atom+xml", list2, i11, lVar2);
            f69280d = new ContentType("application", "cbor", list, i10, lVar);
            f69281e = new ContentType("application", "json", list2, i11, lVar2);
            f69282f = new ContentType("application", "hal+json", list, i10, lVar);
            f69283g = new ContentType("application", "javascript", list2, i11, lVar2);
            f69284h = new ContentType("application", "octet-stream", list, i10, lVar);
            f69285i = new ContentType("application", "rss+xml", list2, i11, lVar2);
            f69286j = new ContentType("application", "soap+xml", list, i10, lVar);
            f69287k = new ContentType("application", "xml", list2, i11, lVar2);
            f69288l = new ContentType("application", "xml-dtd", list, i10, lVar);
            f69289m = new ContentType("application", "yaml", list2, i11, lVar2);
            f69290n = new ContentType("application", "zip", list, i10, lVar);
            f69291o = new ContentType("application", "gzip", list2, i11, lVar2);
            f69292p = new ContentType("application", "x-www-form-urlencoded", list, i10, lVar);
            f69293q = new ContentType("application", "pdf", list2, i11, lVar2);
            f69294r = new ContentType("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet", list, i10, lVar);
            f69295s = new ContentType("application", "vnd.openxmlformats-officedocument.wordprocessingml.document", list2, i11, lVar2);
            f69296t = new ContentType("application", "vnd.openxmlformats-officedocument.presentationml.presentation", list, i10, lVar);
            f69297u = new ContentType("application", "protobuf", list2, i11, lVar2);
            f69298v = new ContentType("application", "wasm", list, i10, lVar);
            f69299w = new ContentType("application", "problem+json", list2, i11, lVar2);
            f69300x = new ContentType("application", "problem+xml", list, i10, lVar);
        }

        private a() {
        }

        public final boolean contains(@NotNull CharSequence contentType) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            return j.startsWith(contentType, (CharSequence) "application/", true);
        }

        @NotNull
        public final ContentType getAny() {
            return f69278b;
        }

        @NotNull
        public final ContentType getAtom() {
            return f69279c;
        }

        @NotNull
        public final ContentType getCbor() {
            return f69280d;
        }

        @NotNull
        public final ContentType getDocx() {
            return f69295s;
        }

        @NotNull
        public final ContentType getFormUrlEncoded() {
            return f69292p;
        }

        @NotNull
        public final ContentType getGZip() {
            return f69291o;
        }

        @NotNull
        public final ContentType getHalJson() {
            return f69282f;
        }

        @NotNull
        public final ContentType getJavaScript() {
            return f69283g;
        }

        @NotNull
        public final ContentType getJson() {
            return f69281e;
        }

        @NotNull
        public final ContentType getOctetStream() {
            return f69284h;
        }

        @NotNull
        public final ContentType getPdf() {
            return f69293q;
        }

        @NotNull
        public final ContentType getPptx() {
            return f69296t;
        }

        @NotNull
        public final ContentType getProblemJson() {
            return f69299w;
        }

        @NotNull
        public final ContentType getProblemXml() {
            return f69300x;
        }

        @NotNull
        public final ContentType getProtoBuf() {
            return f69297u;
        }

        @NotNull
        public final ContentType getRss() {
            return f69285i;
        }

        @NotNull
        public final ContentType getSoap() {
            return f69286j;
        }

        @NotNull
        public final ContentType getWasm() {
            return f69298v;
        }

        @NotNull
        public final ContentType getXlsx() {
            return f69294r;
        }

        @NotNull
        public final ContentType getXml() {
            return f69287k;
        }

        @NotNull
        public final ContentType getXml_Dtd() {
            return f69288l;
        }

        @NotNull
        public final ContentType getYaml() {
            return f69289m;
        }

        @NotNull
        public final ContentType getZip() {
            return f69290n;
        }

        public final boolean contains(@NotNull ContentType contentType) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            return contentType.match(f69278b);
        }
    }

    public static final class b {
        public /* synthetic */ b(l lVar) {
            this();
        }

        @NotNull
        public final ContentType getAny() {
            return ContentType.f69274g;
        }

        @NotNull
        public final ContentType parse(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (j.isBlank(value)) {
                return getAny();
            }
            c.a aVar = io.ktor.http.c.f69514c;
            HeaderValue headerValue = (HeaderValue) b0.last((List) HttpHeaderValueParserKt.parseHeaderValue(value));
            String value2 = headerValue.getValue();
            List<HeaderValueParam> params = headerValue.getParams();
            int iIndexOf$default = j.indexOf$default((CharSequence) value2, '/', 0, false, 6, (Object) null);
            if (iIndexOf$default == -1) {
                if (Intrinsics.areEqual(j.trim(value2).toString(), ProxyConfig.MATCH_ALL_SCHEMES)) {
                    return ContentType.f69273f.getAny();
                }
                throw new BadContentTypeFormatException(value);
            }
            String strSubstring = value2.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String string = j.trim(strSubstring).toString();
            if (string.length() == 0) {
                throw new BadContentTypeFormatException(value);
            }
            String strSubstring2 = value2.substring(iIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            String string2 = j.trim(strSubstring2).toString();
            if (j.contains$default((CharSequence) string, ' ', false, 2, (Object) null) || j.contains$default((CharSequence) string2, ' ', false, 2, (Object) null)) {
                throw new BadContentTypeFormatException(value);
            }
            if (string2.length() == 0 || j.contains$default((CharSequence) string2, '/', false, 2, (Object) null)) {
                throw new BadContentTypeFormatException(value);
            }
            return new ContentType(string, string2, params);
        }

        private b() {
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f69301a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final ContentType f69302b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final ContentType f69303c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final ContentType f69304d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final ContentType f69305e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final ContentType f69306f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final ContentType f69307g;

        static {
            int i10 = 4;
            l lVar = null;
            List list = null;
            f69302b = new ContentType("image", ProxyConfig.MATCH_ALL_SCHEMES, list, i10, lVar);
            int i11 = 4;
            l lVar2 = null;
            List list2 = null;
            f69303c = new ContentType("image", "gif", list2, i11, lVar2);
            f69304d = new ContentType("image", "jpeg", list, i10, lVar);
            f69305e = new ContentType("image", "png", list2, i11, lVar2);
            f69306f = new ContentType("image", "svg+xml", list, i10, lVar);
            f69307g = new ContentType("image", "x-icon", list2, i11, lVar2);
        }

        private c() {
        }

        public final boolean contains(@NotNull String contentSubtype) {
            Intrinsics.checkNotNullParameter(contentSubtype, "contentSubtype");
            return j.startsWith(contentSubtype, "image/", true);
        }

        @NotNull
        public final ContentType getAny() {
            return f69302b;
        }

        @NotNull
        public final ContentType getGIF() {
            return f69303c;
        }

        @NotNull
        public final ContentType getJPEG() {
            return f69304d;
        }

        @NotNull
        public final ContentType getPNG() {
            return f69305e;
        }

        @NotNull
        public final ContentType getSVG() {
            return f69306f;
        }

        @NotNull
        public final ContentType getXIcon() {
            return f69307g;
        }

        public final boolean contains(@NotNull ContentType contentType) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            return contentType.match(f69302b);
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f69308a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final ContentType f69309b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final ContentType f69310c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final ContentType f69311d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final ContentType f69312e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final ContentType f69313f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final ContentType f69314g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final ContentType f69315h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final ContentType f69316i;

        static {
            int i10 = 4;
            l lVar = null;
            List list = null;
            f69309b = new ContentType("multipart", ProxyConfig.MATCH_ALL_SCHEMES, list, i10, lVar);
            int i11 = 4;
            l lVar2 = null;
            List list2 = null;
            f69310c = new ContentType("multipart", "mixed", list2, i11, lVar2);
            f69311d = new ContentType("multipart", "alternative", list, i10, lVar);
            f69312e = new ContentType("multipart", "related", list2, i11, lVar2);
            f69313f = new ContentType("multipart", "form-data", list, i10, lVar);
            f69314g = new ContentType("multipart", "signed", list2, i11, lVar2);
            f69315h = new ContentType("multipart", "encrypted", list, i10, lVar);
            f69316i = new ContentType("multipart", "byteranges", list2, i11, lVar2);
        }

        private d() {
        }

        public final boolean contains(@NotNull CharSequence contentType) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            return j.startsWith(contentType, (CharSequence) "multipart/", true);
        }

        @NotNull
        public final ContentType getAlternative() {
            return f69311d;
        }

        @NotNull
        public final ContentType getAny() {
            return f69309b;
        }

        @NotNull
        public final ContentType getByteRanges() {
            return f69316i;
        }

        @NotNull
        public final ContentType getEncrypted() {
            return f69315h;
        }

        @NotNull
        public final ContentType getFormData() {
            return f69313f;
        }

        @NotNull
        public final ContentType getMixed() {
            return f69310c;
        }

        @NotNull
        public final ContentType getRelated() {
            return f69312e;
        }

        @NotNull
        public final ContentType getSigned() {
            return f69314g;
        }

        public final boolean contains(@NotNull ContentType contentType) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            return contentType.match(f69309b);
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f69317a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final ContentType f69318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final ContentType f69319c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final ContentType f69320d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final ContentType f69321e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final ContentType f69322f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final ContentType f69323g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final ContentType f69324h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final ContentType f69325i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final ContentType f69326j;

        static {
            int i10 = 4;
            l lVar = null;
            List list = null;
            f69318b = new ContentType("text", ProxyConfig.MATCH_ALL_SCHEMES, list, i10, lVar);
            int i11 = 4;
            l lVar2 = null;
            List list2 = null;
            f69319c = new ContentType("text", "plain", list2, i11, lVar2);
            f69320d = new ContentType("text", "css", list, i10, lVar);
            f69321e = new ContentType("text", "csv", list2, i11, lVar2);
            f69322f = new ContentType("text", TJAdUnitConstants.String.HTML, list, i10, lVar);
            f69323g = new ContentType("text", "javascript", list2, i11, lVar2);
            f69324h = new ContentType("text", "vcard", list, i10, lVar);
            f69325i = new ContentType("text", "xml", list2, i11, lVar2);
            f69326j = new ContentType("text", "event-stream", list, i10, lVar);
        }

        private e() {
        }

        public final boolean contains(@NotNull CharSequence contentType) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            return j.startsWith(contentType, (CharSequence) "text/", true);
        }

        @NotNull
        public final ContentType getAny() {
            return f69318b;
        }

        @NotNull
        public final ContentType getCSS() {
            return f69320d;
        }

        @NotNull
        public final ContentType getCSV() {
            return f69321e;
        }

        @NotNull
        public final ContentType getEventStream() {
            return f69326j;
        }

        @NotNull
        public final ContentType getHtml() {
            return f69322f;
        }

        @NotNull
        public final ContentType getJavaScript() {
            return f69323g;
        }

        @NotNull
        public final ContentType getPlain() {
            return f69319c;
        }

        @NotNull
        public final ContentType getVCard() {
            return f69324h;
        }

        @NotNull
        public final ContentType getXml() {
            return f69325i;
        }

        public final boolean contains(@NotNull ContentType contentType) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            return contentType.match(f69318b);
        }
    }

    private ContentType(String str, String str2, String str3, List list) {
        super(str3, list);
        this.f69275d = str;
        this.f69276e = str2;
    }

    private final boolean b(String str, String str2) {
        int size = getParameters().size();
        if (size == 0) {
            return false;
        }
        if (size != 1) {
            List<HeaderValueParam> parameters = getParameters();
            if ((parameters instanceof Collection) && parameters.isEmpty()) {
                return false;
            }
            for (HeaderValueParam headerValueParam : parameters) {
                if (!j.equals(headerValueParam.getName(), str, true) || !j.equals(headerValueParam.getValue(), str2, true)) {
                }
            }
            return false;
        }
        HeaderValueParam headerValueParam2 = getParameters().get(0);
        if (!j.equals(headerValueParam2.getName(), str, true) || !j.equals(headerValueParam2.getValue(), str2, true)) {
            return false;
        }
        return true;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof ContentType) {
            ContentType contentType = (ContentType) obj;
            if (j.equals(this.f69275d, contentType.f69275d, true) && j.equals(this.f69276e, contentType.f69276e, true) && Intrinsics.areEqual(getParameters(), contentType.getParameters())) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final String getContentSubtype() {
        return this.f69276e;
    }

    @NotNull
    public final String getContentType() {
        return this.f69275d;
    }

    public int hashCode() {
        String str = this.f69275d;
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        int iHashCode = lowerCase.hashCode();
        String lowerCase2 = this.f69276e.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return iHashCode + (iHashCode * 31) + lowerCase2.hashCode() + (getParameters().hashCode() * 31);
    }

    public final boolean match(@NotNull ContentType pattern) {
        boolean zEquals;
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        if (!Intrinsics.areEqual(pattern.f69275d, ProxyConfig.MATCH_ALL_SCHEMES) && !j.equals(pattern.f69275d, this.f69275d, true)) {
            return false;
        }
        if (!Intrinsics.areEqual(pattern.f69276e, ProxyConfig.MATCH_ALL_SCHEMES) && !j.equals(pattern.f69276e, this.f69276e, true)) {
            return false;
        }
        for (HeaderValueParam headerValueParam : pattern.getParameters()) {
            String strComponent1 = headerValueParam.component1();
            String strComponent2 = headerValueParam.component2();
            if (Intrinsics.areEqual(strComponent1, ProxyConfig.MATCH_ALL_SCHEMES)) {
                if (!Intrinsics.areEqual(strComponent2, ProxyConfig.MATCH_ALL_SCHEMES)) {
                    List<HeaderValueParam> parameters = getParameters();
                    if (!(parameters instanceof Collection) || !parameters.isEmpty()) {
                        Iterator<T> it = parameters.iterator();
                        while (it.hasNext()) {
                            if (j.equals(((HeaderValueParam) it.next()).getValue(), strComponent2, true)) {
                            }
                        }
                    }
                    zEquals = false;
                }
                zEquals = true;
                break;
            }
            String strParameter = parameter(strComponent1);
            if (!Intrinsics.areEqual(strComponent2, ProxyConfig.MATCH_ALL_SCHEMES)) {
                zEquals = j.equals(strParameter, strComponent2, true);
            } else {
                if (strParameter != null) {
                    zEquals = true;
                    break;
                    break;
                }
                zEquals = false;
            }
            if (!zEquals) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public final ContentType withParameter(@NotNull String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        return b(name, value) ? this : new ContentType(this.f69275d, this.f69276e, a(), b0.plus((Collection<? extends HeaderValueParam>) getParameters(), new HeaderValueParam(name, value)));
    }

    @NotNull
    public final ContentType withoutParameters() {
        if (getParameters().isEmpty()) {
            return this;
        }
        return new ContentType(this.f69275d, this.f69276e, null, 4, null);
    }

    public /* synthetic */ ContentType(String str, String str2, List list, int i10, l lVar) {
        this(str, str2, (i10 & 4) != 0 ? b0.emptyList() : list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ContentType(@NotNull String contentType, @NotNull String contentSubtype, @NotNull List<HeaderValueParam> parameters) {
        this(contentType, contentSubtype, contentType + '/' + contentSubtype, parameters);
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(contentSubtype, "contentSubtype");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
    }

    public final boolean match(@NotNull String pattern) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        return match(f69273f.parse(pattern));
    }
}

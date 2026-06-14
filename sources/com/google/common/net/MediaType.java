package com.google.common.net;

import androidx.webkit.ProxyConfig;
import com.google.common.base.Ascii;
import com.google.common.base.CharMatcher;
import com.google.common.base.Joiner;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.d;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimaps;
import com.google.common.collect.e4;
import com.google.common.collect.m4;
import com.google.common.collect.z5;
import com.google.common.net.MediaType;
import com.ironsource.C3411b4;
import com.ironsource.D5;
import com.tapjoy.TJAdUnitConstants;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class MediaType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f27987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f27988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ImmutableListMultimap f27989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f27990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f27991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Optional f27992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ImmutableListMultimap f27929g = ImmutableListMultimap.of(D5.M, Ascii.toLowerCase(StandardCharsets.UTF_8.name()));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final CharMatcher f27932h = CharMatcher.ascii().and(CharMatcher.javaIsoControl().negate()).and(CharMatcher.isNot(' ')).and(CharMatcher.noneOf("()<>@,;:\\\"/[]?="));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final CharMatcher f27935i = CharMatcher.ascii().and(CharMatcher.noneOf("\"\\\r"));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final CharMatcher f27938j = CharMatcher.anyOf(" \t\r\n");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Map f27941k = Maps.newHashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final MediaType f27944l = f(ProxyConfig.MATCH_ALL_SCHEMES, ProxyConfig.MATCH_ALL_SCHEMES);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final MediaType f27947m = f("text", ProxyConfig.MATCH_ALL_SCHEMES);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final MediaType f27950n = f("image", ProxyConfig.MATCH_ALL_SCHEMES);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final MediaType f27953o = f("audio", ProxyConfig.MATCH_ALL_SCHEMES);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final MediaType f27956p = f("video", ProxyConfig.MATCH_ALL_SCHEMES);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final MediaType f27959q = f("application", ProxyConfig.MATCH_ALL_SCHEMES);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final MediaType f27962r = f("font", ProxyConfig.MATCH_ALL_SCHEMES);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final MediaType f27965s = g("text", "cache-manifest");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final MediaType f27968t = g("text", "css");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final MediaType f27971u = g("text", "csv");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final MediaType f27974v = g("text", TJAdUnitConstants.String.HTML);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final MediaType f27977w = g("text", "calendar");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final MediaType f27980x = g("text", "markdown");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final MediaType f27983y = g("text", "plain");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final MediaType f27985z = g("text", "javascript");
    public static final MediaType A = g("text", "tab-separated-values");
    public static final MediaType B = g("text", "vcard");
    public static final MediaType C = g("text", "vnd.wap.wml");
    public static final MediaType D = g("text", "xml");
    public static final MediaType E = g("text", "vtt");
    public static final MediaType F = f("image", "bmp");
    public static final MediaType G = f("image", "x-canon-crw");
    public static final MediaType H = f("image", "gif");
    public static final MediaType I = f("image", "vnd.microsoft.icon");
    public static final MediaType J = f("image", "jpeg");
    public static final MediaType K = f("image", "png");
    public static final MediaType L = f("image", "vnd.adobe.photoshop");
    public static final MediaType M = g("image", "svg+xml");
    public static final MediaType N = f("image", "tiff");
    public static final MediaType O = f("image", "webp");
    public static final MediaType P = f("image", "heif");
    public static final MediaType Q = f("image", "jp2");
    public static final MediaType R = f("audio", "mp4");
    public static final MediaType S = f("audio", "mpeg");
    public static final MediaType T = f("audio", "ogg");
    public static final MediaType U = f("audio", "webm");
    public static final MediaType V = f("audio", "l16");
    public static final MediaType W = f("audio", "l24");
    public static final MediaType X = f("audio", "basic");
    public static final MediaType Y = f("audio", "aac");
    public static final MediaType Z = f("audio", "vorbis");

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final MediaType f27917a0 = f("audio", "x-ms-wma");

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final MediaType f27919b0 = f("audio", "x-ms-wax");

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final MediaType f27921c0 = f("audio", "vnd.rn-realaudio");

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final MediaType f27923d0 = f("audio", "vnd.wave");

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final MediaType f27925e0 = f("video", "mp4");

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final MediaType f27927f0 = f("video", "mpeg");

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final MediaType f27930g0 = f("video", "ogg");

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final MediaType f27933h0 = f("video", "quicktime");

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final MediaType f27936i0 = f("video", "webm");

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final MediaType f27939j0 = f("video", "x-ms-wmv");

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final MediaType f27942k0 = f("video", "x-flv");

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final MediaType f27945l0 = f("video", "3gpp");

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final MediaType f27948m0 = f("video", "3gpp2");

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final MediaType f27951n0 = g("application", "xml");

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final MediaType f27954o0 = g("application", "atom+xml");

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final MediaType f27957p0 = f("application", "x-bzip2");

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final MediaType f27960q0 = g("application", "dart");

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final MediaType f27963r0 = f("application", "vnd.apple.pkpass");

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final MediaType f27966s0 = f("application", "vnd.ms-fontobject");

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final MediaType f27969t0 = f("application", "epub+zip");

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final MediaType f27972u0 = f("application", "x-www-form-urlencoded");

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final MediaType f27975v0 = f("application", "pkcs12");

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final MediaType f27978w0 = f("application", "binary");

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final MediaType f27981x0 = f("application", "geo+json");

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final MediaType f27984y0 = f("application", "x-gzip");

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final MediaType f27986z0 = f("application", "hal+json");
    public static final MediaType A0 = g("application", "javascript");
    public static final MediaType B0 = f("application", "jose");
    public static final MediaType C0 = f("application", "jose+json");
    public static final MediaType D0 = g("application", "json");
    public static final MediaType E0 = f("application", "jwt");
    public static final MediaType F0 = g("application", "manifest+json");
    public static final MediaType G0 = f("application", "vnd.google-earth.kml+xml");
    public static final MediaType H0 = f("application", "vnd.google-earth.kmz");
    public static final MediaType I0 = f("application", "mbox");
    public static final MediaType J0 = f("application", "x-apple-aspen-config");
    public static final MediaType K0 = f("application", "vnd.ms-excel");
    public static final MediaType L0 = f("application", "vnd.ms-outlook");
    public static final MediaType M0 = f("application", "vnd.ms-powerpoint");
    public static final MediaType N0 = f("application", "msword");
    public static final MediaType O0 = f("application", "dash+xml");
    public static final MediaType P0 = f("application", "wasm");
    public static final MediaType Q0 = f("application", "x-nacl");
    public static final MediaType R0 = f("application", "x-pnacl");
    public static final MediaType S0 = f("application", "octet-stream");
    public static final MediaType T0 = f("application", "ogg");
    public static final MediaType U0 = f("application", "vnd.openxmlformats-officedocument.wordprocessingml.document");
    public static final MediaType V0 = f("application", "vnd.openxmlformats-officedocument.presentationml.presentation");
    public static final MediaType W0 = f("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet");
    public static final MediaType X0 = f("application", "vnd.oasis.opendocument.graphics");
    public static final MediaType Y0 = f("application", "vnd.oasis.opendocument.presentation");
    public static final MediaType Z0 = f("application", "vnd.oasis.opendocument.spreadsheet");

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public static final MediaType f27918a1 = f("application", "vnd.oasis.opendocument.text");

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public static final MediaType f27920b1 = g("application", "opensearchdescription+xml");

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public static final MediaType f27922c1 = f("application", "pdf");

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public static final MediaType f27924d1 = f("application", "postscript");

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public static final MediaType f27926e1 = f("application", "protobuf");

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public static final MediaType f27928f1 = g("application", "rdf+xml");

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public static final MediaType f27931g1 = g("application", "rtf");

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public static final MediaType f27934h1 = f("application", "font-sfnt");

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final MediaType f27937i1 = f("application", "x-shockwave-flash");

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public static final MediaType f27940j1 = f("application", "vnd.sketchup.skp");

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public static final MediaType f27943k1 = g("application", "soap+xml");

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public static final MediaType f27946l1 = f("application", "x-tar");

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public static final MediaType f27949m1 = f("application", "font-woff");

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public static final MediaType f27952n1 = f("application", "font-woff2");

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public static final MediaType f27955o1 = g("application", "xhtml+xml");

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static final MediaType f27958p1 = g("application", "xrd+xml");

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public static final MediaType f27961q1 = f("application", "zip");

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public static final MediaType f27964r1 = f("font", "collection");

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public static final MediaType f27967s1 = f("font", "otf");

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    public static final MediaType f27970t1 = f("font", "sfnt");

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public static final MediaType f27973u1 = f("font", "ttf");

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public static final MediaType f27976v1 = f("font", "woff");

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public static final MediaType f27979w1 = f("font", "woff2");

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private static final Joiner.d f27982x1 = Joiner.on("; ").withKeyValueSeparator(C3411b4.j.f36696b);

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f27993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f27994b = 0;

        a(String str) {
            this.f27993a = str;
        }

        char a(char c10) {
            Preconditions.checkState(e());
            Preconditions.checkState(f() == c10);
            this.f27994b++;
            return c10;
        }

        char b(CharMatcher charMatcher) {
            Preconditions.checkState(e());
            char cF = f();
            Preconditions.checkState(charMatcher.matches(cF));
            this.f27994b++;
            return cF;
        }

        String c(CharMatcher charMatcher) {
            int i10 = this.f27994b;
            String strD = d(charMatcher);
            Preconditions.checkState(this.f27994b != i10);
            return strD;
        }

        String d(CharMatcher charMatcher) {
            Preconditions.checkState(e());
            int i10 = this.f27994b;
            this.f27994b = charMatcher.negate().indexIn(this.f27993a, i10);
            return e() ? this.f27993a.substring(i10, this.f27994b) : this.f27993a.substring(i10);
        }

        boolean e() {
            int i10 = this.f27994b;
            return i10 >= 0 && i10 < this.f27993a.length();
        }

        char f() {
            Preconditions.checkState(e());
            return this.f27993a.charAt(this.f27994b);
        }
    }

    private MediaType(String str, String str2, ImmutableListMultimap immutableListMultimap) {
        this.f27987a = str;
        this.f27988b = str2;
        this.f27989c = immutableListMultimap;
    }

    private static MediaType b(MediaType mediaType) {
        f27941k.put(mediaType, mediaType);
        return mediaType;
    }

    private String c() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f27987a);
        sb2.append('/');
        sb2.append(this.f27988b);
        if (!this.f27989c.isEmpty()) {
            sb2.append("; ");
            f27982x1.appendTo(sb2, (Iterable<? extends Map.Entry<?, ?>>) Multimaps.transformValues((e4) this.f27989c, new d() { // from class: k3.a
                @Override // com.google.common.base.d
                public final Object apply(Object obj) {
                    return MediaType.i((String) obj);
                }
            }).entries());
        }
        return sb2.toString();
    }

    public static MediaType create(String str, String str2) {
        MediaType mediaTypeE = e(str, str2, ImmutableListMultimap.of());
        mediaTypeE.f27992f = Optional.absent();
        return mediaTypeE;
    }

    private static void d(a aVar, char c10) {
        CharMatcher charMatcher = f27938j;
        aVar.d(charMatcher);
        aVar.a(c10);
        aVar.d(charMatcher);
    }

    private static MediaType e(String str, String str2, m4 m4Var) {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(str2);
        Preconditions.checkNotNull(m4Var);
        String strK = k(str);
        String strK2 = k(str2);
        Preconditions.checkArgument(!ProxyConfig.MATCH_ALL_SCHEMES.equals(strK) || ProxyConfig.MATCH_ALL_SCHEMES.equals(strK2), "A wildcard type cannot be used with a non-wildcard subtype");
        ImmutableListMultimap.a aVarBuilder = ImmutableListMultimap.builder();
        for (Map.Entry<Object, Object> entry : m4Var.entries()) {
            String strK3 = k((String) entry.getKey());
            aVarBuilder.put((Object) strK3, (Object) j(strK3, (String) entry.getValue()));
        }
        MediaType mediaType = new MediaType(strK, strK2, aVarBuilder.build());
        return (MediaType) MoreObjects.firstNonNull((MediaType) f27941k.get(mediaType), mediaType);
    }

    private static MediaType f(String str, String str2) {
        MediaType mediaTypeB = b(new MediaType(str, str2, ImmutableListMultimap.of()));
        mediaTypeB.f27992f = Optional.absent();
        return mediaTypeB;
    }

    private static MediaType g(String str, String str2) {
        MediaType mediaTypeB = b(new MediaType(str, str2, f27929g));
        mediaTypeB.f27992f = Optional.of(StandardCharsets.UTF_8);
        return mediaTypeB;
    }

    private static String h(String str) {
        StringBuilder sb2 = new StringBuilder(str.length() + 16);
        sb2.append('\"');
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '\r' || cCharAt == '\\' || cCharAt == '\"') {
                sb2.append('\\');
            }
            sb2.append(cCharAt);
        }
        sb2.append('\"');
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String i(String str) {
        return (!f27932h.matchesAllOf(str) || str.isEmpty()) ? h(str) : str;
    }

    private static String j(String str, String str2) {
        Preconditions.checkNotNull(str2);
        Preconditions.checkArgument(CharMatcher.ascii().matchesAllOf(str2), "parameter values must be ASCII: %s", str2);
        return D5.M.equals(str) ? Ascii.toLowerCase(str2) : str2;
    }

    private static String k(String str) {
        Preconditions.checkArgument(f27932h.matchesAllOf(str));
        Preconditions.checkArgument(!str.isEmpty());
        return Ascii.toLowerCase(str);
    }

    private Map l() {
        return Maps.transformValues(this.f27989c.asMap(), new d() { // from class: k3.b
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return ImmutableMultiset.copyOf((Collection) obj);
            }
        });
    }

    public static MediaType parse(String str) {
        String strC;
        Preconditions.checkNotNull(str);
        a aVar = new a(str);
        try {
            CharMatcher charMatcher = f27932h;
            String strC2 = aVar.c(charMatcher);
            d(aVar, '/');
            String strC3 = aVar.c(charMatcher);
            ImmutableListMultimap.a aVarBuilder = ImmutableListMultimap.builder();
            while (aVar.e()) {
                d(aVar, ';');
                CharMatcher charMatcher2 = f27932h;
                String strC4 = aVar.c(charMatcher2);
                d(aVar, D5.T);
                if ('\"' == aVar.f()) {
                    aVar.a('\"');
                    StringBuilder sb2 = new StringBuilder();
                    while ('\"' != aVar.f()) {
                        if ('\\' == aVar.f()) {
                            aVar.a('\\');
                            sb2.append(aVar.b(CharMatcher.ascii()));
                        } else {
                            sb2.append(aVar.c(f27935i));
                        }
                    }
                    strC = sb2.toString();
                    aVar.a('\"');
                } else {
                    strC = aVar.c(charMatcher2);
                }
                aVarBuilder.put((Object) strC4, (Object) strC);
            }
            return e(strC2, strC3, aVarBuilder.build());
        } catch (IllegalStateException e10) {
            throw new IllegalArgumentException("Could not parse '" + str + "'", e10);
        }
    }

    public Optional<Charset> charset() {
        Optional<Charset> optionalAbsent = this.f27992f;
        if (optionalAbsent == null) {
            optionalAbsent = Optional.absent();
            z5 it = this.f27989c.get(D5.M).iterator();
            String str = null;
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (str == null) {
                    optionalAbsent = Optional.of(Charset.forName(str2));
                    str = str2;
                } else if (!str.equals(str2)) {
                    throw new IllegalStateException("Multiple charset values defined: " + str + ", " + str2);
                }
            }
            this.f27992f = optionalAbsent;
        }
        return optionalAbsent;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MediaType)) {
            return false;
        }
        MediaType mediaType = (MediaType) obj;
        return this.f27987a.equals(mediaType.f27987a) && this.f27988b.equals(mediaType.f27988b) && l().equals(mediaType.l());
    }

    public boolean hasWildcard() {
        return ProxyConfig.MATCH_ALL_SCHEMES.equals(this.f27987a) || ProxyConfig.MATCH_ALL_SCHEMES.equals(this.f27988b);
    }

    public int hashCode() {
        int i10 = this.f27991e;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = Objects.hashCode(this.f27987a, this.f27988b, l());
        this.f27991e = iHashCode;
        return iHashCode;
    }

    public boolean is(MediaType mediaType) {
        return (mediaType.f27987a.equals(ProxyConfig.MATCH_ALL_SCHEMES) || mediaType.f27987a.equals(this.f27987a)) && (mediaType.f27988b.equals(ProxyConfig.MATCH_ALL_SCHEMES) || mediaType.f27988b.equals(this.f27988b)) && this.f27989c.entries().containsAll(mediaType.f27989c.entries());
    }

    public ImmutableListMultimap<String, String> parameters() {
        return this.f27989c;
    }

    public String subtype() {
        return this.f27988b;
    }

    public String toString() {
        String str = this.f27990d;
        if (str != null) {
            return str;
        }
        String strC = c();
        this.f27990d = strC;
        return strC;
    }

    public String type() {
        return this.f27987a;
    }

    public MediaType withCharset(Charset charset) {
        Preconditions.checkNotNull(charset);
        MediaType mediaTypeWithParameter = withParameter(D5.M, charset.name());
        mediaTypeWithParameter.f27992f = Optional.of(charset);
        return mediaTypeWithParameter;
    }

    public MediaType withParameter(String str, String str2) {
        return withParameters(str, ImmutableSet.of(str2));
    }

    public MediaType withParameters(m4 m4Var) {
        return e(this.f27987a, this.f27988b, m4Var);
    }

    public MediaType withoutParameters() {
        return this.f27989c.isEmpty() ? this : create(this.f27987a, this.f27988b);
    }

    public MediaType withParameters(String str, Iterable<String> iterable) {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(iterable);
        String strK = k(str);
        ImmutableListMultimap.a aVarBuilder = ImmutableListMultimap.builder();
        z5 it = this.f27989c.entries().iterator();
        while (it.hasNext()) {
            String str2 = (String) ((Map.Entry) it.next()).getKey();
            if (!strK.equals(str2)) {
                aVarBuilder.put((Object) str2, r2.getValue());
            }
        }
        Iterator<String> it2 = iterable.iterator();
        while (it2.hasNext()) {
            aVarBuilder.put((Object) strK, (Object) j(strK, it2.next()));
        }
        MediaType mediaType = new MediaType(this.f27987a, this.f27988b, aVarBuilder.build());
        if (!strK.equals(D5.M)) {
            mediaType.f27992f = this.f27992f;
        }
        return (MediaType) MoreObjects.firstNonNull((MediaType) f27941k.get(mediaType), mediaType);
    }
}

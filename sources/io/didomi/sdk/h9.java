package io.didomi.sdk;

import io.didomi.sdk.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class h9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n0 f65959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final od f65960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, ? extends Map<String, String>> f65961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, ? extends Map<String, String>> f65962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, ? extends Map<String, String>> f65963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, String> f65964f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65965g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final Map<String, String> f65966h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final Map<String, Set<String>> f65967i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final Map<String, String> f65968j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65969k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f65970l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private Locale f65971m;

    static final class a extends Lambda implements oc.a {
        a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return h9.this.f65959a.b().d().a();
        }
    }

    static final class b extends Lambda implements oc.a {
        b() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<String> invoke() {
            h9 h9Var = h9.this;
            Set<String> setA = h9Var.a(h9Var.f65959a.b().d().b());
            Set<String> setA2 = h9.this.f65959a.i().f().a();
            ArrayList arrayList = new ArrayList();
            for (Object obj : setA) {
                if (n9.f66903a.a(setA2, (String) obj)) {
                    arrayList.add(obj);
                }
            }
            return kotlin.collections.b0.toSet(arrayList);
        }
    }

    public h9(@NotNull n0 configurationRepository, @NotNull od resourcesHelper, @NotNull DidomiInitializeParameters initializeParameters) {
        Intrinsics.checkNotNullParameter(configurationRepository, "configurationRepository");
        Intrinsics.checkNotNullParameter(resourcesHelper, "resourcesHelper");
        Intrinsics.checkNotNullParameter(initializeParameters, "initializeParameters");
        this.f65959a = configurationRepository;
        this.f65960b = resourcesHelper;
        this.f65965g = kotlin.g.lazy(new a());
        this.f65966h = configurationRepository.i().f().b();
        this.f65967i = configurationRepository.i().f().e();
        this.f65968j = configurationRepository.i().f().d();
        this.f65969k = kotlin.g.lazy(new b());
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        this.f65971m = locale;
        j();
        h();
        String str = initializeParameters.languageCode;
        if (str != null) {
            g(str);
        }
    }

    private Set<String> d() {
        return (Set) this.f65969k.getValue();
    }

    private void h() {
        this.f65962d = a();
        this.f65963e = this.f65959a.b().i();
        Map<String, ? extends Map<String, String>> map = this.f65962d;
        Map<String, ? extends Map<String, String>> map2 = null;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("distributedTexts");
            map = null;
        }
        Map<String, ? extends Map<String, String>> mutableMap = kotlin.collections.o0.toMutableMap(map);
        Map<String, ? extends Map<String, String>> map3 = this.f65963e;
        if (map3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textsConfiguration");
        } else {
            map2 = map3;
        }
        mutableMap.putAll(map2);
        this.f65961c = mutableMap;
        this.f65964f = b();
    }

    private void j() {
        n9 n9Var = n9.f66903a;
        boolean zA = n9Var.a(d(), c());
        String strA = n9Var.a(d(), this.f65966h, this.f65967i, this.f65968j, Locale.getDefault());
        if (strA == null) {
            strA = "";
        }
        if (he.g(strA)) {
            e(strA);
            return;
        }
        if (zA) {
            e(c());
        } else if (d().isEmpty()) {
            e(this.f65959a.i().f().c());
        } else {
            e((String) kotlin.collections.b0.first(d()));
        }
    }

    @NotNull
    public String b(@Nullable Map<String, String> map, @NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String strA = a(map);
        return strA == null ? a(this, key, null, null, null, 14, null) : strA;
    }

    @NotNull
    public String c() {
        return (String) this.f65965g.getValue();
    }

    @NotNull
    public String e() {
        return o9.a(g(), this.f65967i);
    }

    @NotNull
    public String f() {
        String str = this.f65970l;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectedLanguageCode");
        return null;
    }

    @NotNull
    public Locale g() {
        return this.f65971m;
    }

    public void i() {
        j();
        h();
    }

    private String c(Map<String, String> map, String str) {
        String str2;
        String strB = n9.f66903a.b(str);
        if (!Intrinsics.areEqual(strB, str)) {
            String str3 = this.f65966h.get(strB);
            if (str3 != null) {
                if (map != null) {
                    str2 = map.get(strB + "-" + str3);
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                    return str2;
                }
            }
            if (map != null) {
                return map.get(strB);
            }
        }
        return null;
    }

    private String d(Map<String, String> map, String str) {
        if (d(str)) {
            String strB = n9.f66903a.b(str);
            if (map != null) {
                return map.get(strB);
            }
        }
        return null;
    }

    private void e(String str) {
        a(n9.f66903a.a(str));
        f(str);
    }

    protected void a(@NotNull Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "<set-?>");
        this.f65971m = locale;
    }

    @NotNull
    public String b(@NotNull String locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        String strB = n9.f66903a.b(locale);
        String str = this.f65966h.get(strB);
        if (str == null) {
            return strB;
        }
        return strB + "-" + str;
    }

    public void f(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f65970l = str;
    }

    @NotNull
    public g9 g(@NotNull String languageCode) {
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        if (!he.g(languageCode)) {
            Log.e$default("Error, language '" + languageCode + "' doesn't fit the requested format", null, 2, null);
            return g9.f65855a;
        }
        n9 n9Var = n9.f66903a;
        String strA = n9Var.a(d(), this.f65959a.i().f().b(), this.f65967i, this.f65959a.i().f().d(), n9Var.a(languageCode));
        if (strA == null) {
            strA = "";
        }
        if (!he.g(strA)) {
            Log.e$default("Error, language '" + languageCode + "' is not supported or not enabled.", null, 2, null);
            return g9.f65856b;
        }
        try {
            e(strA);
            h();
            return g9.f65857c;
        } catch (Exception unused) {
            Log.e$default("Error, language '" + strA + "' is not supported.", null, 2, null);
            i();
            return g9.f65856b;
        }
    }

    @NotNull
    public String a(@NotNull String language) {
        Intrinsics.checkNotNullParameter(language, "language");
        String str = this.f65966h.get(language);
        if (str == null || str.length() == 0) {
            return language;
        }
        return language + "-" + str;
    }

    public static /* synthetic */ String a(h9 h9Var, Map map, ie ieVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCustomTranslation");
        }
        if ((i10 & 2) != 0) {
            ieVar = ie.f66101a;
        }
        return h9Var.a((Map<String, String>) map, ieVar);
    }

    private boolean d(String str) {
        String strB = n9.f66903a.b(str);
        return Intrinsics.areEqual(str, strB + "-" + this.f65966h.get(strB));
    }

    @NotNull
    public String b(@NotNull String key, @NotNull ie transform, @Nullable Map<String, String> map) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(transform, "transform");
        String strA = a(key, transform, map);
        if (strA == null) {
            strA = a(key, transform, map, e());
            if (kotlin.text.j.isBlank(strA)) {
                strA = null;
            }
            if (strA == null) {
                String strA2 = a(key, transform, map, c());
                String str = kotlin.text.j.isBlank(strA2) ? null : strA2;
                return str == null ? key : str;
            }
        }
        return strA;
    }

    @NotNull
    public String a(@Nullable Map<String, String> map, @NotNull ie transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        String strA = a(map);
        String strA2 = null;
        Map<String, String> map2 = null;
        if (strA != null) {
            Map<String, String> map3 = this.f65964f;
            if (map3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("macros");
            } else {
                map2 = map3;
            }
            strA2 = a(strA, map2, transform);
        }
        return strA2 == null ? "" : strA2;
    }

    @Nullable
    public Map<String, String> c(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, ? extends Map<String, String>> map = this.f65961c;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consolidatedTexts");
            map = null;
        }
        return map.get(key);
    }

    private Map<String, String> b() {
        n.a aVarA = this.f65959a.b().a();
        return kotlin.collections.o0.mapOf(TuplesKt.to("{privacyPolicyURL}", aVarA.l()), TuplesKt.to("{websiteName}", aVarA.j()), TuplesKt.to("\"{website_name}\"", aVarA.j()));
    }

    public static /* synthetic */ String a(h9 h9Var, Map map, String str, ie ieVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCustomTranslationWithDefault");
        }
        if ((i10 & 4) != 0) {
            ieVar = ie.f66101a;
        }
        return h9Var.a((Map<String, String>) map, str, ieVar);
    }

    @NotNull
    public String a(@Nullable Map<String, String> map, @NotNull String key, @NotNull ie transform) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(transform, "transform");
        String strA = a(map);
        if (strA != null) {
            Map<String, String> map2 = this.f65964f;
            if (map2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("macros");
                map2 = null;
            }
            String strA2 = a(strA, map2, transform);
            if (strA2 != null) {
                return strA2;
            }
        }
        return a(this, key, transform, null, null, 12, null);
    }

    private Map<String, String> b(Map<String, String> map) {
        Map<String, String> map2 = this.f65964f;
        if (map2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("macros");
            map2 = null;
        }
        Map<String, String> mutableMap = kotlin.collections.o0.toMutableMap(map2);
        if (map != null && !map.isEmpty()) {
            mutableMap.putAll(map);
        }
        return mutableMap;
    }

    private String a(Map<String, String> map) {
        String strA = a(map, f());
        return strA == null ? a(map, c()) : strA;
    }

    private String a(Map<String, String> map, String str) {
        String str2;
        if (map != null && (str2 = map.get(str)) != null) {
            return str2;
        }
        String strD = d(map, str);
        return strD == null ? c(map, str) : strD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String a(h9 h9Var, String str, ie ieVar, Map map, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTranslatedText");
        }
        if ((i10 & 2) != 0) {
            ieVar = ie.f66101a;
        }
        if ((i10 & 4) != 0) {
            map = null;
        }
        return h9Var.b(str, ieVar, map);
    }

    private String a(String str, ie ieVar, Map<String, String> map) {
        Map<String, String> mapC = c(str);
        if (mapC != null) {
            String strA = a(mapC, ieVar);
            if (kotlin.text.j.isBlank(strA)) {
                strA = null;
            }
            if (strA != null) {
                if (map == null) {
                    map = kotlin.collections.o0.emptyMap();
                }
                return a(strA, map, ieVar);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String a(h9 h9Var, String str, ie ieVar, Map map, String str2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTranslation");
        }
        if ((i10 & 2) != 0) {
            ieVar = ie.f66101a;
        }
        if ((i10 & 4) != 0) {
            map = null;
        }
        if ((i10 & 8) != 0) {
            str2 = h9Var.e();
        }
        return h9Var.a(str, ieVar, map, str2);
    }

    @NotNull
    public String a(@Nullable String str, @NotNull ie transform, @Nullable Map<String, String> map, @NotNull String language) {
        String strA;
        Intrinsics.checkNotNullParameter(transform, "transform");
        Intrinsics.checkNotNullParameter(language, "language");
        if (str != null && !kotlin.text.j.isBlank(str)) {
            String strA2 = this.f65960b.a(str, language);
            return (strA2 == null || (strA = a(strA2, b(map), transform)) == null) ? str : strA;
        }
        return "";
    }

    private Map<String, Map<String, String>> a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        n.f.a aVarB = this.f65959a.b().f().b();
        Map<String, String> mapA = aVarB.a();
        if (mapA == null) {
            mapA = kotlin.collections.o0.emptyMap();
        }
        Pair pair = TuplesKt.to("preferences.content.agreeToAll", mapA);
        Map<String, String> mapD = aVarB.d();
        if (mapD == null) {
            mapD = kotlin.collections.o0.emptyMap();
        }
        Pair pair2 = TuplesKt.to("preferences.content.disagreeToAll", mapD);
        Map<String, String> mapG = aVarB.g();
        if (mapG == null) {
            mapG = kotlin.collections.o0.emptyMap();
        }
        Pair pair3 = TuplesKt.to("preferences.content.save", mapG);
        Map<String, String> mapJ = aVarB.j();
        if (mapJ == null) {
            mapJ = kotlin.collections.o0.emptyMap();
        }
        Pair pair4 = TuplesKt.to("preferences.content.text", mapJ);
        Map<String, String> mapL = aVarB.l();
        if (mapL == null) {
            mapL = kotlin.collections.o0.emptyMap();
        }
        Pair pair5 = TuplesKt.to("preferences.content.title", mapL);
        Map<String, String> mapK = aVarB.k();
        if (mapK == null) {
            mapK = kotlin.collections.o0.emptyMap();
        }
        Pair pair6 = TuplesKt.to("preferences.content.textVendors", mapK);
        Map<String, String> mapI = aVarB.i();
        if (mapI == null) {
            mapI = kotlin.collections.o0.emptyMap();
        }
        linkedHashMap.putAll(kotlin.collections.o0.mapOf(pair, pair2, pair3, pair4, pair5, pair6, TuplesKt.to("preferences.content.subTextVendors", mapI)));
        n.e.b bVarA = this.f65959a.b().e().a();
        linkedHashMap.putAll(kotlin.collections.o0.mapOf(TuplesKt.to("notice.content.notice", bVarA.d()), TuplesKt.to("notice.content.dismiss", bVarA.a()), TuplesKt.to("notice.content.deny", bVarA.b()), TuplesKt.to("notice.content.learnMore", bVarA.c()), TuplesKt.to("notice.content.privacyPolicy", bVarA.e())));
        return linkedHashMap;
    }

    private String a(String str, Map<String, String> map, ie ieVar) {
        if (kotlin.text.j.isBlank(str)) {
            return "";
        }
        String strReplace$default = str;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (value != null && !kotlin.text.j.isBlank(value)) {
                strReplace$default = kotlin.text.j.replace$default(kotlin.text.j.replace$default(strReplace$default, "%" + key, value, false, 4, (Object) null), key, value, false, 4, (Object) null);
            }
        }
        return he.a(strReplace$default, ieVar, g());
    }

    public void a(int i10, int i11, int i12) {
        Map<String, String> map = this.f65964f;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("macros");
            map = null;
        }
        Map<String, String> mutableMap = kotlin.collections.o0.toMutableMap(map);
        mutableMap.put("{numberOfPartners}", String.valueOf(i10));
        mutableMap.put("{numberOfIABPartners}", String.valueOf(i11));
        mutableMap.put("{numberOfNonIABPartners}", String.valueOf(i12));
        this.f65964f = mutableMap;
    }

    @NotNull
    public Set<String> a(@NotNull Set<String> languages) {
        Intrinsics.checkNotNullParameter(languages, "languages");
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.collectionSizeOrDefault(languages, 10));
        Iterator<T> it = languages.iterator();
        while (it.hasNext()) {
            arrayList.add(a((String) it.next()));
        }
        return kotlin.collections.b0.toSet(arrayList);
    }
}

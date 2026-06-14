package io.didomi.sdk;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class n9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final n9 f66903a = new n9();

    private n9() {
    }

    public final boolean a(@Nullable Set<String> set, @Nullable String str) {
        if (set == null || set.isEmpty() || str == null || kotlin.text.j.isBlank(str) || ((set instanceof Collection) && set.isEmpty())) {
            return false;
        }
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            if (f66903a.b((String) it.next(), str)) {
                return true;
            }
        }
        return false;
    }

    public final boolean b(@Nullable String str, @Nullable String str2) {
        if (str != null && !kotlin.text.j.isBlank(str) && str2 != null && !kotlin.text.j.isBlank(str2)) {
            if (kotlin.text.j.equals(str, str2, true)) {
                return true;
            }
            fd fdVar = fd.f65735a;
            if (kotlin.text.j.equals(fdVar.e().replace(str, "-"), fdVar.e().replace(str2, "-"), true)) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final String a(@NotNull Set<String> locales, @NotNull Map<String, String> defaultCountries, @NotNull Map<String, ? extends Set<String>> supportedScripts, @NotNull Map<String, String> fallbackCodes, @Nullable Locale locale) {
        Intrinsics.checkNotNullParameter(locales, "locales");
        Intrinsics.checkNotNullParameter(defaultCountries, "defaultCountries");
        Intrinsics.checkNotNullParameter(supportedScripts, "supportedScripts");
        Intrinsics.checkNotNullParameter(fallbackCodes, "fallbackCodes");
        Object obj = null;
        String language = locale != null ? locale.getLanguage() : null;
        String str = defaultCountries.get(language);
        String str2 = fallbackCodes.get(language);
        if (locales.isEmpty() || locale == null) {
            return null;
        }
        if (!locales.isEmpty()) {
            Iterator<T> it = locales.iterator();
            while (it.hasNext()) {
                if (f66903a.b((String) it.next(), o9.a(locale, supportedScripts))) {
                    Iterator<T> it2 = locales.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        if (f66903a.b((String) next, o9.a(locale, supportedScripts))) {
                            obj = next;
                            break;
                        }
                    }
                    return (String) obj;
                }
            }
        }
        if (!defaultCountries.isEmpty() && str != null && !kotlin.text.j.isBlank(str)) {
            if (a(locales, language + "-" + str)) {
                return language + "-" + str;
            }
        }
        if (str2 != null && !kotlin.text.j.isBlank(str2) && a(locales, str2)) {
            return str2;
        }
        String language2 = locale.getLanguage();
        Intrinsics.checkNotNullExpressionValue(language2, "getLanguage(...)");
        return b(locales, language2);
    }

    @NotNull
    public final String b(@NotNull String locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        return fd.f65735a.e().split(locale, 0).get(0);
    }

    private final String b(Set<String> set, String str) {
        Object next;
        Iterator<T> it = set.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.text.j.equals((String) next, fd.f65735a.e().split(str, 0).get(0), true)) {
                break;
            }
        }
        return (String) next;
    }

    @NotNull
    public final Locale a(@Nullable String str) {
        if (!he.g(str)) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            return locale;
        }
        Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
        fd fdVar = fd.f65735a;
        if (fdVar.e().containsMatchIn(str)) {
            List<String> listSplit = fdVar.e().split(str, 0);
            String str2 = listSplit.get(0);
            Locale ENGLISH = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
            String lowerCase = str2.toLowerCase(ENGLISH);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return a(lowerCase, listSplit.get(1));
        }
        return new Locale(str);
    }

    private final Locale a(String str, String str2) {
        if (he.d(str2)) {
            Locale ENGLISH = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
            String upperCase = str2.toUpperCase(ENGLISH);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return new Locale(str, upperCase);
        }
        if (he.h(str2)) {
            Locale localeBuild = new Locale.Builder().setLanguage(str).setScript(he.m(str2)).build();
            Intrinsics.checkNotNullExpressionValue(localeBuild, "build(...)");
            return localeBuild;
        }
        return new Locale(str);
    }
}

package io.didomi.sdk;

import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class o9 {
    @NotNull
    public static final String a(@NotNull Locale locale, @NotNull Map<String, ? extends Set<String>> supportedScripts) {
        Set<String> set;
        Intrinsics.checkNotNullParameter(locale, "<this>");
        Intrinsics.checkNotNullParameter(supportedScripts, "supportedScripts");
        String language = locale.getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        if (kotlin.text.j.isBlank(language)) {
            return "";
        }
        String script = locale.getScript();
        Intrinsics.checkNotNullExpressionValue(script, "getScript(...)");
        if (!kotlin.text.j.isBlank(script) && (set = supportedScripts.get(locale.getLanguage())) != null && set.contains(locale.getScript())) {
            return locale.getLanguage() + "-" + locale.getScript();
        }
        String country = locale.getCountry();
        Intrinsics.checkNotNullExpressionValue(country, "getCountry(...)");
        if (kotlin.text.j.isBlank(country)) {
            String language2 = locale.getLanguage();
            Intrinsics.checkNotNullExpressionValue(language2, "getLanguage(...)");
            return language2;
        }
        return locale.getLanguage() + "-" + locale.getCountry();
    }
}

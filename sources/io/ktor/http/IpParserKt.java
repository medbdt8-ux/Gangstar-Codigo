package io.ktor.http;

import com.facebook.internal.security.CertificateUtil;
import com.ironsource.C3411b4;
import io.ktor.http.parsing.ParserDslKt;
import io.ktor.http.parsing.PrimitivesKt;
import io.ktor.http.parsing.regex.RegexParserGeneratorKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pa.k;

/* JADX INFO: loaded from: classes10.dex */
public final class IpParserKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final pa.d f69476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final pa.d f69477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final k f69478c;

    static {
        pa.d dVarThen = ParserDslKt.then(ParserDslKt.then(ParserDslKt.then(ParserDslKt.then(ParserDslKt.then(ParserDslKt.then(PrimitivesKt.getDigits(), "."), PrimitivesKt.getDigits()), "."), PrimitivesKt.getDigits()), "."), PrimitivesKt.getDigits());
        f69476a = dVarThen;
        pa.d dVarThen2 = ParserDslKt.then(ParserDslKt.then(C3411b4.j.f36700d, ParserDslKt.atLeastOne(ParserDslKt.or(PrimitivesKt.getHex(), CertificateUtil.DELIMITER))), C3411b4.j.f36702e);
        f69477b = dVarThen2;
        f69478c = RegexParserGeneratorKt.buildRegexParser(ParserDslKt.or(dVarThen, dVarThen2));
    }

    public static final boolean hostIsIp(@NotNull String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return f69478c.match(host);
    }
}

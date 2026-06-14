package io.ktor.client.plugins;

import io.ktor.client.HttpClientConfig;
import io.ktor.util.AttributeKey;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class DefaultResponseValidationKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AttributeKey f68750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final vd.c f68751b;

    static {
        KType kTypeTypeOf;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(kotlin.m.class);
        try {
            kTypeTypeOf = Reflection.typeOf(kotlin.m.class);
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        f68750a = new AttributeKey("ValidateMark", new ua.a(orCreateKotlinClass, kTypeTypeOf));
        f68751b = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.DefaultResponseValidation");
    }

    public static final void addDefaultResponseValidation(@NotNull final HttpClientConfig<?> httpClientConfig) {
        Intrinsics.checkNotNullParameter(httpClientConfig, "<this>");
        HttpCallValidatorKt.HttpResponseValidator(httpClientConfig, new oc.l() { // from class: io.ktor.client.plugins.f
            @Override // oc.l
            public final Object invoke(Object obj) {
                return DefaultResponseValidationKt.b(httpClientConfig, (m) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m b(HttpClientConfig httpClientConfig, m HttpResponseValidator) {
        Intrinsics.checkNotNullParameter(HttpResponseValidator, "$this$HttpResponseValidator");
        HttpResponseValidator.setExpectSuccess$ktor_client_core(httpClientConfig.getExpectSuccess());
        HttpResponseValidator.validateResponse(new DefaultResponseValidationKt$addDefaultResponseValidation$1$1(null));
        return kotlin.m.f77947a;
    }
}

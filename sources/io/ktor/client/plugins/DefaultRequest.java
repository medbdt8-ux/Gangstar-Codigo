package io.ktor.client.plugins;

import io.ktor.client.HttpClient;
import io.ktor.client.engine.HttpClientEngineCapabilityKt;
import io.ktor.client.plugins.DefaultRequest;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.http.ParametersKt;
import io.ktor.http.URLBuilderKt;
import io.ktor.http.URLParserKt;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.AttributesJvmKt;
import io.ktor.util.StringValuesKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class DefaultRequest {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Plugin f68743b = new Plugin(0 == true ? 1 : 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AttributeKey f68744c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final oc.l f68745a;

    public static final class DefaultRequestBuilder implements na.d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final na.x f68746a = new na.x(0, 1, null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final io.ktor.http.d f68747b = new io.ktor.http.d(null, null, 0, null, null, null, null, null, false, 511, null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Attributes f68748c = AttributesJvmKt.Attributes(true);

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map c() {
            return new LinkedHashMap();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.m d(io.ktor.http.d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "<this>");
            return kotlin.m.f77947a;
        }

        public static /* synthetic */ void url$default(DefaultRequestBuilder defaultRequestBuilder, String str, String str2, Integer num, String str3, oc.l lVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            if ((i10 & 4) != 0) {
                num = null;
            }
            if ((i10 & 8) != 0) {
                str3 = null;
            }
            if ((i10 & 16) != 0) {
                lVar = new oc.l() { // from class: io.ktor.client.plugins.d
                    @Override // oc.l
                    public final Object invoke(Object obj2) {
                        return DefaultRequest.DefaultRequestBuilder.d((io.ktor.http.d) obj2);
                    }
                };
            }
            defaultRequestBuilder.url(str, str2, num, str3, lVar);
        }

        @NotNull
        public final Attributes getAttributes() {
            return this.f68748c;
        }

        @Override // na.d0
        @NotNull
        public na.x getHeaders() {
            return this.f68746a;
        }

        @NotNull
        public final String getHost() {
            return this.f68747b.getHost();
        }

        public final int getPort() {
            return this.f68747b.getPort();
        }

        @NotNull
        public final io.ktor.http.d getUrl() {
            return this.f68747b;
        }

        public final void setAttributes(@NotNull oc.l block) {
            Intrinsics.checkNotNullParameter(block, "block");
            block.invoke(this.f68748c);
        }

        public final <T> void setCapability(@NotNull io.ktor.client.engine.e key, @NotNull T capability) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(capability, "capability");
            ((Map) this.f68748c.computeIfAbsent(HttpClientEngineCapabilityKt.getENGINE_CAPABILITIES_KEY(), new oc.a() { // from class: io.ktor.client.plugins.c
                @Override // oc.a
                public final Object invoke() {
                    return DefaultRequest.DefaultRequestBuilder.c();
                }
            })).put(key, capability);
        }

        public final void setHost(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.f68747b.setHost(value);
        }

        public final void setPort(int i10) {
            this.f68747b.setPort(i10);
        }

        public final void unixSocket(@NotNull String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            setCapability(la.a0.f79755a, new la.b0(path));
        }

        public final void url(@NotNull oc.l block) {
            Intrinsics.checkNotNullParameter(block, "block");
            block.invoke(this.f68747b);
        }

        public final void url(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @NotNull oc.l block) {
            Intrinsics.checkNotNullParameter(block, "block");
            URLBuilderKt.set(this.f68747b, str, str2, num, str3, block);
        }

        public final void url(@NotNull String urlString) {
            Intrinsics.checkNotNullParameter(urlString, "urlString");
            URLParserKt.takeFrom(this.f68747b, urlString);
        }
    }

    public static final class Plugin implements HttpClientPlugin {
        public /* synthetic */ Plugin(kotlin.jvm.internal.l lVar) {
            this();
        }

        private final List a(List list, List list2) {
            if (list2.isEmpty()) {
                return list;
            }
            if (list.isEmpty() || ((CharSequence) kotlin.collections.b0.first(list2)).length() == 0) {
                return list2;
            }
            List listCreateListBuilder = kotlin.collections.b0.createListBuilder((list.size() + list2.size()) - 1);
            int size = list.size() - 1;
            for (int i10 = 0; i10 < size; i10++) {
                listCreateListBuilder.add(list.get(i10));
            }
            listCreateListBuilder.addAll(list2);
            return kotlin.collections.b0.build(listCreateListBuilder);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(Url url, io.ktor.http.d dVar) {
            if (dVar.getProtocolOrNull() == null) {
                dVar.setProtocolOrNull(url.getProtocolOrNull());
            }
            if (dVar.getHost().length() > 0) {
                return;
            }
            io.ktor.http.d dVarURLBuilder = URLUtilsKt.URLBuilder(url);
            dVarURLBuilder.setProtocolOrNull(dVar.getProtocolOrNull());
            if (dVar.getPort() != 0) {
                dVarURLBuilder.setPort(dVar.getPort());
            }
            dVarURLBuilder.setEncodedPathSegments(DefaultRequest.f68743b.a(dVarURLBuilder.getEncodedPathSegments(), dVar.getEncodedPathSegments()));
            if (dVar.getEncodedFragment().length() > 0) {
                dVarURLBuilder.setEncodedFragment(dVar.getEncodedFragment());
            }
            na.h0 h0VarParametersBuilder$default = ParametersKt.ParametersBuilder$default(0, 1, null);
            StringValuesKt.appendAll(h0VarParametersBuilder$default, dVarURLBuilder.getEncodedParameters());
            dVarURLBuilder.setEncodedParameters(dVar.getEncodedParameters());
            for (Map.Entry entry : h0VarParametersBuilder$default.entries()) {
                String str = (String) entry.getKey();
                List list = (List) entry.getValue();
                if (!dVarURLBuilder.getEncodedParameters().contains(str)) {
                    dVarURLBuilder.getEncodedParameters().appendAll(str, list);
                }
            }
            URLUtilsKt.takeFrom(dVar, dVarURLBuilder);
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        @NotNull
        public AttributeKey<DefaultRequest> getKey() {
            return DefaultRequest.f68744c;
        }

        private Plugin() {
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public void install(@NotNull DefaultRequest plugin, @NotNull HttpClient scope) {
            Intrinsics.checkNotNullParameter(plugin, "plugin");
            Intrinsics.checkNotNullParameter(scope, "scope");
            scope.getRequestPipeline().intercept(HttpRequestPipeline.f69149h.getBefore(), new DefaultRequest$Plugin$install$1(plugin, null));
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        @NotNull
        public DefaultRequest prepare(@NotNull oc.l block) {
            Intrinsics.checkNotNullParameter(block, "block");
            return new DefaultRequest(block, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        KType kTypeTypeOf = null;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(DefaultRequest.class);
        try {
            kTypeTypeOf = Reflection.typeOf(DefaultRequest.class);
        } catch (Throwable unused) {
        }
        f68744c = new AttributeKey("DefaultRequest", new ua.a(orCreateKotlinClass, kTypeTypeOf));
    }

    public /* synthetic */ DefaultRequest(oc.l lVar, kotlin.jvm.internal.l lVar2) {
        this(lVar);
    }

    private DefaultRequest(oc.l lVar) {
        this.f68745a = lVar;
    }
}

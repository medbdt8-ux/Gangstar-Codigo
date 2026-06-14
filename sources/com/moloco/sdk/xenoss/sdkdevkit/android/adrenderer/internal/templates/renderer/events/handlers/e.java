package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.d;
import com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.m;
import io.ktor.http.ContentType;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.collections.s0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class e implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f50709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f50710b;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.HttpEventHandler$handleGetRequest$1", f = "HttpEventHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50711a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f50713c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, jc.c<? super a> cVar) {
            super(2, cVar);
            this.f50713c = str;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return e.this.new a(this.f50713c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f50711a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            e.this.f50709a.a(this.f50713c);
            return kotlin.m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.HttpEventHandler$handlePostRequest$1", f = "HttpEventHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f50715b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ e f50716c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f50717d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ContentType f50718e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, e eVar, String str2, ContentType contentType, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f50715b = str;
            this.f50716c = eVar;
            this.f50717d = str2;
            this.f50718e = contentType;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new b(this.f50715b, this.f50716c, this.f50717d, this.f50718e, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f50714a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            byte[] bytes = this.f50715b.getBytes(kotlin.text.c.f78271b);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            d.a.a(this.f50716c.f50709a, this.f50717d, bytes, this.f50718e, null, 8, null);
            return kotlin.m.f77947a;
        }
    }

    public e(@NotNull m persistentHttpRequest) {
        Intrinsics.checkNotNullParameter(persistentHttpRequest, "persistentHttpRequest");
        this.f50709a = persistentHttpRequest;
        this.f50710b = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getIo());
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a
    @NotNull
    public String b() {
        return "HttpEventHandler";
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a
    @NotNull
    public Set<String> a() {
        return s0.setOf((Object[]) new String[]{"sendGet", "sendPost"});
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a
    public void a(@NotNull JSONObject event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        String string = event.getString(NotificationCompat.CATEGORY_EVENT);
        if (Intrinsics.areEqual(string, "sendGet")) {
            String string2 = event.getString("url");
            Intrinsics.checkNotNull(string2);
            a(string2);
            return;
        }
        if (Intrinsics.areEqual(string, "sendPost")) {
            String string3 = event.getString("url");
            String string4 = event.getString("body");
            ContentType.b bVar = ContentType.f69273f;
            String strOptString = event.optString("contentType", bVar.getAny().toString());
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            ContentType contentType = bVar.parse(strOptString);
            Intrinsics.checkNotNull(string3);
            Intrinsics.checkNotNull(string4);
            a(string3, string4, contentType);
            return;
        }
        MolocoLogger.error$default(MolocoLogger.INSTANCE, b(), "Unsupported event type: " + string, null, false, 12, null);
        kotlin.m mVar = kotlin.m.f77947a;
    }

    public final Job a(String str) {
        return BuildersKt__Builders_commonKt.launch$default(this.f50710b, null, null, new a(str, null), 3, null);
    }

    public final Job a(String str, String str2, ContentType contentType) {
        return BuildersKt__Builders_commonKt.launch$default(this.f50710b, null, null, new b(str2, this, str, contentType, null), 3, null);
    }
}

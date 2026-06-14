package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.s;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.collections.s0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.l;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class b implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f50692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.s f50693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f50694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f50695d;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.ClickthroughEventHandler$handleEvent$1", f = "ClickthroughEventHandler.kt", i = {}, l = {34}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50696a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f50698c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, jc.c<? super a> cVar) {
            super(2, cVar);
            this.f50698c = str;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super m> cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            return b.this.new a(this.f50698c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f50696a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                s sVar = b.this.f50692a;
                String str = this.f50698c;
                Intrinsics.checkNotNull(str);
                l lVar = b.this.f50694c;
                this.f50696a = 1;
                if (sVar.a(str, lVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return m.f77947a;
        }
    }

    public b(@NotNull s clickthroughService, @NotNull kotlinx.coroutines.s scope) {
        Intrinsics.checkNotNullParameter(clickthroughService, "clickthroughService");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f50692a = clickthroughService;
        this.f50693b = scope;
        l lVarMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.f50694c = lVarMutableSharedFlow$default;
        this.f50695d = lVarMutableSharedFlow$default;
    }

    @NotNull
    public final l c() {
        return this.f50695d;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a
    @NotNull
    public Set<String> a() {
        return s0.setOf("clickthrough");
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a
    @NotNull
    public String b() {
        return "ClickthroughEventHandler";
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a
    public void a(@NotNull JSONObject event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(event.getString(NotificationCompat.CATEGORY_EVENT), b0.first(a()))) {
            MolocoLogger.debug$default(MolocoLogger.INSTANCE, b(), "Event not supported: " + event.getString(NotificationCompat.CATEGORY_EVENT), false, 4, null);
            return;
        }
        String string = event.getString("contentType");
        MolocoLogger.debug$default(MolocoLogger.INSTANCE, b(), "Ad clicked on " + string, false, 4, null);
        BuildersKt__Builders_commonKt.launch$default(this.f50693b, null, null, new a(event.getString("url"), null), 3, null);
    }

    public /* synthetic */ b(s sVar, kotlinx.coroutines.s sVar2, int i10, kotlin.jvm.internal.l lVar) {
        this(sVar, (i10 & 2) != 0 ? CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()) : sVar2);
    }
}

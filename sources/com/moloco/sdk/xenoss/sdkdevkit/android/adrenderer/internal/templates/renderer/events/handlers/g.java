package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import com.facebook.share.internal.ShareConstants;
import com.moloco.sdk.internal.MolocoLogger;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.collections.s0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.l;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class g implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f50720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f50721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f50722c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0673a f50723b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f50724c = new a(ShareConstants.VIDEO_URL, 0, "videoContainer");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f50725e = new a("MRAID", 1, "mraidContainer");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f50726f = new a("STATIC", 2, "staticContainer");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final /* synthetic */ a[] f50727g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final /* synthetic */ kc.a f50728h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f50729a;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.g$a$a, reason: collision with other inner class name */
        public static final class C0673a {
            public /* synthetic */ C0673a(kotlin.jvm.internal.l lVar) {
                this();
            }

            @Nullable
            public final a a(@NotNull String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                for (a aVar : a.values()) {
                    if (Intrinsics.areEqual(aVar.c(), value)) {
                        return aVar;
                    }
                }
                return null;
            }

            public C0673a() {
            }
        }

        static {
            a[] aVarArrA = a();
            f50727g = aVarArrA;
            f50728h = EnumEntriesKt.enumEntries(aVarArrA);
            f50723b = new C0673a(null);
        }

        public a(String str, int i10, String str2) {
            this.f50729a = str2;
        }

        public static final /* synthetic */ a[] a() {
            return new a[]{f50724c, f50725e, f50726f};
        }

        @NotNull
        public static kc.a b() {
            return f50728h;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f50727g.clone();
        }

        @NotNull
        public final String c() {
            return this.f50729a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.PlayListItemDisplayingEventHandler$handleEvent$1", f = "PlayListItemDisplayingEventHandler.kt", i = {}, l = {34}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50730a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ a f50732c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f50732c = aVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            return g.this.new b(this.f50732c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f50730a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                l lVar = g.this.f50721b;
                a aVar = this.f50732c;
                this.f50730a = 1;
                if (lVar.emit(aVar, this) == coroutine_suspended) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public g() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a
    @NotNull
    public String b() {
        return "PlayListItemDisplayingEventHandler";
    }

    @NotNull
    public final l c() {
        return this.f50722c;
    }

    public g(@NotNull s scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f50720a = scope;
        l lVarMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.f50721b = lVarMutableSharedFlow$default;
        this.f50722c = lVarMutableSharedFlow$default;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a
    @NotNull
    public Set<String> a() {
        return s0.setOf("playlistItemDisplaying");
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a
    public void a(@NotNull JSONObject event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.debug$default(molocoLogger, b(), event + " displaying.", false, 4, null);
        if (!Intrinsics.areEqual(event.getString(NotificationCompat.CATEGORY_EVENT), b0.first(a()))) {
            MolocoLogger.debug$default(molocoLogger, b(), "Event not supported: " + event.getString(NotificationCompat.CATEGORY_EVENT), false, 4, null);
            return;
        }
        String string = event.getString("creativeType");
        a.C0673a c0673a = a.f50723b;
        Intrinsics.checkNotNull(string);
        a aVarA = c0673a.a(string);
        MolocoLogger.debug$default(molocoLogger, b(), aVarA + " displaying.", false, 4, null);
        if (aVarA != null) {
            BuildersKt__Builders_commonKt.launch$default(this.f50720a, null, null, new b(aVarA, null), 3, null);
        }
    }

    public /* synthetic */ g(s sVar, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()) : sVar);
    }
}

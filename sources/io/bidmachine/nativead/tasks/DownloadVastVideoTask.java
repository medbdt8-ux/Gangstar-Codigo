package io.bidmachine.nativead.tasks;

import android.content.Context;
import android.net.Uri;
import io.bidmachine.core.Logger;
import io.bidmachine.iab.CacheControl;
import io.bidmachine.iab.vast.VastRequest;
import io.bidmachine.iab.vast.processor.VastAd;
import io.bidmachine.iab.vast.tags.MediaFileTag;
import io.bidmachine.util.SdkDispatchers;
import io.bidmachine.util.UtilsKt;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.s;
import oc.l;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class DownloadVastVideoTask implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f63419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.rendering.a f63420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f63421c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f63422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SdkDispatchers f63423f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final s f63424g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final WeakReference f63425h;

    public interface a {
        void onVideoLoaded(@NotNull DownloadVastVideoTask downloadVastVideoTask, @NotNull Uri uri, @NotNull VastRequest vastRequest);

        void onVideoLoadingError(@NotNull DownloadVastVideoTask downloadVastVideoTask);
    }

    /* JADX INFO: renamed from: io.bidmachine.nativead.tasks.DownloadVastVideoTask$run$1, reason: invalid class name */
    @c(c = "io.bidmachine.nativead.tasks.DownloadVastVideoTask$run$1", f = "DownloadVastVideoTask.kt", i = {}, l = {34, 38, 40}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements p {
        int label;

        AnonymousClass1(jc.c cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return DownloadVastVideoTask.this.new AnonymousClass1(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = DownloadVastVideoTask.this.f63423f.getIo();
                DownloadVastVideoTask$run$1$result$1 downloadVastVideoTask$run$1$result$1 = new DownloadVastVideoTask$run$1$result$1(DownloadVastVideoTask.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, downloadVastVideoTask$run$1$result$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2 && i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return m.f77947a;
                }
                ResultKt.throwOnFailure(obj);
            }
            Pair pair = (Pair) obj;
            if (pair != null) {
                DownloadVastVideoTask downloadVastVideoTask = DownloadVastVideoTask.this;
                Uri uri = (Uri) pair.getFirst();
                VastRequest vastRequest = (VastRequest) pair.getSecond();
                this.label = 2;
                if (downloadVastVideoTask.c(uri, vastRequest, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                DownloadVastVideoTask downloadVastVideoTask2 = DownloadVastVideoTask.this;
                this.label = 3;
                if (downloadVastVideoTask2.b(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
            return ((AnonymousClass1) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    public DownloadVastVideoTask(@NotNull Context context, @NotNull Object assetsHolder, @NotNull io.bidmachine.rendering.a repository, @NotNull a listener, @NotNull String videoTag, @NotNull SdkDispatchers dispatchers) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(assetsHolder, "assetsHolder");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(videoTag, "videoTag");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        this.f63419a = assetsHolder;
        this.f63420b = repository;
        this.f63421c = listener;
        this.f63422e = videoTag;
        this.f63423f = dispatchers;
        this.f63424g = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(dispatchers.getMain()));
        this.f63425h = new WeakReference(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a() {
        MediaFileTag pickedMediaFileTag;
        Context context = (Context) this.f63425h.get();
        if (context == null) {
            Result.a aVar = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(new Exception("Context is detached")));
        }
        try {
            VastRequest vastRequestBuild = VastRequest.newBuilder().setCacheControl(CacheControl.Stream).build();
            Intrinsics.checkNotNullExpressionValue(vastRequestBuild, "newBuilder()\n           …\n                .build()");
            String text = null;
            vastRequestBuild.loadVideoWithDataSync(context, this.f63422e, null);
            VastAd vastAd = vastRequestBuild.getVastAd();
            if (vastAd != null && (pickedMediaFileTag = vastAd.getPickedMediaFileTag()) != null) {
                text = pickedMediaFileTag.getText();
            }
            String strNotEmptyOrNull = UtilsKt.notEmptyOrNull(text);
            if (strNotEmptyOrNull != null) {
                Result.a aVar2 = Result.f77513a;
                return Result.m8231constructorimpl(new Pair(strNotEmptyOrNull, vastRequestBuild));
            }
            Result.a aVar3 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(new Exception("Vast video url is empty")));
        } catch (Exception e10) {
            Logger.w(e10);
            Result.a aVar4 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(e10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object b(jc.c cVar) {
        Object objWithContext = BuildersKt.withContext(this.f63423f.getMain(), new DownloadVastVideoTask$sendFail$2(this, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object c(Uri uri, VastRequest vastRequest, jc.c cVar) {
        Object objWithContext = BuildersKt.withContext(this.f63423f.getMain(), new DownloadVastVideoTask$sendSuccess$2(this, uri, vastRequest, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : m.f77947a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /* JADX INFO: renamed from: execute-IoAF18A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m8010executeIoAF18A(@org.jetbrains.annotations.NotNull jc.c<? super kotlin.Result<? extends kotlin.Pair<? extends android.net.Uri, ? extends io.bidmachine.iab.vast.VastRequest>>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof io.bidmachine.nativead.tasks.DownloadVastVideoTask$execute$1
            if (r0 == 0) goto L13
            r0 = r6
            io.bidmachine.nativead.tasks.DownloadVastVideoTask$execute$1 r0 = (io.bidmachine.nativead.tasks.DownloadVastVideoTask$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.bidmachine.nativead.tasks.DownloadVastVideoTask$execute$1 r0 = new io.bidmachine.nativead.tasks.DownloadVastVideoTask$execute$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L49
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            io.bidmachine.util.SdkDispatchers r6 = r5.f63423f
            kotlinx.coroutines.CoroutineDispatcher r6 = r6.getIo()
            io.bidmachine.nativead.tasks.DownloadVastVideoTask$execute$2 r2 = new io.bidmachine.nativead.tasks.DownloadVastVideoTask$execute$2
            r4 = 0
            r2.<init>(r5, r4)
            r0.label = r3
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r6, r2, r0)
            if (r6 != r1) goto L49
            return r1
        L49:
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r6 = r6.m8239unboximpl()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.nativead.tasks.DownloadVastVideoTask.m8010executeIoAF18A(jc.c):java.lang.Object");
    }

    @Override // java.lang.Runnable
    public void run() {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        BuildersKt__Builders_commonKt.launch$default(this.f63424g, null, null, new AnonymousClass1(null), 3, null).invokeOnCompletion(new l() { // from class: io.bidmachine.nativead.tasks.DownloadVastVideoTask.run.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return m.f77947a;
            }

            public final void invoke(@Nullable Throwable th) {
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
            m mVar = m.f77947a;
        } catch (Throwable unused) {
        }
    }

    public /* synthetic */ DownloadVastVideoTask(Context context, Object obj, io.bidmachine.rendering.a aVar, a aVar2, String str, SdkDispatchers sdkDispatchers, int i10, kotlin.jvm.internal.l lVar) {
        this(context, obj, aVar, aVar2, str, (i10 & 32) != 0 ? SdkDispatchers.f64802g.getDefault() : sdkDispatchers);
    }
}

package io.bidmachine.nativead.tasks;

import android.net.Uri;
import io.bidmachine.util.SdkDispatchers;
import java.util.concurrent.CountDownLatch;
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
public final class DownloadVideoTask implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f63426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.rendering.a f63427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f63428c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f63429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SdkDispatchers f63430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final s f63431g;

    public interface a {
        default void onVideoLoaded(@NotNull DownloadVideoTask task, @NotNull Uri videoFileUri) {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(videoFileUri, "videoFileUri");
        }

        default void onVideoLoadingError(@NotNull DownloadVideoTask task) {
            Intrinsics.checkNotNullParameter(task, "task");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.nativead.tasks.DownloadVideoTask$run$1, reason: invalid class name */
    @c(c = "io.bidmachine.nativead.tasks.DownloadVideoTask$run$1", f = "DownloadVideoTask.kt", i = {}, l = {29, 33, 35}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements p {
        int label;

        AnonymousClass1(jc.c cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return DownloadVideoTask.this.new AnonymousClass1(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = DownloadVideoTask.this.f63430f.getIo();
                DownloadVideoTask$run$1$uri$1 downloadVideoTask$run$1$uri$1 = new DownloadVideoTask$run$1$uri$1(DownloadVideoTask.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, downloadVideoTask$run$1$uri$1, this);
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
            Uri uri = (Uri) obj;
            if (uri != null) {
                DownloadVideoTask downloadVideoTask = DownloadVideoTask.this;
                this.label = 2;
                if (downloadVideoTask.b(uri, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                DownloadVideoTask downloadVideoTask2 = DownloadVideoTask.this;
                this.label = 3;
                if (downloadVideoTask2.a(this) == coroutine_suspended) {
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

    public DownloadVideoTask(@NotNull Object assetsHolder, @NotNull io.bidmachine.rendering.a repository, @NotNull a listener, @NotNull String url, @NotNull SdkDispatchers dispatchers) {
        Intrinsics.checkNotNullParameter(assetsHolder, "assetsHolder");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        this.f63426a = assetsHolder;
        this.f63427b = repository;
        this.f63428c = listener;
        this.f63429e = url;
        this.f63430f = dispatchers;
        this.f63431g = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(dispatchers.getMain()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(jc.c cVar) {
        Object objWithContext = BuildersKt.withContext(this.f63430f.getMain(), new DownloadVideoTask$sendFail$2(this, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object b(Uri uri, jc.c cVar) {
        Object objWithContext = BuildersKt.withContext(this.f63430f.getMain(), new DownloadVideoTask$sendPathSuccess$2(this, uri, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : m.f77947a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /* JADX INFO: renamed from: execute-IoAF18A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m8011executeIoAF18A(@org.jetbrains.annotations.NotNull jc.c<? super kotlin.Result<? extends android.net.Uri>> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof io.bidmachine.nativead.tasks.DownloadVideoTask$execute$1
            if (r0 == 0) goto L13
            r0 = r7
            io.bidmachine.nativead.tasks.DownloadVideoTask$execute$1 r0 = (io.bidmachine.nativead.tasks.DownloadVideoTask$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.bidmachine.nativead.tasks.DownloadVideoTask$execute$1 r0 = new io.bidmachine.nativead.tasks.DownloadVideoTask$execute$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r7 = r7.m8239unboximpl()
            goto L7b
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.String r7 = r6.f63429e
            boolean r7 = io.bidmachine.core.Utils.isHttpUrl(r7)
            if (r7 != 0) goto L65
            kotlin.Result$a r7 = kotlin.Result.f77513a
            java.lang.Exception r7 = new java.lang.Exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Invalid http url: "
            r0.append(r1)
            java.lang.String r1 = r6.f63429e
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m8231constructorimpl(r7)
            return r7
        L65:
            io.bidmachine.rendering.a r7 = r6.f63427b
            io.bidmachine.rendering.model.UrlMediaSource r2 = new io.bidmachine.rendering.model.UrlMediaSource
            java.lang.String r4 = r6.f63429e
            io.bidmachine.rendering.model.MediaSource$DeliveryType r5 = io.bidmachine.rendering.model.MediaSource.DeliveryType.PRELOAD
            r2.<init>(r4, r5)
            java.lang.Object r4 = r6.f63426a
            r0.label = r3
            java.lang.Object r7 = r7.mo8014getVideo0E7RQCE(r2, r4, r0)
            if (r7 != r1) goto L7b
            return r1
        L7b:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.nativead.tasks.DownloadVideoTask.m8011executeIoAF18A(jc.c):java.lang.Object");
    }

    @Override // java.lang.Runnable
    public void run() {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        BuildersKt__Builders_commonKt.launch$default(this.f63431g, null, null, new AnonymousClass1(null), 3, null).invokeOnCompletion(new l() { // from class: io.bidmachine.nativead.tasks.DownloadVideoTask.run.2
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

    public /* synthetic */ DownloadVideoTask(Object obj, io.bidmachine.rendering.a aVar, a aVar2, String str, SdkDispatchers sdkDispatchers, int i10, kotlin.jvm.internal.l lVar) {
        this(obj, aVar, aVar2, str, (i10 & 16) != 0 ? SdkDispatchers.f64802g.getDefault() : sdkDispatchers);
    }
}

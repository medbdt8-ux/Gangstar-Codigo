package com.moloco.sdk.internal.publisher.nativead.parser;

import android.content.Context;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.publisher.nativead.model.a;
import com.moloco.sdk.internal.publisher.nativead.model.b;
import com.moloco.sdk.service_locator.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.t;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.m;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.nativead.parser.PrepareNativeAssetsKt", f = "PrepareNativeAssets.kt", i = {0}, l = {Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE}, m = "prepareImageAsset", n = {"asset"}, s = {"L$0"})
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f48815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f48816b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f48817c;

        public a(jc.c<? super a> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f48816b = obj;
            this.f48817c |= Integer.MIN_VALUE;
            return c.b(null, null, this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.nativead.parser.PrepareNativeAssetsKt", f = "PrepareNativeAssets.kt", i = {0, 0, 0, 1}, l = {37, 58}, m = "prepareNativeAssets-exY8QGI", n = {"loadVast", "optionalAssetsGroup", "timeout", "preparedRequiredAssets"}, s = {"L$0", "L$1", "J$0", "L$0"})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f48818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f48819b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f48820c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f48821d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f48822e;

        public b(jc.c<? super b> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f48821d = obj;
            this.f48822e |= Integer.MIN_VALUE;
            return c.a((Context) null, (List<? extends a.AbstractC0608a>) null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.nativead.parser.c$c, reason: collision with other inner class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.nativead.parser.PrepareNativeAssetsKt$prepareNativeAssets$preparedOptionalAssets$1", f = "PrepareNativeAssets.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0611c extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f48824b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ List<a.AbstractC0608a> f48825c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ f f48826d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f48827e;

        /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.nativead.parser.c$c$a */
        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.nativead.parser.PrepareNativeAssetsKt$prepareNativeAssets$preparedOptionalAssets$1$1$1", f = "PrepareNativeAssets.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Object f48828a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f48829b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ a.AbstractC0608a f48830c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ f f48831d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ long f48832e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(a.AbstractC0608a abstractC0608a, f fVar, long j10, jc.c<? super a> cVar) {
                super(2, cVar);
                this.f48830c = abstractC0608a;
                this.f48831d = fVar;
                this.f48832e = j10;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s sVar, jc.c<? super Pair<? extends a.AbstractC0608a, ? extends l0>> cVar) {
                return ((a) create(sVar, cVar)).invokeSuspend(m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<m> create(Object obj, jc.c<?> cVar) {
                return new a(this.f48830c, this.f48831d, this.f48832e, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                a.AbstractC0608a abstractC0608a;
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f48829b;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    a.AbstractC0608a abstractC0608a2 = this.f48830c;
                    f fVar = this.f48831d;
                    long j10 = this.f48832e;
                    this.f48828a = abstractC0608a2;
                    this.f48829b = 1;
                    Object objB = c.b(abstractC0608a2, fVar, j10, this);
                    if (objB == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    abstractC0608a = abstractC0608a2;
                    obj = objB;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    abstractC0608a = (a.AbstractC0608a) this.f48828a;
                    ResultKt.throwOnFailure(obj);
                }
                return TuplesKt.to(abstractC0608a, obj);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0611c(List<? extends a.AbstractC0608a> list, f fVar, long j10, jc.c<? super C0611c> cVar) {
            super(2, cVar);
            this.f48825c = list;
            this.f48826d = fVar;
            this.f48827e = j10;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super List<? extends Pair<? extends a.AbstractC0608a, ? extends l0>>> cVar) {
            return ((C0611c) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            C0611c c0611c = new C0611c(this.f48825c, this.f48826d, this.f48827e, cVar);
            c0611c.f48824b = obj;
            return c0611c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f48823a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                s sVar = (s) this.f48824b;
                List<a.AbstractC0608a> list = this.f48825c;
                f fVar = this.f48826d;
                long j10 = this.f48827e;
                ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(sVar, null, null, new a((a.AbstractC0608a) it.next(), fVar, j10, null), 3, null));
                }
                this.f48823a = 1;
                obj = AwaitKt.awaitAll(arrayList, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.nativead.parser.PrepareNativeAssetsKt$prepareNativeAssets$preparedRequiredAssets$1", f = "PrepareNativeAssets.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f48834b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ List<a.AbstractC0608a> f48835c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ f f48836d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f48837e;

        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.nativead.parser.PrepareNativeAssetsKt$prepareNativeAssets$preparedRequiredAssets$1$1$1", f = "PrepareNativeAssets.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f48838a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ a.AbstractC0608a f48839b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ f f48840c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ long f48841d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(a.AbstractC0608a abstractC0608a, f fVar, long j10, jc.c<? super a> cVar) {
                super(2, cVar);
                this.f48839b = abstractC0608a;
                this.f48840c = fVar;
                this.f48841d = j10;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s sVar, jc.c<? super Pair<? extends a.AbstractC0608a, l0.b>> cVar) {
                return ((a) create(sVar, cVar)).invokeSuspend(m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<m> create(Object obj, jc.c<?> cVar) {
                return new a(this.f48839b, this.f48840c, this.f48841d, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws com.moloco.sdk.internal.publisher.nativead.parser.b {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f48838a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    a.AbstractC0608a abstractC0608a = this.f48839b;
                    f fVar = this.f48840c;
                    long j10 = this.f48841d;
                    this.f48838a = 1;
                    obj = c.b(abstractC0608a, fVar, j10, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                l0 l0Var = (l0) obj;
                if (l0Var instanceof l0.b) {
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "PrepareNativeAssets", "Successfully prepared native asset: " + this.f48839b.a(), null, false, 12, null);
                    return TuplesKt.to(this.f48839b, l0Var);
                }
                if (!(l0Var instanceof l0.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "PrepareNativeAssets", "Failed to prepare required native asset: " + this.f48839b.a(), null, false, 12, null);
                throw new com.moloco.sdk.internal.publisher.nativead.parser.b(this.f48839b.a(), (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c) ((l0.a) l0Var).a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(List<? extends a.AbstractC0608a> list, f fVar, long j10, jc.c<? super d> cVar) {
            super(2, cVar);
            this.f48835c = list;
            this.f48836d = fVar;
            this.f48837e = j10;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super List<? extends Pair<? extends a.AbstractC0608a, l0.b>>> cVar) {
            return ((d) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            d dVar = new d(this.f48835c, this.f48836d, this.f48837e, cVar);
            dVar.f48834b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f48833a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                s sVar = (s) this.f48834b;
                List<a.AbstractC0608a> list = this.f48835c;
                f fVar = this.f48836d;
                long j10 = this.f48837e;
                ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(sVar, null, null, new a((a.AbstractC0608a) it.next(), fVar, j10, null), 3, null));
                }
                this.f48833a = 1;
                obj = AwaitKt.awaitAll(arrayList, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.nativead.parser.PrepareNativeAssetsKt", f = "PrepareNativeAssets.kt", i = {0, 0, 0, 1}, l = {148, 155}, m = "prepareVideoAsset-exY8QGI", n = {"asset", "loadVast", "timeout", "asset"}, s = {"L$0", "L$1", "J$0", "L$0"})
    public static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f48842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f48843b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f48844c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f48845d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f48846e;

        public e(jc.c<? super e> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f48845d = obj;
            this.f48846e |= Integer.MIN_VALUE;
            return c.b((a.AbstractC0608a.d) null, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d) null, 0L, this);
        }
    }

    public static final Object b(a.AbstractC0608a abstractC0608a, f fVar, long j10, jc.c<? super l0> cVar) {
        if (abstractC0608a instanceof a.AbstractC0608a.C0609a) {
            return new l0.b(new b.a((a.AbstractC0608a.C0609a) abstractC0608a));
        }
        if (abstractC0608a instanceof a.AbstractC0608a.b) {
            return a((a.AbstractC0608a.b) abstractC0608a, null, cVar, 2, null);
        }
        if (abstractC0608a instanceof a.AbstractC0608a.c) {
            return new l0.b(new b.c((a.AbstractC0608a.c) abstractC0608a));
        }
        if (abstractC0608a instanceof a.AbstractC0608a.d) {
            return b((a.AbstractC0608a.d) abstractC0608a, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d) fVar.getValue(), j10, cVar);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(@org.jetbrains.annotations.NotNull final android.content.Context r11, @org.jetbrains.annotations.NotNull java.util.List<? extends com.moloco.sdk.internal.publisher.nativead.model.a.AbstractC0608a> r12, long r13, @org.jetbrains.annotations.NotNull jc.c<? super com.moloco.sdk.internal.l0> r15) {
        /*
            Method dump skipped, instruction units count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.nativead.parser.c.a(android.content.Context, java.util.List, long, jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(com.moloco.sdk.internal.publisher.nativead.model.a.AbstractC0608a.b r7, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.t r8, jc.c<? super com.moloco.sdk.internal.l0> r9) {
        /*
            boolean r0 = r9 instanceof com.moloco.sdk.internal.publisher.nativead.parser.c.a
            if (r0 == 0) goto L13
            r0 = r9
            com.moloco.sdk.internal.publisher.nativead.parser.c$a r0 = (com.moloco.sdk.internal.publisher.nativead.parser.c.a) r0
            int r1 = r0.f48817c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f48817c = r1
            goto L18
        L13:
            com.moloco.sdk.internal.publisher.nativead.parser.c$a r0 = new com.moloco.sdk.internal.publisher.nativead.parser.c$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f48816b
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f48817c
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r7 = r0.f48815a
            com.moloco.sdk.internal.publisher.nativead.model.a$a$b r7 = (com.moloco.sdk.internal.publisher.nativead.model.a.AbstractC0608a.b) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L47
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.String r9 = r7.e()
            r0.f48815a = r7
            r0.f48817c = r3
            java.lang.Object r9 = r8.a(r9, r0)
            if (r9 != r1) goto L47
            return r1
        L47:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.t$a r9 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.t.a) r9
            boolean r8 = r9 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.t.a.b
            if (r8 == 0) goto L95
            com.moloco.sdk.internal.MolocoLogger r0 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch: java.lang.Exception -> L7e
            java.lang.String r1 = "PrepareNativeAssets"
            java.lang.String r2 = "Successfully loaded image asset media"
            r5 = 12
            r6 = 0
            r3 = 0
            r4 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r0, r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L7e
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.t$a$b r9 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.t.a.b) r9     // Catch: java.lang.Exception -> L7e
            java.io.File r8 = r9.a()     // Catch: java.lang.Exception -> L7e
            java.lang.String r8 = r8.getAbsolutePath()     // Catch: java.lang.Exception -> L7e
            java.lang.String r9 = "getAbsolutePath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r9)     // Catch: java.lang.Exception -> L7e
            android.net.Uri r8 = android.net.Uri.parse(r8)     // Catch: java.lang.Exception -> L7e
            java.lang.String r9 = "parse(this)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r9)     // Catch: java.lang.Exception -> L7e
            com.moloco.sdk.internal.l0$b r9 = new com.moloco.sdk.internal.l0$b
            com.moloco.sdk.internal.publisher.nativead.model.b$b r0 = new com.moloco.sdk.internal.publisher.nativead.model.b$b
            r0.<init>(r7, r8)
            r9.<init>(r0)
            goto Laa
        L7e:
            r7 = move-exception
            r3 = r7
            com.moloco.sdk.internal.MolocoLogger r0 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r5 = 8
            r6 = 0
            java.lang.String r1 = "PrepareNativeAssets"
            java.lang.String r2 = "Failed to prepare image asset"
            r4 = 0
            com.moloco.sdk.internal.MolocoLogger.warn$default(r0, r1, r2, r3, r4, r5, r6)
            com.moloco.sdk.internal.l0$a r7 = new com.moloco.sdk.internal.l0$a
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.f r8 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.f.f49996c
            r7.<init>(r8)
            return r7
        L95:
            com.moloco.sdk.internal.MolocoLogger r0 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r5 = 12
            r6 = 0
            java.lang.String r1 = "PrepareNativeAssets"
            java.lang.String r2 = "Failed to fetch image asset media"
            r3 = 0
            r4 = 0
            com.moloco.sdk.internal.MolocoLogger.warn$default(r0, r1, r2, r3, r4, r5, r6)
            com.moloco.sdk.internal.l0$a r9 = new com.moloco.sdk.internal.l0$a
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.f r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.f.f49995b
            r9.<init>(r7)
        Laa:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.nativead.parser.c.b(com.moloco.sdk.internal.publisher.nativead.model.a$a$b, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.t, jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(com.moloco.sdk.internal.publisher.nativead.model.a.AbstractC0608a.d r11, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d r12, long r13, jc.c<? super com.moloco.sdk.internal.l0> r15) {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.nativead.parser.c.b(com.moloco.sdk.internal.publisher.nativead.model.a$a$d, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d, long, jc.c):java.lang.Object");
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d a(Context context) {
        return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.f.a(context);
    }

    public static /* synthetic */ Object a(a.AbstractC0608a.b bVar, t tVar, jc.c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            tVar = a.g.f49607a.a();
        }
        return b(bVar, tVar, cVar);
    }
}

package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.S;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes8.dex */
public final class S {

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerKt$collectLatestIsAttachedWindow$2", f = "ViewVisibilityTracker.kt", i = {}, l = {46, 49}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f49843b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ProducerScope f49844c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ View f49845d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ProducerScope producerScope, View view, jc.c<? super a> cVar) {
            super(2, cVar);
            this.f49844c = producerScope;
            this.f49845d = view;
        }

        public final Object a(boolean z10, jc.c<? super m> cVar) {
            return ((a) create(Boolean.valueOf(z10), cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            a aVar = new a(this.f49844c, this.f49845d, cVar);
            aVar.f49843b = ((Boolean) obj).booleanValue();
            return aVar;
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Boolean) obj).booleanValue(), (jc.c) obj2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f49842a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.f49843b) {
                    ProducerScope producerScope = this.f49844c;
                    View view = this.f49845d;
                    this.f49842a = 1;
                    if (S.f(producerScope, view, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    ProducerScope producerScope2 = this.f49844c;
                    Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                    this.f49842a = 2;
                    if (producerScope2.send(boolBoxBoolean, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerKt$collectLatestIsEnoughAreaVisible$2", f = "ViewVisibilityTracker.kt", i = {}, l = {TokenParametersOuterClass$TokenParameters.CHILDMODE_FIELD_NUMBER}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49846a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f49847b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ProducerScope f49848c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ProducerScope producerScope, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f49848c = producerScope;
        }

        public final Object a(boolean z10, jc.c<? super m> cVar) {
            return ((b) create(Boolean.valueOf(z10), cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            b bVar = new b(this.f49848c, cVar);
            bVar.f49847b = ((Boolean) obj).booleanValue();
            return bVar;
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Boolean) obj).booleanValue(), (jc.c) obj2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f49846a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                boolean z10 = this.f49847b;
                ProducerScope producerScope = this.f49848c;
                Boolean boolBoxBoolean = Boxing.boxBoolean(z10);
                this.f49846a = 1;
                if (producerScope.send(boolBoxBoolean, this) == coroutine_suspended) {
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

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerKt$collectLatestIsLifecycleResumed$2", f = "ViewVisibilityTracker.kt", i = {}, l = {59, 62}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49849a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f49850b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ProducerScope f49851c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ View f49852d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ProducerScope producerScope, View view, jc.c<? super c> cVar) {
            super(2, cVar);
            this.f49851c = producerScope;
            this.f49852d = view;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Boolean bool, jc.c<? super m> cVar) {
            return ((c) create(bool, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            c cVar2 = new c(this.f49851c, this.f49852d, cVar);
            cVar2.f49850b = obj;
            return cVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f49849a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (Intrinsics.areEqual((Boolean) this.f49850b, Boxing.boxBoolean(false))) {
                    ProducerScope producerScope = this.f49851c;
                    Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                    this.f49849a = 2;
                    if (producerScope.send(boolBoxBoolean, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    ProducerScope producerScope2 = this.f49851c;
                    View view = this.f49852d;
                    this.f49849a = 1;
                    if (S.e(producerScope2, view, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerKt$isAttachedToWindowFlow$1", f = "ViewVisibilityTracker.kt", i = {0}, l = {75, 91}, m = "invokeSuspend", n = {"$this$callbackFlow"}, s = {"L$0"})
    public static final class d extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f49854b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f49855c;

        public static final class a implements View.OnAttachStateChangeListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ProducerScope f49856a;

            public a(ProducerScope producerScope) {
                this.f49856a = producerScope;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View p02) {
                Intrinsics.checkNotNullParameter(p02, "p0");
                this.f49856a.mo8115trySendJP2dKIU(Boolean.TRUE);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View p02) {
                Intrinsics.checkNotNullParameter(p02, "p0");
                this.f49856a.mo8115trySendJP2dKIU(Boolean.FALSE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View view, jc.c<? super d> cVar) {
            super(2, cVar);
            this.f49855c = view;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ProducerScope producerScope, jc.c<? super m> cVar) {
            return ((d) create(producerScope, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            d dVar = new d(this.f49855c, cVar);
            dVar.f49854b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f49853a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                producerScope = (ProducerScope) this.f49854b;
                Boolean boolBoxBoolean = Boxing.boxBoolean(this.f49855c.isAttachedToWindow());
                this.f49854b = producerScope;
                this.f49853a = 1;
                if (producerScope.send(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return m.f77947a;
                }
                producerScope = (ProducerScope) this.f49854b;
                ResultKt.throwOnFailure(obj);
            }
            final a aVar = new a(producerScope);
            this.f49855c.addOnAttachStateChangeListener(aVar);
            final View view = this.f49855c;
            oc.a aVar2 = new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.e0
                @Override // oc.a
                public final Object invoke() {
                    return S.d.a(view, aVar);
                }
            };
            this.f49854b = null;
            this.f49853a = 2;
            if (ProduceKt.awaitClose(producerScope, aVar2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return m.f77947a;
        }

        public static final m a(View view, a aVar) {
            view.removeOnAttachStateChangeListener(aVar);
            return m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerKt$isEnoughAreaVisibleFlow$1", f = "ViewVisibilityTracker.kt", i = {0, 0, 1, 1}, l = {Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 134}, m = "invokeSuspend", n = {"$this$flow", "rect", "$this$flow", "rect"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class e extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f49857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f49858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f49859c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ View f49860d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(View view, jc.c<? super e> cVar) {
            super(2, cVar);
            this.f49860d = view;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.flow.f fVar, jc.c<? super m> cVar) {
            return ((e) create(fVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            e eVar = new e(this.f49860d, cVar);
            eVar.f49859c = obj;
            return eVar;
        }

        /* JADX WARN: Path cross not found for [B:13:0x0044, B:16:0x004e], limit reached: 23 */
        /* JADX WARN: Path cross not found for [B:16:0x004e, B:13:0x0044], limit reached: 23 */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x005f A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:22:0x006e A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x006c -> B:11:0x003c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r1 = r8.f49858b
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L2f
                if (r1 == r3) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r1 = r8.f49857a
                android.graphics.Rect r1 = (android.graphics.Rect) r1
                java.lang.Object r5 = r8.f49859c
                kotlinx.coroutines.flow.f r5 = (kotlinx.coroutines.flow.f) r5
                kotlin.ResultKt.throwOnFailure(r9)
                goto L3c
            L1b:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L23:
                java.lang.Object r1 = r8.f49857a
                android.graphics.Rect r1 = (android.graphics.Rect) r1
                java.lang.Object r5 = r8.f49859c
                kotlinx.coroutines.flow.f r5 = (kotlinx.coroutines.flow.f) r5
                kotlin.ResultKt.throwOnFailure(r9)
                goto L60
            L2f:
                kotlin.ResultKt.throwOnFailure(r9)
                java.lang.Object r9 = r8.f49859c
                r5 = r9
                kotlinx.coroutines.flow.f r5 = (kotlinx.coroutines.flow.f) r5
                android.graphics.Rect r1 = new android.graphics.Rect
                r1.<init>(r4, r4, r4, r4)
            L3c:
                android.view.View r9 = r8.f49860d
                boolean r9 = r9.isShown()
                if (r9 == 0) goto L4e
                android.view.View r9 = r8.f49860d
                boolean r9 = r9.getGlobalVisibleRect(r1)
                if (r9 == 0) goto L4e
                r9 = r3
                goto L4f
            L4e:
                r9 = r4
            L4f:
                java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r9)
                r8.f49859c = r5
                r8.f49857a = r1
                r8.f49858b = r3
                java.lang.Object r9 = r5.emit(r9, r8)
                if (r9 != r0) goto L60
                return r0
            L60:
                r8.f49859c = r5
                r8.f49857a = r1
                r8.f49858b = r2
                r6 = 500(0x1f4, double:2.47E-321)
                java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r6, r8)
                if (r9 != r0) goto L3c
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.S.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerKt$isLifecycleResumedFlow$1", f = "ViewVisibilityTracker.kt", i = {}, l = {Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f49862b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Lifecycle f49863c;

        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f49864a;

            static {
                int[] iArr = new int[Lifecycle.Event.values().length];
                try {
                    iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f49864a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Lifecycle lifecycle, jc.c<? super f> cVar) {
            super(2, cVar);
            this.f49863c = lifecycle;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ProducerScope producerScope, jc.c<? super m> cVar) {
            return ((f) create(producerScope, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            f fVar = new f(this.f49863c, cVar);
            fVar.f49862b = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f49861a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope = (ProducerScope) this.f49862b;
                final LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.f0
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        S.f.a(producerScope, lifecycleOwner, event);
                    }
                };
                this.f49863c.addObserver(lifecycleEventObserver);
                final Lifecycle lifecycle = this.f49863c;
                oc.a aVar = new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.g0
                    @Override // oc.a
                    public final Object invoke() {
                        return S.f.a(lifecycle, lifecycleEventObserver);
                    }
                };
                this.f49861a = 1;
                if (ProduceKt.awaitClose(producerScope, aVar, this) == coroutine_suspended) {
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

        public static final void a(ProducerScope producerScope, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            int i10 = a.f49864a[event.ordinal()];
            if (i10 == 1) {
                ChannelResult.m8824boximpl(producerScope.mo8115trySendJP2dKIU(Boolean.FALSE));
            } else if (i10 != 2) {
                m mVar = m.f77947a;
            } else {
                ChannelResult.m8824boximpl(producerScope.mo8115trySendJP2dKIU(Boolean.TRUE));
            }
        }

        public static final m a(Lifecycle lifecycle, LifecycleEventObserver lifecycleEventObserver) {
            lifecycle.removeObserver(lifecycleEventObserver);
            return m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ViewVisibilityTrackerKt$isLifecycleResumedFlow$lifecycle$1", f = "ViewVisibilityTracker.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
    public static final class g extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49865a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f49866b;

        public g(jc.c<? super g> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.flow.f fVar, jc.c<? super m> cVar) {
            return ((g) create(fVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            g gVar = new g(cVar);
            gVar.f49866b = obj;
            return gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f49865a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.f fVar = (kotlinx.coroutines.flow.f) this.f49866b;
                this.f49865a = 1;
                if (fVar.emit(null, this) == coroutine_suspended) {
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

    public static final Object d(ProducerScope producerScope, View view, jc.c<? super m> cVar) {
        Object objCollectLatest = FlowKt.collectLatest(a(view), new a(producerScope, view, null), cVar);
        return objCollectLatest == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCollectLatest : m.f77947a;
    }

    public static final Object e(ProducerScope producerScope, View view, jc.c<? super m> cVar) {
        Object objCollectLatest = FlowKt.collectLatest(b(view), new b(producerScope, null), cVar);
        return objCollectLatest == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCollectLatest : m.f77947a;
    }

    public static final Object f(ProducerScope producerScope, View view, jc.c<? super m> cVar) {
        Object objCollectLatest = FlowKt.collectLatest(a(ViewTreeLifecycleOwner.get(view)), new c(producerScope, view, null), cVar);
        return objCollectLatest == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCollectLatest : m.f77947a;
    }

    public static final kotlinx.coroutines.flow.e b(View view) {
        return b(FlowKt.flow(new e(view, null)));
    }

    public static final kotlinx.coroutines.flow.e a(View view) {
        return b(FlowKt.callbackFlow(new d(view, null)));
    }

    public static final <T> kotlinx.coroutines.flow.e b(kotlinx.coroutines.flow.e eVar) {
        return FlowKt.flowOn(FlowKt.distinctUntilChanged(FlowKt.conflate(eVar)), com.moloco.sdk.internal.scheduling.b.a().getMain());
    }

    public static final kotlinx.coroutines.flow.e a(LifecycleOwner lifecycleOwner) {
        Lifecycle lifecycle;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            return b(FlowKt.callbackFlow(new f(lifecycle, null)));
        }
        return FlowKt.flow(new g(null));
    }
}

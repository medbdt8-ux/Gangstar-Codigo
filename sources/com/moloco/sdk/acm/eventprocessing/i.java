package com.moloco.sdk.acm.eventprocessing;

import android.database.sqlite.SQLiteException;
import com.moloco.sdk.acm.EventTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f47759e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moloco.sdk.acm.db.d f47760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.acm.services.f f47761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f47762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.moloco.sdk.acm.services.b f47763d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public a() {
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.acm.eventprocessing.EventProcessorImpl$processCountEvent$2", f = "EventProcessor.kt", i = {}, l = {49}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47764a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.acm.c f47766c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(com.moloco.sdk.acm.c cVar, jc.c<? super b> cVar2) {
            super(2, cVar2);
            this.f47766c = cVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return i.this.new b(this.f47766c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f47764a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                i iVar = i.this;
                String name = this.f47766c.getName();
                com.moloco.sdk.acm.db.c cVar = com.moloco.sdk.acm.db.c.f47717b;
                long countValue = this.f47766c.getCountValue();
                List<EventTag> eventTags = this.f47766c.getEventTags();
                ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(eventTags, 10));
                Iterator<T> it = eventTags.iterator();
                while (it.hasNext()) {
                    arrayList.add(com.moloco.sdk.acm.d.a((EventTag) it.next()));
                }
                this.f47764a = 1;
                if (iVar.a(name, cVar, countValue, arrayList, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return kotlin.m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.acm.eventprocessing.EventProcessorImpl$processEvent$2", f = "EventProcessor.kt", i = {}, l = {79, 80}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f47768b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ i f47769c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.acm.db.c f47770d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f47771e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ List<String> f47772f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, i iVar, com.moloco.sdk.acm.db.c cVar, long j10, List<String> list, jc.c<? super c> cVar2) {
            super(2, cVar2);
            this.f47768b = str;
            this.f47769c = iVar;
            this.f47770d = cVar;
            this.f47771e = j10;
            this.f47772f = list;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((c) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new c(this.f47768b, this.f47769c, this.f47770d, this.f47771e, this.f47772f, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f47767a;
            try {
            } catch (SQLiteException e10) {
                com.moloco.sdk.acm.services.e.a(com.moloco.sdk.acm.services.e.f47853a, "EventProcessor", "Database error: " + e10.getMessage(), false, 4, null);
            } catch (Exception e11) {
                com.moloco.sdk.acm.services.e.a(com.moloco.sdk.acm.services.e.f47853a, "EventProcessor", "Unexpected error while processing event: " + e11.getMessage(), false, 4, null);
            }
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.f47769c.f47760a.a(new com.moloco.sdk.acm.db.b(0L, this.f47768b, this.f47769c.f47761b.invoke(), this.f47770d, Boxing.boxLong(this.f47771e), this.f47772f, 1, null));
                j jVar = this.f47769c.f47762c;
                this.f47767a = 1;
                if (jVar.b(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return kotlin.m.f77947a;
                }
                ResultKt.throwOnFailure(obj);
            }
            com.moloco.sdk.acm.services.b bVar = this.f47769c.f47763d;
            this.f47767a = 2;
            if (bVar.a(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return kotlin.m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.acm.eventprocessing.EventProcessorImpl$processTimerEvent$2", f = "EventProcessor.kt", i = {}, l = {58, 60}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.acm.g f47774b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ i f47775c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(com.moloco.sdk.acm.g gVar, i iVar, jc.c<? super d> cVar) {
            super(2, cVar);
            this.f47774b = gVar;
            this.f47775c = iVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((d) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new d(this.f47774b, this.f47775c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f47773a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.f47774b.getTime() > 0) {
                    i iVar = this.f47775c;
                    String name = this.f47774b.getName();
                    com.moloco.sdk.acm.db.c cVar = com.moloco.sdk.acm.db.c.f47716a;
                    long time = this.f47774b.getTime();
                    List<EventTag> eventTags = this.f47774b.getEventTags();
                    ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(eventTags, 10));
                    Iterator<T> it = eventTags.iterator();
                    while (it.hasNext()) {
                        arrayList.add(com.moloco.sdk.acm.d.a((EventTag) it.next()));
                    }
                    this.f47773a = 1;
                    if (iVar.a(name, cVar, time, arrayList, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    i iVar2 = this.f47775c;
                    String str = "negative_time_" + this.f47774b.getName();
                    com.moloco.sdk.acm.db.c cVar2 = com.moloco.sdk.acm.db.c.f47716a;
                    long time2 = this.f47774b.getTime();
                    List<EventTag> eventTags2 = this.f47774b.getEventTags();
                    ArrayList arrayList2 = new ArrayList(b0.collectionSizeOrDefault(eventTags2, 10));
                    Iterator<T> it2 = eventTags2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(com.moloco.sdk.acm.d.a((EventTag) it2.next()));
                    }
                    this.f47773a = 2;
                    if (iVar2.a(str, cVar2, time2, arrayList2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return kotlin.m.f77947a;
        }
    }

    public i(@NotNull com.moloco.sdk.acm.db.d metricsDAO, @NotNull com.moloco.sdk.acm.services.f timeProviderService, @NotNull j requestScheduler, @NotNull com.moloco.sdk.acm.services.b applicationLifecycle) {
        Intrinsics.checkNotNullParameter(metricsDAO, "metricsDAO");
        Intrinsics.checkNotNullParameter(timeProviderService, "timeProviderService");
        Intrinsics.checkNotNullParameter(requestScheduler, "requestScheduler");
        Intrinsics.checkNotNullParameter(applicationLifecycle, "applicationLifecycle");
        this.f47760a = metricsDAO;
        this.f47761b = timeProviderService;
        this.f47762c = requestScheduler;
        this.f47763d = applicationLifecycle;
    }

    @Override // com.moloco.sdk.acm.eventprocessing.g
    @Nullable
    public Object a(@NotNull com.moloco.sdk.acm.c cVar, @NotNull jc.c<? super kotlin.m> cVar2) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new b(cVar, null), cVar2);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    @Override // com.moloco.sdk.acm.eventprocessing.g
    @Nullable
    public Object a(@NotNull com.moloco.sdk.acm.g gVar, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new d(gVar, this, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }

    public final Object a(String str, com.moloco.sdk.acm.db.c cVar, long j10, List<String> list, jc.c<? super kotlin.m> cVar2) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new c(str, this, cVar, j10, list, null), cVar2);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : kotlin.m.f77947a;
    }
}

package com.audiomob.sdk.services;

import com.audiomob.sdk.repositories.SessionRepository;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class FrequencyCapService implements Closeable {

    @NotNull
    private final CoroutineDispatcher dispatcher;

    @NotNull
    private List<oc.a> onFrequencyCapResetCallbacks;

    @NotNull
    private final s scope;

    @NotNull
    private final SessionRepository sessionRepository;

    @Nullable
    private Job timerJob;

    @NotNull
    private final Map<String, Integer> unitImpressions;

    /* JADX INFO: renamed from: com.audiomob.sdk.services.FrequencyCapService$startTimer$1, reason: invalid class name */
    @c(c = "com.audiomob.sdk.services.FrequencyCapService$startTimer$1", f = "FrequencyCapService.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements p {
        final /* synthetic */ int $durationInSeconds;
        int label;
        final /* synthetic */ FrequencyCapService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(int i10, FrequencyCapService frequencyCapService, jc.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$durationInSeconds = i10;
            this.this$0 = frequencyCapService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return new AnonymousClass1(this.$durationInSeconds, this.this$0, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
            } catch (Exception unused) {
                this.this$0.resetAllCounters();
            }
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                long j10 = ((long) this.$durationInSeconds) * 1000;
                if (j10 > 0) {
                    this.label = 1;
                    if (DelayKt.delay(j10, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return m.f77947a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.resetAllCounters();
            return m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
            return ((AnonymousClass1) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    public FrequencyCapService(@NotNull SessionRepository sessionRepository, @NotNull CoroutineDispatcher dispatcher, @NotNull s scope) {
        Intrinsics.checkNotNullParameter(sessionRepository, "sessionRepository");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.sessionRepository = sessionRepository;
        this.dispatcher = dispatcher;
        this.scope = scope;
        this.unitImpressions = new LinkedHashMap();
        this.onFrequencyCapResetCallbacks = new ArrayList();
    }

    private final Integer getFrequencyCapDurationInSeconds() {
        return Integer.valueOf(this.sessionRepository.getFrequencyCap().getDuration() / 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetAllCounters() {
        Job job = this.timerJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.timerJob = null;
        this.unitImpressions.clear();
        Iterator<T> it = this.onFrequencyCapResetCallbacks.iterator();
        while (it.hasNext()) {
            ((oc.a) it.next()).invoke();
        }
    }

    private final void startTimer(int i10) {
        Job job = this.timerJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.timerJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(i10, this, null), 3, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        Job job = this.timerJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.timerJob = null;
        this.unitImpressions.clear();
    }

    public final int getAdCountForUnit(@NotNull String unitId) {
        Intrinsics.checkNotNullParameter(unitId, "unitId");
        Integer num = this.unitImpressions.get(unitId);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @NotNull
    public final List<oc.a> getOnFrequencyCapResetCallbacks() {
        return this.onFrequencyCapResetCallbacks;
    }

    public final int getTotalAdCounts() {
        return b0.sumOfInt(this.unitImpressions.values());
    }

    public final void setOnFrequencyCapResetCallbacks(@NotNull List<oc.a> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onFrequencyCapResetCallbacks = list;
    }

    public final void updateImpressions(@NotNull String unitId) {
        Integer frequencyCapDurationInSeconds;
        Intrinsics.checkNotNullParameter(unitId, "unitId");
        if (unitId.length() == 0 || (frequencyCapDurationInSeconds = getFrequencyCapDurationInSeconds()) == null || frequencyCapDurationInSeconds.intValue() <= 0) {
            return;
        }
        if (this.timerJob == null) {
            startTimer(frequencyCapDurationInSeconds.intValue());
        }
        Map<String, Integer> map = this.unitImpressions;
        Integer num = map.get(unitId);
        map.put(unitId, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FrequencyCapService(SessionRepository sessionRepository, CoroutineDispatcher coroutineDispatcher, s sVar, int i10, l lVar) {
        coroutineDispatcher = (i10 & 2) != 0 ? Dispatchers.getDefault() : coroutineDispatcher;
        this(sessionRepository, coroutineDispatcher, (i10 & 4) != 0 ? CoroutineScopeKt.CoroutineScope(coroutineDispatcher.plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null))) : sVar);
    }
}

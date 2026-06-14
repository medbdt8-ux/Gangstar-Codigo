package kotlinx.coroutines.flow;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.coroutines.CoroutineContext;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlin.reflect.KClass;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ReceiveChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class FlowKt {
    @Nullable
    public static final <T> Object all(@NotNull e eVar, @NotNull oc.p pVar, @NotNull jc.c<? super Boolean> cVar) {
        return FlowKt__LogicKt.all(eVar, pVar, cVar);
    }

    @Nullable
    public static final <T> Object any(@NotNull e eVar, @NotNull oc.p pVar, @NotNull jc.c<? super Boolean> cVar) {
        return FlowKt__LogicKt.any(eVar, pVar, cVar);
    }

    @NotNull
    public static final <T> e asFlow(@NotNull Iterable<? extends T> iterable) {
        return FlowKt__BuildersKt.asFlow(iterable);
    }

    @NotNull
    public static final <T> q asSharedFlow(@NotNull l lVar) {
        return FlowKt__ShareKt.asSharedFlow(lVar);
    }

    @NotNull
    public static final <T> u asStateFlow(@NotNull m mVar) {
        return FlowKt__ShareKt.asStateFlow(mVar);
    }

    @NotNull
    public static final <T> e cache(@NotNull e eVar) {
        return FlowKt__MigrationKt.cache(eVar);
    }

    @NotNull
    public static final <T> e callbackFlow(@NotNull oc.p pVar) {
        return FlowKt__BuildersKt.callbackFlow(pVar);
    }

    @NotNull
    public static final <T> e cancellable(@NotNull e eVar) {
        return FlowKt__ContextKt.cancellable(eVar);
    }

    @NotNull
    /* JADX INFO: renamed from: catch, reason: not valid java name */
    public static final <T> e m8840catch(@NotNull e eVar, @NotNull oc.q qVar) {
        return FlowKt__ErrorsKt.m8850catch(eVar, qVar);
    }

    @Nullable
    public static final <T> Object catchImpl(@NotNull e eVar, @NotNull f fVar, @NotNull jc.c<? super Throwable> cVar) {
        return FlowKt__ErrorsKt.catchImpl(eVar, fVar, cVar);
    }

    @NotNull
    public static final <T> e channelFlow(@NotNull oc.p pVar) {
        return FlowKt__BuildersKt.channelFlow(pVar);
    }

    @NotNull
    public static final <T> e chunked(@NotNull e eVar, int i10) {
        return FlowKt__TransformKt.chunked(eVar, i10);
    }

    @Nullable
    public static final Object collect(@NotNull e eVar, @NotNull jc.c<? super kotlin.m> cVar) {
        return FlowKt__CollectKt.collect(eVar, cVar);
    }

    @Nullable
    public static final <T> Object collectIndexed(@NotNull e eVar, @NotNull oc.q qVar, @NotNull jc.c<? super kotlin.m> cVar) {
        return FlowKt__CollectKt.collectIndexed(eVar, qVar, cVar);
    }

    @Nullable
    public static final <T> Object collectLatest(@NotNull e eVar, @NotNull oc.p pVar, @NotNull jc.c<? super kotlin.m> cVar) {
        return FlowKt__CollectKt.collectLatest(eVar, pVar, cVar);
    }

    @Nullable
    public static final <T> Object collectWhile(@NotNull e eVar, @NotNull oc.p pVar, @NotNull jc.c<? super kotlin.m> cVar) {
        return FlowKt__LimitKt.collectWhile(eVar, pVar, cVar);
    }

    @NotNull
    public static final <T1, T2, T3, T4, T5, R> e combineLatest(@NotNull e eVar, @NotNull e eVar2, @NotNull e eVar3, @NotNull e eVar4, @NotNull e eVar5, @NotNull oc.t tVar) {
        return FlowKt__MigrationKt.combineLatest(eVar, eVar2, eVar3, eVar4, eVar5, tVar);
    }

    @NotNull
    public static final <T, R> e compose(@NotNull e eVar, @NotNull oc.l lVar) {
        return FlowKt__MigrationKt.compose(eVar, lVar);
    }

    @NotNull
    public static final <T, R> e concatMap(@NotNull e eVar, @NotNull oc.l lVar) {
        return FlowKt__MigrationKt.concatMap(eVar, lVar);
    }

    @NotNull
    public static final <T> e concatWith(@NotNull e eVar, T t10) {
        return FlowKt__MigrationKt.concatWith(eVar, t10);
    }

    @NotNull
    public static final <T> e conflate(@NotNull e eVar) {
        return FlowKt__ContextKt.conflate(eVar);
    }

    @NotNull
    public static final <T> e consumeAsFlow(@NotNull ReceiveChannel receiveChannel) {
        return FlowKt__ChannelsKt.consumeAsFlow(receiveChannel);
    }

    @Nullable
    public static final <T> Object count(@NotNull e eVar, @NotNull jc.c<? super Integer> cVar) {
        return FlowKt__CountKt.count(eVar, cVar);
    }

    @NotNull
    public static final <T> e debounce(@NotNull e eVar, long j10) {
        return FlowKt__DelayKt.debounce(eVar, j10);
    }

    @NotNull
    /* JADX INFO: renamed from: debounce-HG0u8IE, reason: not valid java name */
    public static final <T> e m8841debounceHG0u8IE(@NotNull e eVar, long j10) {
        return FlowKt__DelayKt.m8844debounceHG0u8IE(eVar, j10);
    }

    @NotNull
    public static final <T> e debounceDuration(@NotNull e eVar, @NotNull oc.l lVar) {
        return FlowKt__DelayKt.debounceDuration(eVar, lVar);
    }

    @NotNull
    public static final <T> e delayEach(@NotNull e eVar, long j10) {
        return FlowKt__MigrationKt.delayEach(eVar, j10);
    }

    @NotNull
    public static final <T> e delayFlow(@NotNull e eVar, long j10) {
        return FlowKt__MigrationKt.delayFlow(eVar, j10);
    }

    @NotNull
    public static final <T> e distinctUntilChanged(@NotNull e eVar) {
        return FlowKt__DistinctKt.distinctUntilChanged(eVar);
    }

    @NotNull
    public static final <T, K> e distinctUntilChangedBy(@NotNull e eVar, @NotNull oc.l lVar) {
        return FlowKt__DistinctKt.distinctUntilChangedBy(eVar, lVar);
    }

    @NotNull
    public static final <T> e drop(@NotNull e eVar, int i10) {
        return FlowKt__LimitKt.drop(eVar, i10);
    }

    @NotNull
    public static final <T> e dropWhile(@NotNull e eVar, @NotNull oc.p pVar) {
        return FlowKt__LimitKt.dropWhile(eVar, pVar);
    }

    @Nullable
    public static final <T> Object emitAll(@NotNull f fVar, @NotNull ReceiveChannel receiveChannel, @NotNull jc.c<? super kotlin.m> cVar) {
        return FlowKt__ChannelsKt.emitAll(fVar, receiveChannel, cVar);
    }

    @NotNull
    public static final <T> e emptyFlow() {
        return FlowKt__BuildersKt.emptyFlow();
    }

    public static final void ensureActive(@NotNull f fVar) {
        FlowKt__EmittersKt.ensureActive(fVar);
    }

    @NotNull
    public static final <T> e filter(@NotNull e eVar, @NotNull oc.p pVar) {
        return FlowKt__TransformKt.filter(eVar, pVar);
    }

    @NotNull
    public static final <T> e filterNot(@NotNull e eVar, @NotNull oc.p pVar) {
        return FlowKt__TransformKt.filterNot(eVar, pVar);
    }

    @NotNull
    public static final <T> e filterNotNull(@NotNull e eVar) {
        return FlowKt__TransformKt.filterNotNull(eVar);
    }

    @Nullable
    public static final <T> Object first(@NotNull e eVar, @NotNull jc.c<? super T> cVar) {
        return FlowKt__ReduceKt.first(eVar, cVar);
    }

    @Nullable
    public static final <T> Object firstOrNull(@NotNull e eVar, @NotNull jc.c<? super T> cVar) {
        return FlowKt__ReduceKt.firstOrNull(eVar, cVar);
    }

    @NotNull
    public static final ReceiveChannel fixedPeriodTicker(@NotNull kotlinx.coroutines.s sVar, long j10) {
        return FlowKt__DelayKt.fixedPeriodTicker(sVar, j10);
    }

    @NotNull
    public static final <T, R> e flatMap(@NotNull e eVar, @NotNull oc.p pVar) {
        return FlowKt__MigrationKt.flatMap(eVar, pVar);
    }

    @NotNull
    public static final <T, R> e flatMapConcat(@NotNull e eVar, @NotNull oc.p pVar) {
        return FlowKt__MergeKt.flatMapConcat(eVar, pVar);
    }

    @NotNull
    public static final <T, R> e flatMapLatest(@NotNull e eVar, @NotNull oc.p pVar) {
        return FlowKt__MergeKt.flatMapLatest(eVar, pVar);
    }

    @NotNull
    public static final <T, R> e flatMapMerge(@NotNull e eVar, int i10, @NotNull oc.p pVar) {
        return FlowKt__MergeKt.flatMapMerge(eVar, i10, pVar);
    }

    @NotNull
    public static final <T> e flatten(@NotNull e eVar) {
        return FlowKt__MigrationKt.flatten(eVar);
    }

    @NotNull
    public static final <T> e flattenConcat(@NotNull e eVar) {
        return FlowKt__MergeKt.flattenConcat(eVar);
    }

    @NotNull
    public static final <T> e flattenMerge(@NotNull e eVar, int i10) {
        return FlowKt__MergeKt.flattenMerge(eVar, i10);
    }

    @NotNull
    public static final <T> e flow(@NotNull oc.p pVar) {
        return FlowKt__BuildersKt.flow(pVar);
    }

    @NotNull
    public static final <T1, T2, R> e flowCombine(@NotNull e eVar, @NotNull e eVar2, @NotNull oc.q qVar) {
        return FlowKt__ZipKt.flowCombine(eVar, eVar2, qVar);
    }

    @NotNull
    public static final <T1, T2, R> e flowCombineTransform(@NotNull e eVar, @NotNull e eVar2, @NotNull oc.r rVar) {
        return FlowKt__ZipKt.flowCombineTransform(eVar, eVar2, rVar);
    }

    @NotNull
    public static final <T> e flowOf(T t10) {
        return FlowKt__BuildersKt.flowOf(t10);
    }

    @NotNull
    public static final <T> e flowOn(@NotNull e eVar, @NotNull CoroutineContext coroutineContext) {
        return FlowKt__ContextKt.flowOn(eVar, coroutineContext);
    }

    @Nullable
    public static final <T, R> Object fold(@NotNull e eVar, R r10, @NotNull oc.q qVar, @NotNull jc.c<? super R> cVar) {
        return FlowKt__ReduceKt.fold(eVar, r10, qVar, cVar);
    }

    public static final <T> void forEach(@NotNull e eVar, @NotNull oc.p pVar) {
        FlowKt__MigrationKt.forEach(eVar, pVar);
    }

    public static final int getDEFAULT_CONCURRENCY() {
        return FlowKt__MergeKt.getDEFAULT_CONCURRENCY();
    }

    @Nullable
    public static final <T> Object last(@NotNull e eVar, @NotNull jc.c<? super T> cVar) {
        return FlowKt__ReduceKt.last(eVar, cVar);
    }

    @Nullable
    public static final <T> Object lastOrNull(@NotNull e eVar, @NotNull jc.c<? super T> cVar) {
        return FlowKt__ReduceKt.lastOrNull(eVar, cVar);
    }

    @NotNull
    public static final <T> Job launchIn(@NotNull e eVar, @NotNull kotlinx.coroutines.s sVar) {
        return FlowKt__CollectKt.launchIn(eVar, sVar);
    }

    @NotNull
    public static final <T, R> e map(@NotNull e eVar, @NotNull oc.p pVar) {
        return FlowKt__TransformKt.map(eVar, pVar);
    }

    @NotNull
    public static final <T, R> e mapLatest(@NotNull e eVar, @NotNull oc.p pVar) {
        return FlowKt__MergeKt.mapLatest(eVar, pVar);
    }

    @NotNull
    public static final <T, R> e mapNotNull(@NotNull e eVar, @NotNull oc.p pVar) {
        return FlowKt__TransformKt.mapNotNull(eVar, pVar);
    }

    @NotNull
    public static final <T> e merge(@NotNull Iterable<? extends e> iterable) {
        return FlowKt__MergeKt.merge(iterable);
    }

    @NotNull
    public static final Void noImpl() {
        return FlowKt__MigrationKt.noImpl();
    }

    @Nullable
    public static final <T> Object none(@NotNull e eVar, @NotNull oc.p pVar, @NotNull jc.c<? super Boolean> cVar) {
        return FlowKt__LogicKt.none(eVar, pVar, cVar);
    }

    @NotNull
    public static final <T> e observeOn(@NotNull e eVar, @NotNull CoroutineContext coroutineContext) {
        return FlowKt__MigrationKt.observeOn(eVar, coroutineContext);
    }

    @NotNull
    public static final <T> e onCompletion(@NotNull e eVar, @NotNull oc.q qVar) {
        return FlowKt__EmittersKt.onCompletion(eVar, qVar);
    }

    @NotNull
    public static final <T> e onEach(@NotNull e eVar, @NotNull oc.p pVar) {
        return FlowKt__TransformKt.onEach(eVar, pVar);
    }

    @NotNull
    public static final <T> e onEmpty(@NotNull e eVar, @NotNull oc.p pVar) {
        return FlowKt__EmittersKt.onEmpty(eVar, pVar);
    }

    @NotNull
    public static final <T> e onErrorResume(@NotNull e eVar, @NotNull e eVar2) {
        return FlowKt__MigrationKt.onErrorResume(eVar, eVar2);
    }

    @NotNull
    public static final <T> e onErrorResumeNext(@NotNull e eVar, @NotNull e eVar2) {
        return FlowKt__MigrationKt.onErrorResumeNext(eVar, eVar2);
    }

    @NotNull
    public static final <T> e onErrorReturn(@NotNull e eVar, T t10) {
        return FlowKt__MigrationKt.onErrorReturn(eVar, t10);
    }

    @NotNull
    public static final <T> e onStart(@NotNull e eVar, @NotNull oc.p pVar) {
        return FlowKt__EmittersKt.onStart(eVar, pVar);
    }

    @NotNull
    public static final <T> q onSubscription(@NotNull q qVar, @NotNull oc.p pVar) {
        return FlowKt__ShareKt.onSubscription(qVar, pVar);
    }

    @NotNull
    public static final <T> ReceiveChannel produceIn(@NotNull e eVar, @NotNull kotlinx.coroutines.s sVar) {
        return FlowKt__ChannelsKt.produceIn(eVar, sVar);
    }

    @NotNull
    public static final <T> e publish(@NotNull e eVar) {
        return FlowKt__MigrationKt.publish(eVar);
    }

    @NotNull
    public static final <T> e publishOn(@NotNull e eVar, @NotNull CoroutineContext coroutineContext) {
        return FlowKt__MigrationKt.publishOn(eVar, coroutineContext);
    }

    @NotNull
    public static final <T> e receiveAsFlow(@NotNull ReceiveChannel receiveChannel) {
        return FlowKt__ChannelsKt.receiveAsFlow(receiveChannel);
    }

    @Nullable
    public static final <S, T extends S> Object reduce(@NotNull e eVar, @NotNull oc.q qVar, @NotNull jc.c<? super S> cVar) {
        return FlowKt__ReduceKt.reduce(eVar, qVar, cVar);
    }

    @NotNull
    public static final <T> e replay(@NotNull e eVar) {
        return FlowKt__MigrationKt.replay(eVar);
    }

    @NotNull
    public static final <T> e retry(@NotNull e eVar, long j10, @NotNull oc.p pVar) {
        return FlowKt__ErrorsKt.retry(eVar, j10, pVar);
    }

    @NotNull
    public static final <T> e retryWhen(@NotNull e eVar, @NotNull oc.r rVar) {
        return FlowKt__ErrorsKt.retryWhen(eVar, rVar);
    }

    @NotNull
    public static final <T, R> e runningFold(@NotNull e eVar, R r10, @NotNull oc.q qVar) {
        return FlowKt__TransformKt.runningFold(eVar, r10, qVar);
    }

    @NotNull
    public static final <T> e runningReduce(@NotNull e eVar, @NotNull oc.q qVar) {
        return FlowKt__TransformKt.runningReduce(eVar, qVar);
    }

    @NotNull
    public static final <T> e sample(@NotNull e eVar, long j10) {
        return FlowKt__DelayKt.sample(eVar, j10);
    }

    @NotNull
    /* JADX INFO: renamed from: sample-HG0u8IE, reason: not valid java name */
    public static final <T> e m8842sampleHG0u8IE(@NotNull e eVar, long j10) {
        return FlowKt__DelayKt.m8845sampleHG0u8IE(eVar, j10);
    }

    @NotNull
    public static final <T, R> e scan(@NotNull e eVar, R r10, @NotNull oc.q qVar) {
        return FlowKt__TransformKt.scan(eVar, r10, qVar);
    }

    @NotNull
    public static final <T, R> e scanFold(@NotNull e eVar, R r10, @NotNull oc.q qVar) {
        return FlowKt__MigrationKt.scanFold(eVar, r10, qVar);
    }

    @NotNull
    public static final <T> e scanReduce(@NotNull e eVar, @NotNull oc.q qVar) {
        return FlowKt__MigrationKt.scanReduce(eVar, qVar);
    }

    @NotNull
    public static final <T> q shareIn(@NotNull e eVar, @NotNull kotlinx.coroutines.s sVar, @NotNull SharingStarted sharingStarted, int i10) {
        return FlowKt__ShareKt.shareIn(eVar, sVar, sharingStarted, i10);
    }

    @Nullable
    public static final <T> Object single(@NotNull e eVar, @NotNull jc.c<? super T> cVar) {
        return FlowKt__ReduceKt.single(eVar, cVar);
    }

    @Nullable
    public static final <T> Object singleOrNull(@NotNull e eVar, @NotNull jc.c<? super T> cVar) {
        return FlowKt__ReduceKt.singleOrNull(eVar, cVar);
    }

    @NotNull
    public static final <T> e skip(@NotNull e eVar, int i10) {
        return FlowKt__MigrationKt.skip(eVar, i10);
    }

    @NotNull
    public static final <T> e startWith(@NotNull e eVar, T t10) {
        return FlowKt__MigrationKt.startWith(eVar, t10);
    }

    @Nullable
    public static final <T> Object stateIn(@NotNull e eVar, @NotNull kotlinx.coroutines.s sVar, @NotNull jc.c<? super u> cVar) {
        return FlowKt__ShareKt.stateIn(eVar, sVar, cVar);
    }

    public static final <T> void subscribe(@NotNull e eVar) {
        FlowKt__MigrationKt.subscribe(eVar);
    }

    @NotNull
    public static final <T> e subscribeOn(@NotNull e eVar, @NotNull CoroutineContext coroutineContext) {
        return FlowKt__MigrationKt.subscribeOn(eVar, coroutineContext);
    }

    @NotNull
    public static final <T, R> e switchMap(@NotNull e eVar, @NotNull oc.p pVar) {
        return FlowKt__MigrationKt.switchMap(eVar, pVar);
    }

    @NotNull
    public static final <T> e take(@NotNull e eVar, int i10) {
        return FlowKt__LimitKt.take(eVar, i10);
    }

    @NotNull
    public static final <T> e takeWhile(@NotNull e eVar, @NotNull oc.p pVar) {
        return FlowKt__LimitKt.takeWhile(eVar, pVar);
    }

    @NotNull
    /* JADX INFO: renamed from: timeout-HG0u8IE, reason: not valid java name */
    public static final <T> e m8843timeoutHG0u8IE(@NotNull e eVar, long j10) {
        return FlowKt__DelayKt.m8846timeoutHG0u8IE(eVar, j10);
    }

    @Nullable
    public static final <T, C extends Collection<? super T>> Object toCollection(@NotNull e eVar, @NotNull C c10, @NotNull jc.c<? super C> cVar) {
        return FlowKt__CollectionKt.toCollection(eVar, c10, cVar);
    }

    @Nullable
    public static final <T> Object toList(@NotNull e eVar, @NotNull List<T> list, @NotNull jc.c<? super List<? extends T>> cVar) {
        return FlowKt__CollectionKt.toList(eVar, list, cVar);
    }

    @Nullable
    public static final <T> Object toSet(@NotNull e eVar, @NotNull Set<T> set, @NotNull jc.c<? super Set<? extends T>> cVar) {
        return FlowKt__CollectionKt.toSet(eVar, set, cVar);
    }

    @NotNull
    public static final <T, R> e transform(@NotNull e eVar, @NotNull oc.q qVar) {
        return FlowKt__EmittersKt.transform(eVar, qVar);
    }

    @NotNull
    public static final <T, R> e transformLatest(@NotNull e eVar, @NotNull oc.q qVar) {
        return FlowKt__MergeKt.transformLatest(eVar, qVar);
    }

    @NotNull
    public static final <T, R> e transformWhile(@NotNull e eVar, @NotNull oc.q qVar) {
        return FlowKt__LimitKt.transformWhile(eVar, qVar);
    }

    @NotNull
    public static final <T, R> e unsafeTransform(@NotNull e eVar, @NotNull oc.q qVar) {
        return FlowKt__EmittersKt.unsafeTransform(eVar, qVar);
    }

    @NotNull
    public static final <T> e withIndex(@NotNull e eVar) {
        return FlowKt__TransformKt.withIndex(eVar);
    }

    @NotNull
    public static final <T1, T2, R> e zip(@NotNull e eVar, @NotNull e eVar2, @NotNull oc.q qVar) {
        return FlowKt__ZipKt.zip(eVar, eVar2, qVar);
    }

    @NotNull
    public static final <T> e asFlow(@NotNull Iterator<? extends T> it) {
        return FlowKt__BuildersKt.asFlow(it);
    }

    @NotNull
    public static final <T> e buffer(@NotNull e eVar, int i10, @NotNull BufferOverflow bufferOverflow) {
        return FlowKt__ContextKt.buffer(eVar, i10, bufferOverflow);
    }

    @NotNull
    public static final <T1, T2, T3, T4, T5, R> e combine(@NotNull e eVar, @NotNull e eVar2, @NotNull e eVar3, @NotNull e eVar4, @NotNull e eVar5, @NotNull oc.t tVar) {
        return FlowKt__ZipKt.combine(eVar, eVar2, eVar3, eVar4, eVar5, tVar);
    }

    @NotNull
    public static final <T1, T2, T3, T4, R> e combineLatest(@NotNull e eVar, @NotNull e eVar2, @NotNull e eVar3, @NotNull e eVar4, @NotNull oc.s sVar) {
        return FlowKt__MigrationKt.combineLatest(eVar, eVar2, eVar3, eVar4, sVar);
    }

    @NotNull
    public static final <T1, T2, T3, T4, T5, R> e combineTransform(@NotNull e eVar, @NotNull e eVar2, @NotNull e eVar3, @NotNull e eVar4, @NotNull e eVar5, @NotNull oc.u uVar) {
        return FlowKt__ZipKt.combineTransform(eVar, eVar2, eVar3, eVar4, eVar5, uVar);
    }

    @NotNull
    public static final <T> e concatWith(@NotNull e eVar, @NotNull e eVar2) {
        return FlowKt__MigrationKt.concatWith(eVar, eVar2);
    }

    @Nullable
    public static final <T> Object count(@NotNull e eVar, @NotNull oc.p pVar, @NotNull jc.c<? super Integer> cVar) {
        return FlowKt__CountKt.count(eVar, pVar, cVar);
    }

    @NotNull
    public static final <T> e debounce(@NotNull e eVar, @NotNull oc.l lVar) {
        return FlowKt__DelayKt.debounce(eVar, lVar);
    }

    @NotNull
    public static final <T> e distinctUntilChanged(@NotNull e eVar, @NotNull oc.p pVar) {
        return FlowKt__DistinctKt.distinctUntilChanged(eVar, pVar);
    }

    @Nullable
    public static final <T> Object emitAll(@NotNull f fVar, @NotNull e eVar, @NotNull jc.c<? super kotlin.m> cVar) {
        return FlowKt__CollectKt.emitAll(fVar, eVar, cVar);
    }

    @NotNull
    public static final <R> e filterIsInstance(@NotNull e eVar, @NotNull KClass<R> kClass) {
        return FlowKt__TransformKt.filterIsInstance(eVar, kClass);
    }

    @Nullable
    public static final <T> Object first(@NotNull e eVar, @NotNull oc.p pVar, @NotNull jc.c<? super T> cVar) {
        return FlowKt__ReduceKt.first(eVar, pVar, cVar);
    }

    @Nullable
    public static final <T> Object firstOrNull(@NotNull e eVar, @NotNull oc.p pVar, @NotNull jc.c<? super T> cVar) {
        return FlowKt__ReduceKt.firstOrNull(eVar, pVar, cVar);
    }

    @NotNull
    public static final <T> e flowOf(@NotNull T... tArr) {
        return FlowKt__BuildersKt.flowOf((Object[]) tArr);
    }

    @NotNull
    public static final <T> e merge(@NotNull e eVar) {
        return FlowKt__MigrationKt.merge(eVar);
    }

    @NotNull
    public static final <T> e onErrorReturn(@NotNull e eVar, T t10, @NotNull oc.l lVar) {
        return FlowKt__MigrationKt.onErrorReturn(eVar, t10, lVar);
    }

    @NotNull
    public static final <T> e publish(@NotNull e eVar, int i10) {
        return FlowKt__MigrationKt.publish(eVar, i10);
    }

    @NotNull
    public static final <T> e replay(@NotNull e eVar, int i10) {
        return FlowKt__MigrationKt.replay(eVar, i10);
    }

    @NotNull
    public static final <T> e startWith(@NotNull e eVar, @NotNull e eVar2) {
        return FlowKt__MigrationKt.startWith(eVar, eVar2);
    }

    @NotNull
    public static final <T> u stateIn(@NotNull e eVar, @NotNull kotlinx.coroutines.s sVar, @NotNull SharingStarted sharingStarted, T t10) {
        return FlowKt__ShareKt.stateIn(eVar, sVar, sharingStarted, t10);
    }

    public static final <T> void subscribe(@NotNull e eVar, @NotNull oc.p pVar) {
        FlowKt__MigrationKt.subscribe(eVar, pVar);
    }

    @NotNull
    public static final e asFlow(@NotNull IntRange intRange) {
        return FlowKt__BuildersKt.asFlow(intRange);
    }

    @NotNull
    public static final <T1, T2, T3, T4, R> e combine(@NotNull e eVar, @NotNull e eVar2, @NotNull e eVar3, @NotNull e eVar4, @NotNull oc.s sVar) {
        return FlowKt__ZipKt.combine(eVar, eVar2, eVar3, eVar4, sVar);
    }

    @NotNull
    public static final <T1, T2, T3, R> e combineLatest(@NotNull e eVar, @NotNull e eVar2, @NotNull e eVar3, @NotNull oc.r rVar) {
        return FlowKt__MigrationKt.combineLatest(eVar, eVar2, eVar3, rVar);
    }

    @NotNull
    public static final <T1, T2, T3, T4, R> e combineTransform(@NotNull e eVar, @NotNull e eVar2, @NotNull e eVar3, @NotNull e eVar4, @NotNull oc.t tVar) {
        return FlowKt__ZipKt.combineTransform(eVar, eVar2, eVar3, eVar4, tVar);
    }

    @NotNull
    public static final <T> e merge(@NotNull e... eVarArr) {
        return FlowKt__MergeKt.merge(eVarArr);
    }

    public static final <T> void subscribe(@NotNull e eVar, @NotNull oc.p pVar, @NotNull oc.p pVar2) {
        FlowKt__MigrationKt.subscribe(eVar, pVar, pVar2);
    }

    @NotNull
    public static final e asFlow(@NotNull LongRange longRange) {
        return FlowKt__BuildersKt.asFlow(longRange);
    }

    @NotNull
    public static final <T1, T2, T3, R> e combine(@NotNull e eVar, @NotNull e eVar2, @NotNull e eVar3, @NotNull oc.r rVar) {
        return FlowKt__ZipKt.combine(eVar, eVar2, eVar3, rVar);
    }

    @NotNull
    public static final <T1, T2, R> e combineLatest(@NotNull e eVar, @NotNull e eVar2, @NotNull oc.q qVar) {
        return FlowKt__MigrationKt.combineLatest(eVar, eVar2, qVar);
    }

    @NotNull
    public static final <T1, T2, T3, R> e combineTransform(@NotNull e eVar, @NotNull e eVar2, @NotNull e eVar3, @NotNull oc.s sVar) {
        return FlowKt__ZipKt.combineTransform(eVar, eVar2, eVar3, sVar);
    }

    @NotNull
    public static final <T> e asFlow(@NotNull kotlin.sequences.f fVar) {
        return FlowKt__BuildersKt.asFlow(fVar);
    }

    @NotNull
    public static final <T1, T2, R> e combine(@NotNull e eVar, @NotNull e eVar2, @NotNull oc.q qVar) {
        return FlowKt__ZipKt.combine(eVar, eVar2, qVar);
    }

    @NotNull
    public static final <T1, T2, R> e combineTransform(@NotNull e eVar, @NotNull e eVar2, @NotNull oc.r rVar) {
        return FlowKt__ZipKt.combineTransform(eVar, eVar2, rVar);
    }

    @NotNull
    public static final <T> e asFlow(@NotNull oc.a aVar) {
        return FlowKt__BuildersKt.asFlow(aVar);
    }

    @NotNull
    public static final <T> e asFlow(@NotNull oc.l lVar) {
        return FlowKt__BuildersKt.asFlow(lVar);
    }

    @NotNull
    public static final e asFlow(@NotNull int[] iArr) {
        return FlowKt__BuildersKt.asFlow(iArr);
    }

    @NotNull
    public static final e asFlow(@NotNull long[] jArr) {
        return FlowKt__BuildersKt.asFlow(jArr);
    }

    @NotNull
    public static final <T> e asFlow(@NotNull T[] tArr) {
        return FlowKt__BuildersKt.asFlow(tArr);
    }
}

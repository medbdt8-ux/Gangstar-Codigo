package io.ktor.network.selector;

import java.io.IOException;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.spi.SelectorProvider;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class SelectorManagerSupport implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SelectorProvider f69698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f69699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f69700c;

    public static final class ClosedSelectorCancellationException extends CancellationException {
        public ClosedSelectorCancellationException() {
            super("Closed selector");
        }
    }

    static final class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f69701a = new a();

        a() {
        }

        public final void invoke(Throwable th) {
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return m.f77947a;
        }
    }

    public SelectorManagerSupport() {
        SelectorProvider selectorProviderProvider = SelectorProvider.provider();
        Intrinsics.checkNotNullExpressionValue(selectorProviderProvider, "provider(...)");
        this.f69698a = selectorProviderProvider;
    }

    private final b i(SelectionKey selectionKey) {
        Object objAttachment = selectionKey.attachment();
        if (objAttachment instanceof b) {
            return (b) objAttachment;
        }
        return null;
    }

    private final void n(SelectionKey selectionKey, b bVar) {
        selectionKey.attach(bVar);
    }

    protected final void a(Selector selector, b selectable) {
        Intrinsics.checkNotNullParameter(selector, "selector");
        Intrinsics.checkNotNullParameter(selectable, "selectable");
        try {
            SelectableChannel channel = selectable.getChannel();
            SelectionKey selectionKeyKeyFor = channel.keyFor(selector);
            int interestedOps = selectable.getInterestedOps();
            if (selectionKeyKeyFor == null) {
                if (interestedOps != 0) {
                    channel.register(selector, interestedOps, selectable);
                }
            } else if (selectionKeyKeyFor.interestOps() != interestedOps) {
                selectionKeyKeyFor.interestOps(interestedOps);
            }
            if (interestedOps != 0) {
                this.f69699b++;
            }
        } catch (Throwable th) {
            SelectionKey selectionKeyKeyFor2 = selectable.getChannel().keyFor(selector);
            if (selectionKeyKeyFor2 != null) {
                selectionKeyKeyFor2.cancel();
            }
            b(selectable, th);
        }
    }

    protected final void b(b attachment, Throwable cause) {
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        Intrinsics.checkNotNullParameter(cause, "cause");
        InterestSuspensionsMap suspensions = attachment.getSuspensions();
        for (SelectInterest selectInterest : SelectInterest.f69688a.getAllInterests()) {
            CancellableContinuation cancellableContinuationRemoveSuspension = suspensions.removeSuspension(selectInterest);
            if (cancellableContinuationRemoveSuspension != null) {
                Result.a aVar = Result.f77513a;
                cancellableContinuationRemoveSuspension.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(cause)));
            }
        }
    }

    protected final void c(Selector selector, Throwable th) {
        Intrinsics.checkNotNullParameter(selector, "selector");
        if (th == null) {
            th = new ClosedSelectorCancellationException();
        }
        Set<SelectionKey> setKeys = selector.keys();
        Intrinsics.checkNotNullExpressionValue(setKeys, "keys(...)");
        for (SelectionKey selectionKey : setKeys) {
            try {
                if (selectionKey.isValid()) {
                    selectionKey.interestOps(0);
                }
            } catch (CancelledKeyException unused) {
            }
            Object objAttachment = selectionKey.attachment();
            b bVar = objAttachment instanceof b ? (b) objAttachment : null;
            if (bVar != null) {
                b(bVar, th);
            }
            selectionKey.cancel();
        }
    }

    protected final int d() {
        return this.f69700c;
    }

    @Override // io.ktor.network.selector.d, kotlinx.coroutines.s
    @NotNull
    public abstract /* synthetic */ CoroutineContext getCoroutineContext();

    @Override // io.ktor.network.selector.d
    @NotNull
    public final SelectorProvider getProvider() {
        return this.f69698a;
    }

    protected final int h() {
        return this.f69699b;
    }

    protected final void j(SelectionKey key) {
        CancellableContinuation cancellableContinuationRemoveSuspension;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            int i10 = key.readyOps();
            int iInterestOps = key.interestOps();
            b bVarI = i(key);
            if (bVarI == null) {
                key.cancel();
                this.f69700c++;
                return;
            }
            InterestSuspensionsMap suspensions = bVarI.getSuspensions();
            int[] flags = SelectInterest.f69688a.getFlags();
            int length = flags.length;
            for (int i11 = 0; i11 < length; i11++) {
                if ((flags[i11] & i10) != 0 && (cancellableContinuationRemoveSuspension = suspensions.removeSuspension(i11)) != null) {
                    Result.a aVar = Result.f77513a;
                    cancellableContinuationRemoveSuspension.resumeWith(Result.m8231constructorimpl(m.f77947a));
                }
            }
            int i12 = (~i10) & iInterestOps;
            if (i12 != iInterestOps) {
                key.interestOps(i12);
            }
            if (i12 != 0) {
                this.f69699b++;
            }
        } catch (Throwable th) {
            key.cancel();
            this.f69700c++;
            b bVarI2 = i(key);
            if (bVarI2 != null) {
                b(bVarI2, th);
                n(key, null);
            }
        }
    }

    protected final void k(Set selectedKeys, Set keys) {
        Intrinsics.checkNotNullParameter(selectedKeys, "selectedKeys");
        Intrinsics.checkNotNullParameter(keys, "keys");
        int size = selectedKeys.size();
        this.f69699b = keys.size() - size;
        this.f69700c = 0;
        if (size <= 0) {
            return;
        }
        Iterator it = selectedKeys.iterator();
        while (it.hasNext()) {
            j((SelectionKey) it.next());
            it.remove();
        }
    }

    protected abstract void l(b bVar);

    protected final void m(int i10) {
        this.f69700c = i10;
    }

    @Override // io.ktor.network.selector.d
    public abstract /* synthetic */ void notifyClosed(@NotNull b bVar);

    @Override // io.ktor.network.selector.d
    @Nullable
    public final Object select(@NotNull b bVar, @NotNull SelectInterest selectInterest, @NotNull jc.c<? super m> cVar) throws IOException {
        int interestedOps = bVar.getInterestedOps();
        int flag = selectInterest.getFlag();
        if (bVar.isClosed()) {
            SelectorManagerSupportKt.a();
            throw new KotlinNothingValueException();
        }
        if ((interestedOps & flag) == 0) {
            SelectorManagerSupportKt.b(interestedOps, flag);
            throw new KotlinNothingValueException();
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(kotlin.coroutines.intrinsics.a.intercepted(cVar), 1);
        cancellableContinuationImpl.initCancellability();
        cancellableContinuationImpl.invokeOnCancellation(a.f69701a);
        bVar.getSuspensions().addSuspension(selectInterest, cancellableContinuationImpl);
        if (!cancellableContinuationImpl.isCancelled()) {
            l(bVar);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar);
        }
        return result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? result : m.f77947a;
    }
}

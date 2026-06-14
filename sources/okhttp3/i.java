package okhttp3;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f80504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f80505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Runnable f80506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ExecutorService f80507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayDeque f80508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque f80509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayDeque f80510g;

    public i() {
        this.f80504a = 64;
        this.f80505b = 5;
        this.f80508e = new ArrayDeque();
        this.f80509f = new ArrayDeque();
        this.f80510g = new ArrayDeque();
    }

    private final RealCall.a a(String str) {
        for (RealCall.a aVar : this.f80509f) {
            if (Intrinsics.areEqual(aVar.getHost(), str)) {
                return aVar;
            }
        }
        for (RealCall.a aVar2 : this.f80508e) {
            if (Intrinsics.areEqual(aVar2.getHost(), str)) {
                return aVar2;
            }
        }
        return null;
    }

    private final void b(Deque deque, Object obj) {
        Runnable idleCallback;
        synchronized (this) {
            if (!deque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            idleCallback = getIdleCallback();
            kotlin.m mVar = kotlin.m.f77947a;
        }
        if (c() || idleCallback == null) {
            return;
        }
        idleCallback.run();
    }

    private final boolean c() {
        int i10;
        boolean z10;
        if (Util.f80518h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = this.f80508e.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "readyAsyncCalls.iterator()");
                while (it.hasNext()) {
                    RealCall.a asyncCall = (RealCall.a) it.next();
                    if (this.f80509f.size() >= getMaxRequests()) {
                        break;
                    }
                    if (asyncCall.getCallsPerHost().get() < getMaxRequestsPerHost()) {
                        it.remove();
                        asyncCall.getCallsPerHost().incrementAndGet();
                        Intrinsics.checkNotNullExpressionValue(asyncCall, "asyncCall");
                        arrayList.add(asyncCall);
                        this.f80509f.add(asyncCall);
                    }
                }
                z10 = runningCallsCount() > 0;
                kotlin.m mVar = kotlin.m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        for (i10 = 0; i10 < size; i10++) {
            ((RealCall.a) arrayList.get(i10)).executeOn(executorService());
        }
        return z10;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_executorService, reason: not valid java name */
    public final ExecutorService m9043deprecated_executorService() {
        return executorService();
    }

    public final synchronized void cancelAll() {
        try {
            Iterator it = this.f80508e.iterator();
            while (it.hasNext()) {
                ((RealCall.a) it.next()).getCall().cancel();
            }
            Iterator it2 = this.f80509f.iterator();
            while (it2.hasNext()) {
                ((RealCall.a) it2.next()).getCall().cancel();
            }
            Iterator it3 = this.f80510g.iterator();
            while (it3.hasNext()) {
                ((RealCall) it3.next()).cancel();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void enqueue$okhttp(@NotNull RealCall.a call) {
        RealCall.a aVarA;
        Intrinsics.checkNotNullParameter(call, "call");
        synchronized (this) {
            try {
                this.f80508e.add(call);
                if (!call.getCall().getForWebSocket() && (aVarA = a(call.getHost())) != null) {
                    call.reuseCallsPerHostFrom(aVarA);
                }
                kotlin.m mVar = kotlin.m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
        c();
    }

    public final synchronized void executed$okhttp(@NotNull RealCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.f80510g.add(call);
    }

    @NotNull
    public final synchronized ExecutorService executorService() {
        ExecutorService executorService;
        try {
            if (this.f80507d == null) {
                this.f80507d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory(Intrinsics.stringPlus(Util.f80519i, " Dispatcher"), false));
            }
            executorService = this.f80507d;
            Intrinsics.checkNotNull(executorService);
        } catch (Throwable th) {
            throw th;
        }
        return executorService;
    }

    public final void finished$okhttp(@NotNull RealCall.a call) {
        Intrinsics.checkNotNullParameter(call, "call");
        call.getCallsPerHost().decrementAndGet();
        b(this.f80509f, call);
    }

    @Nullable
    public final synchronized Runnable getIdleCallback() {
        return this.f80506c;
    }

    public final synchronized int getMaxRequests() {
        return this.f80504a;
    }

    public final synchronized int getMaxRequestsPerHost() {
        return this.f80505b;
    }

    @NotNull
    public final synchronized List<c> queuedCalls() {
        List<c> listUnmodifiableList;
        try {
            ArrayDeque arrayDeque = this.f80508e;
            ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(arrayDeque, 10));
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                arrayList.add(((RealCall.a) it.next()).getCall());
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(readyAsyncCalls.map { it.call })");
        } catch (Throwable th) {
            throw th;
        }
        return listUnmodifiableList;
    }

    public final synchronized int queuedCallsCount() {
        return this.f80508e.size();
    }

    @NotNull
    public final synchronized List<c> runningCalls() {
        List<c> listUnmodifiableList;
        try {
            ArrayDeque arrayDeque = this.f80510g;
            ArrayDeque arrayDeque2 = this.f80509f;
            ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(arrayDeque2, 10));
            Iterator it = arrayDeque2.iterator();
            while (it.hasNext()) {
                arrayList.add(((RealCall.a) it.next()).getCall());
            }
            listUnmodifiableList = Collections.unmodifiableList(b0.plus((Collection) arrayDeque, (Iterable) arrayList));
            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(running…yncCalls.map { it.call })");
        } catch (Throwable th) {
            throw th;
        }
        return listUnmodifiableList;
    }

    public final synchronized int runningCallsCount() {
        return this.f80509f.size() + this.f80510g.size();
    }

    public final synchronized void setIdleCallback(@Nullable Runnable runnable) {
        this.f80506c = runnable;
    }

    public final void setMaxRequests(int i10) {
        if (i10 < 1) {
            throw new IllegalArgumentException(Intrinsics.stringPlus("max < 1: ", Integer.valueOf(i10)).toString());
        }
        synchronized (this) {
            this.f80504a = i10;
            kotlin.m mVar = kotlin.m.f77947a;
        }
        c();
    }

    public final void setMaxRequestsPerHost(int i10) {
        if (i10 < 1) {
            throw new IllegalArgumentException(Intrinsics.stringPlus("max < 1: ", Integer.valueOf(i10)).toString());
        }
        synchronized (this) {
            this.f80505b = i10;
            kotlin.m mVar = kotlin.m.f77947a;
        }
        c();
    }

    public final void finished$okhttp(@NotNull RealCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        b(this.f80510g, call);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(@NotNull ExecutorService executorService) {
        this();
        Intrinsics.checkNotNullParameter(executorService, "executorService");
        this.f80507d = executorService;
    }
}

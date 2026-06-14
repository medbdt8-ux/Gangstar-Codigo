package kotlinx.coroutines.debug.internal;

import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.b0;
import kotlin.collections.n;
import kotlin.collections.o0;
import kotlin.concurrent.ThreadsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.m;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineId;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.debug.internal.DebugProbesImpl;
import kotlinx.coroutines.internal.s;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class DebugProbesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DebugProbesImpl f78586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final StackTraceElement f78587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final SimpleDateFormat f78588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Thread f78589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ConcurrentWeakMap f78590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicInteger f78591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicLong f78592g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f78593h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static boolean f78594i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static boolean f78595j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final l f78596k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final ConcurrentWeakMap f78597l;

    public static final class a implements jc.c, kotlin.coroutines.jvm.internal.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final jc.c f78598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final DebugCoroutineInfoImpl f78599b;

        public a(@NotNull jc.c<Object> cVar, @NotNull DebugCoroutineInfoImpl debugCoroutineInfoImpl) {
            this.f78598a = cVar;
            this.f78599b = debugCoroutineInfoImpl;
        }

        private final k a() {
            return this.f78599b.getCreationStackBottom$kotlinx_coroutines_core();
        }

        @Override // kotlin.coroutines.jvm.internal.b
        @Nullable
        public kotlin.coroutines.jvm.internal.b getCallerFrame() {
            k kVarA = a();
            if (kVarA != null) {
                return kVarA.getCallerFrame();
            }
            return null;
        }

        @Override // jc.c
        @NotNull
        public CoroutineContext getContext() {
            return this.f78598a.getContext();
        }

        @Override // kotlin.coroutines.jvm.internal.b
        @Nullable
        public StackTraceElement getStackTraceElement() {
            k kVarA = a();
            if (kVarA != null) {
                return kVarA.getStackTraceElement();
            }
            return null;
        }

        @Override // jc.c
        public void resumeWith(@NotNull Object obj) {
            DebugProbesImpl.f78586a.t(this);
            this.f78598a.resumeWith(obj);
        }

        @NotNull
        public String toString() {
            return this.f78598a.toString();
        }
    }

    public static final class b implements l {
        @Override // oc.l
        public final e invoke(a aVar) {
            CoroutineContext context;
            if (DebugProbesImpl.f78586a.o(aVar) || (context = aVar.f78599b.getContext()) == null) {
                return null;
            }
            return new e(aVar.f78599b, context);
        }
    }

    public static final class c implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return kotlin.comparisons.a.compareValues(Long.valueOf(((a) obj).f78599b.f78583b), Long.valueOf(((a) obj2).f78599b.f78583b));
        }
    }

    public static final class d implements l {
        @Override // oc.l
        public final DebuggerInfo invoke(a aVar) {
            CoroutineContext context;
            if (DebugProbesImpl.f78586a.o(aVar) || (context = aVar.f78599b.getContext()) == null) {
                return null;
            }
            return new DebuggerInfo(aVar.f78599b, context);
        }
    }

    static {
        DebugProbesImpl debugProbesImpl = new DebugProbesImpl();
        f78586a = debugProbesImpl;
        f78587b = new a.a().coroutineCreation();
        f78588c = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        f78590e = new ConcurrentWeakMap(false, 1, null);
        f78591f = new AtomicInteger(0);
        f78592g = new AtomicLong(0L);
        f78593h = true;
        f78595j = true;
        f78596k = debugProbesImpl.l();
        f78597l = new ConcurrentWeakMap(true);
    }

    private DebugProbesImpl() {
    }

    private final String A(Object obj) {
        return DebugProbesImplKt.a(obj.toString());
    }

    private final void B(kotlin.coroutines.jvm.internal.b bVar, String str) {
        boolean z10;
        if (isInstalled$kotlinx_coroutines_debug()) {
            ConcurrentWeakMap concurrentWeakMap = f78597l;
            DebugCoroutineInfoImpl debugCoroutineInfoImpl = (DebugCoroutineInfoImpl) concurrentWeakMap.remove(bVar);
            if (debugCoroutineInfoImpl != null) {
                z10 = false;
            } else {
                a aVarR = r(bVar);
                if (aVarR == null || (debugCoroutineInfoImpl = aVarR.f78599b) == null) {
                    return;
                }
                kotlin.coroutines.jvm.internal.b lastObservedFrame$kotlinx_coroutines_core = debugCoroutineInfoImpl.getLastObservedFrame$kotlinx_coroutines_core();
                kotlin.coroutines.jvm.internal.b bVarU = lastObservedFrame$kotlinx_coroutines_core != null ? u(lastObservedFrame$kotlinx_coroutines_core) : null;
                if (bVarU != null) {
                    concurrentWeakMap.remove(bVarU);
                }
                z10 = true;
            }
            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<*>");
            debugCoroutineInfoImpl.updateState$kotlinx_coroutines_core(str, (jc.c) bVar, z10);
            kotlin.coroutines.jvm.internal.b bVarU2 = u(bVar);
            if (bVarU2 == null) {
                return;
            }
            concurrentWeakMap.put(bVarU2, debugCoroutineInfoImpl);
        }
    }

    private final void C(jc.c cVar, String str) {
        if (isInstalled$kotlinx_coroutines_debug()) {
            if (f78595j && cVar.getContext() == EmptyCoroutineContext.f77715a) {
                return;
            }
            if (Intrinsics.areEqual(str, "RUNNING")) {
                kotlin.coroutines.jvm.internal.b bVar = cVar instanceof kotlin.coroutines.jvm.internal.b ? (kotlin.coroutines.jvm.internal.b) cVar : null;
                if (bVar == null) {
                    return;
                }
                B(bVar, str);
                return;
            }
            a aVarQ = q(cVar);
            if (aVarQ == null) {
                return;
            }
            D(aVarQ, cVar, str);
        }
    }

    private final void D(a aVar, jc.c cVar, String str) {
        if (isInstalled$kotlinx_coroutines_debug()) {
            aVar.f78599b.updateState$kotlinx_coroutines_core(str, cVar, true);
        }
    }

    private final void c(Job job, Map map, StringBuilder sb2, String str) {
        DebugCoroutineInfoImpl debugCoroutineInfoImpl = (DebugCoroutineInfoImpl) map.get(job);
        if (debugCoroutineInfoImpl != null) {
            StackTraceElement stackTraceElement = (StackTraceElement) b0.firstOrNull((List) debugCoroutineInfoImpl.lastObservedStackTrace$kotlinx_coroutines_core());
            sb2.append(str + k(job) + ", continuation is " + debugCoroutineInfoImpl.getState$kotlinx_coroutines_core() + " at line " + stackTraceElement + '\n');
            StringBuilder sb3 = new StringBuilder();
            sb3.append(str);
            sb3.append('\t');
            str = sb3.toString();
        } else if (!(job instanceof s)) {
            sb2.append(str + k(job) + '\n');
            StringBuilder sb4 = new StringBuilder();
            sb4.append(str);
            sb4.append('\t');
            str = sb4.toString();
        }
        Iterator<Object> it = job.getChildren().iterator();
        while (it.hasNext()) {
            c((Job) it.next(), map, sb2, str);
        }
    }

    private final jc.c d(jc.c cVar, k kVar) {
        if (!isInstalled$kotlinx_coroutines_debug()) {
            return cVar;
        }
        a aVar = new a(cVar, new DebugCoroutineInfoImpl(cVar.getContext(), kVar, n().incrementAndGet()));
        ConcurrentWeakMap concurrentWeakMap = f78590e;
        concurrentWeakMap.put(aVar, Boolean.TRUE);
        if (!isInstalled$kotlinx_coroutines_debug()) {
            concurrentWeakMap.clear();
        }
        return aVar;
    }

    private final void e(PrintStream printStream) {
        if (!isInstalled$kotlinx_coroutines_debug()) {
            throw new IllegalStateException("Debug probes are not installed");
        }
        printStream.print("Coroutines dump " + f78588c.format(Long.valueOf(System.currentTimeMillis())));
        for (a aVar : kotlin.sequences.i.sortedWith(kotlin.sequences.i.filter(b0.asSequence(j()), new l() { // from class: kotlinx.coroutines.debug.internal.f
            @Override // oc.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DebugProbesImpl.f((DebugProbesImpl.a) obj));
            }
        }), new c())) {
            DebugCoroutineInfoImpl debugCoroutineInfoImpl = aVar.f78599b;
            List listLastObservedStackTrace$kotlinx_coroutines_core = debugCoroutineInfoImpl.lastObservedStackTrace$kotlinx_coroutines_core();
            DebugProbesImpl debugProbesImpl = f78586a;
            List listG = debugProbesImpl.g(debugCoroutineInfoImpl.getState$kotlinx_coroutines_core(), debugCoroutineInfoImpl.lastObservedThread, listLastObservedStackTrace$kotlinx_coroutines_core);
            printStream.print("\n\nCoroutine " + aVar.f78598a + ", state: " + ((Intrinsics.areEqual(debugCoroutineInfoImpl.getState$kotlinx_coroutines_core(), "RUNNING") && listG == listLastObservedStackTrace$kotlinx_coroutines_core) ? debugCoroutineInfoImpl.getState$kotlinx_coroutines_core() + " (Last suspension stacktrace, not an actual stacktrace)" : debugCoroutineInfoImpl.getState$kotlinx_coroutines_core()));
            if (listLastObservedStackTrace$kotlinx_coroutines_core.isEmpty()) {
                printStream.print("\n\tat " + f78587b);
                debugProbesImpl.s(printStream, debugCoroutineInfoImpl.getCreationStackTrace());
            } else {
                debugProbesImpl.s(printStream, listG);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(a aVar) {
        return !f78586a.o(aVar);
    }

    private final List g(String str, Thread thread, List list) {
        Object objM8231constructorimpl;
        if (!Intrinsics.areEqual(str, "RUNNING") || thread == null) {
            return list;
        }
        try {
            Result.a aVar = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(thread.getStackTrace());
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m8236isFailureimpl(objM8231constructorimpl)) {
            objM8231constructorimpl = null;
        }
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) objM8231constructorimpl;
        if (stackTraceElementArr == null) {
            return list;
        }
        int length = stackTraceElementArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                i10 = -1;
                break;
            }
            StackTraceElement stackTraceElement = stackTraceElementArr[i10];
            if (Intrinsics.areEqual(stackTraceElement.getClassName(), "kotlin.coroutines.jvm.internal.BaseContinuationImpl") && Intrinsics.areEqual(stackTraceElement.getMethodName(), "resumeWith") && Intrinsics.areEqual(stackTraceElement.getFileName(), "ContinuationImpl.kt")) {
                break;
            }
            i10++;
        }
        Pair pairH = h(i10, stackTraceElementArr, list);
        int iIntValue = ((Number) pairH.component1()).intValue();
        int iIntValue2 = ((Number) pairH.component2()).intValue();
        if (iIntValue == -1) {
            return list;
        }
        ArrayList arrayList = new ArrayList((((list.size() + i10) - iIntValue) - 1) - iIntValue2);
        int i11 = i10 - iIntValue2;
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList.add(stackTraceElementArr[i12]);
        }
        int size = list.size();
        for (int i13 = iIntValue + 1; i13 < size; i13++) {
            arrayList.add(list.get(i13));
        }
        return arrayList;
    }

    private final Pair h(int i10, StackTraceElement[] stackTraceElementArr, List list) {
        for (int i11 = 0; i11 < 3; i11++) {
            int i12 = f78586a.i((i10 - 1) - i11, stackTraceElementArr, list);
            if (i12 != -1) {
                return TuplesKt.to(Integer.valueOf(i12), Integer.valueOf(i11));
            }
        }
        return TuplesKt.to(-1, 0);
    }

    private final int i(int i10, StackTraceElement[] stackTraceElementArr, List list) {
        StackTraceElement stackTraceElement = (StackTraceElement) n.getOrNull(stackTraceElementArr, i10);
        if (stackTraceElement == null) {
            return -1;
        }
        Iterator it = list.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            StackTraceElement stackTraceElement2 = (StackTraceElement) it.next();
            if (Intrinsics.areEqual(stackTraceElement2.getFileName(), stackTraceElement.getFileName()) && Intrinsics.areEqual(stackTraceElement2.getClassName(), stackTraceElement.getClassName()) && Intrinsics.areEqual(stackTraceElement2.getMethodName(), stackTraceElement.getMethodName())) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    private final Set j() {
        return f78590e.keySet();
    }

    private final String k(Job job) {
        return job instanceof JobSupport ? ((JobSupport) job).toDebugString() : job.toString();
    }

    private final l l() {
        Object objM8231constructorimpl;
        try {
            Result.a aVar = Result.f77513a;
            Object objNewInstance = Class.forName("kotlinx.coroutines.debug.ByteBuddyDynamicAttach").getConstructors()[0].newInstance(null);
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Function1<kotlin.Boolean, kotlin.Unit>");
            objM8231constructorimpl = Result.m8231constructorimpl((l) TypeIntrinsics.beforeCheckcastToFunctionOfArity(objNewInstance, 1));
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        return (l) (Result.m8236isFailureimpl(objM8231constructorimpl) ? null : objM8231constructorimpl);
    }

    private final /* synthetic */ AtomicInteger m() {
        return f78591f;
    }

    private final /* synthetic */ AtomicLong n() {
        return f78592g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean o(a aVar) {
        Job job;
        CoroutineContext context = aVar.f78599b.getContext();
        if (context == null || (job = (Job) context.get(Job.Q8)) == null || !job.isCompleted()) {
            return false;
        }
        f78590e.remove(aVar);
        return true;
    }

    private final boolean p(StackTraceElement stackTraceElement) {
        return kotlin.text.j.startsWith$default(stackTraceElement.getClassName(), "kotlinx.coroutines", false, 2, (Object) null);
    }

    private final a q(jc.c cVar) {
        kotlin.coroutines.jvm.internal.b bVar = cVar instanceof kotlin.coroutines.jvm.internal.b ? (kotlin.coroutines.jvm.internal.b) cVar : null;
        if (bVar != null) {
            return r(bVar);
        }
        return null;
    }

    private final a r(kotlin.coroutines.jvm.internal.b bVar) {
        while (!(bVar instanceof a)) {
            bVar = bVar.getCallerFrame();
            if (bVar == null) {
                return null;
            }
        }
        return (a) bVar;
    }

    private final void s(PrintStream printStream, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            printStream.print("\n\tat " + ((StackTraceElement) it.next()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(a aVar) {
        kotlin.coroutines.jvm.internal.b bVarU;
        f78590e.remove(aVar);
        kotlin.coroutines.jvm.internal.b lastObservedFrame$kotlinx_coroutines_core = aVar.f78599b.getLastObservedFrame$kotlinx_coroutines_core();
        if (lastObservedFrame$kotlinx_coroutines_core == null || (bVarU = u(lastObservedFrame$kotlinx_coroutines_core)) == null) {
            return;
        }
        f78597l.remove(bVarU);
    }

    private final kotlin.coroutines.jvm.internal.b u(kotlin.coroutines.jvm.internal.b bVar) {
        do {
            bVar = bVar.getCallerFrame();
            if (bVar == null) {
                return null;
            }
        } while (bVar.getStackTraceElement() == null);
        return bVar;
    }

    private final List v(Throwable th) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        int i10 = -1;
        int length2 = stackTrace.length - 1;
        if (length2 >= 0) {
            while (true) {
                int i11 = length2 - 1;
                if (Intrinsics.areEqual(stackTrace[length2].getClassName(), "kotlin.coroutines.jvm.internal.DebugProbesKt")) {
                    i10 = length2;
                    break;
                }
                if (i11 < 0) {
                    break;
                }
                length2 = i11;
            }
        }
        int i12 = i10 + 1;
        if (!f78593h) {
            int i13 = length - i12;
            ArrayList arrayList = new ArrayList(i13);
            for (int i14 = 0; i14 < i13; i14++) {
                arrayList.add(stackTrace[i14 + i12]);
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList((length - i12) + 1);
        while (i12 < length) {
            if (p(stackTrace[i12])) {
                arrayList2.add(stackTrace[i12]);
                int i15 = i12 + 1;
                while (i15 < length && p(stackTrace[i15])) {
                    i15++;
                }
                int i16 = i15 - 1;
                int i17 = i16;
                while (i17 > i12 && stackTrace[i17].getFileName() == null) {
                    i17--;
                }
                if (i17 > i12 && i17 < i16) {
                    arrayList2.add(stackTrace[i17]);
                }
                arrayList2.add(stackTrace[i16]);
                i12 = i15;
            } else {
                arrayList2.add(stackTrace[i12]);
                i12++;
            }
        }
        return arrayList2;
    }

    private final void w() {
        f78589d = ThreadsKt.thread$default(false, true, null, "Coroutines Debugger Cleaner", 0, new oc.a() { // from class: kotlinx.coroutines.debug.internal.g
            @Override // oc.a
            public final Object invoke() {
                return DebugProbesImpl.x();
            }
        }, 21, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m x() {
        f78597l.runWeakRefQueueCleaningLoopUntilInterrupted();
        return m.f77947a;
    }

    private final void y() throws InterruptedException {
        Thread thread = f78589d;
        if (thread == null) {
            return;
        }
        f78589d = null;
        thread.interrupt();
        thread.join();
    }

    private final k z(List list) {
        k kVar = null;
        if (!list.isEmpty()) {
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                kVar = new k(kVar, (StackTraceElement) listIterator.previous());
            }
        }
        return new k(kVar, f78587b);
    }

    public final void dumpCoroutines(@NotNull PrintStream printStream) {
        synchronized (printStream) {
            f78586a.e(printStream);
            m mVar = m.f77947a;
        }
    }

    @NotNull
    public final List<e> dumpCoroutinesInfo() {
        if (isInstalled$kotlinx_coroutines_debug()) {
            return kotlin.sequences.i.toList(kotlin.sequences.i.mapNotNull(kotlin.sequences.i.sortedWith(b0.asSequence(j()), new h()), new b()));
        }
        throw new IllegalStateException("Debug probes are not installed");
    }

    @NotNull
    public final Object[] dumpCoroutinesInfoAsJsonAndReferences() {
        String name;
        List<e> listDumpCoroutinesInfo = dumpCoroutinesInfo();
        int size = listDumpCoroutinesInfo.size();
        ArrayList arrayList = new ArrayList(size);
        ArrayList arrayList2 = new ArrayList(size);
        ArrayList arrayList3 = new ArrayList(size);
        for (e eVar : listDumpCoroutinesInfo) {
            CoroutineContext context = eVar.getContext();
            CoroutineName coroutineName = (CoroutineName) context.get(CoroutineName.f78393f);
            Long lValueOf = null;
            String strA = (coroutineName == null || (name = coroutineName.getName()) == null) ? null : A(name);
            CoroutineDispatcher coroutineDispatcher = (CoroutineDispatcher) context.get(CoroutineDispatcher.Key);
            String strA2 = coroutineDispatcher != null ? A(coroutineDispatcher) : null;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("\n                {\n                    \"name\": ");
            sb2.append(strA);
            sb2.append(",\n                    \"id\": ");
            CoroutineId coroutineId = (CoroutineId) context.get(CoroutineId.f78391f);
            if (coroutineId != null) {
                lValueOf = Long.valueOf(coroutineId.getId());
            }
            sb2.append(lValueOf);
            sb2.append(",\n                    \"dispatcher\": ");
            sb2.append(strA2);
            sb2.append(",\n                    \"sequenceNumber\": ");
            sb2.append(eVar.getSequenceNumber());
            sb2.append(",\n                    \"state\": \"");
            sb2.append(eVar.getState());
            sb2.append("\"\n                } \n                ");
            arrayList3.add(kotlin.text.j.trimIndent(sb2.toString()));
            arrayList2.add(eVar.getLastObservedFrame());
            arrayList.add(eVar.getLastObservedThread());
        }
        return new Object[]{'[' + b0.joinToString$default(arrayList3, null, null, null, 0, null, null, 63, null) + ']', arrayList.toArray(new Thread[0]), arrayList2.toArray(new kotlin.coroutines.jvm.internal.b[0]), listDumpCoroutinesInfo.toArray(new e[0])};
    }

    @NotNull
    public final List<DebuggerInfo> dumpDebuggerInfo() {
        if (isInstalled$kotlinx_coroutines_debug()) {
            return kotlin.sequences.i.toList(kotlin.sequences.i.mapNotNull(kotlin.sequences.i.sortedWith(b0.asSequence(j()), new h()), new d()));
        }
        throw new IllegalStateException("Debug probes are not installed");
    }

    @NotNull
    public final List<StackTraceElement> enhanceStackTraceWithThreadDump(@NotNull e eVar, @NotNull List<StackTraceElement> list) {
        return g(eVar.getState(), eVar.getLastObservedThread(), list);
    }

    @NotNull
    public final String enhanceStackTraceWithThreadDumpAsJson(@NotNull e eVar) {
        List<StackTraceElement> listEnhanceStackTraceWithThreadDump = enhanceStackTraceWithThreadDump(eVar, eVar.lastObservedStackTrace());
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : listEnhanceStackTraceWithThreadDump) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("\n                {\n                    \"declaringClass\": \"");
            sb2.append(stackTraceElement.getClassName());
            sb2.append("\",\n                    \"methodName\": \"");
            sb2.append(stackTraceElement.getMethodName());
            sb2.append("\",\n                    \"fileName\": ");
            String fileName = stackTraceElement.getFileName();
            sb2.append(fileName != null ? A(fileName) : null);
            sb2.append(",\n                    \"lineNumber\": ");
            sb2.append(stackTraceElement.getLineNumber());
            sb2.append("\n                }\n                ");
            arrayList.add(kotlin.text.j.trimIndent(sb2.toString()));
        }
        return '[' + b0.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null) + ']';
    }

    public final boolean getEnableCreationStackTraces$kotlinx_coroutines_core() {
        return f78594i;
    }

    public final boolean getIgnoreCoroutinesWithEmptyContext() {
        return f78595j;
    }

    public final boolean getSanitizeStackTraces$kotlinx_coroutines_core() {
        return f78593h;
    }

    @NotNull
    public final String hierarchyToString$kotlinx_coroutines_core(@NotNull Job job) {
        if (!isInstalled$kotlinx_coroutines_debug()) {
            throw new IllegalStateException("Debug probes are not installed");
        }
        Set setJ = j();
        ArrayList<a> arrayList = new ArrayList();
        for (Object obj : setJ) {
            if (((a) obj).f78598a.getContext().get(Job.Q8) != null) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.m.coerceAtLeast(o0.mapCapacity(b0.collectionSizeOrDefault(arrayList, 10)), 16));
        for (a aVar : arrayList) {
            linkedHashMap.put(JobKt.getJob(aVar.f78598a.getContext()), aVar.f78599b);
        }
        StringBuilder sb2 = new StringBuilder();
        f78586a.c(job, linkedHashMap, sb2, "");
        return sb2.toString();
    }

    public final void install$kotlinx_coroutines_core() {
        l lVar;
        if (m().incrementAndGet() > 1) {
            return;
        }
        w();
        if (kotlinx.coroutines.debug.internal.a.f78600a.isInstalledStatically$kotlinx_coroutines_core() || (lVar = f78596k) == null) {
            return;
        }
        lVar.invoke(Boolean.TRUE);
    }

    public final boolean isInstalled$kotlinx_coroutines_debug() {
        return m().get() > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final <T> jc.c<T> probeCoroutineCreated$kotlinx_coroutines_core(@NotNull jc.c<? super T> cVar) {
        if (!isInstalled$kotlinx_coroutines_debug()) {
            return cVar;
        }
        if (!(f78595j && cVar.getContext() == EmptyCoroutineContext.f77715a) && q(cVar) == null) {
            return d(cVar, f78594i ? z(v(new Exception())) : null);
        }
        return cVar;
    }

    public final void probeCoroutineResumed$kotlinx_coroutines_core(@NotNull jc.c<?> cVar) {
        C(cVar, "RUNNING");
    }

    public final void probeCoroutineSuspended$kotlinx_coroutines_core(@NotNull jc.c<?> cVar) {
        C(cVar, "SUSPENDED");
    }

    public final void setEnableCreationStackTraces$kotlinx_coroutines_core(boolean z10) {
        f78594i = z10;
    }

    public final void setIgnoreCoroutinesWithEmptyContext(boolean z10) {
        f78595j = z10;
    }

    public final void setSanitizeStackTraces$kotlinx_coroutines_core(boolean z10) {
        f78593h = z10;
    }

    public final void uninstall$kotlinx_coroutines_core() throws InterruptedException {
        l lVar;
        if (!isInstalled$kotlinx_coroutines_debug()) {
            throw new IllegalStateException("Agent was not installed");
        }
        if (m().decrementAndGet() != 0) {
            return;
        }
        y();
        f78590e.clear();
        f78597l.clear();
        if (kotlinx.coroutines.debug.internal.a.f78600a.isInstalledStatically$kotlinx_coroutines_core() || (lVar = f78596k) == null) {
            return;
        }
        lVar.invoke(Boolean.FALSE);
    }
}

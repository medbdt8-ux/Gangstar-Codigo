package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@IgnoreJRERequirement
public final class CoroutineId extends kotlin.coroutines.a implements ThreadContextElement {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f78391f = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f78392e;

    public static final class a implements CoroutineContext.a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public CoroutineId(long j10) {
        super(f78391f);
        this.f78392e = j10;
    }

    public static /* synthetic */ CoroutineId copy$default(CoroutineId coroutineId, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = coroutineId.f78392e;
        }
        return coroutineId.copy(j10);
    }

    public final long component1() {
        return this.f78392e;
    }

    @NotNull
    public final CoroutineId copy(long j10) {
        return new CoroutineId(j10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CoroutineId) && this.f78392e == ((CoroutineId) obj).f78392e;
    }

    public final long getId() {
        return this.f78392e;
    }

    public int hashCode() {
        return Long.hashCode(this.f78392e);
    }

    @NotNull
    public String toString() {
        return "CoroutineId(" + this.f78392e + ')';
    }

    @Override // kotlinx.coroutines.ThreadContextElement
    public void restoreThreadContext(@NotNull CoroutineContext coroutineContext, @NotNull String str) {
        Thread.currentThread().setName(str);
    }

    @Override // kotlinx.coroutines.ThreadContextElement
    @NotNull
    public String updateThreadContext(@NotNull CoroutineContext coroutineContext) {
        String name;
        CoroutineName coroutineName = (CoroutineName) coroutineContext.get(CoroutineName.f78393f);
        if (coroutineName == null || (name = coroutineName.getName()) == null) {
            name = "coroutine";
        }
        Thread threadCurrentThread = Thread.currentThread();
        String name2 = threadCurrentThread.getName();
        int iLastIndexOf$default = kotlin.text.j.lastIndexOf$default((CharSequence) name2, " @", 0, false, 6, (Object) null);
        if (iLastIndexOf$default < 0) {
            iLastIndexOf$default = name2.length();
        }
        StringBuilder sb2 = new StringBuilder(name.length() + iLastIndexOf$default + 10);
        String strSubstring = name2.substring(0, iLastIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        sb2.append(" @");
        sb2.append(name);
        sb2.append('#');
        sb2.append(this.f78392e);
        threadCurrentThread.setName(sb2.toString());
        return name2;
    }
}

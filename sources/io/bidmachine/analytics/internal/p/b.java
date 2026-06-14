package io.bidmachine.analytics.internal.p;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.m;
import kotlin.text.j;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f56084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f56085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s f56086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Job f56087d;

    public interface a {
        b a();
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.p.b$b, reason: collision with other inner class name */
    static final class C0808b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f56088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f56089b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f56091d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0808b(String str, jc.c cVar) {
            super(2, cVar);
            this.f56091d = str;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c cVar) {
            return ((C0808b) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c create(Object obj, jc.c cVar) {
            C0808b c0808b = b.this.new C0808b(this.f56091d, cVar);
            c0808b.f56089b = obj;
            return c0808b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f56088a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            f fVar = b.this.f56085b;
            b bVar = b.this;
            String str = this.f56091d;
            synchronized (fVar) {
                try {
                    Result.a aVar = Result.f77513a;
                    InputStream inputStreamA = bVar.f56085b.a(j.split$default((CharSequence) io.bidmachine.analytics.internal.a.e.b(str), new String[]{" "}, false, 0, 6, (Object) null));
                    m mVar = null;
                    BufferedReader bufferedReader = inputStreamA != null ? new BufferedReader(new InputStreamReader(inputStreamA, kotlin.text.c.f78271b), 8192) : null;
                    if (bufferedReader != null) {
                        try {
                            bVar.a(str, TextStreamsKt.lineSequence(bufferedReader));
                            m mVar2 = m.f77947a;
                            CloseableKt.closeFinally(bufferedReader, null);
                        } finally {
                        }
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                        mVar = m.f77947a;
                    }
                    Result.m8231constructorimpl(mVar);
                } catch (Throwable th) {
                    Result.a aVar2 = Result.f77513a;
                    Result.m8231constructorimpl(ResultKt.createFailure(th));
                }
            }
            return m.f77947a;
        }
    }

    public b(e eVar, f fVar, s sVar) {
        this.f56084a = eVar;
        this.f56085b = fVar;
        this.f56086c = sVar;
    }

    private final boolean b() {
        Job job = this.f56087d;
        return job != null && job.isActive();
    }

    public final void a(String str) {
        Job job = this.f56087d;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f56087d = BuildersKt__Builders_commonKt.launch$default(this.f56086c, null, null, new C0808b(str, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, kotlin.sequences.f fVar) {
        Iterator<Object> it = fVar.iterator();
        while (b() && it.hasNext()) {
            this.f56084a.a(str, (String) it.next());
        }
    }

    public final void a() {
        Job job = this.f56087d;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f56087d = null;
        synchronized (this.f56085b) {
            try {
                Result.a aVar = Result.f77513a;
                this.f56085b.a();
                Result.m8231constructorimpl(m.f77947a);
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}

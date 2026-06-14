package io.odeeo.internal.s1;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface b {

    public static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Set<Job> f75001a = Collections.synchronizedSet(new LinkedHashSet());

        @Override // io.odeeo.internal.s1.b
        public synchronized void add(@NotNull Job job) {
            Intrinsics.checkNotNullParameter(job, "job");
            this.f75001a.add(job);
        }

        @Override // io.odeeo.internal.s1.b
        public synchronized void cancelAll() {
            try {
                Set<Job> jobs = this.f75001a;
                Intrinsics.checkNotNullExpressionValue(jobs, "jobs");
                for (Job it : b0.toList(jobs)) {
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    Job.DefaultImpls.cancel$default(it, (CancellationException) null, 1, (Object) null);
                }
                this.f75001a.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void add(@NotNull Job job);

    void cancelAll();
}

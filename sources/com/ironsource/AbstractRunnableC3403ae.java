package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.ae, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractRunnableC3403ae implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f36448a = new a(null);

    /* JADX INFO: renamed from: com.ironsource.ae$a */
    public static final class a {

        /* JADX INFO: renamed from: com.ironsource.ae$a$a, reason: collision with other inner class name */
        public static final class C0442a extends AbstractRunnableC3403ae {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ oc.a f36449b;

            C0442a(oc.a aVar) {
                this.f36449b = aVar;
            }

            @Override // com.ironsource.AbstractRunnableC3403ae
            public void a() {
                this.f36449b.invoke();
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final AbstractRunnableC3403ae a(@NotNull oc.a block) {
            Intrinsics.checkNotNullParameter(block, "block");
            return new C0442a(block);
        }

        private a() {
        }
    }

    public abstract void a() throws Exception;

    public void a(@NotNull Throwable t10) {
        Intrinsics.checkNotNullParameter(t10, "t");
        C3627nf.a(t10);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Throwable th) {
            C3633o4.d().a(th);
            try {
                a(th);
            } catch (Throwable th2) {
                C3633o4.d().a(th2);
            }
        }
    }
}

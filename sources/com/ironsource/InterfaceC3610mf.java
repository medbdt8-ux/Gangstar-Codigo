package com.ironsource;

import com.ironsource.T6;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.mf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC3610mf {

    /* JADX INFO: renamed from: com.ironsource.mf$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final T6.a.InterfaceC0424a f38449a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f38450b;

        public a(@NotNull T6.a.InterfaceC0424a onCancel) {
            Intrinsics.checkNotNullParameter(onCancel, "onCancel");
            this.f38449a = onCancel;
        }

        public final void a() {
            this.f38449a.cancel();
            this.f38450b = true;
        }

        public final boolean b() {
            return this.f38450b;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mf$b */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final a f38451b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final AbstractRunnableC3403ae f38452a;

        /* JADX INFO: renamed from: com.ironsource.mf$b$a */
        public static final class a {

            /* JADX INFO: renamed from: com.ironsource.mf$b$a$a, reason: collision with other inner class name */
            public static final class C0455a extends AbstractRunnableC3403ae {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ WeakReference<T> f38453b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ oc.l f38454c;

                C0455a(WeakReference<T> weakReference, oc.l lVar) {
                    this.f38453b = weakReference;
                    this.f38454c = lVar;
                }

                @Override // com.ironsource.AbstractRunnableC3403ae
                public void a() {
                    Object obj = this.f38453b.get();
                    if (obj != null) {
                        this.f38454c.invoke(obj);
                    }
                }
            }

            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            @NotNull
            public final <T> b a(T t10, @NotNull oc.l block) {
                Intrinsics.checkNotNullParameter(block, "block");
                return new b(new C0455a(new WeakReference(t10), block), null);
            }

            private a() {
            }
        }

        public /* synthetic */ b(AbstractRunnableC3403ae abstractRunnableC3403ae, kotlin.jvm.internal.l lVar) {
            this(abstractRunnableC3403ae);
        }

        @NotNull
        public final AbstractRunnableC3403ae a() {
            return this.f38452a;
        }

        private b(AbstractRunnableC3403ae abstractRunnableC3403ae) {
            this.f38452a = abstractRunnableC3403ae;
        }
    }

    @NotNull
    a a(@NotNull b bVar, long j10);

    @NotNull
    a a(@NotNull Runnable runnable, long j10);
}

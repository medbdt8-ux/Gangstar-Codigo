package io.bidmachine.analytics.internal.h;

import android.content.Context;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.l;
import kotlin.m;

/* JADX INFO: loaded from: classes9.dex */
public abstract class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f55954c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f55955a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f55956b = b.EMPTY;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public enum b {
        EMPTY,
        CREATED,
        ENABLED,
        DISABLED,
        DESTROYED
    }

    public abstract String a();

    public final void a(Context context) {
        synchronized (this.f55955a) {
            if (this.f55956b != b.EMPTY) {
                return;
            }
            d(context);
            this.f55956b = b.CREATED;
            m mVar = m.f77947a;
        }
    }

    public final void b(Context context) {
        synchronized (this.f55955a) {
            if (this.f55956b != b.ENABLED) {
                return;
            }
            try {
                Result.a aVar = Result.f77513a;
                e(context);
                Result.m8231constructorimpl(m.f77947a);
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
            this.f55956b = b.DISABLED;
            m mVar = m.f77947a;
        }
    }

    public abstract void b(Object obj);

    public final void c(Context context) {
        synchronized (this.f55955a) {
            if (this.f55956b != b.DISABLED) {
                return;
            }
            try {
                Result.a aVar = Result.f77513a;
                f(context);
                Result.m8231constructorimpl(m.f77947a);
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
            this.f55956b = b.ENABLED;
            m mVar = m.f77947a;
        }
    }

    public abstract void d(Context context);

    public abstract void e(Context context);

    public abstract void f(Context context);

    public final void a(Object obj) {
        synchronized (this.f55955a) {
            b bVar = this.f55956b;
            if (bVar == b.CREATED || bVar == b.DISABLED) {
                b(obj);
                this.f55956b = b.DISABLED;
                m mVar = m.f77947a;
            }
        }
    }
}

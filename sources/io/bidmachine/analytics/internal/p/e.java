package io.bidmachine.analytics.internal.p;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.l;
import kotlin.m;

/* JADX INFO: loaded from: classes9.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a f56100d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f56101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f56102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f56103c;

    private static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public e(int i10) {
        this.f56101a = i10;
        this.f56102b = new LinkedHashMap();
        this.f56103c = new Object();
    }

    public final InputStream a(String str) {
        Object objM8231constructorimpl;
        synchronized (this.f56103c) {
            try {
                Result.a aVar = Result.f77513a;
                g gVar = (g) this.f56102b.remove(str);
                objM8231constructorimpl = Result.m8231constructorimpl(new ByteArrayInputStream(gVar != null ? h.a(gVar) : null));
            } finally {
            }
        }
        return (InputStream) (Result.m8236isFailureimpl(objM8231constructorimpl) ? null : objM8231constructorimpl);
    }

    public final String b(String str) {
        Object objM8231constructorimpl;
        Long lA;
        synchronized (this.f56103c) {
            try {
                Result.a aVar = Result.f77513a;
                g gVar = (g) this.f56102b.get(str);
                objM8231constructorimpl = Result.m8231constructorimpl((gVar == null || (lA = gVar.a()) == null) ? null : lA.toString());
            } finally {
            }
        }
        return (String) (Result.m8236isFailureimpl(objM8231constructorimpl) ? null : objM8231constructorimpl);
    }

    public /* synthetic */ e(int i10, int i11, l lVar) {
        this((i11 & 1) != 0 ? 2097152 : i10);
    }

    public final void a(String str, String str2) {
        synchronized (this.f56103c) {
            try {
                Result.a aVar = Result.f77513a;
                Map map = this.f56102b;
                Object objA = map.get(str);
                if (objA == null) {
                    objA = a();
                    map.put(str, objA);
                }
                ((g) objA).a(str2);
                Result.m8231constructorimpl(m.f77947a);
            } catch (Throwable th) {
                Result.a aVar2 = Result.f77513a;
                Result.m8231constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    private final g a() {
        int i10 = this.f56101a;
        return new g(i10 / 2, i10);
    }
}

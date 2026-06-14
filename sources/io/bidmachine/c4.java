package io.bidmachine;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.SessionManager;
import io.bidmachine.a4;
import io.bidmachine.c4;
import io.bidmachine.protobuf.InitResponse;
import io.bidmachine.utils.BMError;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
final class c4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f56399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f56400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f56401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final SessionManager.a f56402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    a4 f56403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f56404f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    a4.c f56405g;

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InitResponse f56406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f56407b;

        public b(@NonNull InitResponse initResponse, @NonNull String str) {
            this.f56406a = initResponse;
            this.f56407b = str;
        }

        @NonNull
        public InitResponse getResponse() {
            return this.f56406a;
        }

        @NonNull
        public String getSessionId() {
            return this.f56407b;
        }
    }

    private class c implements a4.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f56408a;

        public c(@NonNull String str) {
            this.f56408a = str;
        }

        @Override // io.bidmachine.a4.c, io.bidmachine.core.NetworkRequest.b
        public void onFail(@Nullable BMError bMError) {
            c4 c4Var = c4.this;
            final d dVar = c4Var.f56401c;
            Objects.requireNonNull(dVar);
            c4Var.g(new Executable() { // from class: io.bidmachine.d4
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    dVar.onLoadFromRemoteFailed((c4.b) obj);
                }
            });
        }

        @Override // io.bidmachine.a4.c, io.bidmachine.core.NetworkRequest.b
        public void onSuccess(@Nullable InitResponse initResponse) {
            c4.this.d();
            if (initResponse == null) {
                return;
            }
            k2.R(c4.this.f56399a, initResponse, this.f56408a);
            c4.this.f56401c.onLoadFromRemoteSuccess(new b(initResponse, this.f56408a));
        }
    }

    interface d {
        void onLoadFromRemoteFailed(@NonNull b bVar);

        void onLoadFromRemoteSuccess(@NonNull b bVar);

        void onLoadFromStoreSuccess(@NonNull b bVar);
    }

    private class e implements SessionManager.a {
        private e() {
        }

        @Override // io.bidmachine.SessionManager.a
        public void onSessionEvent(@NonNull SessionManager.Status status) {
            if (status != SessionManager.Status.START) {
                return;
            }
            c4.this.e();
        }
    }

    c4(Context context, String str, d dVar) {
        e eVar = new e();
        this.f56402d = eVar;
        this.f56403e = null;
        this.f56404f = new Object();
        SessionManager sessionManager = SessionManager.get();
        this.f56399a = context;
        this.f56400b = str;
        this.f56401c = dVar;
        this.f56405g = new c(sessionManager.getSessionId());
        sessionManager.addObserver(eVar);
    }

    a4 c() {
        return new a4(this.f56399a, this.f56400b, UrlProvider.getInitUrlQueue());
    }

    void d() {
        synchronized (this.f56404f) {
            try {
                a4 a4Var = this.f56403e;
                if (a4Var == null) {
                    return;
                }
                a4Var.p();
                this.f56403e = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void e() {
        synchronized (this.f56404f) {
            d();
            a4 a4VarC = c();
            this.f56403e = a4VarC;
            a4VarC.s(this.f56405g);
            this.f56403e.r();
        }
    }

    void f() {
        final d dVar = this.f56401c;
        Objects.requireNonNull(dVar);
        g(new Executable() { // from class: io.bidmachine.b4
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                dVar.onLoadFromStoreSuccess((c4.b) obj);
            }
        });
    }

    void g(Executable executable) {
        InitResponse initResponseJ = k2.j(this.f56399a);
        String strK = k2.k(this.f56399a);
        if (initResponseJ != null) {
            executable.execute(new b(initResponseJ, strK));
        }
    }
}

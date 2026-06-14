package io.odeeo.internal.t1;

import android.view.View;
import io.odeeo.internal.t1.e;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface d {

    public static final class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final f f75246a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final AtomicReference<e> f75247b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final AtomicBoolean f75248c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final Object f75249d;

        /* JADX INFO: renamed from: io.odeeo.internal.t1.d$a$a, reason: collision with other inner class name */
        public static final class C1014a implements e.b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e.b f75251b;

            public C1014a(e.b bVar) {
                this.f75251b = bVar;
            }

            @Override // io.odeeo.internal.t1.e.b
            public void onViewable(@NotNull io.odeeo.internal.p1.b trackingData) {
                Intrinsics.checkNotNullParameter(trackingData, "trackingData");
                a.this.f75248c.set(true);
                this.f75251b.onViewable(trackingData);
            }
        }

        public a(@NotNull f viewabilityTrackerFactory) {
            Intrinsics.checkNotNullParameter(viewabilityTrackerFactory, "viewabilityTrackerFactory");
            this.f75246a = viewabilityTrackerFactory;
            this.f75247b = new AtomicReference<>(null);
            this.f75248c = new AtomicBoolean(false);
            this.f75249d = new Object();
        }

        public final void a() {
            e andSet = this.f75247b.getAndSet(null);
            if (andSet == null) {
                return;
            }
            andSet.stop();
        }

        @Override // io.odeeo.internal.t1.d
        public boolean isTracking() {
            return this.f75247b.get() != null;
        }

        @Override // io.odeeo.internal.t1.d
        public boolean isViewabilityTriggered() {
            return this.f75248c.get();
        }

        @Override // io.odeeo.internal.t1.d
        public void pauseTracking() {
            e eVar = this.f75247b.get();
            if (eVar == null) {
                return;
            }
            eVar.pause();
        }

        @Override // io.odeeo.internal.t1.d
        public void prepareTracking(@NotNull View view, @NotNull e.b listener, @NotNull s scope, @NotNull io.odeeo.internal.p1.b trackingData) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(listener, "listener");
            Intrinsics.checkNotNullParameter(scope, "scope");
            Intrinsics.checkNotNullParameter(trackingData, "trackingData");
            synchronized (this.f75249d) {
                a();
                this.f75248c.set(false);
                this.f75247b.set(this.f75246a.create(view, new C1014a(listener), scope, trackingData));
                m mVar = m.f77947a;
            }
        }

        @Override // io.odeeo.internal.t1.d
        public void resumeTracking() {
            e eVar = this.f75247b.get();
            if (eVar == null) {
                return;
            }
            eVar.resume();
        }

        @Override // io.odeeo.internal.t1.d
        public void startSession() {
            synchronized (this.f75249d) {
                e eVar = this.f75247b.get();
                if (eVar != null) {
                    eVar.start();
                    m mVar = m.f77947a;
                }
            }
        }

        @Override // io.odeeo.internal.t1.d
        public void stopTracking() {
            synchronized (this.f75249d) {
                a();
                m mVar = m.f77947a;
            }
        }
    }

    boolean isTracking();

    boolean isViewabilityTriggered();

    void pauseTracking();

    void prepareTracking(@NotNull View view, @NotNull e.b bVar, @NotNull s sVar, @NotNull io.odeeo.internal.p1.b bVar2);

    void resumeTracking();

    void startSession();

    void stopTracking();
}

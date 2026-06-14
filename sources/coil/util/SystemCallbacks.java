package coil.util;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import androidx.annotation.VisibleForTesting;
import coil.RealImageLoader;
import coil.network.NetworkObserverKt;
import coil.network.c;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.l;
import kotlin.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class SystemCallbacks implements ComponentCallbacks2, c.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f5841g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference f5843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final coil.network.c f5844c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f5845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f5846f;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public SystemCallbacks(@NotNull RealImageLoader realImageLoader, @NotNull Context context, boolean z10) {
        coil.network.c bVar;
        this.f5842a = context;
        this.f5843b = new WeakReference(realImageLoader);
        if (z10) {
            realImageLoader.getLogger();
            bVar = NetworkObserverKt.NetworkObserver(context, this, null);
        } else {
            bVar = new coil.network.b();
        }
        this.f5844c = bVar;
        this.f5845e = bVar.isOnline();
        this.f5846f = new AtomicBoolean(false);
    }

    @VisibleForTesting
    public static /* synthetic */ void getImageLoader$coil_base_release$annotations() {
    }

    @NotNull
    public final WeakReference<RealImageLoader> getImageLoader$coil_base_release() {
        return this.f5843b;
    }

    public final boolean isOnline() {
        return this.f5845e;
    }

    public final boolean isShutdown() {
        return this.f5846f.get();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration configuration) {
        if (((RealImageLoader) this.f5843b.get()) == null) {
            shutdown();
            m mVar = m.f77947a;
        }
    }

    @Override // coil.network.c.a
    public void onConnectivityChange(boolean z10) {
        m mVar;
        RealImageLoader realImageLoader = (RealImageLoader) this.f5843b.get();
        if (realImageLoader != null) {
            realImageLoader.getLogger();
            this.f5845e = z10;
            mVar = m.f77947a;
        } else {
            mVar = null;
        }
        if (mVar == null) {
            shutdown();
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        m mVar;
        RealImageLoader realImageLoader = (RealImageLoader) this.f5843b.get();
        if (realImageLoader != null) {
            realImageLoader.getLogger();
            realImageLoader.onTrimMemory$coil_base_release(i10);
            mVar = m.f77947a;
        } else {
            mVar = null;
        }
        if (mVar == null) {
            shutdown();
        }
    }

    public final void register() {
        this.f5842a.registerComponentCallbacks(this);
    }

    public final void shutdown() {
        if (this.f5846f.getAndSet(true)) {
            return;
        }
        this.f5842a.unregisterComponentCallbacks(this);
        this.f5844c.shutdown();
    }
}

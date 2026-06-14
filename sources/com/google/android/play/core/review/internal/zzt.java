package com.google.android.play.core.review.internal;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.review.internal.zzt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class zzt {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Map f25896o = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f25897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h3.f f25898b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f25903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Intent f25904h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ServiceConnection f25908l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private IInterface f25909m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final g3.b f25910n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f25900d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f25901e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f25902f = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final IBinder.DeathRecipient f25906j = new IBinder.DeathRecipient() { // from class: h3.g
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            zzt.zzh(this.f55001a);
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f25907k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f25899c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final WeakReference f25905i = new WeakReference(null);

    public zzt(Context context, h3.f fVar, String str, Intent intent, g3.b bVar, @Nullable h3.h hVar, byte[] bArr) {
        this.f25897a = context;
        this.f25898b = fVar;
        this.f25904h = intent;
        this.f25910n = bVar;
    }

    static /* bridge */ /* synthetic */ void j(zzt zztVar, b bVar) {
        if (zztVar.f25909m != null || zztVar.f25903g) {
            if (!zztVar.f25903g) {
                bVar.run();
                return;
            } else {
                zztVar.f25898b.zzd("Waiting to bind to the service.", new Object[0]);
                zztVar.f25900d.add(bVar);
                return;
            }
        }
        zztVar.f25898b.zzd("Initiate binding to the service.", new Object[0]);
        zztVar.f25900d.add(bVar);
        h hVar = new h(zztVar, null);
        zztVar.f25908l = hVar;
        zztVar.f25903g = true;
        if (zztVar.f25897a.bindService(zztVar.f25904h, hVar, 1)) {
            return;
        }
        zztVar.f25898b.zzd("Failed to bind to the service.", new Object[0]);
        zztVar.f25903g = false;
        Iterator it = zztVar.f25900d.iterator();
        while (it.hasNext()) {
            ((b) it.next()).zzc(new zzu());
        }
        zztVar.f25900d.clear();
    }

    static /* bridge */ /* synthetic */ void k(zzt zztVar) {
        zztVar.f25898b.zzd("linkToDeath", new Object[0]);
        try {
            zztVar.f25909m.asBinder().linkToDeath(zztVar.f25906j, 0);
        } catch (RemoteException e10) {
            zztVar.f25898b.zzc(e10, "linkToDeath failed", new Object[0]);
        }
    }

    static /* bridge */ /* synthetic */ void l(zzt zztVar) {
        zztVar.f25898b.zzd("unlinkToDeath", new Object[0]);
        zztVar.f25909m.asBinder().unlinkToDeath(zztVar.f25906j, 0);
    }

    private final RemoteException n() {
        return new RemoteException(String.valueOf(this.f25899c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        synchronized (this.f25902f) {
            try {
                Iterator it = this.f25901e.iterator();
                while (it.hasNext()) {
                    ((TaskCompletionSource) it.next()).trySetException(n());
                }
                this.f25901e.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void zzh(zzt zztVar) {
        zztVar.f25898b.zzd("reportBinderDeath", new Object[0]);
        coil.intercept.a.a(zztVar.f25905i.get());
        zztVar.f25898b.zzd("%s : Binder has died.", zztVar.f25899c);
        Iterator it = zztVar.f25900d.iterator();
        while (it.hasNext()) {
            ((b) it.next()).zzc(zztVar.n());
        }
        zztVar.f25900d.clear();
        zztVar.o();
    }

    final /* synthetic */ void m(TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (this.f25902f) {
            this.f25901e.remove(taskCompletionSource);
        }
    }

    public final Handler zzc() {
        Handler handler;
        Map map = f25896o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f25899c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f25899c, 10);
                    handlerThread.start();
                    map.put(this.f25899c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f25899c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    @Nullable
    public final IInterface zze() {
        return this.f25909m;
    }

    public final void zzp(b bVar, @Nullable final TaskCompletionSource taskCompletionSource) {
        synchronized (this.f25902f) {
            this.f25901e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener() { // from class: com.google.android.play.core.review.internal.c
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    this.f25886a.m(taskCompletionSource, task);
                }
            });
        }
        synchronized (this.f25902f) {
            try {
                if (this.f25907k.getAndIncrement() > 0) {
                    this.f25898b.zza("Already connected to the service.", new Object[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zzc().post(new d(this, bVar.a(), bVar));
    }

    public final void zzr(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f25902f) {
            this.f25901e.remove(taskCompletionSource);
        }
        synchronized (this.f25902f) {
            try {
                if (this.f25907k.get() > 0 && this.f25907k.decrementAndGet() > 0) {
                    this.f25898b.zzd("Leaving the connection open for other ongoing calls.", new Object[0]);
                } else {
                    zzc().post(new e(this));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

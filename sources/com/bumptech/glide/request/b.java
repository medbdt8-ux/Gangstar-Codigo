package com.bumptech.glide.request;

import androidx.annotation.Nullable;
import com.bumptech.glide.request.RequestCoordinator;

/* JADX INFO: loaded from: classes.dex */
public final class b implements RequestCoordinator, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f11188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RequestCoordinator f11189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile e f11190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile e f11191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RequestCoordinator.RequestState f11192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RequestCoordinator.RequestState f11193f;

    public b(Object obj, @Nullable RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f11192e = requestState;
        this.f11193f = requestState;
        this.f11188a = obj;
        this.f11189b = requestCoordinator;
    }

    private boolean a(e eVar) {
        RequestCoordinator.RequestState requestState;
        RequestCoordinator.RequestState requestState2 = this.f11192e;
        RequestCoordinator.RequestState requestState3 = RequestCoordinator.RequestState.FAILED;
        return requestState2 != requestState3 ? eVar.equals(this.f11190c) : eVar.equals(this.f11191d) && ((requestState = this.f11193f) == RequestCoordinator.RequestState.SUCCESS || requestState == requestState3);
    }

    private boolean b() {
        RequestCoordinator requestCoordinator = this.f11189b;
        return requestCoordinator == null || requestCoordinator.canNotifyCleared(this);
    }

    private boolean c() {
        RequestCoordinator requestCoordinator = this.f11189b;
        return requestCoordinator == null || requestCoordinator.canNotifyStatusChanged(this);
    }

    private boolean d() {
        RequestCoordinator requestCoordinator = this.f11189b;
        return requestCoordinator == null || requestCoordinator.canSetImage(this);
    }

    @Override // com.bumptech.glide.request.e
    public void begin() {
        synchronized (this.f11188a) {
            try {
                RequestCoordinator.RequestState requestState = this.f11192e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                if (requestState != requestState2) {
                    this.f11192e = requestState2;
                    this.f11190c.begin();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean canNotifyCleared(e eVar) {
        boolean z10;
        synchronized (this.f11188a) {
            try {
                z10 = b() && eVar.equals(this.f11190c);
            } finally {
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean canNotifyStatusChanged(e eVar) {
        boolean z10;
        synchronized (this.f11188a) {
            try {
                z10 = c() && a(eVar);
            } finally {
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean canSetImage(e eVar) {
        boolean zD;
        synchronized (this.f11188a) {
            zD = d();
        }
        return zD;
    }

    @Override // com.bumptech.glide.request.e
    public void clear() {
        synchronized (this.f11188a) {
            try {
                RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
                this.f11192e = requestState;
                this.f11190c.clear();
                if (this.f11193f != requestState) {
                    this.f11193f = requestState;
                    this.f11191d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        RequestCoordinator root;
        synchronized (this.f11188a) {
            try {
                RequestCoordinator requestCoordinator = this.f11189b;
                root = requestCoordinator != null ? requestCoordinator.getRoot() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.e
    public boolean isAnyResourceSet() {
        boolean z10;
        synchronized (this.f11188a) {
            try {
                z10 = this.f11190c.isAnyResourceSet() || this.f11191d.isAnyResourceSet();
            } finally {
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public boolean isCleared() {
        boolean z10;
        synchronized (this.f11188a) {
            try {
                RequestCoordinator.RequestState requestState = this.f11192e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.CLEARED;
                z10 = requestState == requestState2 && this.f11193f == requestState2;
            } finally {
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public boolean isComplete() {
        boolean z10;
        synchronized (this.f11188a) {
            try {
                RequestCoordinator.RequestState requestState = this.f11192e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.SUCCESS;
                z10 = requestState == requestState2 || this.f11193f == requestState2;
            } finally {
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public boolean isEquivalentTo(e eVar) {
        if (!(eVar instanceof b)) {
            return false;
        }
        b bVar = (b) eVar;
        return this.f11190c.isEquivalentTo(bVar.f11190c) && this.f11191d.isEquivalentTo(bVar.f11191d);
    }

    @Override // com.bumptech.glide.request.e
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f11188a) {
            try {
                RequestCoordinator.RequestState requestState = this.f11192e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                z10 = requestState == requestState2 || this.f11193f == requestState2;
            } finally {
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void onRequestFailed(e eVar) {
        synchronized (this.f11188a) {
            try {
                if (eVar.equals(this.f11191d)) {
                    this.f11193f = RequestCoordinator.RequestState.FAILED;
                    RequestCoordinator requestCoordinator = this.f11189b;
                    if (requestCoordinator != null) {
                        requestCoordinator.onRequestFailed(this);
                    }
                    return;
                }
                this.f11192e = RequestCoordinator.RequestState.FAILED;
                RequestCoordinator.RequestState requestState = this.f11193f;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                if (requestState != requestState2) {
                    this.f11193f = requestState2;
                    this.f11191d.begin();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void onRequestSuccess(e eVar) {
        synchronized (this.f11188a) {
            try {
                if (eVar.equals(this.f11190c)) {
                    this.f11192e = RequestCoordinator.RequestState.SUCCESS;
                } else if (eVar.equals(this.f11191d)) {
                    this.f11193f = RequestCoordinator.RequestState.SUCCESS;
                }
                RequestCoordinator requestCoordinator = this.f11189b;
                if (requestCoordinator != null) {
                    requestCoordinator.onRequestSuccess(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.e
    public void pause() {
        synchronized (this.f11188a) {
            try {
                RequestCoordinator.RequestState requestState = this.f11192e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                if (requestState == requestState2) {
                    this.f11192e = RequestCoordinator.RequestState.PAUSED;
                    this.f11190c.pause();
                }
                if (this.f11193f == requestState2) {
                    this.f11193f = RequestCoordinator.RequestState.PAUSED;
                    this.f11191d.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setRequests(e eVar, e eVar2) {
        this.f11190c = eVar;
        this.f11191d = eVar2;
    }
}

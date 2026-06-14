package com.bumptech.glide.request;

import androidx.annotation.Nullable;
import com.bumptech.glide.request.RequestCoordinator;

/* JADX INFO: loaded from: classes.dex */
public class i implements RequestCoordinator, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RequestCoordinator f11205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f11206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile e f11207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile e f11208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RequestCoordinator.RequestState f11209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RequestCoordinator.RequestState f11210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f11211g;

    public i(Object obj, @Nullable RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f11209e = requestState;
        this.f11210f = requestState;
        this.f11206b = obj;
        this.f11205a = requestCoordinator;
    }

    private boolean a() {
        RequestCoordinator requestCoordinator = this.f11205a;
        return requestCoordinator == null || requestCoordinator.canNotifyCleared(this);
    }

    private boolean b() {
        RequestCoordinator requestCoordinator = this.f11205a;
        return requestCoordinator == null || requestCoordinator.canNotifyStatusChanged(this);
    }

    private boolean c() {
        RequestCoordinator requestCoordinator = this.f11205a;
        return requestCoordinator == null || requestCoordinator.canSetImage(this);
    }

    @Override // com.bumptech.glide.request.e
    public void begin() {
        synchronized (this.f11206b) {
            try {
                this.f11211g = true;
                try {
                    if (this.f11209e != RequestCoordinator.RequestState.SUCCESS) {
                        RequestCoordinator.RequestState requestState = this.f11210f;
                        RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                        if (requestState != requestState2) {
                            this.f11210f = requestState2;
                            this.f11208d.begin();
                        }
                    }
                    if (this.f11211g) {
                        RequestCoordinator.RequestState requestState3 = this.f11209e;
                        RequestCoordinator.RequestState requestState4 = RequestCoordinator.RequestState.RUNNING;
                        if (requestState3 != requestState4) {
                            this.f11209e = requestState4;
                            this.f11207c.begin();
                        }
                    }
                    this.f11211g = false;
                } catch (Throwable th) {
                    this.f11211g = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean canNotifyCleared(e eVar) {
        boolean z10;
        synchronized (this.f11206b) {
            try {
                z10 = a() && eVar.equals(this.f11207c) && this.f11209e != RequestCoordinator.RequestState.PAUSED;
            } finally {
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean canNotifyStatusChanged(e eVar) {
        boolean z10;
        synchronized (this.f11206b) {
            try {
                z10 = b() && eVar.equals(this.f11207c) && !isAnyResourceSet();
            } finally {
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean canSetImage(e eVar) {
        boolean z10;
        synchronized (this.f11206b) {
            try {
                z10 = c() && (eVar.equals(this.f11207c) || this.f11209e != RequestCoordinator.RequestState.SUCCESS);
            } finally {
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public void clear() {
        synchronized (this.f11206b) {
            this.f11211g = false;
            RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
            this.f11209e = requestState;
            this.f11210f = requestState;
            this.f11208d.clear();
            this.f11207c.clear();
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        RequestCoordinator root;
        synchronized (this.f11206b) {
            try {
                RequestCoordinator requestCoordinator = this.f11205a;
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
        synchronized (this.f11206b) {
            try {
                z10 = this.f11208d.isAnyResourceSet() || this.f11207c.isAnyResourceSet();
            } finally {
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public boolean isCleared() {
        boolean z10;
        synchronized (this.f11206b) {
            z10 = this.f11209e == RequestCoordinator.RequestState.CLEARED;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public boolean isComplete() {
        boolean z10;
        synchronized (this.f11206b) {
            z10 = this.f11209e == RequestCoordinator.RequestState.SUCCESS;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.e
    public boolean isEquivalentTo(e eVar) {
        if (!(eVar instanceof i)) {
            return false;
        }
        i iVar = (i) eVar;
        if (this.f11207c == null) {
            if (iVar.f11207c != null) {
                return false;
            }
        } else if (!this.f11207c.isEquivalentTo(iVar.f11207c)) {
            return false;
        }
        if (this.f11208d == null) {
            if (iVar.f11208d != null) {
                return false;
            }
        } else if (!this.f11208d.isEquivalentTo(iVar.f11208d)) {
            return false;
        }
        return true;
    }

    @Override // com.bumptech.glide.request.e
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f11206b) {
            z10 = this.f11209e == RequestCoordinator.RequestState.RUNNING;
        }
        return z10;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void onRequestFailed(e eVar) {
        synchronized (this.f11206b) {
            try {
                if (!eVar.equals(this.f11207c)) {
                    this.f11210f = RequestCoordinator.RequestState.FAILED;
                    return;
                }
                this.f11209e = RequestCoordinator.RequestState.FAILED;
                RequestCoordinator requestCoordinator = this.f11205a;
                if (requestCoordinator != null) {
                    requestCoordinator.onRequestFailed(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void onRequestSuccess(e eVar) {
        synchronized (this.f11206b) {
            try {
                if (eVar.equals(this.f11208d)) {
                    this.f11210f = RequestCoordinator.RequestState.SUCCESS;
                    return;
                }
                this.f11209e = RequestCoordinator.RequestState.SUCCESS;
                RequestCoordinator requestCoordinator = this.f11205a;
                if (requestCoordinator != null) {
                    requestCoordinator.onRequestSuccess(this);
                }
                if (!this.f11210f.d()) {
                    this.f11208d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.e
    public void pause() {
        synchronized (this.f11206b) {
            try {
                if (!this.f11210f.d()) {
                    this.f11210f = RequestCoordinator.RequestState.PAUSED;
                    this.f11208d.pause();
                }
                if (!this.f11209e.d()) {
                    this.f11209e = RequestCoordinator.RequestState.PAUSED;
                    this.f11207c.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setRequests(e eVar, e eVar2) {
        this.f11207c = eVar;
        this.f11208d = eVar2;
    }
}

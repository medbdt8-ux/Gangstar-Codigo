package com.mbridge.msdk.dycreator.bus;

/* JADX INFO: loaded from: classes7.dex */
final class PendingPostQueue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PendingPost f41933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PendingPost f41934b;

    PendingPostQueue() {
    }

    synchronized void a(PendingPost pendingPost) {
        try {
            if (pendingPost == null) {
                throw new NullPointerException("null cannot be enqueued");
            }
            PendingPost pendingPost2 = this.f41934b;
            if (pendingPost2 != null) {
                pendingPost2.f41932c = pendingPost;
                this.f41934b = pendingPost;
            } else {
                if (this.f41933a != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.f41934b = pendingPost;
                this.f41933a = pendingPost;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized PendingPost a() {
        PendingPost pendingPost;
        pendingPost = this.f41933a;
        if (pendingPost != null) {
            PendingPost pendingPost2 = pendingPost.f41932c;
            this.f41933a = pendingPost2;
            if (pendingPost2 == null) {
                this.f41934b = null;
            }
        }
        return pendingPost;
    }

    synchronized PendingPost a(int i10) throws InterruptedException {
        try {
            if (this.f41933a == null) {
                wait(i10);
            }
        } catch (Throwable th) {
            throw th;
        }
        return a();
    }
}

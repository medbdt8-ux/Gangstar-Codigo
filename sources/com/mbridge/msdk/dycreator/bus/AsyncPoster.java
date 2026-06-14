package com.mbridge.msdk.dycreator.bus;

/* JADX INFO: loaded from: classes7.dex */
class AsyncPoster implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PendingPostQueue f41900a = new PendingPostQueue();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EventBus f41901b;

    AsyncPoster(EventBus eventBus) {
        this.f41901b = eventBus;
    }

    public void enqueue(Subscription subscription, Object obj) {
        this.f41900a.a(PendingPost.a(subscription, obj));
        EventBus.f41905n.execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        PendingPost pendingPostA = this.f41900a.a();
        if (pendingPostA == null) {
            throw new IllegalStateException("No pending post available");
        }
        this.f41901b.a(pendingPostA);
    }
}

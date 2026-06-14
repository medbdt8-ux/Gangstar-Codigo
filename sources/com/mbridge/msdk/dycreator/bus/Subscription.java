package com.mbridge.msdk.dycreator.bus;

/* JADX INFO: loaded from: classes7.dex */
final class Subscription {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f41941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final SubscriberMethod f41942b;

    Subscription(Object obj, SubscriberMethod subscriberMethod) {
        this.f41941a = obj;
        this.f41942b = subscriberMethod;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Subscription)) {
            return false;
        }
        Subscription subscription = (Subscription) obj;
        return this.f41941a == subscription.f41941a && this.f41942b.equals(subscription.f41942b);
    }

    public int hashCode() {
        return this.f41941a.hashCode() + this.f41942b.f41938d.hashCode();
    }
}

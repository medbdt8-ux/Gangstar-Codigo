package com.mbridge.msdk.dycreator.bus;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
final class PendingPost {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<PendingPost> f41929d = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f41930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Subscription f41931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    PendingPost f41932c;

    private PendingPost(Object obj, Subscription subscription) {
        this.f41930a = obj;
        this.f41931b = subscription;
    }

    static PendingPost a(Subscription subscription, Object obj) {
        List<PendingPost> list = f41929d;
        synchronized (list) {
            try {
                int size = list.size();
                if (size <= 0) {
                    return new PendingPost(obj, subscription);
                }
                PendingPost pendingPostRemove = list.remove(size - 1);
                pendingPostRemove.f41930a = obj;
                pendingPostRemove.f41931b = subscription;
                pendingPostRemove.f41932c = null;
                return pendingPostRemove;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void a(PendingPost pendingPost) {
        pendingPost.f41930a = null;
        pendingPost.f41931b = null;
        pendingPost.f41932c = null;
        List<PendingPost> list = f41929d;
        synchronized (list) {
            try {
                if (list.size() < 10000) {
                    list.add(pendingPost);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

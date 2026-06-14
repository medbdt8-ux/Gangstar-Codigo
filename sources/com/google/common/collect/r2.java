package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Queue;

/* JADX INFO: loaded from: classes6.dex */
final class r2 extends AbstractIterator {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Queue f27373c;

    r2(Queue queue) {
        this.f27373c = (Queue) Preconditions.checkNotNull(queue);
    }

    @Override // com.google.common.collect.AbstractIterator
    protected Object computeNext() {
        return this.f27373c.isEmpty() ? a() : this.f27373c.remove();
    }
}

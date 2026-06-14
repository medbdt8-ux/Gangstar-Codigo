package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public abstract class x extends w implements k0 {

    public static abstract class a extends x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k0 f28439a;

        protected a(k0 k0Var) {
            this.f28439a = (k0) Preconditions.checkNotNull(k0Var);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m3
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final k0 delegate() {
            return this.f28439a;
        }
    }

    protected x() {
    }

    @Override // com.google.common.util.concurrent.k0
    public void addListener(Runnable runnable, Executor executor) {
        d().addListener(runnable, executor);
    }

    /* JADX INFO: renamed from: g */
    protected abstract k0 d();
}

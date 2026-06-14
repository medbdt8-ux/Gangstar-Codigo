package com.moloco.sdk.acm;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements h {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.moloco.sdk.acm.services.d f47809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f47810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f47811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f47812d;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final g create(@NotNull String eventName) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            return new g(eventName, new com.moloco.sdk.acm.services.d(new com.moloco.sdk.acm.services.g()), null);
        }

        private a() {
        }
    }

    public /* synthetic */ g(String str, com.moloco.sdk.acm.services.d dVar, l lVar) {
        this(str, dVar);
    }

    @Override // com.moloco.sdk.acm.h
    @NotNull
    public List<EventTag> getEventTags() {
        return this.f47811c;
    }

    @Override // com.moloco.sdk.acm.h
    @NotNull
    public String getName() {
        return this.f47812d;
    }

    public final long getTime() {
        return this.f47810b;
    }

    public final void startTimer() {
        this.f47809a.c();
    }

    public final void stopTimer() {
        if (this.f47810b == 0) {
            this.f47810b = this.f47809a.a();
        }
    }

    @NotNull
    public final g withTime(long j10) {
        if (j10 < 0) {
            throw new IllegalArgumentException("Count cannot be negative");
        }
        this.f47810b = j10;
        return this;
    }

    private g(String str, com.moloco.sdk.acm.services.d dVar) {
        this.f47809a = dVar;
        this.f47811c = new ArrayList();
        this.f47812d = str;
    }

    @Override // com.moloco.sdk.acm.h
    @NotNull
    public g withTag(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (getEventTags().size() < 10 && key.length() <= 50 && value.length() <= 50) {
            getEventTags().add(new EventTag(key, value));
        }
        return this;
    }
}

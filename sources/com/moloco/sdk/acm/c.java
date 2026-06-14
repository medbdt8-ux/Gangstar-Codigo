package com.moloco.sdk.acm;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements h {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f47703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f47704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f47705c;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        public a() {
        }
    }

    public c(@NotNull String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.f47703a = new ArrayList();
        this.f47704b = eventName;
        this.f47705c = 1;
    }

    public final int getCountValue() {
        return this.f47705c;
    }

    @Override // com.moloco.sdk.acm.h
    @NotNull
    public List<EventTag> getEventTags() {
        return this.f47703a;
    }

    @Override // com.moloco.sdk.acm.h
    @NotNull
    public String getName() {
        return this.f47704b;
    }

    public final void setCountValue(int i10) {
        this.f47705c = i10;
    }

    @NotNull
    public final c withCount(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Count cannot be negative");
        }
        this.f47705c = i10;
        return this;
    }

    @Override // com.moloco.sdk.acm.h
    @NotNull
    public c withTag(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (getEventTags().size() < 10 && key.length() <= 50 && value.length() <= 50) {
            getEventTags().add(new EventTag(key, value));
        }
        return this;
    }
}

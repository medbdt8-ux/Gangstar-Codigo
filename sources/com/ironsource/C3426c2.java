package com.ironsource;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.c2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3426c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private List<String> f36834a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private List<String> f36835b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private List<String> f36836c = new ArrayList();

    @Nullable
    public final List<String> a() {
        return this.f36836c;
    }

    @Nullable
    public final List<String> b() {
        return this.f36835b;
    }

    @Nullable
    public final List<String> c() {
        return this.f36834a;
    }

    public final void a(@Nullable List<String> list) {
        this.f36836c = list;
    }

    public final void b(@Nullable List<String> list) {
        this.f36835b = list;
    }

    public final void c(@Nullable List<String> list) {
        this.f36834a = list;
    }
}

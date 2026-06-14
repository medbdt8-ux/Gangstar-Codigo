package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.C3595m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface a {

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.a$a, reason: collision with other inner class name */
    public static final class C0453a implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final List<C3595m2> f37904a;

        /* JADX WARN: Multi-variable type inference failed */
        public C0453a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Override // com.ironsource.mediationsdk.demandOnly.a
        @Nullable
        public C3595m2 a(@NotNull String instanceName) {
            Object next;
            Intrinsics.checkNotNullParameter(instanceName, "instanceName");
            Iterator<T> it = this.f37904a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((C3595m2) next).c(), instanceName)) {
                    break;
                }
            }
            return (C3595m2) next;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.a
        @NotNull
        public String b() {
            if (this.f37904a.isEmpty()) {
                return "";
            }
            return "1" + ((C3595m2) b0.first((List) this.f37904a)).c();
        }

        @Override // com.ironsource.mediationsdk.demandOnly.a
        @Nullable
        public C3595m2 get(int i10) {
            if (i10 < 0 || i10 >= this.f37904a.size()) {
                return null;
            }
            return this.f37904a.get(i10);
        }

        @Override // com.ironsource.mediationsdk.demandOnly.a
        public boolean isEmpty() {
            return this.f37904a.isEmpty();
        }

        public C0453a(@NotNull List<C3595m2> waterfall) {
            Intrinsics.checkNotNullParameter(waterfall, "waterfall");
            this.f37904a = waterfall;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.a
        @NotNull
        public List<C3595m2> a() {
            return this.f37904a;
        }

        public /* synthetic */ C0453a(List list, int i10, kotlin.jvm.internal.l lVar) {
            this((i10 & 1) != 0 ? new ArrayList() : list);
        }
    }

    @Nullable
    C3595m2 a(@NotNull String str);

    @NotNull
    List<C3595m2> a();

    @NotNull
    String b();

    @Nullable
    C3595m2 get(int i10);

    boolean isEmpty();
}

package com.ironsource;

import com.ironsource.InterfaceC3667q4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.h1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3510h1 implements InterfaceC3647p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final InterfaceC3560k1 f37248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final C7 f37249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final Hb<Integer, Integer> f37250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final InterfaceC3667q4 f37251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private List<InterfaceC3594m1> f37252e;

    public C3510h1(@NotNull InterfaceC3560k1 eventBaseData, @NotNull C7 eventsManager, @NotNull Hb<Integer, Integer> eventsMapper, @NotNull InterfaceC3667q4 currentTimeProvider) {
        Intrinsics.checkNotNullParameter(eventBaseData, "eventBaseData");
        Intrinsics.checkNotNullParameter(eventsManager, "eventsManager");
        Intrinsics.checkNotNullParameter(eventsMapper, "eventsMapper");
        Intrinsics.checkNotNullParameter(currentTimeProvider, "currentTimeProvider");
        this.f37248a = eventBaseData;
        this.f37249b = eventsManager;
        this.f37250c = eventsMapper;
        this.f37251d = currentTimeProvider;
        this.f37252e = new ArrayList();
    }

    public final void a(@NotNull List<InterfaceC3594m1> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f37252e = list;
    }

    @NotNull
    public final List<InterfaceC3594m1> b() {
        return this.f37252e;
    }

    private final JSONObject b(List<? extends InterfaceC3594m1> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<? extends InterfaceC3594m1> it = list.iterator();
        while (it.hasNext()) {
            it.next().a(linkedHashMap);
        }
        return new JSONObject(linkedHashMap);
    }

    @Override // com.ironsource.InterfaceC3647p1
    public void a(int i10, @NotNull List<InterfaceC3594m1> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "arrayList");
        try {
            Iterator<T> it = this.f37248a.a().iterator();
            while (it.hasNext()) {
                arrayList.add((InterfaceC3594m1) it.next());
            }
            Iterator<InterfaceC3594m1> it2 = this.f37252e.iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
            this.f37249b.a(new C3820z5(this.f37250c.a(Integer.valueOf(i10)).intValue(), this.f37251d.a(), b(arrayList)));
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            System.out.println((Object) ("LogRemote | Exception: " + e10.getMessage()));
        }
    }

    public /* synthetic */ C3510h1(InterfaceC3560k1 interfaceC3560k1, C7 c72, Hb hb2, InterfaceC3667q4 interfaceC3667q4, int i10, kotlin.jvm.internal.l lVar) {
        this(interfaceC3560k1, c72, hb2, (i10 & 8) != 0 ? new InterfaceC3667q4.a() : interfaceC3667q4);
    }

    @Override // com.ironsource.InterfaceC3647p1
    public void a() {
        this.f37252e.clear();
    }

    @Override // com.ironsource.InterfaceC3647p1
    public void a(@NotNull InterfaceC3594m1... analyticsEventEntity) {
        Intrinsics.checkNotNullParameter(analyticsEventEntity, "analyticsEventEntity");
        for (InterfaceC3594m1 interfaceC3594m1 : analyticsEventEntity) {
            this.f37252e.add(interfaceC3594m1);
        }
    }
}

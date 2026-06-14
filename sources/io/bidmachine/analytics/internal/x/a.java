package io.bidmachine.analytics.internal.x;

import com.explorestack.protobuf.Struct;
import io.bidmachine.analytics.internal.a.c;
import io.bidmachine.analytics.internal.a.d;
import io.bidmachine.analytics.internal.g.b;
import io.bidmachine.analytics.internal.g.e;
import io.bidmachine.protobuf.sdk.Error;
import io.bidmachine.protobuf.sdk.Event;
import io.bidmachine.protobuf.sdk.Monitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends io.bidmachine.analytics.internal.w.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f56367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Struct f56368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f56369h;

    public /* synthetic */ a(String str, String str2, Struct struct, List list, d dVar, int i10, l lVar) {
        this(str, str2, struct, list, (i10 & 16) != 0 ? d.f55887g.a() : dVar);
    }

    @Override // io.bidmachine.analytics.internal.w.a
    public byte[] b() {
        try {
            Result.a aVar = Result.f77513a;
            Monitor.Builder name = Monitor.newBuilder().setName(this.f56367f);
            List<b> list = this.f56369h;
            ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
            for (b bVar : list) {
                Monitor.Record.Builder timestamp = Monitor.Record.newBuilder().setFields(c.a(bVar.a())).setTimestamp(c.a(bVar.f()));
                e eVarB = bVar.b();
                if (eVarB != null) {
                    timestamp.setError(Error.newBuilder().setName(eVarB.a()).setError(Error.Data.newBuilder().setCode(io.bidmachine.analytics.internal.w.b.a(eVarB.c()).getNumber()).setDescription(eVarB.b()).build()).build());
                }
                arrayList.add(timestamp.build());
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                name.addRecords((Monitor.Record) it.next());
            }
            return Event.newBuilder().setMonitor(name.build()).setExtrasPrivate(this.f56368g).build().toByteArray();
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            Result.m8231constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    @Override // io.bidmachine.analytics.internal.w.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public a a() {
        return this;
    }

    public a(String str, String str2, Struct struct, List list, d dVar) {
        super(io.bidmachine.analytics.internal.w.c.Post, str, dVar, null, 8, null);
        this.f56367f = str2;
        this.f56368g = struct;
        this.f56369h = list;
    }
}

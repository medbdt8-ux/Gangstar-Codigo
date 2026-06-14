package io.bidmachine.analytics.internal.y;

import com.explorestack.protobuf.BytesValue;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Timestamp;
import io.bidmachine.analytics.internal.a.d;
import io.bidmachine.analytics.internal.g.c;
import io.bidmachine.analytics.internal.g.e;
import io.bidmachine.analytics.internal.w.b;
import io.bidmachine.protobuf.sdk.Error;
import io.bidmachine.protobuf.sdk.Event;
import io.bidmachine.protobuf.sdk.Reader;
import java.io.FileNotFoundException;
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
    private final String f56370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Struct f56371g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f56372h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final InterfaceC0823a f56373i;

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.y.a$a, reason: collision with other inner class name */
    public interface InterfaceC0823a {
        BytesValue a(c.a aVar);
    }

    public /* synthetic */ a(String str, String str2, Struct struct, List list, InterfaceC0823a interfaceC0823a, d dVar, int i10, l lVar) {
        this(str, str2, struct, list, interfaceC0823a, (i10 & 32) != 0 ? d.f55887g.a() : dVar);
    }

    @Override // io.bidmachine.analytics.internal.w.a
    public byte[] b() {
        Object next;
        Timestamp timestampA;
        Object objM8231constructorimpl;
        try {
            Result.a aVar = Result.f77513a;
            Reader.Builder name = Reader.newBuilder().setName(this.f56370f);
            List<c> list = this.f56372h;
            ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
            for (c cVar : list) {
                Reader.Record.Builder rule = Reader.Record.newBuilder().setRule(a(cVar.e()));
                e eVarB = cVar.b();
                if (eVarB == null) {
                    try {
                        Result.a aVar2 = Result.f77513a;
                        objM8231constructorimpl = Result.m8231constructorimpl(rule.setRawData(this.f56373i.a(cVar.e())));
                    } catch (Throwable th) {
                        Result.a aVar3 = Result.f77513a;
                        objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objM8231constructorimpl);
                    if (thM8234exceptionOrNullimpl != null) {
                        eVarB = new e(this.f56370f, thM8234exceptionOrNullimpl instanceof io.bidmachine.analytics.internal.g.a ? true : thM8234exceptionOrNullimpl instanceof FileNotFoundException ? e.a.READER_NO_CONTENT : thM8234exceptionOrNullimpl instanceof SecurityException ? e.a.READER_NO_ACCESS : e.a.READER_INVALID, io.bidmachine.analytics.internal.a.e.a(thM8234exceptionOrNullimpl));
                    }
                }
                if (eVarB != null) {
                    rule.setError(Error.newBuilder().setName(eVarB.a()).setError(Error.Data.newBuilder().setCode(b.a(eVarB.c()).getNumber()).setDescription(eVarB.b()).build()).build());
                }
                arrayList.add(rule.build());
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                name.addRecords((Reader.Record) it.next());
            }
            Iterator it2 = this.f56372h.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    long jF = ((c) next).f();
                    do {
                        Object next2 = it2.next();
                        long jF2 = ((c) next2).f();
                        if (jF < jF2) {
                            next = next2;
                            jF = jF2;
                        }
                    } while (it2.hasNext());
                }
            } else {
                next = null;
            }
            c cVar2 = (c) next;
            if (cVar2 != null && (timestampA = io.bidmachine.analytics.internal.a.c.a(cVar2.f())) != null) {
                name.setTimestamp(timestampA);
            }
            return Event.newBuilder().setReader(name.build()).setExtrasPrivate(this.f56371g).build().toByteArray();
        } catch (Throwable th2) {
            Result.a aVar4 = Result.f77513a;
            Result.m8231constructorimpl(ResultKt.createFailure(th2));
            return null;
        }
    }

    @Override // io.bidmachine.analytics.internal.w.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public a a() {
        return this;
    }

    private final Reader.Rule.Builder a(c.a aVar) {
        Reader.Rule.Builder builderNewBuilder = Reader.Rule.newBuilder();
        if (aVar instanceof c.a.C0798a) {
            c.a.C0798a c0798a = (c.a.C0798a) aVar;
            builderNewBuilder.setGeneralRule(Reader.Rule.GeneralRule.newBuilder().setTag(io.bidmachine.analytics.internal.a.c.c(c0798a.b())).setPath(io.bidmachine.analytics.internal.a.c.c(c0798a.a())).build());
        } else if (aVar instanceof c.a.b) {
            c.a.b bVar = (c.a.b) aVar;
            Reader.Rule.PurRule.Builder shouldReport = Reader.Rule.PurRule.newBuilder().setTag(io.bidmachine.analytics.internal.a.c.c(bVar.d())).setPath(io.bidmachine.analytics.internal.a.c.c(bVar.a())).setShouldReport(io.bidmachine.analytics.internal.a.c.a(bVar.c()));
            String strB = bVar.b();
            if (strB != null) {
                shouldReport.setQuery(io.bidmachine.analytics.internal.a.c.c(strB));
            }
            builderNewBuilder.setPurRule(shouldReport.build());
        }
        return builderNewBuilder;
    }

    public a(String str, String str2, Struct struct, List list, InterfaceC0823a interfaceC0823a, d dVar) {
        super(io.bidmachine.analytics.internal.w.c.Post, str, dVar, null, 8, null);
        this.f56370f = str2;
        this.f56371g = struct;
        this.f56372h = list;
        this.f56373i = interfaceC0823a;
    }
}

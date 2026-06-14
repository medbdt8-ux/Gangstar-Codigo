package io.bidmachine.analytics.internal.z;

import com.explorestack.protobuf.BytesValue;
import io.bidmachine.analytics.internal.g.c;
import io.bidmachine.analytics.internal.p.a;
import io.bidmachine.analytics.internal.y.a;
import io.bidmachine.protobuf.sdk.OSLog;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.m;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements a.InterfaceC0823a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.bidmachine.analytics.internal.p.e f56376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.analytics.internal.p.a f56377b = new io.bidmachine.analytics.internal.p.a();

    public d(io.bidmachine.analytics.internal.p.e eVar) {
        this.f56376a = eVar;
    }

    @Override // io.bidmachine.analytics.internal.y.a.InterfaceC0823a
    public BytesValue a(c.a aVar) throws FileNotFoundException {
        if (!(aVar instanceof c.a.C0798a)) {
            throw new IllegalStateException("Check failed.");
        }
        ArrayList arrayList = new ArrayList();
        InputStream inputStreamA = this.f56376a.a(((c.a.C0798a) aVar).a());
        if (inputStreamA != null) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamA, kotlin.text.c.f78271b), 8192);
            try {
                Iterator<Object> it = TextStreamsKt.lineSequence(bufferedReader).iterator();
                while (it.hasNext()) {
                    a.b bVarA = this.f56377b.a((String) it.next());
                    if (bVarA != null) {
                        arrayList.add(OSLog.Record.newBuilder().setTimestamp(io.bidmachine.analytics.internal.a.c.a(bVarA.d())).setTag(bVarA.c()).setLevel(bVarA.a()).setMessage(bVarA.b()).setSource("").build());
                    }
                }
                m mVar = m.f77947a;
                CloseableKt.closeFinally(bufferedReader, null);
            } finally {
            }
        }
        if (arrayList.isEmpty()) {
            throw new FileNotFoundException("No records found");
        }
        return BytesValue.newBuilder().setValue(OSLog.newBuilder().addAllRecords(arrayList).build().toByteString()).build();
    }
}

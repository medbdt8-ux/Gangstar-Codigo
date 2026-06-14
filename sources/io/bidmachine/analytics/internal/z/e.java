package io.bidmachine.analytics.internal.z;

import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.BytesValue;
import io.bidmachine.analytics.internal.g.c;
import io.bidmachine.analytics.internal.q.g;
import io.bidmachine.analytics.internal.y.a;
import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes9.dex */
public final class e implements a.InterfaceC0823a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f56378a;

    public e(g gVar) {
        this.f56378a = gVar;
    }

    @Override // io.bidmachine.analytics.internal.y.a.InterfaceC0823a
    public BytesValue a(c.a aVar) throws FileNotFoundException {
        io.bidmachine.analytics.internal.q.a aVarA = this.f56378a.a();
        if (aVarA == null) {
            throw new FileNotFoundException("No data received yet");
        }
        if (aVarA.f()) {
            throw new FileNotFoundException("Empty data");
        }
        return BytesValue.newBuilder().setValue(ByteString.readFrom(new ByteArrayInputStream(aVarA.toString().getBytes(kotlin.text.c.f78271b)))).build();
    }
}

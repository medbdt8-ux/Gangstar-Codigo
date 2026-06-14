package io.bidmachine.analytics.internal.z;

import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.BytesValue;
import io.bidmachine.analytics.internal.g.c;
import io.bidmachine.analytics.internal.y.a;
import java.io.File;
import java.io.FileInputStream;
import kotlin.io.CloseableKt;

/* JADX INFO: loaded from: classes9.dex */
public final class c implements a.InterfaceC0823a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f56375a;

    public c(File file) {
        this.f56375a = file;
    }

    @Override // io.bidmachine.analytics.internal.y.a.InterfaceC0823a
    public BytesValue a(c.a aVar) {
        if (!(aVar instanceof c.a.C0798a)) {
            throw new IllegalStateException("Check failed.");
        }
        BytesValue.Builder builderNewBuilder = BytesValue.newBuilder();
        FileInputStream fileInputStream = new FileInputStream(new File(this.f56375a, io.bidmachine.analytics.internal.a.e.b(((c.a.C0798a) aVar).a())));
        try {
            ByteString from = ByteString.readFrom(fileInputStream);
            CloseableKt.closeFinally(fileInputStream, null);
            return builderNewBuilder.setValue(from).build();
        } finally {
        }
    }
}

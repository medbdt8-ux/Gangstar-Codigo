package io.odeeo.internal.w;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteArrayOutputStream f75562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DataOutputStream f75563b;

    public c() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f75562a = byteArrayOutputStream;
        this.f75563b = new DataOutputStream(byteArrayOutputStream);
    }

    public static void a(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    public byte[] encode(a aVar) {
        this.f75562a.reset();
        try {
            a(this.f75563b, aVar.f75556a);
            String str = aVar.f75557b;
            if (str == null) {
                str = "";
            }
            a(this.f75563b, str);
            this.f75563b.writeLong(aVar.f75558c);
            this.f75563b.writeLong(aVar.f75559d);
            this.f75563b.write(aVar.f75560e);
            this.f75563b.flush();
            return this.f75562a.toByteArray();
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }
}

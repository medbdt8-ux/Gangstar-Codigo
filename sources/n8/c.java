package n8;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteArrayOutputStream f80026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataOutputStream f80027b;

    public c() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f80026a = byteArrayOutputStream;
        this.f80027b = new DataOutputStream(byteArrayOutputStream);
    }

    private static void a(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    public byte[] encode(a aVar) {
        this.f80026a.reset();
        try {
            a(this.f80027b, aVar.f80020a);
            String str = aVar.f80021b;
            if (str == null) {
                str = "";
            }
            a(this.f80027b, str);
            this.f80027b.writeLong(aVar.f80022c);
            this.f80027b.writeLong(aVar.f80023d);
            this.f80027b.write(aVar.f80024e);
            this.f80027b.flush();
            return this.f80026a.toByteArray();
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }
}

package r2;

import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteArrayOutputStream f82104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataOutputStream f82105b;

    public b() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f82104a = byteArrayOutputStream;
        this.f82105b = new DataOutputStream(byteArrayOutputStream);
    }

    private static void a(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    public byte[] encode(EventMessage eventMessage) {
        this.f82104a.reset();
        try {
            a(this.f82105b, eventMessage.f23144a);
            String str = eventMessage.f23145b;
            if (str == null) {
                str = "";
            }
            a(this.f82105b, str);
            this.f82105b.writeLong(eventMessage.f23146c);
            this.f82105b.writeLong(eventMessage.f23147e);
            this.f82105b.write(eventMessage.f23148f);
            this.f82105b.flush();
            return this.f82104a.toByteArray();
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }
}

package io.odeeo.internal.b;

import com.applovin.shadow.okhttp3.internal.ws.WebSocketProtocol;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class i implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f70366a = 1179403647;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FileChannel f70367b;

    public i(File file) throws FileNotFoundException {
        if (file == null || !file.exists()) {
            throw new IllegalArgumentException("File is null or does not exist");
        }
        this.f70367b = new FileInputStream(file).getChannel();
    }

    public final long a(d dVar, long j10, long j11) throws IOException {
        for (long j12 = 0; j12 < j10; j12++) {
            e programHeader = dVar.getProgramHeader(j12);
            if (programHeader.f70359a == 1) {
                long j13 = programHeader.f70361c;
                if (j13 <= j11 && j11 <= programHeader.f70362d + j13) {
                    return (j11 - j13) + programHeader.f70360b;
                }
            }
        }
        throw new IllegalStateException("Could not map vma to file offset!");
    }

    public int b(ByteBuffer byteBuffer, long j10) throws IOException {
        a(byteBuffer, j10, 2);
        return byteBuffer.getShort() & 65535;
    }

    public long c(ByteBuffer byteBuffer, long j10) throws IOException {
        a(byteBuffer, j10, 8);
        return byteBuffer.getLong();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f70367b.close();
    }

    public String d(ByteBuffer byteBuffer, long j10) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            long j11 = 1 + j10;
            short sA = a(byteBuffer, j10);
            if (sA == 0) {
                return sb2.toString();
            }
            sb2.append((char) sA);
            j10 = j11;
        }
    }

    public long e(ByteBuffer byteBuffer, long j10) throws IOException {
        a(byteBuffer, j10, 4);
        return ((long) byteBuffer.getInt()) & 4294967295L;
    }

    public d parseHeader() throws IOException {
        this.f70367b.position(0L);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        if (e(byteBufferAllocate, 0L) != 1179403647) {
            throw new IllegalArgumentException("Invalid ELF Magic!");
        }
        short sA = a(byteBufferAllocate, 4L);
        boolean z10 = a(byteBufferAllocate, 5L) == 2;
        if (sA == 1) {
            return new g(z10, this);
        }
        if (sA == 2) {
            return new h(z10, this);
        }
        throw new IllegalStateException("Invalid class type!");
    }

    public List<String> parseNeededDependencies() throws IOException {
        long j10;
        c dynamicStructure;
        this.f70367b.position(0L);
        ArrayList arrayList = new ArrayList();
        d header = parseHeader();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(header.f70350a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j11 = header.f70355f;
        int i10 = 0;
        if (j11 == WebSocketProtocol.PAYLOAD_SHORT_MAX) {
            j11 = header.getSectionHeader(0).f70363a;
        }
        long j12 = 0;
        while (true) {
            if (j12 >= j11) {
                j10 = 0;
                break;
            }
            e programHeader = header.getProgramHeader(j12);
            if (programHeader.f70359a == 2) {
                j10 = programHeader.f70360b;
                break;
            }
            j12++;
        }
        if (j10 == 0) {
            return Collections.unmodifiableList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        long j13 = 0;
        do {
            dynamicStructure = header.getDynamicStructure(j10, i10);
            long j14 = dynamicStructure.f70348a;
            if (j14 == 1) {
                arrayList2.add(Long.valueOf(dynamicStructure.f70349b));
            } else if (j14 == 5) {
                j13 = dynamicStructure.f70349b;
            }
            i10++;
        } while (dynamicStructure.f70348a != 0);
        if (j13 == 0) {
            throw new IllegalStateException("String table offset not found!");
        }
        long jA = a(header, j11, j13);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(d(byteBufferAllocate, ((Long) it.next()).longValue() + jA));
        }
        return arrayList;
    }

    public short a(ByteBuffer byteBuffer, long j10) throws IOException {
        a(byteBuffer, j10, 1);
        return (short) (byteBuffer.get() & 255);
    }

    public void a(ByteBuffer byteBuffer, long j10, int i10) throws IOException {
        byteBuffer.position(0);
        byteBuffer.limit(i10);
        long j11 = 0;
        while (j11 < i10) {
            int i11 = this.f70367b.read(byteBuffer, j10 + j11);
            if (i11 == -1) {
                throw new EOFException();
            }
            j11 += (long) i11;
        }
        byteBuffer.position(0);
    }
}

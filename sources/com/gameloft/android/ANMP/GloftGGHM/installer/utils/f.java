package com.gameloft.android.ANMP.GloftGGHM.installer.utils;

import android.content.Context;
import android.content.res.Resources;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Vector;

/* JADX INFO: loaded from: classes5.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Vector f20251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Resources f20252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f20253c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f20254d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f20255e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f20256f;

    public f(Context context) {
        this.f20251a = null;
        this.f20251a = new Vector();
        this.f20252b = context.getResources();
    }

    private void a(DataInputStream dataInputStream) throws IOException {
        String utf;
        int i10;
        int i11;
        int i12;
        int i13;
        f fVar = this;
        long j10 = 0;
        e eVar = null;
        long j11 = 0;
        long j12 = 0;
        long j13 = 0;
        int i14 = 0;
        while (true) {
            String utf2 = dataInputStream.readUTF();
            if (utf2.startsWith("version: ")) {
                i10 = Integer.parseInt(utf2.substring(9));
                fVar.f20256f = dataInputStream.readInt() * 1024;
                utf = dataInputStream.readUTF();
            } else {
                fVar.f20256f = j10;
                utf = utf2;
                i10 = -1;
            }
            int i15 = dataInputStream.readInt();
            int i16 = 0;
            while (i16 < i15) {
                eVar = new e();
                long j14 = i10 >= 102 ? dataInputStream.readLong() : dataInputStream.readInt();
                int i17 = dataInputStream.readInt();
                long j15 = j12;
                if (i10 >= 103) {
                    j12 = dataInputStream.readLong();
                    j13 = dataInputStream.readLong();
                    i11 = i15;
                    i12 = i16;
                } else {
                    i11 = i15;
                    i12 = i16;
                    j12 = j15;
                }
                long j16 = dataInputStream.readLong();
                String utf3 = dataInputStream.readUTF();
                int i18 = i14;
                if (i10 < 101) {
                    i13 = i10;
                } else if (utf3.endsWith(".split_0001")) {
                    j11 = dataInputStream.readLong();
                    eVar.setUnsplittedLength(j11);
                    i13 = i10;
                } else if (utf3.contains(".split_")) {
                    i13 = i10;
                    eVar.setUnsplittedLength(j11);
                } else {
                    i13 = i10;
                    eVar.setUnsplittedLength(i17);
                }
                int i19 = dataInputStream.readInt();
                String utf4 = dataInputStream.readUTF();
                eVar.setFolder(utf);
                eVar.setName(utf3);
                eVar.setZipName(utf4);
                long j17 = j11;
                long j18 = i17;
                eVar.setLength(j18);
                eVar.setChecksum(j16);
                eVar.setZipLength(i19);
                eVar.setOffset(j14);
                eVar.setOffsetInNewFile(j12);
                eVar.setOffsetInOldFile(j13);
                int i20 = i18 + 1;
                eVar.setID(i18);
                this.f20251a.add(eVar);
                long j19 = i19;
                if (j19 > this.f20254d) {
                    this.f20254d = j19;
                }
                if (j18 > this.f20255e) {
                    this.f20255e = j18;
                }
                i16 = i12 + 1;
                i14 = i20;
                fVar = this;
                j11 = j17;
                i15 = i11;
                i10 = i13;
            }
            f fVar2 = fVar;
            long j20 = j12;
            int i21 = i14;
            if (dataInputStream.available() <= 0) {
                fVar2.f20253c = eVar.getOffset() + ((long) eVar.getZipLength());
                return;
            }
            i14 = i21;
            fVar = fVar2;
            j12 = j20;
            j10 = 0;
        }
    }

    public long getBiggestSize() {
        return this.f20255e;
    }

    public long getBiggestZipSize() {
        return this.f20254d;
    }

    public long getServerFileSize() {
        return this.f20253c;
    }

    public Vector<e> read(int i10) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(this.f20252b.openRawResource(i10));
        if (dataInputStream.available() > 0) {
            a(dataInputStream);
            dataInputStream.close();
        }
        return this.f20251a;
    }

    public Vector<e> read(String str) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(str));
        if (dataInputStream.available() > 0) {
            a(dataInputStream);
            dataInputStream.close();
        }
        return this.f20251a;
    }
}

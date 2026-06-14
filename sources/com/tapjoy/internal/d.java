package com.tapjoy.internal;

import android.util.Base64;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.UUID;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f53279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f53280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f53281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f53282e;

    public d(String str) {
        int length = str.length();
        if (!str.matches("[A-Za-z0-9\\-_]*") || length < 60 || (length & 3) != 0) {
            throw new IllegalArgumentException("The given API key was malformed.");
        }
        try {
            byte[] bArrDecode = Base64.decode(str, 8);
            int length2 = bArrDecode.length;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrDecode);
            byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
            int length3 = bArrDecode.length - 4;
            int i10 = byteBufferWrap.getInt(length3);
            CRC32 crc32 = new CRC32();
            crc32.update(bArrDecode, 0, length3);
            if (i10 != ((int) crc32.getValue())) {
                throw new IllegalArgumentException("The given API key was invalid.");
            }
            this.f53278a = str;
            this.f53281d = new UUID(byteBufferWrap.getLong(0), byteBufferWrap.getLong(8)).toString();
            byte b10 = byteBufferWrap.get(16);
            this.f53279b = b10;
            byte b11 = byteBufferWrap.get(17);
            int[] iArr = new int[1];
            System.arraycopy(y.f53472a, 0, iArr, 0, 1);
            int i11 = iArr[0];
            if (i11 == 0) {
                throw null;
            }
            int i12 = 2 == b11 ? i11 : 0;
            this.f53280c = i12;
            this.f53282e = str.substring(24, 44);
            if (b10 == 2 && i12 == 1) {
                if (length2 < 57) {
                    throw new IllegalArgumentException("The given API key was invalid.");
                }
            } else if (b10 != 1) {
                throw new IllegalArgumentException("The given API key was not supported.");
            }
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException("The given API key was malformed.", e10);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f53278a.equals(((d) obj).f53278a);
        }
        return false;
    }

    public final String toString() {
        return this.f53278a;
    }
}

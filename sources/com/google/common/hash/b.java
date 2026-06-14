package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
abstract class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final j[] f27701a;

    class a implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k[] f27702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f27703b;

        a(b bVar, k[] kVarArr) {
            this.f27702a = kVarArr;
            this.f27703b = bVar;
        }

        @Override // com.google.common.hash.k
        public HashCode hash() {
            return this.f27703b.b(this.f27702a);
        }

        @Override // com.google.common.hash.k
        public <T> k putObject(T t10, Funnel<? super T> funnel) {
            for (k kVar : this.f27702a) {
                kVar.putObject(t10, funnel);
            }
            return this;
        }

        @Override // com.google.common.hash.k, com.google.common.hash.q
        public k putBoolean(boolean z10) {
            for (k kVar : this.f27702a) {
                kVar.putBoolean(z10);
            }
            return this;
        }

        @Override // com.google.common.hash.k, com.google.common.hash.q
        public k putByte(byte b10) {
            for (k kVar : this.f27702a) {
                kVar.putByte(b10);
            }
            return this;
        }

        @Override // com.google.common.hash.k, com.google.common.hash.q
        public k putChar(char c10) {
            for (k kVar : this.f27702a) {
                kVar.putChar(c10);
            }
            return this;
        }

        @Override // com.google.common.hash.k, com.google.common.hash.q
        public k putDouble(double d10) {
            for (k kVar : this.f27702a) {
                kVar.putDouble(d10);
            }
            return this;
        }

        @Override // com.google.common.hash.k, com.google.common.hash.q
        public k putFloat(float f10) {
            for (k kVar : this.f27702a) {
                kVar.putFloat(f10);
            }
            return this;
        }

        @Override // com.google.common.hash.k, com.google.common.hash.q
        public k putInt(int i10) {
            for (k kVar : this.f27702a) {
                kVar.putInt(i10);
            }
            return this;
        }

        @Override // com.google.common.hash.k, com.google.common.hash.q
        public k putLong(long j10) {
            for (k kVar : this.f27702a) {
                kVar.putLong(j10);
            }
            return this;
        }

        @Override // com.google.common.hash.k, com.google.common.hash.q
        public k putShort(short s10) {
            for (k kVar : this.f27702a) {
                kVar.putShort(s10);
            }
            return this;
        }

        @Override // com.google.common.hash.k, com.google.common.hash.q
        public k putString(CharSequence charSequence, Charset charset) {
            for (k kVar : this.f27702a) {
                kVar.putString(charSequence, charset);
            }
            return this;
        }

        @Override // com.google.common.hash.k, com.google.common.hash.q
        public k putUnencodedChars(CharSequence charSequence) {
            for (k kVar : this.f27702a) {
                kVar.putUnencodedChars(charSequence);
            }
            return this;
        }

        @Override // com.google.common.hash.k, com.google.common.hash.q
        public k putBytes(byte[] bArr) {
            for (k kVar : this.f27702a) {
                kVar.putBytes(bArr);
            }
            return this;
        }

        @Override // com.google.common.hash.k, com.google.common.hash.q
        public k putBytes(byte[] bArr, int i10, int i11) {
            for (k kVar : this.f27702a) {
                kVar.putBytes(bArr, i10, i11);
            }
            return this;
        }

        @Override // com.google.common.hash.k, com.google.common.hash.q
        public k putBytes(ByteBuffer byteBuffer) {
            int iPosition = byteBuffer.position();
            for (k kVar : this.f27702a) {
                m.c(byteBuffer, iPosition);
                kVar.putBytes(byteBuffer);
            }
            return this;
        }
    }

    b(j... jVarArr) {
        for (j jVar : jVarArr) {
            Preconditions.checkNotNull(jVar);
        }
        this.f27701a = jVarArr;
    }

    private k a(k[] kVarArr) {
        return new a(this, kVarArr);
    }

    abstract HashCode b(k[] kVarArr);

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public abstract /* synthetic */ int bits();

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public k newHasher() {
        int length = this.f27701a.length;
        k[] kVarArr = new k[length];
        for (int i10 = 0; i10 < length; i10++) {
            kVarArr[i10] = this.f27701a[i10].newHasher();
        }
        return a(kVarArr);
    }

    @Override // com.google.common.hash.c, com.google.common.hash.j
    public k newHasher(int i10) {
        Preconditions.checkArgument(i10 >= 0);
        int length = this.f27701a.length;
        k[] kVarArr = new k[length];
        for (int i11 = 0; i11 < length; i11++) {
            kVarArr[i11] = this.f27701a[i11].newHasher(i10);
        }
        return a(kVarArr);
    }
}

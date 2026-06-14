package com.google.android.datatransport.cct.internal;

import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.internal.ExperimentIds;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
final class f extends ExperimentIds {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f20676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f20677b;

    static final class b extends ExperimentIds.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private byte[] f20678a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f20679b;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.ExperimentIds.a
        public ExperimentIds build() {
            return new f(this.f20678a, this.f20679b);
        }

        @Override // com.google.android.datatransport.cct.internal.ExperimentIds.a
        public ExperimentIds.a setClearBlob(@Nullable byte[] bArr) {
            this.f20678a = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.ExperimentIds.a
        public ExperimentIds.a setEncryptedBlob(@Nullable byte[] bArr) {
            this.f20679b = bArr;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ExperimentIds)) {
            return false;
        }
        ExperimentIds experimentIds = (ExperimentIds) obj;
        boolean z10 = experimentIds instanceof f;
        if (Arrays.equals(this.f20676a, z10 ? ((f) experimentIds).f20676a : experimentIds.getClearBlob())) {
            if (Arrays.equals(this.f20677b, z10 ? ((f) experimentIds).f20677b : experimentIds.getEncryptedBlob())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.ExperimentIds
    @Nullable
    public byte[] getClearBlob() {
        return this.f20676a;
    }

    @Override // com.google.android.datatransport.cct.internal.ExperimentIds
    @Nullable
    public byte[] getEncryptedBlob() {
        return this.f20677b;
    }

    public int hashCode() {
        return ((Arrays.hashCode(this.f20676a) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f20677b);
    }

    public String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f20676a) + ", encryptedBlob=" + Arrays.toString(this.f20677b) + "}";
    }

    private f(byte[] bArr, byte[] bArr2) {
        this.f20676a = bArr;
        this.f20677b = bArr2;
    }
}

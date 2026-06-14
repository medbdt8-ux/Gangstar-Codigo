package com.google.android.datatransport.runtime;

import androidx.annotation.Nullable;
import com.google.android.datatransport.runtime.EventInternal;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class b extends EventInternal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f20771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f20772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f20773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f20774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f20775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Integer f20776g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f20777h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f20778i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final byte[] f20779j;

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.b$b, reason: collision with other inner class name */
    static final class C0295b extends EventInternal.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f20780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f20781b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private g f20782c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f20783d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f20784e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Map f20785f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Integer f20786g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f20787h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private byte[] f20788i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private byte[] f20789j;

        C0295b() {
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.a
        protected Map a() {
            Map map = this.f20785f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.a
        protected EventInternal.a b(Map map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f20785f = map;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.a
        public EventInternal build() {
            String str = "";
            if (this.f20780a == null) {
                str = " transportName";
            }
            if (this.f20782c == null) {
                str = str + " encodedPayload";
            }
            if (this.f20783d == null) {
                str = str + " eventMillis";
            }
            if (this.f20784e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f20785f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new b(this.f20780a, this.f20781b, this.f20782c, this.f20783d.longValue(), this.f20784e.longValue(), this.f20785f, this.f20786g, this.f20787h, this.f20788i, this.f20789j);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.a
        public EventInternal.a setCode(Integer num) {
            this.f20781b = num;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.a
        public EventInternal.a setEncodedPayload(g gVar) {
            if (gVar == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.f20782c = gVar;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.a
        public EventInternal.a setEventMillis(long j10) {
            this.f20783d = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.a
        public EventInternal.a setExperimentIdsClear(byte[] bArr) {
            this.f20788i = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.a
        public EventInternal.a setExperimentIdsEncrypted(byte[] bArr) {
            this.f20789j = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.a
        public EventInternal.a setProductId(Integer num) {
            this.f20786g = num;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.a
        public EventInternal.a setPseudonymousId(String str) {
            this.f20787h = str;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.a
        public EventInternal.a setTransportName(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f20780a = str;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.EventInternal.a
        public EventInternal.a setUptimeMillis(long j10) {
            this.f20784e = Long.valueOf(j10);
            return this;
        }
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    protected Map a() {
        return this.f20775f;
    }

    public boolean equals(Object obj) {
        Integer num;
        Integer num2;
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EventInternal)) {
            return false;
        }
        EventInternal eventInternal = (EventInternal) obj;
        if (this.f20770a.equals(eventInternal.getTransportName()) && ((num = this.f20771b) != null ? num.equals(eventInternal.getCode()) : eventInternal.getCode() == null) && this.f20772c.equals(eventInternal.getEncodedPayload()) && this.f20773d == eventInternal.getEventMillis() && this.f20774e == eventInternal.getUptimeMillis() && this.f20775f.equals(eventInternal.a()) && ((num2 = this.f20776g) != null ? num2.equals(eventInternal.getProductId()) : eventInternal.getProductId() == null) && ((str = this.f20777h) != null ? str.equals(eventInternal.getPseudonymousId()) : eventInternal.getPseudonymousId() == null)) {
            boolean z10 = eventInternal instanceof b;
            if (Arrays.equals(this.f20778i, z10 ? ((b) eventInternal).f20778i : eventInternal.getExperimentIdsClear())) {
                if (Arrays.equals(this.f20779j, z10 ? ((b) eventInternal).f20779j : eventInternal.getExperimentIdsEncrypted())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    @Nullable
    public Integer getCode() {
        return this.f20771b;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    public g getEncodedPayload() {
        return this.f20772c;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    public long getEventMillis() {
        return this.f20773d;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    @Nullable
    public byte[] getExperimentIdsClear() {
        return this.f20778i;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    @Nullable
    public byte[] getExperimentIdsEncrypted() {
        return this.f20779j;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    @Nullable
    public Integer getProductId() {
        return this.f20776g;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    @Nullable
    public String getPseudonymousId() {
        return this.f20777h;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    public String getTransportName() {
        return this.f20770a;
    }

    @Override // com.google.android.datatransport.runtime.EventInternal
    public long getUptimeMillis() {
        return this.f20774e;
    }

    public int hashCode() {
        int iHashCode = (this.f20770a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f20771b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f20772c.hashCode()) * 1000003;
        long j10 = this.f20773d;
        int i10 = (iHashCode2 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f20774e;
        int iHashCode3 = (((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f20775f.hashCode()) * 1000003;
        Integer num2 = this.f20776g;
        int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.f20777h;
        return ((((iHashCode4 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ Arrays.hashCode(this.f20778i)) * 1000003) ^ Arrays.hashCode(this.f20779j);
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f20770a + ", code=" + this.f20771b + ", encodedPayload=" + this.f20772c + ", eventMillis=" + this.f20773d + ", uptimeMillis=" + this.f20774e + ", autoMetadata=" + this.f20775f + ", productId=" + this.f20776g + ", pseudonymousId=" + this.f20777h + ", experimentIdsClear=" + Arrays.toString(this.f20778i) + ", experimentIdsEncrypted=" + Arrays.toString(this.f20779j) + "}";
    }

    private b(String str, Integer num, g gVar, long j10, long j11, Map map, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.f20770a = str;
        this.f20771b = num;
        this.f20772c = gVar;
        this.f20773d = j10;
        this.f20774e = j11;
        this.f20775f = map;
        this.f20776g = num2;
        this.f20777h = str2;
        this.f20778i = bArr;
        this.f20779j = bArr2;
    }
}

package com.google.firebase.encoders.proto;

import com.google.firebase.encoders.proto.Protobuf;
import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes5.dex */
public final class AtProtobuf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f29650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Protobuf.IntEncoding f29651b = Protobuf.IntEncoding.DEFAULT;

    private static final class ProtobufImpl implements Protobuf {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f29652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Protobuf.IntEncoding f29653b;

        ProtobufImpl(int i10, Protobuf.IntEncoding intEncoding) {
            this.f29652a = i10;
            this.f29653b = intEncoding;
        }

        @Override // java.lang.annotation.Annotation
        public Class<? extends Annotation> annotationType() {
            return Protobuf.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Protobuf)) {
                return false;
            }
            Protobuf protobuf = (Protobuf) obj;
            return this.f29652a == protobuf.tag() && this.f29653b.equals(protobuf.intEncoding());
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.f29652a) + (this.f29653b.hashCode() ^ 2041407134);
        }

        @Override // com.google.firebase.encoders.proto.Protobuf
        public Protobuf.IntEncoding intEncoding() {
            return this.f29653b;
        }

        @Override // com.google.firebase.encoders.proto.Protobuf
        public int tag() {
            return this.f29652a;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f29652a + "intEncoding=" + this.f29653b + ')';
        }
    }

    public static AtProtobuf builder() {
        return new AtProtobuf();
    }

    public Protobuf build() {
        return new ProtobufImpl(this.f29650a, this.f29651b);
    }

    public AtProtobuf intEncoding(Protobuf.IntEncoding intEncoding) {
        this.f29651b = intEncoding;
        return this;
    }

    public AtProtobuf tag(int i10) {
        this.f29650a = i10;
        return this;
    }
}

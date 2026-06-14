package com.google.firebase.encoders.proto;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ValueEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
class ProtobufValueEncoderContext implements ValueEncoderContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f29676a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f29677b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FieldDescriptor f29678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ProtobufDataEncoderContext f29679d;

    ProtobufValueEncoderContext(ProtobufDataEncoderContext protobufDataEncoderContext) {
        this.f29679d = protobufDataEncoderContext;
    }

    private void a() {
        if (this.f29676a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f29676a = true;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public ValueEncoderContext add(@Nullable String str) throws IOException {
        a();
        this.f29679d.d(this.f29678c, str, this.f29677b);
        return this;
    }

    void b(FieldDescriptor fieldDescriptor, boolean z10) {
        this.f29676a = false;
        this.f29678c = fieldDescriptor;
        this.f29677b = z10;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public ValueEncoderContext add(float f10) throws IOException {
        a();
        this.f29679d.c(this.f29678c, f10, this.f29677b);
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public ValueEncoderContext add(double d10) throws IOException {
        a();
        this.f29679d.b(this.f29678c, d10, this.f29677b);
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public ValueEncoderContext add(int i10) throws IOException {
        a();
        this.f29679d.e(this.f29678c, i10, this.f29677b);
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public ValueEncoderContext add(long j10) throws IOException {
        a();
        this.f29679d.f(this.f29678c, j10, this.f29677b);
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public ValueEncoderContext add(boolean z10) throws IOException {
        a();
        this.f29679d.g(this.f29678c, z10, this.f29677b);
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    @NonNull
    public ValueEncoderContext add(@NonNull byte[] bArr) throws IOException {
        a();
        this.f29679d.d(this.f29678c, bArr, this.f29677b);
        return this;
    }
}

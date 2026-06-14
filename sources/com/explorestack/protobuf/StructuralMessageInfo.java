package com.explorestack.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class StructuralMessageInfo implements l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ProtoSyntax f14450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f14451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f14452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FieldInfo[] f14453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MessageLite f14454e;

    StructuralMessageInfo(ProtoSyntax protoSyntax, boolean z10, int[] iArr, FieldInfo[] fieldInfoArr, Object obj) {
        this.f14450a = protoSyntax;
        this.f14451b = z10;
        this.f14452c = iArr;
        this.f14453d = fieldInfoArr;
        this.f14454e = (MessageLite) Internal.b(obj, "defaultInstance");
    }

    public static a newBuilder() {
        return new a();
    }

    public int[] getCheckInitialized() {
        return this.f14452c;
    }

    @Override // com.explorestack.protobuf.l0
    public MessageLite getDefaultInstance() {
        return this.f14454e;
    }

    public FieldInfo[] getFields() {
        return this.f14453d;
    }

    @Override // com.explorestack.protobuf.l0
    public ProtoSyntax getSyntax() {
        return this.f14450a;
    }

    @Override // com.explorestack.protobuf.l0
    public boolean isMessageSetWireFormat() {
        return this.f14451b;
    }

    public static a newBuilder(int i10) {
        return new a(i10);
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f14455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ProtoSyntax f14456b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f14457c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f14458d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int[] f14459e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Object f14460f;

        public a() {
            this.f14459e = null;
            this.f14455a = new ArrayList();
        }

        public StructuralMessageInfo build() {
            if (this.f14457c) {
                throw new IllegalStateException("Builder can only build once");
            }
            if (this.f14456b == null) {
                throw new IllegalStateException("Must specify a proto syntax");
            }
            this.f14457c = true;
            Collections.sort(this.f14455a);
            return new StructuralMessageInfo(this.f14456b, this.f14458d, this.f14459e, (FieldInfo[]) this.f14455a.toArray(new FieldInfo[0]), this.f14460f);
        }

        public void withCheckInitialized(int[] iArr) {
            this.f14459e = iArr;
        }

        public void withDefaultInstance(Object obj) {
            this.f14460f = obj;
        }

        public void withField(FieldInfo fieldInfo) {
            if (this.f14457c) {
                throw new IllegalStateException("Builder can only build once");
            }
            this.f14455a.add(fieldInfo);
        }

        public void withMessageSetWireFormat(boolean z10) {
            this.f14458d = z10;
        }

        public void withSyntax(ProtoSyntax protoSyntax) {
            this.f14456b = (ProtoSyntax) Internal.b(protoSyntax, "syntax");
        }

        public a(int i10) {
            this.f14459e = null;
            this.f14455a = new ArrayList(i10);
        }
    }
}

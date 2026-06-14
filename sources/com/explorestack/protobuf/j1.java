package com.explorestack.protobuf;

import com.explorestack.protobuf.AbstractMessage;

/* JADX INFO: loaded from: classes4.dex */
public class j1 implements AbstractMessage.BuilderParent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AbstractMessage.BuilderParent f14712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AbstractMessage.Builder f14713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AbstractMessage f14714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f14715d;

    public j1(AbstractMessage abstractMessage, AbstractMessage.BuilderParent builderParent, boolean z10) {
        this.f14714c = (AbstractMessage) Internal.a(abstractMessage);
        this.f14712a = builderParent;
        this.f14715d = z10;
    }

    private void a() {
        AbstractMessage.BuilderParent builderParent;
        if (this.f14713b != null) {
            this.f14714c = null;
        }
        if (!this.f14715d || (builderParent = this.f14712a) == null) {
            return;
        }
        builderParent.markDirty();
        this.f14715d = false;
    }

    public AbstractMessage build() {
        this.f14715d = true;
        return getMessage();
    }

    public j1 clear() {
        AbstractMessage abstractMessage = this.f14714c;
        this.f14714c = (AbstractMessage) (abstractMessage != null ? abstractMessage.getDefaultInstanceForType() : this.f14713b.getDefaultInstanceForType());
        AbstractMessage.Builder builder = this.f14713b;
        if (builder != null) {
            builder.dispose();
            this.f14713b = null;
        }
        a();
        return this;
    }

    public void dispose() {
        this.f14712a = null;
    }

    public AbstractMessage.Builder getBuilder() {
        if (this.f14713b == null) {
            AbstractMessage.Builder builder = (AbstractMessage.Builder) this.f14714c.newBuilderForType(this);
            this.f14713b = builder;
            builder.mergeFrom((Message) this.f14714c);
            this.f14713b.markClean();
        }
        return this.f14713b;
    }

    public AbstractMessage getMessage() {
        if (this.f14714c == null) {
            this.f14714c = (AbstractMessage) this.f14713b.buildPartial();
        }
        return this.f14714c;
    }

    public MessageOrBuilder getMessageOrBuilder() {
        AbstractMessage.Builder builder = this.f14713b;
        return builder != null ? builder : this.f14714c;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.BuilderParent
    public void markDirty() {
        a();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.explorestack.protobuf.j1 mergeFrom(com.explorestack.protobuf.AbstractMessage r3) {
        /*
            r2 = this;
            com.explorestack.protobuf.AbstractMessage$Builder r0 = r2.f14713b
            if (r0 != 0) goto Lf
            com.explorestack.protobuf.AbstractMessage r0 = r2.f14714c
            com.explorestack.protobuf.Message r1 = r0.getDefaultInstanceForType()
            if (r0 != r1) goto Lf
            r2.f14714c = r3
            goto L16
        Lf:
            com.explorestack.protobuf.AbstractMessage$Builder r0 = r2.getBuilder()
            r0.mergeFrom(r3)
        L16:
            r2.a()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.j1.mergeFrom(com.explorestack.protobuf.AbstractMessage):com.explorestack.protobuf.j1");
    }

    public j1 setMessage(AbstractMessage abstractMessage) {
        this.f14714c = (AbstractMessage) Internal.a(abstractMessage);
        AbstractMessage.Builder builder = this.f14713b;
        if (builder != null) {
            builder.dispose();
            this.f14713b = null;
        }
        a();
        return this;
    }
}

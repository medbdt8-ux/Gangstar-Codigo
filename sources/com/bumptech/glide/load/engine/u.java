package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
final class u implements s.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final j0.b f10845j = new j0.b(50);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t.b f10846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s.b f10847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s.b f10848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f10849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f10850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Class f10851g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final s.d f10852h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final s.g f10853i;

    u(t.b bVar, s.b bVar2, s.b bVar3, int i10, int i11, s.g gVar, Class cls, s.d dVar) {
        this.f10846b = bVar;
        this.f10847c = bVar2;
        this.f10848d = bVar3;
        this.f10849e = i10;
        this.f10850f = i11;
        this.f10853i = gVar;
        this.f10851g = cls;
        this.f10852h = dVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private byte[] a() {
        j0.b bVar = f10845j;
        byte[] bArr = (byte[]) bVar.get(this.f10851g);
        if (bArr != null) {
            return bArr;
        }
        byte[] bytes = this.f10851g.getName().getBytes(s.b.f82371a);
        bVar.put(this.f10851g, bytes);
        return bytes;
    }

    @Override // s.b
    public boolean equals(Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f10850f == uVar.f10850f && this.f10849e == uVar.f10849e && Util.bothNullOrEqual(this.f10853i, uVar.f10853i) && this.f10851g.equals(uVar.f10851g) && this.f10847c.equals(uVar.f10847c) && this.f10848d.equals(uVar.f10848d) && this.f10852h.equals(uVar.f10852h);
    }

    @Override // s.b
    public int hashCode() {
        int iHashCode = (((((this.f10847c.hashCode() * 31) + this.f10848d.hashCode()) * 31) + this.f10849e) * 31) + this.f10850f;
        s.g gVar = this.f10853i;
        if (gVar != null) {
            iHashCode = (iHashCode * 31) + gVar.hashCode();
        }
        return (((iHashCode * 31) + this.f10851g.hashCode()) * 31) + this.f10852h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f10847c + ", signature=" + this.f10848d + ", width=" + this.f10849e + ", height=" + this.f10850f + ", decodedResourceClass=" + this.f10851g + ", transformation='" + this.f10853i + "', options=" + this.f10852h + '}';
    }

    @Override // s.b
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f10846b.getExact(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f10849e).putInt(this.f10850f).array();
        this.f10848d.updateDiskCacheKey(messageDigest);
        this.f10847c.updateDiskCacheKey(messageDigest);
        messageDigest.update(bArr);
        s.g gVar = this.f10853i;
        if (gVar != null) {
            gVar.updateDiskCacheKey(messageDigest);
        }
        this.f10852h.updateDiskCacheKey(messageDigest);
        messageDigest.update(a());
        this.f10846b.put(bArr);
    }
}

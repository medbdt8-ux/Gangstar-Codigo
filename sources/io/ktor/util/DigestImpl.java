package io.ktor.util;

import java.security.MessageDigest;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class DigestImpl implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MessageDigest f69816a;

    private /* synthetic */ DigestImpl(MessageDigest messageDigest) {
        this.f69816a = messageDigest;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ DigestImpl m8133boximpl(MessageDigest messageDigest) {
        return new DigestImpl(messageDigest);
    }

    @Nullable
    /* JADX INFO: renamed from: build-impl, reason: not valid java name */
    public static Object m8134buildimpl(MessageDigest messageDigest, @NotNull jc.c<? super byte[]> cVar) {
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return bArrDigest;
    }

    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static MessageDigest m8135constructorimpl(@NotNull MessageDigest delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return delegate;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m8136equalsimpl(MessageDigest messageDigest, Object obj) {
        return (obj instanceof DigestImpl) && Intrinsics.areEqual(messageDigest, ((DigestImpl) obj).m8142unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m8137equalsimpl0(MessageDigest messageDigest, MessageDigest messageDigest2) {
        return Intrinsics.areEqual(messageDigest, messageDigest2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m8138hashCodeimpl(MessageDigest messageDigest) {
        return messageDigest.hashCode();
    }

    /* JADX INFO: renamed from: plusAssign-impl, reason: not valid java name */
    public static void m8139plusAssignimpl(MessageDigest messageDigest, @NotNull byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        messageDigest.update(bytes);
    }

    /* JADX INFO: renamed from: reset-impl, reason: not valid java name */
    public static void m8140resetimpl(MessageDigest messageDigest) {
        messageDigest.reset();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m8141toStringimpl(MessageDigest messageDigest) {
        return "DigestImpl(delegate=" + messageDigest + ')';
    }

    @Override // io.ktor.util.p
    @Nullable
    public Object build(@NotNull jc.c<? super byte[]> cVar) {
        return m8134buildimpl(this.f69816a, cVar);
    }

    public boolean equals(Object obj) {
        return m8136equalsimpl(this.f69816a, obj);
    }

    @NotNull
    public final MessageDigest getDelegate() {
        return this.f69816a;
    }

    public int hashCode() {
        return m8138hashCodeimpl(this.f69816a);
    }

    @Override // io.ktor.util.p
    public void plusAssign(@NotNull byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        m8139plusAssignimpl(this.f69816a, bytes);
    }

    @Override // io.ktor.util.p
    public void reset() {
        m8140resetimpl(this.f69816a);
    }

    public String toString() {
        return m8141toStringimpl(this.f69816a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ MessageDigest m8142unboximpl() {
        return this.f69816a;
    }
}

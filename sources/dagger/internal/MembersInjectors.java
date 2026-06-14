package dagger.internal;

/* JADX INFO: loaded from: classes8.dex */
public final class MembersInjectors {

    private enum NoOpMembersInjector implements n6.b {
        INSTANCE;

        @Override // n6.b
        public void injectMembers(Object obj) {
            Preconditions.checkNotNull(obj, "Cannot inject members into a null reference");
        }
    }

    public static <T> n6.b noOp() {
        return NoOpMembersInjector.INSTANCE;
    }
}

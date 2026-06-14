package io.didomi.iabtcf.decoder.utils;

import io.didomi.iabtcf.decoder.utils.function.Consumer;
import io.didomi.iabtcf.decoder.utils.function.Function;
import io.didomi.iabtcf.decoder.utils.function.Predicate;
import io.didomi.iabtcf.decoder.utils.function.Supplier;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes9.dex */
public final class Optional<T> {
    private static final Optional<?> EMPTY = new Optional<>();
    private final T value;

    private Optional() {
        this.value = null;
    }

    public static <T> Optional<T> empty() {
        return (Optional<T>) EMPTY;
    }

    public static <T> Optional<T> of(T t10) {
        return new Optional<>(t10);
    }

    public static <T> Optional<T> ofNullable(T t10) {
        return t10 == null ? empty() : of(t10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Optional) {
            return Objects.equals(this.value, ((Optional) obj).value);
        }
        return false;
    }

    public Optional<T> filter(Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate);
        return !isPresent() ? this : predicate.test(this.value) ? this : empty();
    }

    public <U> Optional<U> flatMap(Function<? super T, Optional<U>> function) {
        Objects.requireNonNull(function);
        return !isPresent() ? empty() : (Optional) Objects.requireNonNull(function.apply(this.value));
    }

    public T get() {
        T t10 = this.value;
        if (t10 != null) {
            return t10;
        }
        throw new NoSuchElementException("No value present");
    }

    public int hashCode() {
        return Objects.hashCode(this.value);
    }

    public void ifPresent(Consumer<? super T> consumer) {
        T t10 = this.value;
        if (t10 != null) {
            consumer.accept(t10);
        }
    }

    public boolean isPresent() {
        return this.value != null;
    }

    public <U> Optional<U> map(Function<? super T, ? extends U> function) {
        Objects.requireNonNull(function);
        return !isPresent() ? empty() : ofNullable(function.apply(this.value));
    }

    public T orElse(T t10) {
        T t11 = this.value;
        return t11 != null ? t11 : t10;
    }

    public T orElseGet(Supplier<? extends T> supplier) {
        T t10 = this.value;
        return t10 != null ? t10 : supplier.get();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X extends java.lang.Throwable */
    public <X extends Throwable> T orElseThrow(Supplier<? extends X> supplier) throws Throwable {
        T t10 = this.value;
        if (t10 != null) {
            return t10;
        }
        throw supplier.get();
    }

    public String toString() {
        T t10 = this.value;
        return t10 != null ? String.format("Optional[%s]", t10) : "Optional.empty";
    }

    private Optional(T t10) {
        this.value = (T) Objects.requireNonNull(t10);
    }
}

package com.pixplaze.api.ext.data.identity;

public abstract class Identity<T> {
    protected final T value;

    protected Identity(T value) {
        if (value == null) throw new IllegalArgumentException("Value cannot be null");
        this.value = value;
    }

    public T unwrap() {
        return value;
    }

    // Намертво требуем от наследников реализовать equals и hashCode напрямую
    @Override
    public abstract boolean equals(Object o);

    @Override
    public abstract int hashCode();

    public static <T> Identity<T> def(T value) {
        return new Default<>(value);
    }

    public static final class Default<D> extends Identity<D> {
        private Default(D value) {
            super(value);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Default<?> that)) return false;
            return this.value.equals(that.value); // Делегируем нативному equals рекорда
        }

        @Override
        public int hashCode() {
            return this.value.hashCode(); // Делегируем нативному hashCode рекорда
        }
    }
}

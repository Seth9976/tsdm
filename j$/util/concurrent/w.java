package j$.util.concurrent;

final class w extends ThreadLocal {
    @Override
    protected final Object initialValue() {
        return new ThreadLocalRandom(0);
    }
}


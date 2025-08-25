package j$.time;

import java.io.Externalizable;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.io.StreamCorruptedException;

final class u implements Externalizable {
    private byte a;
    private Object b;
    private static final long serialVersionUID = -7683839454370182990L;

    public u() {
    }

    u(byte b, Object object0) {
        this.a = b;
        this.b = object0;
    }

    static Serializable a(ObjectInput objectInput0) {
        return u.b(objectInput0.readByte(), objectInput0);
    }

    private static Serializable b(byte b, ObjectInput objectInput0) {
        switch(b) {
            case 1: {
                return Duration.w(objectInput0.readLong(), objectInput0.readInt());
            }
            case 2: {
                return Instant.X(objectInput0.readLong(), objectInput0.readInt());
            }
            case 3: {
                return g.g0(objectInput0.readInt(), objectInput0.readByte(), objectInput0.readByte());
            }
            case 4: {
                return k.i0(objectInput0);
            }
            case 5: {
                return LocalDateTime.f0(g.g0(objectInput0.readInt(), objectInput0.readByte(), objectInput0.readByte()), k.i0(objectInput0));
            }
            case 6: {
                return ZonedDateTime.V(objectInput0);
            }
            case 7: {
                return ZoneId.T(objectInput0.readUTF(), false);
            }
            case 8: {
                return z.e0(objectInput0);
            }
            case 9: {
                return s.T(objectInput0);
            }
            case 10: {
                return q.U(objectInput0);
            }
            case 11: {
                return w.R(objectInput0.readInt());
            }
            case 12: {
                return y.S(objectInput0.readInt(), objectInput0.readByte());
            }
            case 13: {
                return o.R(objectInput0);
            }
            case 14: {
                return t.c(objectInput0);
            }
            default: {
                throw new StreamCorruptedException("Unknown serialized type");
            }
        }
    }

    @Override
    public final void readExternal(ObjectInput objectInput0) {
        byte b = objectInput0.readByte();
        this.a = b;
        this.b = u.b(b, objectInput0);
    }

    private Object readResolve() {
        return this.b;
    }

    @Override
    public final void writeExternal(ObjectOutput objectOutput0) {
        int v = this.a;
        Object object0 = this.b;
        objectOutput0.writeByte(v);
        switch(v) {
            case 1: {
                ((Duration)object0).writeExternal(objectOutput0);
                return;
            }
            case 2: {
                ((Instant)object0).b0(objectOutput0);
                return;
            }
            case 3: {
                ((g)object0).u0(objectOutput0);
                return;
            }
            case 4: {
                ((k)object0).n0(objectOutput0);
                return;
            }
            case 5: {
                ((LocalDateTime)object0).o0(objectOutput0);
                return;
            }
            case 6: {
                ((ZonedDateTime)object0).Z(objectOutput0);
                return;
            }
            case 7: {
                ((A)object0).Y(objectOutput0);
                return;
            }
            case 8: {
                ((z)object0).f0(objectOutput0);
                return;
            }
            case 9: {
                ((s)object0).writeExternal(objectOutput0);
                return;
            }
            case 10: {
                ((q)object0).writeExternal(objectOutput0);
                return;
            }
            case 11: {
                ((w)object0).V(objectOutput0);
                return;
            }
            case 12: {
                ((y)object0).Y(objectOutput0);
                return;
            }
            case 13: {
                ((o)object0).S(objectOutput0);
                return;
            }
            case 14: {
                ((t)object0).writeExternal(objectOutput0);
                return;
            }
            default: {
                throw new InvalidClassException("Unknown serialized type");
            }
        }
    }
}


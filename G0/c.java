package G0;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase.CursorFactory;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import java.util.List;

public final class c implements SQLiteDatabase.CursorFactory {
    public final p a;

    public c(p p0) {
        this.a = p0;
    }

    @Override  // android.database.sqlite.SQLiteDatabase$CursorFactory
    public final Cursor newCursor(SQLiteDatabase sQLiteDatabase0, SQLiteCursorDriver sQLiteCursorDriver0, String s, SQLiteQuery sQLiteQuery0) {
        List list0 = this.a.b;
        if(list0 != null) {
            int v = list0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                Object object0 = p.a(list0.get(v1));
                if(object0 == null) {
                    sQLiteQuery0.bindNull(v1 + 1);
                }
                else if(object0 instanceof byte[]) {
                    sQLiteQuery0.bindBlob(v1 + 1, ((byte[])object0));
                }
                else if(object0 instanceof Double) {
                    sQLiteQuery0.bindDouble(v1 + 1, ((double)(((Double)object0))));
                }
                else if(object0 instanceof Integer) {
                    sQLiteQuery0.bindLong(v1 + 1, ((long)(((int)(((Integer)object0))))));
                }
                else if(object0 instanceof Long) {
                    sQLiteQuery0.bindLong(v1 + 1, ((long)(((Long)object0))));
                }
                else if(object0 instanceof String) {
                    sQLiteQuery0.bindString(v1 + 1, ((String)object0));
                }
                else {
                    if(!(object0 instanceof Boolean)) {
                        throw new IllegalArgumentException("Could not bind " + object0 + " from index " + v1 + ": Supported types are null, byte[], double, long, boolean and String");
                    }
                    sQLiteQuery0.bindLong(v1 + 1, (((Boolean)object0).booleanValue() ? 1L : 0L));
                }
            }
        }
        return new SQLiteCursor(sQLiteCursorDriver0, s, sQLiteQuery0);
    }
}


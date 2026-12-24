package N;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class m implements R.e, R.d {

    /* renamed from: j, reason: collision with root package name */
    public static final TreeMap f550j = new TreeMap();

    /* renamed from: b, reason: collision with root package name */
    public final int f551b;

    /* renamed from: c, reason: collision with root package name */
    public volatile String f552c;

    /* renamed from: d, reason: collision with root package name */
    public final long[] f553d;

    /* renamed from: e, reason: collision with root package name */
    public final double[] f554e;

    /* renamed from: f, reason: collision with root package name */
    public final String[] f555f;

    /* renamed from: g, reason: collision with root package name */
    public final byte[][] f556g;
    public final int[] h;

    /* renamed from: i, reason: collision with root package name */
    public int f557i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public m(int i2) {
        this.f551b = i2;
        int i3 = i2 + 1;
        this.h = new int[i3];
        this.f553d = new long[i3];
        this.f554e = new double[i3];
        this.f555f = new String[i3];
        this.f556g = new byte[i3][];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final m a(String str, int i2) {
        TreeMap treeMap = f550j;
        synchronized (treeMap) {
            Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i2));
            if (entryCeilingEntry == null) {
                m mVar = new m(i2);
                mVar.f552c = str;
                mVar.f557i = i2;
                return mVar;
            }
            treeMap.remove(entryCeilingEntry.getKey());
            m mVar2 = (m) entryCeilingEntry.getValue();
            mVar2.f552c = str;
            mVar2.f557i = i2;
            return mVar2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        TreeMap treeMap = f550j;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f551b), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                z0.i.d(it, "queryPool.descendingKeySet().iterator()");
                while (true) {
                    int i2 = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i2;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // R.d
    public final void c(int i2, byte[] bArr) {
        this.h[i2] = 5;
        this.f556g[i2] = bArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // R.d
    public final void d(int i2) {
        this.h[i2] = 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // R.d
    public final void e(String str, int i2) {
        z0.i.e(str, "value");
        this.h[i2] = 4;
        this.f555f[i2] = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // R.d
    public final void f(int i2, double d2) {
        this.h[i2] = 3;
        this.f554e[i2] = d2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // R.e
    public final String g() {
        String str = this.f552c;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // R.e
    public final void i(R.d dVar) {
        int i2 = this.f557i;
        if (1 > i2) {
            return;
        }
        int i3 = 1;
        while (true) {
            int i4 = this.h[i3];
            if (i4 == 1) {
                dVar.d(i3);
            } else if (i4 == 2) {
                dVar.j(i3, this.f553d[i3]);
            } else if (i4 == 3) {
                dVar.f(i3, this.f554e[i3]);
            } else if (i4 == 4) {
                String str = this.f555f[i3];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                dVar.e(str, i3);
            } else if (i4 == 5) {
                byte[] bArr = this.f556g[i3];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                dVar.c(i3, bArr);
            }
            if (i3 == i2) {
                return;
            } else {
                i3++;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // R.d
    public final void j(int i2, long j2) {
        this.h[i2] = 2;
        this.f553d[i2] = j2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}

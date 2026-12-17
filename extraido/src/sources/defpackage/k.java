package defpackage;

import com.nokia.mid.ui.DirectGraphics;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: bounce_tales_es.jar:k.class */
public class k {
    public final d b;
    public final d c;
    private d h;
    public final d d;
    public final d e;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private k f84c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private k f85d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    private k f86e;
    private k f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private short f87a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private short f88b;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public int f89e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public int f90f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public int f91h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public byte f92b;
    public int m;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private short f97c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private static short f99d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static k f106a;
    public static int n;
    public static int o;
    public static int p;
    public static int q;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static int f107b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static k[] f108a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    protected static k f109b;
    public static final d a = new d();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static int f100a = 0;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public static final d f101f = new d();

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    private static d f102i = new d();

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public static final d f103g = new d();

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    private static d f104j = new d();

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    private static d f105k = new d();

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public boolean f93e = true;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f94a = true;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public boolean f95f = true;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public boolean f96g = true;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    protected byte f98c = 1;

    public k() {
        short s = f99d;
        f99d = (short) (s + 1);
        this.f97c = s;
        this.b = new d();
        this.c = new d();
        this.h = new d();
        this.d = new d();
        this.e = new d();
    }

    public final byte a() {
        return this.f98c;
    }

    public void d() {
        if (this.f93e) {
            if (this.f84c != null) {
                d.a(this.f84c.b, this.c, this.b);
            } else {
                this.b.a(this.c);
            }
            this.b.c(this.d);
            this.f93e = false;
        }
    }

    public final void h() {
        k kVarM19a = this;
        while (true) {
            k kVar = kVarM19a;
            if (kVar == null) {
                return;
            }
            kVar.f93e = true;
            kVar.f95f = true;
            kVar.f96g = true;
            kVarM19a = kVar.m19a(this);
        }
    }

    public final void i() {
        k kVar = this;
        while (true) {
            k kVar2 = kVar;
            if (kVar2 == null) {
                return;
            }
            kVar2.f94a = true;
            kVar = kVar2.f84c;
        }
    }

    public void a(k kVar) {
    }

    public void a(Graphics graphics, DirectGraphics directGraphics, d dVar) {
    }

    public final void b(k kVar) {
        if (kVar.m18a(this)) {
            throw new IllegalArgumentException();
        }
        if (kVar == this) {
            throw new IllegalArgumentException();
        }
        j();
        this.f86e = kVar.f85d;
        if (this.f86e != null) {
            this.f86e.f = this;
        }
        this.f84c = kVar;
        this.f84c.f85d = this;
    }

    public final void j() {
        if (this.f84c != null) {
            if (this.f84c.f85d == this) {
                this.f84c.f85d = this.f86e;
                if (this.f86e != null) {
                    this.f86e.f = null;
                }
            } else {
                if (this.f != null) {
                    this.f.f86e = this.f86e;
                }
                if (this.f86e != null) {
                    this.f86e.f = this.f;
                }
            }
            this.f84c = null;
            this.f86e = null;
            this.f = null;
        }
    }

    public final void a(d dVar) {
        if (this.f95f) {
            k();
        }
        dVar.a(this.h);
    }

    public final void k() {
        this.h.a(this.c);
        k kVar = this.f84c;
        while (true) {
            k kVar2 = kVar;
            if (kVar2 == null) {
                this.h.c(this.e);
                this.f95f = false;
                return;
            } else {
                d.a(kVar2.c, this.h, this.h);
                kVar = kVar2.f84c;
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final boolean m18a(k kVar) {
        k kVar2 = this.f84c;
        while (true) {
            k kVar3 = kVar2;
            if (kVar3 == null) {
                return false;
            }
            if (kVar == kVar3) {
                return true;
            }
            kVar2 = kVar3.f84c;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final k m19a(k kVar) {
        if (kVar == null) {
            return null;
        }
        if (this.f85d != null) {
            return this.f85d;
        }
        if (this == kVar) {
            return null;
        }
        if (this.f86e != null) {
            return this.f86e;
        }
        k kVar2 = this.f84c;
        while (true) {
            k kVar3 = kVar2;
            if (kVar3 == null || kVar3 == kVar) {
                return null;
            }
            if (kVar3.f86e != null) {
                return kVar3.f86e;
            }
            kVar2 = kVar3.f84c;
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public final k m20b(k kVar) {
        if (kVar == null || this == kVar) {
            return null;
        }
        if (this.f86e != null) {
            return this.f86e;
        }
        k kVar2 = this.f84c;
        while (true) {
            k kVar3 = kVar2;
            if (kVar3 == null || kVar3 == kVar) {
                return null;
            }
            if (kVar3.f86e != null) {
                return kVar3.f86e;
            }
            kVar2 = kVar3.f84c;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final short m21a() {
        return this.f97c;
    }

    public final void a(short s) {
        this.f97c = s;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final k m22a(short s) {
        k kVar;
        k kVarM19a = this;
        while (true) {
            kVar = kVarM19a;
            if (kVar == null || kVar.f97c == s) {
                break;
            }
            kVarM19a = kVar.m19a(this);
        }
        return kVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final k m23a() {
        k kVar = this;
        while (true) {
            k kVar2 = kVar;
            if (kVar2.f84c == null) {
                return kVar2;
            }
            kVar = kVar2.f84c;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo24a() {
        this.f89e = Integer.MAX_VALUE;
        this.f90f = Integer.MAX_VALUE;
        this.g = Integer.MIN_VALUE;
        this.f91h = Integer.MIN_VALUE;
    }

    public final void l() {
        if (!this.f94a) {
            return;
        }
        this.i = this.f89e;
        this.j = this.f90f;
        this.k = this.g;
        this.l = this.f91h;
        k kVar = this.f85d;
        while (true) {
            k kVar2 = kVar;
            if (kVar2 == null) {
                this.f94a = false;
                return;
            }
            kVar2.l();
            kVar2.c.a(kVar2.i, kVar2.j);
            if (d.g < this.i) {
                this.i = d.g;
            }
            if (d.h < this.j) {
                this.j = d.h;
            }
            if (d.g > this.k) {
                this.k = d.g;
            }
            if (d.h > this.l) {
                this.l = d.h;
            }
            kVar2.c.a(kVar2.i, kVar2.l);
            if (d.g < this.i) {
                this.i = d.g;
            }
            if (d.h < this.j) {
                this.j = d.h;
            }
            if (d.g > this.k) {
                this.k = d.g;
            }
            if (d.h > this.l) {
                this.l = d.h;
            }
            kVar2.c.a(kVar2.k, kVar2.l);
            if (d.g < this.i) {
                this.i = d.g;
            }
            if (d.h < this.j) {
                this.j = d.h;
            }
            if (d.g > this.k) {
                this.k = d.g;
            }
            if (d.h > this.l) {
                this.l = d.h;
            }
            kVar2.c.a(kVar2.k, kVar2.j);
            if (d.g < this.i) {
                this.i = d.g;
            }
            if (d.h < this.j) {
                this.j = d.h;
            }
            if (d.g > this.k) {
                this.k = d.g;
            }
            if (d.h > this.l) {
                this.l = d.h;
            }
            kVar = kVar2.f86e;
        }
    }

    public int a(byte[] bArr, int i) {
        this.f87a = m25a(bArr, i);
        int i2 = i + 2;
        this.f88b = m25a(bArr, i2);
        int i3 = i2 + 2;
        byte b = bArr[i3];
        int i4 = i3 + 1;
        if ((b & 7) == 7) {
            this.c.a = b(bArr, i4);
            int i5 = i4 + 4;
            this.c.b = b(bArr, i5);
            int i6 = i5 + 4;
            this.c.c = b(bArr, i6);
            int i7 = i6 + 4;
            this.c.d = b(bArr, i7);
            int i8 = i7 + 4;
            this.c.e = b(bArr, i8);
            int i9 = i8 + 4;
            this.c.f = b(bArr, i9);
            i4 = i9 + 4;
        } else {
            if ((b & 1) > 0) {
                this.c.c = m25a(bArr, i4) << 16;
                int i10 = i4 + 2;
                this.c.f = m25a(bArr, i10) << 16;
                i4 = i10 + 2;
            }
            if ((b & 2) > 0) {
                this.c.a(b(bArr, i4) / 65536.0f);
                i4 += 4;
            }
            if ((b & 4) > 0) {
                this.c.a = b(bArr, i4);
                int i11 = i4 + 4;
                this.c.e = b(bArr, i11);
                i4 = i11 + 4;
            }
        }
        this.m = b(bArr, i4);
        this.f92b = (byte) ((this.m & 31) - 16);
        this.b.a = this.c.a;
        this.b.b = this.c.b;
        this.b.c = this.c.c;
        this.b.d = this.c.d;
        this.b.e = this.c.e;
        this.b.f = this.c.f;
        return i4 + 4;
    }

    public static void a(k[] kVarArr) {
        for (k kVar : kVarArr) {
            if (kVar.f87a > -1) {
                k kVar2 = kVarArr[kVar.f87a];
                kVar.f84c = kVar2;
                if (kVar2.f85d == null) {
                    kVar2.f85d = kVar;
                }
            }
            if (kVar.f88b > -1) {
                k kVar3 = kVarArr[kVar.f88b];
                kVar.f = kVar3;
                kVar3.f86e = kVar;
            }
        }
        for (int i = 0; i < kVarArr.length; i++) {
            kVarArr[i].f93e = true;
            kVarArr[i].f94a = true;
            kVarArr[i].f95f = true;
            kVarArr[i].k();
            kVarArr[i].a(a);
            kVarArr[i].b.a(a);
            kVarArr[i].b.c(kVarArr[i].d);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static final short m25a(byte[] bArr, int i) {
        return (short) (((0 | bArr[i]) << 8) | (bArr[i + 1] & 255));
    }

    public static final int b(byte[] bArr, int i) {
        return (int) (((((((0 | ((long) bArr[i])) << 8) | ((long) (bArr[i + 1] & 255))) << 8) | ((long) (bArr[i + 2] & 255))) << 8) | ((long) (bArr[i + 3] & 255)));
    }

    public static int a(int[] iArr, int i, int i2, byte[] bArr, int i3, int i4) {
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 1 << (i4 - 1);
        int i9 = (1 << i4) - 1;
        while (i7 < i) {
            int i10 = i3;
            i3++;
            int i11 = i5 | (bArr[i10] << i6);
            i6 += 8;
            int i12 = i11 & ((1 << i6) - 1);
            while (true) {
                i5 = i12;
                if (i6 >= i4) {
                    int i13 = i5 & i9;
                    int i14 = i13;
                    if ((i13 & i8) > 0) {
                        i14 |= i9 ^ (-1);
                    }
                    if (i7 < i) {
                        int i15 = i7;
                        i7++;
                        iArr[i15] = (i14 + i2) << 16;
                    }
                    i6 -= i4;
                    i12 = i5 >>> i4;
                }
            }
        }
        return i3;
    }

    public static int a(short[] sArr, int i, int i2, int i3, byte[] bArr, int i4, int i5) {
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 1 << (i5 - 1);
        int i10 = (1 << i5) - 1;
        while (i8 < i) {
            int i11 = i4;
            i4++;
            int i12 = i6 | (bArr[i11] << i7);
            i7 += 8;
            int i13 = i12 & ((1 << i7) - 1);
            while (true) {
                i6 = i13;
                if (i7 >= i5) {
                    int i14 = i6 & i10;
                    int i15 = i14;
                    if ((i14 & i9) > 0) {
                        i15 |= i10 ^ (-1);
                    }
                    if (i8 < i) {
                        int i16 = i8;
                        i8++;
                        sArr[i16] = (short) (i15 + i2);
                    }
                    i7 -= i5;
                    i13 = i6 >>> i5;
                }
            }
        }
        return i4;
    }

    public static final boolean a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        long j = i7 - i5;
        long j2 = i8 - i6;
        long j3 = i3 - i;
        long j4 = i4 - i2;
        long j5 = ((i + i3) - i5) - i7;
        long j6 = ((i2 + i4) - i6) - i8;
        long j7 = j3 > 0 ? j3 : -j3;
        if ((j5 > 0 ? j5 : -j5) > j + j7) {
            return false;
        }
        long j8 = j4 > 0 ? j4 : -j4;
        if ((j6 > 0 ? j6 : -j6) > j2 + j8) {
            return false;
        }
        long j9 = (j5 * j4) - (j6 * j3);
        return ((j9 > 0L ? 1 : (j9 == 0L ? 0 : -1)) > 0 ? j9 : -j9) <= (j * j8) + (j2 * j7);
    }

    public static final boolean b(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        return i3 >= i5 && i <= i7 && i4 >= i6 && i2 <= i8;
    }

    public static boolean a(int i, int i2, int i3, int i4, int i5, int i6) {
        return i >= i3 && i <= i5 && i2 >= i4 && i2 <= i6;
    }

    public static void m() {
        n = 0;
        o = 0;
        b(true);
    }

    public static void b(boolean z) {
        int i = p.f241a;
        int i2 = 0;
        int i3 = 0;
        f106a.a(a);
        if (i != 0) {
            i2 = (a.c - f106a.b.c) / i;
            i3 = (a.f - f106a.b.f) / i;
        }
        int i4 = i2 << 7;
        int i5 = (-i3) << 7;
        int i6 = a.c;
        int i7 = a.f;
        int i8 = ((-p.f248c) / 5) << 16;
        f103g.c(d.f41a);
        d.f41a.b(0, i8);
        int i9 = d.g;
        int i10 = d.h;
        d.f41a.b(i4, i5);
        int i11 = i6 + i9 + i4 + d.g;
        int i12 = i7 + i10 + i5 + d.h;
        if (z) {
            f101f.c = i11;
            f101f.f = i12;
            return;
        }
        int i13 = i11 - f101f.c;
        int i14 = i12 - f101f.f;
        if (Math.abs(i13) < 327680) {
            i13 = 0;
        }
        if (Math.abs(i14) < 327680) {
            i14 = 0;
        }
        f100a += i;
        while (f100a >= 15) {
            f101f.c += n * 15;
            f101f.f += o * 15;
            n += ((15 * p) * (i13 >> 6)) >> 14;
            o += ((15 * p) * (i14 >> 6)) >> 14;
            n -= ((15 * q) * n) >> 14;
            o -= ((15 * q) * o) >> 14;
            f100a -= 15;
        }
    }

    public static void a(k kVar, Graphics graphics, DirectGraphics directGraphics) {
        f101f.c(f102i);
        d.a(f103g, f102i, f104j);
        f104j.c >>= 16;
        f104j.c <<= 16;
        f104j.f >>= 16;
        f104j.f <<= 16;
        f104j.c(f105k);
        f105k.a(0, 0);
        int i = d.g;
        int i2 = d.h;
        f105k.a(p.f247b << 16, p.f248c << 16);
        int i3 = d.g;
        int i4 = d.h;
        if (i > i3) {
            i3 = i;
            i = d.g;
        }
        if (i2 > i4) {
            i4 = i2;
            i2 = d.h;
        }
        f107b = 0;
        k kVarM19a = kVar;
        while (true) {
            k kVar2 = kVarM19a;
            if (kVar2 == null) {
                break;
            }
            kVar2.a(a);
            a.a(kVar2.i, kVar2.j);
            int i5 = d.g;
            int i6 = d.h;
            int i7 = d.g;
            int i8 = d.h;
            a.a(kVar2.i, kVar2.l);
            if (d.g < i5) {
                i5 = d.g;
            }
            if (d.h < i6) {
                i6 = d.h;
            }
            if (d.g > i7) {
                i7 = d.g;
            }
            if (d.h > i8) {
                i8 = d.h;
            }
            a.a(kVar2.k, kVar2.l);
            if (d.g < i5) {
                i5 = d.g;
            }
            if (d.h < i6) {
                i6 = d.h;
            }
            if (d.g > i7) {
                i7 = d.g;
            }
            if (d.h > i8) {
                i8 = d.h;
            }
            a.a(kVar2.k, kVar2.j);
            if (d.g < i5) {
                i5 = d.g;
            }
            if (d.h < i6) {
                i6 = d.h;
            }
            if (d.g > i7) {
                i7 = d.g;
            }
            if (d.h > i8) {
                i8 = d.h;
            }
            if (!(kVar2.f98c == 11) && !b(i5, i6, i7, i8, i, i2, i3, i4)) {
                kVarM19a = kVar2.m20b(kVar);
            } else if ((kVar2.m & 128) > 0) {
                kVarM19a = kVar2.m19a(kVar);
            } else {
                f108a[f107b] = kVar2;
                f107b++;
                kVarM19a = kVar2.m19a(kVar);
            }
        }
        k[] kVarArr = f108a;
        int i9 = f107b;
        if (kVarArr != null && i9 > 1) {
            if (i9 != 2) {
                a(kVarArr, 0, i9 - 1);
            } else if (kVarArr[0].f92b < kVarArr[1].f92b) {
                k kVar3 = kVarArr[0];
                kVarArr[0] = kVarArr[1];
                kVarArr[1] = kVar3;
            }
        }
        for (int i10 = 0; i10 < f107b; i10++) {
            f108a[i10].a(graphics, directGraphics, f104j);
        }
        f107b = 0;
        for (int i11 = 0; i11 < f108a.length; i11++) {
            f108a[i11] = null;
        }
    }

    private static final void a(k[] kVarArr, int i, int i2) {
        while (i < i2) {
            k[] kVarArr2 = kVarArr;
            int i3 = i;
            k kVar = kVarArr2[i2];
            int i4 = i3 - 1;
            for (int i5 = i3; i5 < i2; i5++) {
                if (kVar.f92b < kVarArr2[i5].f92b) {
                    i4++;
                    k kVar2 = kVarArr2[i4];
                    kVarArr2[i4] = kVarArr2[i5];
                    kVarArr2[i5] = kVar2;
                }
            }
            kVarArr2[i2] = kVarArr2[i4 + 1];
            kVarArr2[i4 + 1] = kVar;
            int i6 = i4 + 1;
            a(kVarArr, i, i6 - 1);
            i = i6 + 1;
            kVarArr = kVarArr;
        }
    }

    static {
        f103g.a = 43266;
        f103g.e = -43266;
        if (p.f247b < 200) {
            f103g.a = 22306;
            f103g.e = -22306;
        }
        f107b = 0;
        f108a = new k[60];
        f109b = new k();
    }
}

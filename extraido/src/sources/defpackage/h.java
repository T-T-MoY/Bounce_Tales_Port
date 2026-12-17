package defpackage;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: bounce_tales_es.jar:h.class */
public final class h {
    private Vector a = new Vector();
    private int b = -1;
    private int c = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f60a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int[] f61a = null;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int[] f62b = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private b f63a = null;
    private int d = -1;
    private int e = 0;
    private int f = 0;
    private int g = 1;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private int[] f64c = new int[3];

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String[] f65a = new String[3];

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private int[] f66d = new int[3];

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    private static final int[] f67e = new int[4];

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    private static final int[] f68f = {3, 12, 48, 64, 128, 256, 1536, 2048, 4096};

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    private static int[] f69g = {-1, 7304, -1, -1, 1, 1, 1, 1, 16777215, 0, 0, 6710886, 0, 0, 6710886, 11171584};
    private static final int[] h = {3, 12, 16, 32, 64, 128};
    private static int[] i = {-1, 8, 2, 2, 2, 0, 0, -1, -1, -1, 20, 12, 12, 2, 6, 1, 4456448, 6170113, 68, 10526880, 0, 10027008, 0};

    public final void a(f fVar) {
        int size = this.a.size();
        this.a.insertElementAt(fVar, size);
        fVar.a = this;
        if (this.b == -1 && a(size)) {
            m8a(size);
        }
    }

    public final void a() {
        this.a.removeAllElements();
        this.c = 0;
        this.b = -1;
    }

    private boolean a(int i2) {
        f fVar = (f) this.a.elementAt(i2);
        int iM10a = m10a(i2);
        return iM10a >= this.c && iM10a + fVar.b() <= this.c + e();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final int m7a() {
        return this.b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final void m8a(int i2) {
        if (i2 >= this.a.size()) {
            i2 = this.a.size() - 1;
        }
        if (i2 == this.b) {
            return;
        }
        if (i2 == -1 || ((f) this.a.elementAt(i2)).m3a()) {
            int i3 = this.b;
            this.b = i2;
            if (i3 != -1) {
                this.a.elementAt(i3);
            }
            if (i2 != -1) {
                this.a.elementAt(i2);
            }
            if (this.b != -1) {
                int iM10a = m10a(this.b);
                int iB = iM10a + ((f) this.a.elementAt(this.b)).b();
                int iE = e();
                if (iM10a < this.c) {
                    this.c = iM10a;
                } else if (iB > this.c + iE) {
                    this.c = iB - iE;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private f m9a() {
        f fVar = this.b != -1 ? (f) this.a.elementAt(this.b) : null;
        f fVar2 = fVar;
        if (fVar == null || !fVar2.f47a) {
            return null;
        }
        return fVar2;
    }

    public final void a(String str, int i2, int i3) {
        this.f63a = (str == null || str.length() <= 0) ? null : new b(str, Integer.MAX_VALUE, m15c(13), m15c(0) | 256, -1);
        this.d = -1;
        this.f = 0;
    }

    public final void a(int i2, String str, int i3, int i4, boolean z) {
        this.f64c[i2] = 1114112 | (((short) i4) & 65535);
        this.f65a[i2] = str;
        this.f66d[i2] = 0;
    }

    public final void a(int i2, String str, int i3) {
        if ((this.f64c[0] & 65536) == 65536) {
            this.f65a[0] = str;
            this.f66d[0] = 0;
        }
    }

    public final void b(int i2) {
        this.f64c[i2] = 0;
        this.f65a[i2] = null;
        this.f66d[i2] = 0;
    }

    public final void b() {
        for (int i2 = 0; i2 < 3; i2++) {
            boolean z = ((short) this.f64c[i2]) == -2;
            f fVarM9a = m9a();
            if ((this.f64c[i2] & 65536) == 0 || (this.f64c[i2] & 1048576) == 0 || (z && fVarM9a == null)) {
                p.a(i2 + 0, (String) null, 0);
            } else {
                p.a(i2 + 0, this.f65a[i2], this.f66d[i2]);
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private int m10a(int i2) {
        int iB = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            iB += ((f) this.a.elementAt(i3)).b() + m15c(19);
        }
        return iB;
    }

    private static int a(f fVar, int i2) {
        int iA = fVar.a(6);
        if (iA == 512) {
            return i2 - fVar.a();
        }
        if (iA == 1024) {
            return (i2 - fVar.a()) >> 1;
        }
        return 0;
    }

    private int c() {
        int iM15c = m15c(11);
        if (iM15c > 0) {
            return iM15c;
        }
        return p.e() - (p.m49a() ? p.d() : 0);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public final int m11b() {
        return (c() - m15c(15)) - m15c(16);
    }

    private int d() {
        if (this.a.size() > 0) {
            return m10a(this.a.size() - 1) + ((f) this.a.lastElement()).b();
        }
        return 0;
    }

    private int e() {
        int iM12b = m12b(5);
        return d() > iM12b ? (iM12b - m12b(6)) - m12b(7) : iM12b;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    private int m12b(int i2) {
        switch (i2) {
            case 1:
                int iC = p.f248c - (p.m50b() ? p.c() : 0);
                if (m15c(3) == 32) {
                    return Math.min(m12b(2) + d() + m15c(17) + m15c(18), iC);
                }
                int iM15c = m15c(12);
                return iM15c > 0 ? iM15c : iC;
            case 2:
                return Math.max(this.f63a != null ? this.f63a.c : 0, this.d != -1 ? p.m64a(this.d, 1) : 0) + m15c(6) + m15c(7);
            case 3:
            default:
                return 0;
            case 4:
                return m12b(1) - m12b(2);
            case 5:
                return (m12b(4) - m15c(17)) - m15c(18);
            case 6:
                return 1 + p.m64a(151, 1);
            case 7:
                return 1 + p.m64a(150, 1);
        }
    }

    public final void c(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        char c;
        f fVarM9a = m9a();
        switch (i2) {
            case 1:
                if (this.a.size() != 0) {
                    if (this.b != -1) {
                        int i7 = this.b - 1;
                        while (true) {
                            if (i7 < 0) {
                                i6 = -1;
                            } else if (((f) this.a.elementAt(i7)).m3a()) {
                                i6 = i7;
                            } else {
                                i7--;
                            }
                        }
                        i5 = i6;
                        if (i6 != -1 && m10a(i5) + ((f) this.a.elementAt(i5)).b() < this.c - m15c(14)) {
                            i5 = -1;
                        }
                    } else {
                        i5 = -1;
                        for (int i8 = 0; i8 < this.a.size(); i8++) {
                            f fVar = (f) this.a.elementAt(i8);
                            int iM10a = m10a(i8);
                            int iB = iM10a + fVar.b();
                            if (iM10a < this.c) {
                                if (fVar.m3a() && iB > this.c - m15c(14)) {
                                    i5 = i8;
                                }
                            }
                        }
                    }
                    if (i5 != -1) {
                        m8a(i5);
                        return;
                    }
                    if (m15c(5) != 128 || this.c > 0) {
                        this.c -= m15c(14);
                        if (this.c < 0) {
                            this.c = 0;
                        }
                        if (this.b == -1 || a(this.b)) {
                            return;
                        }
                        m8a(-1);
                        return;
                    }
                    int iD = d();
                    this.c = iD - e();
                    if (iD < m12b(5)) {
                        this.c = 0;
                    }
                    for (int size = this.a.size() - 1; size > 0; size--) {
                        if (!a(size)) {
                            m8a(-1);
                            return;
                        } else {
                            if (((f) this.a.elementAt(size)).m3a()) {
                                m8a(size);
                                return;
                            }
                        }
                    }
                    return;
                }
                return;
            case 2:
                if (this.a.size() != 0) {
                    int iD2 = d();
                    int iE = e();
                    if (this.b != -1) {
                        int i9 = this.b + 1;
                        while (true) {
                            if (i9 >= this.a.size()) {
                                i4 = -1;
                            } else if (((f) this.a.elementAt(i9)).m3a()) {
                                i4 = i9;
                            } else {
                                i9++;
                            }
                        }
                        i3 = i4;
                        if (i4 != -1 && m10a(i3) > this.c + iE + m15c(14)) {
                            i3 = -1;
                        }
                    } else {
                        i3 = -1;
                        for (int size2 = this.a.size() - 1; size2 >= 0; size2--) {
                            f fVar2 = (f) this.a.elementAt(size2);
                            int iM10a2 = m10a(size2) + fVar2.b();
                            if (iM10a2 >= this.c + iE) {
                                if (fVar2.m3a() && iM10a2 <= this.c + iE + m15c(14)) {
                                    i3 = size2;
                                }
                            }
                        }
                    }
                    if (i3 != -1) {
                        m8a(i3);
                        return;
                    }
                    if (m15c(5) != 128 || this.c < iD2 - iE) {
                        this.c += m15c(14);
                        if (iD2 <= iE) {
                            this.c = 0;
                        } else if (this.c > iD2 - iE) {
                            this.c = iD2 - iE;
                        }
                        if (this.b == -1 || a(this.b)) {
                            return;
                        }
                        m8a(-1);
                        return;
                    }
                    this.c = 0;
                    for (int i10 = 0; i10 < this.a.size() - 1; i10++) {
                        f fVar3 = (f) this.a.elementAt(i10);
                        if (!a(i10)) {
                            m8a(-1);
                            return;
                        } else {
                            if (fVar3.m3a()) {
                                m8a(i10);
                                return;
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                c = 1;
                break;
            case 6:
            case 24:
                c = 2;
                break;
            case 7:
                c = 0;
                break;
            default:
                return;
        }
        if ((this.f64c[c] & 65536) != 0) {
            short s = (short) this.f64c[c];
            if (s != -2) {
                p.f232a.m40d((int) s);
            } else if (fVarM9a != null) {
                p.f232a.m40d(fVarM9a.f48a);
            }
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public final void m13c() {
        if (this.f63a != null) {
            int iM64a = this.d != -1 ? p.m64a(this.d, 0) : 0;
            int iC = c() - (m15c(8) << 1);
            int i2 = m15c(1) != 8 ? iC - iM64a : iC;
            if (i2 < this.f63a.b) {
                if (this.e >= 3000) {
                    if (this.g > 0) {
                        this.f = ((this.e - 3000) * 20) / 1000;
                        if (this.f > this.f63a.b - i2) {
                            this.f = this.f63a.b - i2;
                            this.e = 0;
                            this.g = -1;
                        }
                    } else {
                        this.f = (this.f63a.b - i2) - (((this.e - 3000) * 20) / 1000);
                        if (this.f <= 0) {
                            this.f = 0;
                            this.e = 0;
                            this.g = 1;
                        }
                    }
                }
                this.e += p.f241a;
            }
        }
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public final void m14d() {
        int iM15c;
        int iM15c2;
        int i2;
        Graphics graphicsM53a = p.m53a();
        int iM12b = m12b(2);
        if (m15c(4) == 64) {
            iM15c = ((p.f247b - c()) >> 1) + (p.m47b() == 3 ? p.d() : 0);
        } else {
            iM15c = m15c(9) + (p.m47b() == 3 ? p.d() : 0);
        }
        int i3 = iM15c;
        if (m15c(4) == 64) {
            iM15c2 = ((p.f248c - (p.m50b() ? p.c() : 0)) - m12b(1)) >> 1;
        } else {
            iM15c2 = m15c(10) + (p.m47b() == 1 ? p.c() : 0);
        }
        int i4 = iM15c2;
        int iC = c();
        int iM12b2 = m12b(1);
        if (n.a(this, 1, i3, i4, iC, iM12b2)) {
            graphicsM53a.setColor(m15c(22));
            graphicsM53a.fillRect(i3, i4, iC, iM12b2);
            graphicsM53a.setColor(m15c(23));
            graphicsM53a.drawRect(i3, i4, iC - 1, iM12b2 - 1);
        }
        if (iM12b > 0) {
            graphicsM53a.setClip(i3, i4, iC, iM12b);
            if (n.a(this, 2, i3, i4, iC, iM12b)) {
                graphicsM53a.setColor(m15c(20));
                graphicsM53a.fillRect(i3, i4, iC, iM12b);
            }
            graphicsM53a.setClip(i3, i4, iC, iM12b);
            if (n.a(this, 3, i3, i4, iC, iM12b)) {
                graphicsM53a.setClip(i3, i4, iC, iM12b);
                int iM15c3 = m15c(8);
                int iM64a = this.d != -1 ? p.m64a(this.d, 0) : 0;
                int i5 = this.f63a != null ? this.f63a.b : 0;
                int i6 = iC - (iM15c3 << 1);
                int i7 = m15c(1) != 8 ? i6 - iM64a : i6;
                if (this.d != -1) {
                    int i8 = iM15c3;
                    switch (m15c(1)) {
                        case 4:
                            i8 = iM15c3 + (i6 - iM64a);
                            break;
                        case 8:
                            i8 = iM15c3 + ((i6 - iM64a) >> 1);
                            break;
                    }
                    p.a(i3 + i8, i4 + m15c(6), this.d, 20);
                }
                if (this.f63a != null) {
                    int iMax = iM15c3;
                    switch (m15c(1)) {
                        case 0:
                            iMax = iM15c3 + iM64a;
                            break;
                        case 4:
                            iMax = iM15c3 + Math.max(i7 - i5, 0);
                            break;
                        case 8:
                            iMax = iM15c3 + (Math.max(i6 - i5, 0) >> 1);
                            break;
                    }
                    int iD = 0;
                    if (iC < p.f247b) {
                        iD = ((p.f247b - iC) - (p.m49a() ? p.d() : 0)) >> 1;
                    }
                    graphicsM53a.setClip((iMax - 1) + iD, i4 - 1, i7 + 2, iM12b + 2);
                    this.f63a.a((i3 + iMax) - this.f, i4 + m15c(6), m15c(24), m15c(25));
                }
            }
        }
        if (m15c(2) == 16) {
            int iC2 = p.c();
            int iD2 = p.d();
            graphicsM53a.setClip(0, 0, p.f247b, p.f248c);
            graphicsM53a.setColor(m15c(21));
            switch (p.m47b()) {
                case 1:
                    graphicsM53a.fillRect(0, 0, p.f247b, iC2);
                    break;
                case 2:
                    graphicsM53a.fillRect(0, p.f248c - iC2, p.f247b, iC2);
                    break;
                case 3:
                    graphicsM53a.fillRect(0, 0, iD2, p.f248c);
                    break;
                case 4:
                    graphicsM53a.fillRect(p.f247b - iD2, 0, p.f247b, p.f248c);
                    break;
            }
        }
        graphicsM53a.setClip(i3, i4 + iM12b, iC, iM12b2 - iM12b);
        n.a(this, 4, i3, i4 + iM12b, iC, iM12b2 - iM12b);
        int iM15c4 = i3 + m15c(15);
        int iM15c5 = i4 + iM12b + m15c(17);
        int iM11b = m11b();
        int iE = e();
        int iD3 = d();
        int iM12b3 = m12b(5);
        graphicsM53a.setClip(iM15c4, iM15c5, iM11b, iM12b3);
        n.a(this, 5, iM15c4, iM15c5, iM11b, iM12b3);
        graphicsM53a.setClip(iM15c4, iM15c5, iM11b, iM12b3);
        if (this.c > 0) {
            graphicsM53a.setClip(iM15c4, iM15c5, iM11b, m12b(6));
            if (n.a(this, 6, iM15c4, iM15c5, iM11b, m12b(6))) {
                p.a(iM15c4 + p.m64a(151, 2) + ((iM11b - p.m64a(151, 0)) >> 1), iM15c5 + p.m64a(151, 3), 151);
            }
        }
        if (iE < iD3) {
            iM15c5 += m12b(6);
        }
        if (this.c < iD3 - iE) {
            graphicsM53a.setClip(iM15c4, iM15c5 + iE, iM11b, m12b(7));
            if (n.a(this, 7, iM15c4, iM15c5 + iE, iM11b, m12b(7))) {
                p.a(iM15c4 + p.m64a(150, 2) + ((iM11b - p.m64a(150, 0)) >> 1), iM15c5 + iE + 1 + p.m64a(150, 3), 150);
            }
        }
        int i9 = this.b;
        if (i9 != -1 && ((f) this.a.elementAt(i9)).a(7) == 2048) {
            f fVar = (f) this.a.elementAt(i9);
            int iA = iM15c4 + a(fVar, iM11b);
            int iM10a = (iM15c5 + m10a(i9)) - this.c;
            int iA2 = fVar.a();
            int iB = fVar.b();
            graphicsM53a.setClip(iA, iM10a, iA2, iB);
            if (n.a(this, 9, iA, iM10a, iA2, iB)) {
                graphicsM53a.setColor(fVar.a(21));
                graphicsM53a.fillRect(iA, iM10a, iA2, iB);
                graphicsM53a.setColor(fVar.a(22));
                graphicsM53a.drawRect(iA, iM10a, iA2 - 1, iB - 1);
            }
        }
        int i10 = 0;
        while (i10 < this.a.size()) {
            f fVar2 = (f) this.a.elementAt(i10);
            int iM10a2 = m10a(i10);
            if (iM10a2 > this.c + iE) {
                if (i9 == -1 && ((f) this.a.elementAt(i9)).a(7) == 2048) {
                    f fVar3 = (f) this.a.elementAt(i9);
                    int iA3 = iM15c4 + a(fVar3, iM11b);
                    int iM10a3 = (iM15c5 + m10a(i9)) - this.c;
                    int iA4 = fVar3.a();
                    int iB2 = fVar3.b();
                    graphicsM53a.setClip(iA3, iM10a3, iA4, iB2);
                    n.a(this, 10, iA3, iM10a3, iA4, iB2);
                    return;
                }
            }
            int iB3 = fVar2.b();
            if (iM10a2 + iB3 >= this.c) {
                int iA5 = iM15c4 + a(fVar2, iM11b);
                int i11 = (iM15c5 + iM10a2) - this.c;
                int iA6 = fVar2.a();
                graphicsM53a.setClip(iM15c4, iM15c5, iM11b, iE);
                p.a(iA5, i11, iA6, iB3, f67e);
                if (n.a(this, 8, iA5, i11, iA6, iB3)) {
                    boolean z = i10 == this.b;
                    b bVar = fVar2.f49a;
                    if (bVar != null) {
                        int iA7 = iA5 + fVar2.a(13);
                        int iA8 = i11 + fVar2.a(11);
                        if (fVar2.f47a) {
                            i2 = z ? 18 : 15;
                        } else {
                            i2 = z ? 20 : 19;
                        }
                        bVar.a(iA7, iA8, fVar2.a(i2), fVar2.a(16));
                    }
                }
            }
            i10++;
        }
        if (i9 == -1) {
        }
    }

    public final void d(int i2) {
        byte[] bArr = (byte[]) p.m55a(i2);
        if (bArr == null) {
            return;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
            this.f61a = a(dataInputStream, f68f, 15, 22);
            this.f62b = a(dataInputStream, h, 20, 26);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    private int m15c(int i2) {
        return a(i2, this.f62b, 2);
    }

    public final void a(int i2, int i3) {
        this.f61a = a(i2, i3, this.f61a, 1);
    }

    public final void b(int i2, int i3) {
        this.f62b = a(i2, i3, this.f62b, 2);
    }

    private static int[] a(DataInputStream dataInputStream, int[] iArr, int i2, int i3) throws IOException {
        int i4 = dataInputStream.readInt();
        int length = iArr.length;
        if (i4 == 0) {
            return null;
        }
        int i5 = 0;
        for (int i6 = length; (i4 >>> (i6 - 1)) != 0; i6++) {
            i5 = i6 - length;
        }
        int[] iArr2 = new int[i5 + 2];
        iArr2[0] = i4;
        iArr2[1] = 0;
        if ((i4 & ((-1) >>> (32 - length))) != 0) {
            iArr2[1] = dataInputStream.readInt();
        }
        for (int i7 = 0; i7 < i5; i7++) {
            if ((iArr2[0] & (1 << (i7 + length))) != 0) {
                iArr2[i7 + 2] = dataInputStream.readShort();
            }
        }
        for (int i8 = (i2 + 2) - length; i8 <= (i3 + 2) - length && i8 < iArr2.length; i8++) {
            iArr2[i8] = 0 | ((iArr2[i8] & 31744) << 9) | ((iArr2[i8] & 992) << 6) | ((iArr2[i8] & 31) << 3);
        }
        return iArr2;
    }

    public static int a(int i2, int[] iArr, int i3) {
        int[] iArr2;
        int[] iArr3;
        if (i3 == 1) {
            iArr2 = f69g;
            iArr3 = f68f;
        } else {
            iArr2 = i;
            iArr3 = h;
        }
        int length = iArr3.length;
        if (!a(i2, iArr)) {
            iArr = iArr2;
        }
        return i2 < length ? iArr[1] & iArr3[i2] : iArr[(i2 + 2) - length];
    }

    public static boolean a(int i2, int[] iArr) {
        return (iArr == null || (iArr[0] & (1 << i2)) == 0) ? false : true;
    }

    public static int[] a(int i2, int i3, int[] iArr, int i4) {
        int i5;
        int[] iArr2;
        if (i4 == 1) {
            i5 = 16;
            iArr2 = f68f;
        } else {
            i5 = 23;
            iArr2 = h;
        }
        if (iArr == null) {
            iArr = new int[i5];
        } else if (iArr.length < i5) {
            int[] iArr3 = new int[i5];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            iArr = iArr3;
        }
        int[] iArr4 = iArr;
        iArr4[0] = iArr4[0] | (1 << i2);
        if (i2 < iArr2.length) {
            int[] iArr5 = iArr;
            iArr5[1] = iArr5[1] & (iArr2[i2] ^ (-1));
            int[] iArr6 = iArr;
            iArr6[1] = iArr6[1] | (i3 & iArr2[i2]);
        } else {
            iArr[(i2 + 2) - iArr2.length] = i3;
        }
        return iArr;
    }
}

package defpackage;

import com.nokia.mid.ui.DirectGraphics;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: bounce_tales_es.jar:l.class */
public final class l extends k {
    private short a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte f110a;
    private int r;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f111a;
    private int s;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    int f112a;
    int b;
    int c;
    int d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static int[] f113a;
    private static int t;
    private static int u;

    public l() {
        this.f98c = (byte) 7;
    }

    @Override // defpackage.k
    public final int a(byte[] bArr, int i) {
        int iA = super.a(bArr, i);
        int i2 = iA + 1;
        int i3 = i2 + 1;
        this.a = (short) ((bArr[iA] << 8) | (bArr[i2] & 255));
        int i4 = i3 + 1;
        this.f110a = bArr[i3];
        this.r = 0;
        this.f111a = false;
        this.s = 0;
        if (this.c.a >= 0) {
            this.f111a = true;
        }
        return i4;
    }

    @Override // defpackage.k
    /* JADX INFO: renamed from: a */
    public final void mo24a() {
        this.f89e = -7864320;
        this.g = 7864320;
        this.f90f = -7864320;
        this.f91h = 7864320;
        this.f112a = -2621440;
        this.b = 2621440;
        this.c = -2621440;
        this.d = 2621440;
    }

    public final void b() {
        if (this.r == 0 && g.a[1] == 0) {
            g.a[1] = 1;
            n.f202a = this;
            c cVar = (c) mo24a().m22a(this.a);
            a(k.a);
            cVar.a(k.a.c, k.a.f + 2293760);
            cVar.f17a = false;
            cVar.f18b = false;
        }
    }

    public final void c() {
        if (this.s == 0) {
            d.f41a.a(3.0f * p.f241a * 0.001f);
            d.f41a.c = 0;
            d.f41a.f = 0;
            this.c.b(d.f41a);
            if (this.f111a && this.c.a < 0) {
                this.c.a = 0;
                this.c.d = 65536;
                this.c.b = -65536;
                this.c.e = 0;
            }
            if (!this.f111a && this.c.a > 0) {
                this.c.a = 0;
                this.c.d = 65536;
                this.c.b = 65536;
                this.c.e = 0;
            }
            h();
        }
    }

    public final void e() {
        if (this.s == 0) {
            d.f41a.a((-3.0f) * p.f241a * 0.001f);
            d.f41a.c = 0;
            d.f41a.f = 0;
            this.c.b(d.f41a);
            if (this.f111a && this.c.b > 0) {
                this.c.a = 65536;
                this.c.d = 0;
                this.c.b = 0;
                this.c.e = 65536;
            }
            if (!this.f111a && this.c.b < 0) {
                this.c.a = -65536;
                this.c.d = 0;
                this.c.b = 0;
                this.c.e = 65536;
            }
            h();
        }
    }

    public final void f() {
        if (this.s == 0) {
            this.s = t;
        }
    }

    @Override // defpackage.k
    public final void d() {
        super.d();
        this.r -= p.f241a;
        if (this.r < 0) {
            this.r = 0;
        }
        if (this.s > 0) {
            this.s -= p.f241a;
            if (this.s <= u && g.a[1] == 1) {
                c cVar = (c) mo24a().m22a(this.a);
                cVar.f25h = 0.0f;
                cVar.f26i = 0.0f;
                cVar.f10a = (this.f110a * this.c.a) >> 12;
                cVar.f11b = (this.f110a * this.c.d) >> 12;
                cVar.f37d = false;
                cVar.f19c = true;
                cVar.f17a = true;
                cVar.f18b = true;
                cVar.j = 0.0f;
                cVar.k = 0.0f;
                g.a[1] = 0;
                this.r = 500;
                a(k.a);
                k.a.a(7864320, 0);
                int i = d.g;
                int i2 = d.h;
                cVar.c.c = i;
                cVar.c.f = i2;
                n.f159e.a(10, i, i2, 800, 200, this.c.a, this.c.d, 30, 800, 200);
            }
            if (this.s <= 0) {
                this.s = 0;
                for (int i3 = 0; i3 < 3; i3++) {
                    q qVar = (q) n.f198a[i3 + 9];
                    q qVar2 = (q) n.f198a[i3];
                    for (int i4 = 0; i4 < qVar.c.length; i4++) {
                        qVar.c[i4] = qVar2.c[i4];
                        qVar.d[i4] = qVar2.d[i4];
                    }
                }
            }
        }
    }

    @Override // defpackage.k
    public final void a(Graphics graphics, DirectGraphics directGraphics, d dVar) {
        if (this.s > 0) {
            int i = t - this.s;
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < 3 && i >= i2 + f113a[i4]; i4++) {
                i2 += f113a[i4];
                i3++;
            }
            int i5 = i3;
            float f = (i - i2) / f113a[i5];
            float f2 = 1.0f - f;
            for (int i6 = 0; i6 < 3; i6++) {
                q qVar = (q) n.f198a[(i5 * 3) + i6];
                q qVar2 = (q) n.f198a[i6 + 9];
                q qVar3 = i5 == 2 ? (q) n.f198a[i6] : (q) n.f198a[((i5 + 1) * 3) + i6];
                for (int i7 = 0; i7 < qVar2.c.length; i7++) {
                    qVar2.c[i7] = (int) ((qVar.c[i7] * f2) + (qVar3.c[i7] * f));
                    qVar2.d[i7] = (int) ((qVar.d[i7] * f2) + (qVar3.d[i7] * f));
                }
            }
        }
        a(k.a);
        d.a(dVar, k.a, d.f41a);
        int i8 = d.f41a.c >> 16;
        int i9 = d.f41a.f >> 16;
        for (int i10 = 0; i10 < 3; i10++) {
            k kVar = n.f198a[i10 + 9];
            kVar.c.c = this.c.c;
            kVar.c.f = this.c.f;
            kVar.c.a = this.c.a;
            kVar.c.d = this.c.d;
            kVar.c.b = this.c.b;
            kVar.c.e = this.c.e;
            kVar.h();
            kVar.a(graphics, directGraphics, dVar);
        }
        p.a(i8, i9, 48);
    }

    static {
        int[] iArr = {500, 100, 300};
        f113a = iArr;
        t = iArr[0] + f113a[1] + f113a[2];
        u = f113a[2];
    }
}

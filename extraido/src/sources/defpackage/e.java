package defpackage;

import com.nokia.mid.ui.DirectGraphics;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: bounce_tales_es.jar:e.class */
public final class e extends k {
    short a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    c f42a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    int f43a;
    private int c;
    int b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    float f44a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    byte f45a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    boolean f46a;

    public e() {
        this.f98c = (byte) 8;
    }

    @Override // defpackage.k
    public final int a(byte[] bArr, int i) {
        int iA = super.a(bArr, i);
        int i2 = iA + 1;
        int i3 = i2 + 1;
        this.a = (short) ((bArr[iA] << 8) | (bArr[i2] & 255));
        int i4 = i3 + 1;
        this.f45a = bArr[i3];
        this.f43a = 0;
        this.b = 0;
        this.c = 0;
        int iM39b = n.m39b(n.f196f);
        if (iM39b == 0) {
            this.a = (short) 497;
        }
        if (iM39b == 1) {
            this.a = (short) 509;
        }
        if (iM39b == 2) {
            this.a = (short) 490;
        }
        return i4;
    }

    @Override // defpackage.k
    /* JADX INFO: renamed from: a */
    public final void mo24a() {
        this.f89e = -4587520;
        this.g = 4587520;
        this.f90f = 0;
        this.f91h = 6225920;
    }

    @Override // defpackage.k
    public final void d() {
        super.d();
        if (this.f43a < this.b) {
            this.f43a += p.f241a;
            if (this.f43a >= this.b - (this.b / p.m66b((int) this.a))) {
                if (!this.f46a) {
                    this.f46a = true;
                    this.f42a.f17a = true;
                    this.f42a.f11b = this.f44a;
                    this.f42a.j = 0.0f;
                    this.f42a.k = 0.0f;
                    this.f42a.f19c = true;
                    if (this.f42a.equals(n.f201a)) {
                        g.a[1] = 0;
                    }
                }
                this.c = (this.f43a * p.m66b((int) this.a)) / this.b;
            } else {
                this.c = (this.f43a * p.m66b((int) this.a)) / this.b;
                b();
            }
            if (this.f43a >= this.b) {
                this.f43a = 0;
                this.b = 0;
                this.c = 0;
            }
        }
    }

    public final void b() {
        a(k.a);
        this.f42a.c.f = k.a.f - (((65536 * ((short) p.m65b(p.c((int) this.a, this.c), 0))) / k.f103g.a) << 16);
    }

    @Override // defpackage.k
    public final void a(Graphics graphics, DirectGraphics directGraphics, d dVar) {
        a(k.a);
        d.a(dVar, k.a, d.f41a);
        p.b(d.f41a.c >> 16, d.f41a.f >> 16, this.a, this.c);
    }
}

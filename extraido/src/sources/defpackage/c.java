package defpackage;

import com.nokia.mid.ui.DirectGraphics;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: bounce_tales_es.jar:c.class */
public final class c extends k {
    private static int s;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static int f6b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static int f7c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static short[] f9a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public float f10a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public float f11b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public float f12c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public float f13d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public float f14e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public float f15f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public float f16g;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    private int[] f20d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    private int[] f21e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    private int[] f22f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    private int[] f23g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    private int[] f24h;
    private int[] i;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public float f25h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public float f26i;
    public float j;
    public float k;
    private float n;
    private int t;
    private static int[] p;

    /* JADX INFO: renamed from: p, reason: collision with other field name */
    private float f35p;
    private float q;

    /* JADX INFO: renamed from: r, reason: collision with other field name */
    private float f36r;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    private boolean f38h;
    private static int x;
    private static int y;
    private static int z;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    private static boolean f39i;

    /* JADX INFO: renamed from: s, reason: collision with other field name */
    private static float f40s;
    private static float l = 0.0f;
    private static float m = -400.0f;
    private static float[] b = {0.6f, 0.3f, 0.6f};
    private static float[] c = {0.1f, 0.1f, 0.1f};
    private static float[] d = {(float) Math.cos(0.9599310755729675d), (float) Math.cos(0.9599310755729675d), (float) Math.cos(0.9599310755729675d)};

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static final int[] f3a = {20, 20, 20};

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static final float[] f4a = {1.0f, 1.4f, 0.5f};
    private static float[] e = {500.0f, 350.0f, 312.5f};
    private static float[] f = {280.0f, 350.0f, 150.0f};
    private static float[] g = {1.5f, 2.5f, 1.2f};
    private static float[] h = {288.0f, 255.0f, 162.5f};

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static int[] f5b = new int[3];

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private static int[] f8c = {458, 460, 454, 452, 456};
    public int a = 0;
    private int r = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f17a = true;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f18b = true;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public boolean f19c = false;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    private final int[] f27j = new int[16];

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    private final int[] f28k = new int[16];

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    private final int[] f29l = new int[16];

    /* JADX INFO: renamed from: m, reason: collision with other field name */
    private final int[] f30m = new int[16];

    /* JADX INFO: renamed from: n, reason: collision with other field name */
    private final int[] f31n = new int[16];
    private final int[] o = new int[16];

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final boolean[] f32a = new boolean[16];

    /* JADX INFO: renamed from: o, reason: collision with other field name */
    private float f33o = 0.5f;
    private int u = 15539236;
    private int v = 16777215;
    private int w = 11473152;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public int f34d = 0;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public boolean f37d = false;

    public c(boolean z2) {
        this.f38h = false;
        this.f98c = (byte) 4;
        this.f38h = z2;
        if (z2) {
            this.f20d = new int[4];
            this.f21e = new int[4];
            this.f22f = new int[4];
            this.f23g = new int[4];
            this.f24h = new int[4];
            this.i = new int[4];
            n();
        }
    }

    private void n() {
        for (int i = 0; i < 4; i++) {
            this.f20d[i] = 0;
            this.f21e[i] = 0;
            this.f22f[i] = 0;
            this.f23g[i] = 0;
        }
    }

    public final void b() {
        float f2 = 0.0f;
        if (n.f207d && this.f34d == 0) {
            f2 = 50.0f;
        }
        if (this.f37d) {
            if (this.f10a > (-f[this.f34d]) - f2) {
                this.f13d -= e[this.f34d] + f2;
            }
        } else if (this.f10a > (-f[this.f34d]) - f2) {
            this.f13d -= (e[this.f34d] + f2) / g[this.f34d];
        }
    }

    public final void c() {
        float f2 = 0.0f;
        if (n.f207d && this.f34d == 0) {
            f2 = 50.0f;
        }
        if (this.f37d) {
            if (this.f10a < f[this.f34d] + f2) {
                this.f13d += e[this.f34d] + f2;
            }
        } else if (this.f10a < f[this.f34d] + f2) {
            this.f13d += (e[this.f34d] + f2) / g[this.f34d];
        }
    }

    public final void a(boolean z2) {
        if (this.f36r <= d[this.f34d] || !this.f37d) {
            return;
        }
        if (z2) {
            this.f16g += h[this.f34d] / 2.0f;
        } else {
            this.f16g += h[this.f34d];
        }
        this.f37d = false;
        if (this.f38h) {
            if (z2) {
                b(0, -27);
                b(1, -27);
            } else {
                b(0, -53);
                b(1, -53);
            }
        }
    }

    private void b(int i, int i2) {
        if (i2 > 0) {
            if (i2 > 70) {
                i2 = 70;
            }
        } else if (i2 < 0 && i2 < -70) {
            i2 = -70;
        }
        int[] iArr = this.f20d;
        iArr[i] = iArr[i] + i2;
    }

    @Override // defpackage.k
    /* JADX INFO: renamed from: a */
    public final void mo24a() {
        this.f89e = (-f3a[this.f34d]) << 16;
        this.g = f3a[this.f34d] << 16;
        this.f90f = (-f3a[this.f34d]) << 16;
        this.f91h = f3a[this.f34d] << 16;
    }

    @Override // defpackage.k
    public final void d() {
        float f2;
        float f3;
        h();
        super.d();
        this.f95f = true;
        if (this.f17a) {
            this.f13d += 0.0f * f4a[this.f34d];
            this.f14e += m * f4a[this.f34d];
            if (this.f38h) {
                if (!this.f19c) {
                    float f4 = this.f10a - this.f25h;
                    float f5 = this.f11b - this.f26i;
                    if (f4 > 0.0f) {
                        b(3, ((((int) f4) >> 2) << 1) / 3);
                    } else {
                        b(2, (((-((int) f4)) >> 2) << 1) / 3);
                    }
                    if (f5 > 0.0f) {
                        b(1, ((((int) f5) >> 2) << 1) / 3);
                    } else {
                        b(0, (((-((int) f5)) >> 2) << 1) / 3);
                    }
                }
                this.f19c = false;
            }
            float f6 = p.f241a * 0.001f;
            if (this.f38h) {
                this.f25h = this.f10a;
                this.f26i = this.f11b;
            }
            float f7 = 1.0f / f4a[this.f34d];
            this.f10a += this.f13d * f7 * f6;
            this.f11b += this.f14e * f7 * f6;
            this.f10a += this.f15f * f7;
            this.f11b += this.f16g * f7;
            this.c.c += (int) (this.f10a * f6 * 65536.0f);
            this.c.f += (int) (this.f11b * f6 * 65536.0f);
            this.f13d = 0.0f;
            this.f14e = 0.0f;
            this.f15f = 0.0f;
            this.f16g = 0.0f;
            float f8 = (this.j * this.q) + (this.k * this.f36r);
            float f9 = f8 * this.q;
            float f10 = f8 * this.f36r;
            if ((this.q * this.j) + (this.f36r * this.k) >= 0.0f) {
                f2 = this.j - f9;
                f3 = this.k - f10;
            } else {
                f2 = this.j + f9;
                f3 = this.k + f10;
            }
            float fSqrt = (((float) Math.sqrt((f2 * f2) + (f3 * f3))) / f3a[this.f34d]) * f6;
            if ((this.q * f3) - (f2 * this.f36r) > 0.0f) {
                fSqrt = -fSqrt;
            }
            this.n += fSqrt;
            this.f35p += p.f241a / 1000.0f;
            if (this.f35p > 0.25f) {
                this.f37d = false;
            }
            this.f12c = (float) Math.sqrt((this.f10a * this.f10a) + (this.f11b * this.f11b));
            if (this.f12c > 999.0f) {
                float f11 = 999.0f / this.f12c;
                this.f10a *= f11;
                this.f11b *= f11;
                this.f12c = 999.0f;
            }
            if (this.f38h) {
                for (int i = 0; i < 4; i++) {
                    int[] iArr = this.f23g;
                    int i2 = i;
                    iArr[i2] = iArr[i2] + this.f20d[i];
                    this.f20d[i] = 0;
                    if (this.f23g[i] > 70) {
                        this.f23g[i] = 70;
                    } else if (this.f23g[i] < -70) {
                        this.f23g[i] = -70;
                    }
                    int[] iArr2 = this.f21e;
                    int i3 = i;
                    iArr2[i3] = iArr2[i3] + (this.f23g[i] * p.f241a);
                    this.f22f[i] = (this.f21e[i] * k.f103g.a) / 65536;
                    int[] iArr3 = this.f23g;
                    int i4 = i;
                    iArr3[i4] = iArr3[i4] + (((p.f241a * 7) * (-this.f21e[i])) >> 16);
                    int[] iArr4 = this.f23g;
                    int i5 = i;
                    iArr4[i5] = iArr4[i5] - (((p.f241a * 120) * this.f23g[i]) >> 16);
                }
            }
            if (this.f38h) {
                if (s > 0) {
                    s -= p.f241a;
                    f6b = 3000;
                    if (s <= 0) {
                        if (f7c < 2 || f7c > 8) {
                            s = 0;
                            f7c = 0;
                        } else {
                            int iAbs = Math.abs(n.f126a.nextInt() % 3) == 0 ? 3 : Math.abs(n.f126a.nextInt() % 6) + 3;
                            s = 1500;
                            int i6 = iAbs;
                            f7c = i6;
                            if (i6 == 3) {
                                s = 600;
                            }
                        }
                    }
                } else if (g.a[0] == 0 && g.a[1] == 0 && Math.abs(this.f10a) < 40.0f && Math.abs(this.f11b) < 40.0f) {
                    int i7 = f6b - p.f241a;
                    f6b = i7;
                    if (i7 <= 0) {
                        s = 600;
                        f7c = 2;
                        f6b = 3000;
                    }
                }
                if (Math.abs(this.f10a) >= 40.0f || Math.abs(this.f11b) >= 40.0f) {
                    if (f7c != 1) {
                        f7c = 0;
                    }
                    f6b = 3000;
                }
            }
            if (this.a != 0) {
                int i8 = this.a >>> 24;
                int i9 = p.f241a / 2;
                int i10 = i9;
                if (i9 < 1) {
                    i10 = 1;
                }
                int i11 = i8 - i10;
                int i12 = i11;
                if (i11 < 0) {
                    i12 = 0;
                }
                this.a = i12 << 24;
            }
        }
    }

    public final void a(int i, int i2) {
        g();
        this.c.c = i;
        this.c.f = i2;
        this.b.c = i;
        this.b.f = i2;
        this.f19c = true;
        if (this.f38h) {
            this.f25h = 0.0f;
            this.f26i = 0.0f;
            for (int i3 = 0; i3 < 4; i3++) {
                this.f20d[i3] = 0;
                this.f21e[i3] = 0;
                this.f22f[i3] = 0;
                this.f23g[i3] = 0;
            }
        }
        this.f95f = true;
    }

    @Override // defpackage.k
    public final void a(k kVar) {
        int i = 1;
        while (true) {
            i++;
            if (i < 10) {
                this.t = 0;
                int i2 = f3a[this.f34d] << 16;
                int i3 = (f3a[this.f34d] * f3a[this.f34d]) << 16;
                int i4 = this.c.c - this.b.c;
                int i5 = this.c.f - this.b.f;
                k kVarM20b = kVar;
                while (true) {
                    k kVar2 = kVarM20b;
                    if (kVar2 != null) {
                        kVar2.d.a(this.b.c, this.b.f);
                        int i6 = d.g;
                        int i7 = d.h;
                        if (kVar2.f95f) {
                            kVar2.k();
                        }
                        kVar2.e.a(this.c.c, this.c.f);
                        int i8 = d.g;
                        int i9 = d.h;
                        int i10 = i6;
                        int i11 = i8;
                        if (i10 > i11) {
                            i10 = i8;
                            i11 = i6;
                        }
                        int i12 = i7;
                        int i13 = i9;
                        if (i12 > i13) {
                            i12 = i9;
                            i13 = i7;
                        }
                        int i14 = i10 - i2;
                        int i15 = i12 - i2;
                        int i16 = i11 + i2;
                        int i17 = i13 + i2;
                        if (!b(kVar2.i, kVar2.j, kVar2.k, kVar2.l, i14, i15, i16, i17)) {
                            kVarM20b = kVar2.m20b(kVar);
                        } else if ((kVar2.m & 32) <= 0) {
                            switch (kVar2.a()) {
                                case 2:
                                    q qVar = (q) kVar2;
                                    boolean z2 = false;
                                    int i18 = 0;
                                    int i19 = 0;
                                    int i20 = 0;
                                    int i21 = 0;
                                    int i22 = 0;
                                    int i23 = qVar.f282a - 1;
                                    for (int i24 = 0; i24 < i23; i24++) {
                                        int i25 = qVar.c[i24];
                                        int i26 = qVar.d[i24];
                                        int i27 = qVar.c[i24 + 1];
                                        int i28 = qVar.d[i24 + 1];
                                        int i29 = i25;
                                        int i30 = i27;
                                        if (i29 > i30) {
                                            i29 = i27;
                                            i30 = i25;
                                        }
                                        int i31 = i26;
                                        int i32 = i28;
                                        if (i31 > i32) {
                                            i31 = i28;
                                            i32 = i26;
                                        }
                                        if (b(i29, i31, i30, i32, i14, i15, i16, i17)) {
                                            if (!z2) {
                                                z2 = true;
                                                i18 = i8 - i6;
                                                i19 = i9 - i7;
                                                int iSqrt = (int) Math.sqrt((((long) i18) * ((long) i18)) + (((long) i19) * ((long) i19)));
                                                i20 = iSqrt;
                                                if (iSqrt != 0) {
                                                    i21 = (int) ((((long) i18) << 16) / ((long) i20));
                                                    i22 = (int) ((((long) i19) << 16) / ((long) i20));
                                                }
                                            }
                                            int i33 = i26 - i28;
                                            int i34 = -(i25 - i27);
                                            int iSqrt2 = (int) Math.sqrt((((long) i33) * ((long) i33)) + (((long) i34) * ((long) i34)));
                                            int i35 = (int) (((((long) i33) * ((long) f3a[this.f34d])) << 16) / ((long) iSqrt2));
                                            int i36 = (int) (((((long) i34) * ((long) f3a[this.f34d])) << 16) / ((long) iSqrt2));
                                            int i37 = i25 + i35;
                                            int i38 = i26 + i36;
                                            int i39 = i27 + i35;
                                            int i40 = i28 + i36;
                                            if ((((long) i18) * ((long) i33)) + (((long) i19) * ((long) i34)) < 0) {
                                                if (a(i6, i7, i18, i19, i37, i38, i39, i40, i3)) {
                                                    a(qVar, z, i4, i5, i33, i34, f39i);
                                                }
                                                if (c(i6, i7, i21, i22, i20, i25, i26, f3a[this.f34d])) {
                                                    a(qVar, z, i4, i5, x - i25, y - i26, f39i);
                                                }
                                                if (c(i6, i7, i21, i22, i20, i27, i28, f3a[this.f34d])) {
                                                    a(qVar, z, i4, i5, x - i27, y - i28, f39i);
                                                }
                                            }
                                        }
                                    }
                                    kVarM20b = kVar2.m19a(kVar);
                                    break;
                                case 3:
                                case 5:
                                default:
                                    kVarM20b = kVar2.m19a(kVar);
                                    break;
                                case 4:
                                    kVarM20b = kVar2.m19a(kVar);
                                    break;
                                case 6:
                                    i iVar = (i) kVar2;
                                    int i41 = iVar.f70a << 16;
                                    if (a(i41, iVar.f71c << 16, (iVar.b << 16) - i41, 0, i6, i7, i8, i9, 0)) {
                                        iVar.a(z, this.f11b, f3a[this.f34d], this);
                                    }
                                    if (i9 - i2 < iVar.f83b) {
                                        iVar.a(i8, i9 - i2, this);
                                    }
                                    kVarM20b = kVar2.m19a(kVar);
                                    break;
                                case 7:
                                    l lVar = (l) kVar2;
                                    if (a(i6, i7, i8, i9, lVar.f112a, lVar.c, lVar.b, lVar.d)) {
                                        lVar.b();
                                    }
                                    kVarM20b = kVar2.m19a(kVar);
                                    break;
                                case 8:
                                    e eVar = (e) kVar2;
                                    if (a(-4587520, 6225920, 9175040, 0, i6, i7, i8, i9, 0)) {
                                        float f2 = this.f11b;
                                        if (f2 < 0.0f) {
                                            int i42 = -((int) f2);
                                            int i43 = i42;
                                            if (i42 < 100) {
                                                i43 = 100;
                                            }
                                            if (i43 > 1000) {
                                                i43 = 1000;
                                            }
                                            eVar.b = ((1100 - i43) >> 1) + 20;
                                            eVar.f43a = eVar.b / p.m66b((int) eVar.a);
                                            eVar.f42a = this;
                                            eVar.f44a = (((-f2) * eVar.f45a) * 2.0f) / 100.0f;
                                            float f3 = ((400.0f * eVar.f45a) * 2.0f) / 100.0f;
                                            if (eVar.f44a > f3) {
                                                eVar.f44a = f3;
                                            }
                                            eVar.f42a.f17a = false;
                                            eVar.f42a.f10a = 0.0f;
                                            eVar.f42a.f11b = 0.0f;
                                            eVar.f46a = false;
                                            eVar.b();
                                            if (eVar.f42a.equals(n.f201a)) {
                                                g.a[1] = 2;
                                            }
                                        }
                                    }
                                    kVarM20b = kVar2.m19a(kVar);
                                    break;
                                case 9:
                                    a aVar = (a) kVar2;
                                    k kVarM19a = kVar2.m19a(kVar);
                                    int i44 = i8 >> 16;
                                    int i45 = i9 >> 16;
                                    if ((i44 * i44) + (i45 * i45) < 2025) {
                                        aVar.a(k.a);
                                        n.f160f.a(8, k.a.c, k.a.f, 540, 0, 540, 0);
                                        if (aVar.equals(n.f153a)) {
                                            n.f204g++;
                                            aVar.c.c = Integer.MAX_VALUE;
                                            aVar.c.f = Integer.MAX_VALUE;
                                            aVar.b.a(aVar.c);
                                            aVar.b.c(aVar.d);
                                            aVar.f95f = true;
                                        } else {
                                            aVar.j();
                                            n.f204g++;
                                        }
                                    }
                                    kVarM20b = kVarM19a;
                                    break;
                                case 10:
                                    m mVar = (m) kVar2;
                                    k kVarM19a2 = kVar2.m19a(kVar);
                                    boolean zA = false;
                                    if (mVar.a == 0 || (mVar.a == 2 && (mVar.f117d == 1 || mVar.f116a))) {
                                        zA = a(i6, i7, i8, i9, mVar.f89e, mVar.f90f + (((mVar.f91h - mVar.f90f) << 1) / 3), mVar.g, mVar.f91h);
                                    }
                                    if (zA) {
                                        mVar.e();
                                    } else {
                                        if (a(i6, i7, i8, i9, mVar.f89e, mVar.f90f, mVar.g, mVar.f91h)) {
                                            mVar.c();
                                        }
                                        if (mVar.a == 2) {
                                            if (a(i6, i7, i8, i9, mVar.f89e, mVar.f90f, mVar.g, mVar.f90f + (((mVar.f91h - mVar.f90f) * ((mVar.f114a * 100) / mVar.f115b)) / 100))) {
                                                mVar.b();
                                            }
                                        }
                                    }
                                    kVarM20b = kVarM19a2;
                                    break;
                            }
                        } else {
                            kVarM20b = kVar2.m19a(kVar);
                        }
                    } else if (this.t != 0) {
                        o();
                    }
                }
            }
        }
        this.f35p += p.f241a / 1000.0f;
        if (this.f35p > 0.25f) {
            this.f37d = false;
        }
    }

    private void a(q qVar, int i, int i2, int i3, int i4, int i5, boolean z2) {
        if (i > 0) {
            this.f27j[this.t] = this.b.c + ((int) ((((long) i2) * ((long) i)) >> 16));
            this.f28k[this.t] = this.b.f + ((int) ((((long) i3) * ((long) i)) >> 16));
            this.f32a[this.t] = z2;
            qVar.b.b(i4, i5);
            int i6 = d.g;
            int i7 = d.h;
            qVar.a(k.a);
            k.a.b(i4, i5);
            int i8 = d.g;
            int i9 = d.h;
            this.f29l[this.t] = (int) (((((long) i6) * ((long) (65536 - i))) + (((long) i8) * ((long) i))) >> 16);
            this.f30m[this.t] = (int) (((((long) i7) * ((long) (65536 - i))) + (((long) i9) * ((long) i))) >> 16);
        } else {
            if (i < 0) {
                throw new IllegalStateException(new StringBuffer().append("t < 0, t: ").append(i).toString());
            }
            qVar.b.a(x, y);
            this.f27j[this.t] = d.g;
            this.f28k[this.t] = d.h;
            this.f32a[this.t] = z2;
            qVar.b.a(i4, i5);
            this.f29l[this.t] = d.g;
            this.f30m[this.t] = d.h;
        }
        float f2 = p.f241a / 1000.0f;
        qVar.b.a(x, y);
        int i10 = d.g;
        int i11 = d.h;
        qVar.a(k.a);
        k.a.a(x, y);
        int i12 = (int) (f2 * 65536.0f);
        this.f31n[this.t] = (d.g - i10) + (i12 * 0);
        this.o[this.t] = (d.h - i11) + (i12 * 0);
        this.t++;
        if (qVar.f285a > -1) {
            ((g) mo24a().m22a(qVar.f285a)).a(2);
        }
    }

    private void o() {
        long j = Long.MAX_VALUE;
        int i = -1;
        for (int i2 = 0; i2 < this.t; i2++) {
            long j2 = this.f27j[i2] - this.b.c;
            long j3 = this.f28k[i2] - this.b.f;
            long j4 = (j2 * j2) + (j3 * j3);
            if (this.f32a[i2]) {
                j4 = -j4;
            }
            if (j4 > 42949672960000L) {
                System.out.println(new StringBuffer().append("Sanity check failed! Found collision is too far, distance: ").append(Math.sqrt(j4) / 65536.0d).toString());
            } else if (j4 < j) {
                j = j4;
                i = i2;
            }
        }
        if (i == -1) {
            return;
        }
        float f2 = 1000.0f / p.f241a;
        float f3 = this.f27j[i] * f40s;
        float f4 = this.f28k[i] * f40s;
        float f5 = this.f29l[i] * f40s;
        float f6 = this.f30m[i] * f40s;
        float fSqrt = 1.0f / ((float) Math.sqrt((f5 * f5) + (f6 * f6)));
        float f7 = f5 * fSqrt;
        float f8 = f6 * fSqrt;
        float f9 = this.f31n[i] * f40s;
        float f10 = this.o[i] * f40s;
        float f11 = (f9 * f7) + (f10 * f8);
        float f12 = f11 * f7;
        float f13 = f11 * f8;
        if ((f7 * f9) + (f8 * f10) < 0.0f) {
            f12 = -f12;
            f13 = -f13;
        }
        float f14 = f9 * f2;
        float f15 = f10 * f2;
        float f16 = (this.c.c - this.f27j[i]) * f40s;
        float f17 = (this.c.f - this.f28k[i]) * f40s;
        float f18 = f3 + f9;
        float f19 = f4 + f10;
        float f20 = f7 * 0.01f;
        float f21 = f8 * 0.01f;
        float f22 = (f16 * f7) + (f17 * f8);
        float f23 = f22 * f7;
        float f24 = f22 * f8;
        float f25 = (f16 - f23) - (f23 * c[this.f34d]);
        float f26 = (f17 - f24) - (f24 * c[this.f34d]);
        float f27 = f3 + f25 + f12 + f20;
        float f28 = f4 + f26 + f13 + f21;
        float f29 = (this.f10a * f7) + (this.f11b * f8);
        float f30 = f29 * f7;
        float f31 = f29 * f8;
        float f32 = (this.f10a - f30) - (f30 * c[this.f34d]);
        float f33 = (this.f11b - f31) - (f31 * c[this.f34d]);
        float f34 = (f14 * f7) + (f15 * f8);
        this.f10a = (f34 * f7) + f32;
        this.f11b = (f34 * f8) + f33;
        float f35 = this.f10a - f14;
        float f36 = this.f11b - f15;
        float fSqrt2 = (float) Math.sqrt((f35 * f35) + (f36 * f36));
        float f37 = fSqrt2 != 0.0f ? f35 / fSqrt2 : 0.0f;
        float f38 = fSqrt2 != 0.0f ? f36 / fSqrt2 : 0.0f;
        float f39 = b[this.f34d] * f4a[this.f34d] * (-((f7 * 0.0f) + (f8 * m)));
        float f40 = f37 * f39;
        float f41 = f38 * f39;
        float f42 = f4a[this.f34d] * f2;
        float f43 = f35 * f42;
        float f44 = f36 * f42;
        if ((f43 * f43) + (f44 * f44) < (f40 * f40) + (f41 * f41)) {
            this.f13d -= f43;
            this.f14e -= f44;
        } else {
            this.f13d -= f40;
            this.f14e -= f41;
        }
        this.j = (this.j * (1.0f - this.f33o)) + (f35 * this.f33o);
        this.k = (this.k * (1.0f - this.f33o)) + (f36 * this.f33o);
        this.f35p = 0.0f;
        this.f37d = true;
        this.q = f7;
        this.f36r = f8;
        this.b.c = (int) (f18 * 65536.0f);
        this.b.f = (int) (f19 * 65536.0f);
        this.c.c = (int) (f27 * 65536.0f);
        this.c.f = (int) (f28 * 65536.0f);
        k();
        this.b.c(this.d);
        this.t = 0;
    }

    private static boolean c(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        long j = i - i6;
        long j2 = i2 - i7;
        long j3 = ((j * ((long) i3)) + (j2 * ((long) i4))) >> 16;
        if (j3 >= 0) {
            return false;
        }
        long j4 = (((j * j) + (j2 * j2)) >> 16) - ((long) ((i8 * i8) << 16));
        if (j4 <= 0) {
            z = 0;
            int iSqrt = (int) Math.sqrt((j * j) + (j2 * j2));
            int i9 = 0;
            int i10 = 0;
            if (iSqrt != 0) {
                i9 = (int) (((j * ((long) i8)) << 16) / ((long) iSqrt));
                i10 = (int) (((j2 * ((long) i8)) << 16) / ((long) iSqrt));
            }
            x = i6 + i9;
            y = i7 + i10;
            f39i = true;
            return true;
        }
        long j5 = ((j3 * j3) >> 16) - j4;
        if (j5 < 0) {
            return false;
        }
        long jSqrt = (-j3) - ((long) ((int) Math.sqrt(j5 << 16)));
        if (jSqrt > i5) {
            return false;
        }
        z = (int) ((jSqrt << 16) / ((long) i5));
        x = (int) (((long) i) + ((jSqrt * ((long) i3)) >> 16));
        y = (int) (((long) i2) + ((jSqrt * ((long) i4)) >> 16));
        f39i = false;
        return true;
    }

    private static boolean a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        long j = (((long) i5) * ((long) i4)) >> 16;
        long j2 = (((long) i6) * ((long) i3)) >> 16;
        long j3 = ((j - j2) - ((((long) i7) * ((long) i4)) >> 16)) + ((((long) i8) * ((long) i3)) >> 16);
        if (j3 == 0) {
            return false;
        }
        long j4 = ((((j - j2) + ((((long) i3) * ((long) i2)) >> 16)) - ((((long) i4) * ((long) i)) >> 16)) << 16) / j3;
        if (j4 < 0 || j4 > 65536) {
            return false;
        }
        long j5 = ((((((long) i5) * ((long) (i8 - i2))) + (((long) i6) * ((long) (i - i7)))) + (((long) i7) * ((long) i2))) - (((long) i8) * ((long) i))) / j3;
        if (j5 >= 0 && j5 <= 65536) {
            z = (int) j5;
            x = (int) (((long) i) + ((j5 * ((long) i3)) >> 16));
            y = (int) (((long) i2) + ((j5 * ((long) i4)) >> 16));
            f39i = false;
            return true;
        }
        if (j5 >= 0) {
            return false;
        }
        long j6 = i7 - i5;
        long j7 = i8 - i6;
        long j8 = ((((long) (i - i5)) * j6) + (((long) (i2 - i6)) * j7)) >> 16;
        if (j8 <= 0) {
            return false;
        }
        long j9 = ((j6 * j6) + (j7 * j7)) >> 16;
        if (j8 >= j9) {
            return false;
        }
        long j10 = (j8 << 16) / j9;
        long j11 = ((long) i5) + ((j10 * j6) >> 16);
        long j12 = ((long) i6) + ((j10 * j7) >> 16);
        long j13 = j11 - ((long) i);
        long j14 = j12 - ((long) i2);
        if ((((j13 * j13) + (j14 * j14)) >> 16) > i9) {
            return false;
        }
        z = 0;
        x = (int) j11;
        y = (int) j12;
        f39i = true;
        return true;
    }

    public final void e() {
        h();
        super.d();
        n();
        int i = 3000 - n.f129c;
        if (i <= 1000) {
            this.c.f = n.d + (n.f151b[(i / 5) % 360] << 14);
        } else {
            this.c.f = (n.d + (n.f151b[200] << 14)) - ((i - 1000) * 22500);
        }
    }

    @Override // defpackage.k
    public final void a(Graphics graphics, DirectGraphics directGraphics, d dVar) {
        if (this.f18b) {
            a(k.a);
            d.a(dVar, k.a, d.f41a);
            d.f41a.a(this.c.c, this.c.f);
            int width = d.f41a.c >> 16;
            int height = d.f41a.f >> 16;
            d.f41a.a(-(f3a[this.f34d] << 16), f3a[this.f34d] << 16);
            int i = d.g >> 16;
            int i2 = d.h >> 16;
            int i3 = width - i;
            int i4 = height - i2;
            int i5 = i3 >> 2;
            int i6 = width - i5;
            int i7 = height - i5;
            if (!this.f38h) {
                graphics.setColor(this.u);
                graphics.fillArc(i, i2, i3 << 1, i4 << 1, 0, 360);
                return;
            }
            if (this.f34d == 0) {
                Graphics graphicsM53a = p.m53a();
                if (this.a != 0) {
                    n.f178a.setColor(255);
                    n.f178a.fillRect(0, 0, n.f177a.getWidth(), n.f177a.getHeight());
                    width = n.f177a.getWidth() >> 1;
                    height = n.f177a.getHeight() >> 1;
                    Graphics graphics2 = n.f178a;
                    graphics = graphics2;
                    p.a(graphics2);
                }
                for (int i8 = 0; i8 < 4; i8++) {
                    this.f24h[i8] = 0;
                    for (int i9 = 0; i9 < 4; i9++) {
                        if (i8 != i9) {
                            int[] iArr = this.f24h;
                            int i10 = i8;
                            iArr[i10] = iArr[i10] - (this.f22f[i9] >> 1);
                        }
                    }
                }
                for (int i11 = 0; i11 < 4; i11++) {
                    this.i[i11] = 999;
                }
                a(width, height, f5b[this.f34d] + 2, f5b[this.f34d] + 2, -16777216, graphics, false, false);
                a(width, height, f5b[this.f34d], f5b[this.f34d], this.u, graphics, true, false);
                int i12 = (f5b[this.f34d] * 90) / 100;
                a(width, height + 2, i12, f5b[this.f34d], this.w, graphics, false, false);
                a(width + 1, height - 1, i12, f5b[this.f34d], this.u, graphics, false, true);
                d.f41a.a(5.3f);
                int i13 = this.i[1] >> 1;
                int i14 = (this.i[1] - i13) + 1;
                int i15 = width + ((d.f41a.a * i14) >> 16);
                int i16 = height + ((d.f41a.d * i14) >> 16);
                for (int i17 = 0; i17 < 12; i17++) {
                    int iAbs = 31 + Math.abs(i17 % 2);
                    int i18 = 100 - (i17 << 2);
                    int i19 = width;
                    int i20 = height;
                    d.f41a.a(this.n + (i17 * 0.8f));
                    for (int i21 = 0; i21 < 4; i21++) {
                        int i22 = (i18 * (this.i[i21] - ((this.i[i21] >> 1) >> 1))) / 100;
                        int i23 = i19 + ((d.f41a.a * i22) >> 16);
                        int i24 = i20 + ((d.f41a.d * i22) >> 16);
                        if (i21 == 0) {
                            if (i23 >= i19 && i24 <= i20) {
                                p.a(i23, i24 + ((this.f22f[1] + this.f24h[1]) >> 10), iAbs);
                                break;
                            }
                        } else if (i21 == 1) {
                            if (i23 <= i19 && i24 <= i20) {
                                p.a(i23, i24 + ((this.f22f[1] + this.f24h[1]) >> 10), iAbs);
                                break;
                            }
                        } else if (i21 != 2) {
                            if (i23 >= i19 && i24 >= i20) {
                                p.a(i23, i24 + ((this.f22f[1] + this.f24h[1]) >> 10), iAbs);
                                break;
                            }
                        } else {
                            if (i23 <= i19 && i24 >= i20) {
                                p.a(i23, i24 + ((this.f22f[1] + this.f24h[1]) >> 10), iAbs);
                                break;
                            }
                        }
                    }
                }
                p.a(width, height, 17);
                a(i15, i16, i13 >> 1, f5b[this.f34d], this.v, graphics, false, false);
                p.a(width, height, 28);
                if (this.a != 0) {
                    p.a(graphicsM53a);
                    n.f177a.getRGB(n.f179a, 0, n.f177a.getWidth(), 0, 0, n.f177a.getWidth(), n.f177a.getHeight());
                    int i25 = 0;
                    for (int i26 = 0; i26 < n.f177a.getHeight(); i26++) {
                        for (int i27 = 0; i27 < n.f177a.getWidth(); i27++) {
                            if (n.f179a[i25] == -16776961) {
                                n.f179a[i25] = 0;
                            } else {
                                int[] iArr2 = n.f179a;
                                int i28 = i25;
                                iArr2[i28] = iArr2[i28] - this.a;
                            }
                            i25++;
                        }
                    }
                    p.m53a().drawRGB(n.f179a, 0, n.f177a.getWidth(), width - (n.f177a.getWidth() >> 1), height - (n.f177a.getHeight() >> 1), n.f177a.getWidth(), n.f177a.getHeight(), true);
                }
                if (n.f207d && !n.f195b) {
                    this.r += p.f241a * p.m46a();
                    if (this.r > 150) {
                        n.f158d.b(g.a[4] / 120, n.f201a.c.c, n.f201a.c.f, f3a[0] << 15, 0, 0, 0, 0, 1000, 166);
                        this.r = 0;
                    }
                }
            } else if (this.f34d == 1) {
                int degrees = (int) Math.toDegrees(this.n);
                while (degrees < 0) {
                    degrees += 360;
                }
                while (degrees > 359) {
                    degrees -= 360;
                }
                p.a(width, height, f9a[31 - ((int) (degrees / 11.25f))]);
            } else if (this.f34d == 2) {
                int i29 = f5b[this.f34d] << 1;
                graphics.setColor(0);
                graphics.fillArc(i - 2, i2 - 2, i29 + 4, i29 + 4, 0, 360);
                for (int i30 = 0; i30 < 6; i30++) {
                    graphics.setColor(p[i30]);
                    graphics.fillArc(i, i2, i29, i29, (i30 * 60) - ((int) Math.toDegrees(this.n)), 60);
                }
                graphics.setColor(p[0]);
                graphics.fillArc(i6, i7, i5 << 1, i5 << 1, 0, 360);
                p.a(width, height, 5);
            }
            if (f7c == 1 || g.a[0] == 3) {
                p.a(width, height, 20);
                return;
            }
            if (f7c != 2 && f7c != 3) {
                if (f7c >= 4 && f7c <= 8) {
                    p.b(width, height, f8c[f7c - 4], 0);
                    return;
                } else {
                    if (g.a[0] == 4) {
                        p.b(width, height, 465, 0);
                        return;
                    }
                    return;
                }
            }
            int i31 = 462;
            int i32 = 2;
            if (f7c == 3) {
                i31 = 447;
                i32 = 4;
            }
            int i33 = i32;
            int i34 = (s * i33) / 600;
            int i35 = i34;
            if (i34 > i33 - 1) {
                i35 = i33 - 1;
            }
            p.b(width, height, i31, (i33 - 1) - i35);
        }
    }

    public final void f() {
        this.f34d++;
        if (this.f34d > 2) {
            this.f34d = 0;
        }
        if (this.f34d > n.a()) {
            this.f34d = 0;
        }
        mo24a();
    }

    public final void g() {
        this.f10a = 0.0f;
        this.f11b = 0.0f;
        this.f15f = 0.0f;
        this.f16g = 0.0f;
        this.f13d = 0.0f;
        this.f14e = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
    }

    private void a(int i, int i2, int i3, int i4, int i5, Graphics graphics, boolean z2, boolean z3) {
        graphics.setColor(i5);
        int i6 = 2;
        for (int i7 = 0; i7 < 4; i7++) {
            int i8 = i3 - ((i3 * ((this.f22f[i6] + this.f24h[i6]) >> 10)) / i4);
            int i9 = i3 - ((i3 * ((this.f22f[i7 >> 1] + this.f24h[i7 >> 1]) >> 10)) / i4);
            if (z3) {
                i8++;
            }
            if (z2) {
                this.i[i7] = i8;
                if (i9 < i8) {
                    this.i[i7] = i9;
                }
            }
            graphics.fillArc(i - i8, (i2 - i9) + ((this.f22f[1] + this.f24h[1]) >> 10), i8 << 1, i9 << 1, i7 * 90, 90);
            if (i7 == 0) {
                i6++;
            }
            if (i7 == 2) {
                i6--;
            }
        }
    }

    static {
        f5b[0] = ((f3a[0] * k.f103g.a) / 65536) + 1;
        f5b[1] = ((f3a[1] * k.f103g.a) / 65536) + 1;
        f5b[2] = ((f3a[2] * k.f103g.a) / 65536) + 1;
        f9a = new short[]{211, 212, 223, 234, 237, 238, 239, 240, 241, 242, 213, 214, 215, 216, 217, 218, 219, 220, 221, 222, 224, 225, 226, 227, 228, 229, 230, 231, 232, 233, 235, 236};
        p = new int[]{15592941, 25788, 15592941, 14752000, 15592941, 15261445};
        f40s = 1.5258789E-5f;
    }
}

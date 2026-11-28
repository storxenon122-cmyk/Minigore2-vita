package com.tapjoy.internal;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public final class gp {
    public static String a(ed edVar) {
        bm bmVarB = new bm().c().a("sdk").b(edVar.t).a("os_name").b(edVar.k).a("os_ver").b(edVar.l).a("device_id").b(edVar.h).a("device_maker").b(edVar.i).a("device_model").b(edVar.j).a("pkg_id").b(edVar.r).a("pkg_sign").b(edVar.s).a("locale").b(edVar.p).a("timezone").b(edVar.q);
        if (edVar.m != null) {
            bmVarB.a("display_d").a((Number) edVar.m);
        }
        if (edVar.n != null) {
            bmVarB.a("display_w").a((Number) edVar.n);
        }
        if (edVar.o != null) {
            bmVarB.a("display_h").a((Number) edVar.o);
        }
        if (edVar.g != null) {
            bmVarB.a("mac").b(edVar.g);
        }
        if (edVar.u != null) {
            bmVarB.a("country_sim").b(edVar.u);
        }
        if (edVar.v != null) {
            bmVarB.a("country_net").b(edVar.v);
        }
        if (edVar.w != null) {
            bmVarB.a("imei").b(edVar.w);
        }
        return bmVarB.d().toString();
    }

    public static String a(dx dxVar) {
        bm bmVarC = new bm().c();
        if (dxVar.e != null) {
            bmVarC.a("pkg_ver").b(dxVar.e);
        }
        if (dxVar.f != null) {
            bmVarC.a("pkg_rev").a((Number) dxVar.f);
        }
        if (dxVar.g != null) {
            bmVarC.a("data_ver").b(dxVar.g);
        }
        if (dxVar.h != null) {
            bmVarC.a("installer").b(dxVar.h);
        }
        if (dxVar.i != null) {
            bmVarC.a("store").b(dxVar.i);
        }
        return bmVarC.d().toString();
    }

    public static String a(ek ekVar) {
        return a(ekVar, null);
    }

    private static String a(ek ekVar, dy dyVar) {
        String strB;
        bm bmVarC = new bm().c();
        if (ekVar.s != null) {
            bmVarC.a("installed").a((Number) ekVar.s);
        }
        if (ekVar.t != null) {
            bmVarC.a("referrer").b(ekVar.t);
        }
        if (ekVar.G != null) {
            bmVarC.a("idfa").b(ekVar.G);
            if (ekVar.H != null && ekVar.H.booleanValue()) {
                bmVarC.a("idfa_optout").a(1L);
            }
        } else if (dyVar != null && dyVar.r != null && gc.a.equals(dyVar.r) && (strB = gn.b()) != null) {
            bmVarC.a("idfa").b(strB);
            if (gn.c()) {
                bmVarC.a("idfa_optout").a(1L);
            }
        }
        if (ekVar.u != null) {
            bmVarC.a("fq7").a(Math.max(ekVar.u.intValue(), 1));
        }
        if (ekVar.v != null) {
            bmVarC.a("fq30").a(Math.max(ekVar.v.intValue(), 1));
        }
        if (ekVar.w.size() > 0) {
            ArrayList arrayList = new ArrayList(ekVar.w.size());
            for (eh ehVar : ekVar.w) {
                if (ehVar.h != null) {
                    arrayList.add(ehVar.f);
                }
            }
            if (!arrayList.isEmpty()) {
                bmVarC.a("push").a();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    bmVarC.b((String) it.next());
                }
                bmVarC.b();
            }
        }
        bmVarC.a("session").c();
        if (ekVar.x != null) {
            bmVarC.a("total_count").a((Number) ekVar.x);
        }
        if (ekVar.y != null) {
            bmVarC.a("total_length").a((Number) ekVar.y);
        }
        if (ekVar.z != null) {
            bmVarC.a("last_at").a((Number) ekVar.z);
        }
        if (ekVar.A != null) {
            bmVarC.a("last_length").a((Number) ekVar.A);
        }
        bmVarC.d();
        bmVarC.a("purchase").c();
        if (ekVar.B != null) {
            bmVarC.a("currency").b(ekVar.B);
        }
        if (ekVar.C != null) {
            bmVarC.a("total_count").a((Number) ekVar.C);
        }
        if (ekVar.D != null) {
            bmVarC.a("total_price").a((Number) ekVar.D);
        }
        if (ekVar.E != null) {
            bmVarC.a("last_at").a((Number) ekVar.E);
        }
        if (ekVar.F != null) {
            bmVarC.a("last_price").a((Number) ekVar.F);
        }
        bmVarC.d();
        if (ekVar.I != null) {
            bmVarC.a("user_id").b(ekVar.I);
        }
        if (ekVar.J != null) {
            bmVarC.a("user_level").a((Number) ekVar.J);
        }
        if (ekVar.K != null) {
            bmVarC.a("friend_count").a((Number) ekVar.K);
        }
        if (ekVar.L != null) {
            bmVarC.a("uv1").b(ekVar.L);
        }
        if (ekVar.M != null) {
            bmVarC.a("uv2").b(ekVar.M);
        }
        if (ekVar.N != null) {
            bmVarC.a("uv3").b(ekVar.N);
        }
        if (ekVar.O != null) {
            bmVarC.a("uv4").b(ekVar.O);
        }
        if (ekVar.P != null) {
            bmVarC.a("uv5").b(ekVar.P);
        }
        if (ekVar.Q.size() > 0) {
            bmVarC.a("tags").a((Collection) ekVar.Q);
        }
        if (Boolean.TRUE.equals(ekVar.R)) {
            bmVarC.a("push_optout").a(1L);
        }
        return bmVarC.d().toString();
    }

    private static String a(dy dyVar, boolean z, boolean z2, boolean z3) {
        bm bmVarB = new bm().c().a("type").b(a(dyVar.n)).a("name").b(dyVar.o);
        bmVarB.a("time");
        if (dyVar.q != null) {
            bmVarB.a((Number) dyVar.p);
            bmVarB.a("systime").a((Number) dyVar.q);
        } else if (y.c() && dyVar.r != null && dyVar.s != null && gc.a.equals(dyVar.r)) {
            bmVarB.a(y.a(dyVar.s.longValue()));
            bmVarB.a("systime").a((Number) dyVar.p);
        } else {
            bmVarB.a((Number) dyVar.p);
        }
        if (dyVar.t != null) {
            bmVarB.a("duration").a((Number) dyVar.t);
        }
        if (!z && dyVar.u != null) {
            bmVarB.a("info").a((bq) new br(a(dyVar.u)));
        }
        if (!z2 && dyVar.v != null) {
            bmVarB.a("app").a((bq) new br(a(dyVar.v)));
        }
        if (!z3 && dyVar.w != null) {
            bmVarB.a("user").a((bq) new br(a(dyVar.w, dyVar)));
        }
        if (dyVar.y != null) {
            bmVarB.a("event_seq").a((Number) dyVar.y);
        }
        if (dyVar.z != null) {
            bm bmVarA = bmVarB.a("event_prev");
            ea eaVar = dyVar.z;
            bm bmVarB2 = new bm().c().a("type").b(a(eaVar.e)).a("name").b(eaVar.f);
            if (eaVar.g != null) {
                bmVarB2.a("category").b(eaVar.g);
            }
            bmVarA.a((bq) new br(bmVarB2.d().toString()));
        }
        if (dyVar.A != null) {
            bm bmVarA2 = bmVarB.a("purchase");
            eg egVar = dyVar.A;
            bm bmVarB3 = new bm().c().a("product_id").b(egVar.h);
            if (egVar.i != null) {
                bmVarB3.a("product_quantity").a((Number) egVar.i);
            }
            if (egVar.j != null) {
                bmVarB3.a("product_price").a((Number) egVar.j);
            }
            if (egVar.k != null) {
                bmVarB3.a("product_price_currency").b(egVar.k);
            }
            if (egVar.s != null) {
                bmVarB3.a("currency_price").b(egVar.s);
            }
            if (egVar.l != null) {
                bmVarB3.a("product_type").b(egVar.l);
            }
            if (egVar.m != null) {
                bmVarB3.a("product_title").b(egVar.m);
            }
            if (egVar.n != null) {
                bmVarB3.a("product_description").b(egVar.n);
            }
            if (egVar.o != null) {
                bmVarB3.a("transaction_id").b(egVar.o);
            }
            if (egVar.p != null) {
                bmVarB3.a("transaction_state").a((Number) egVar.p);
            }
            if (egVar.q != null) {
                bmVarB3.a("transaction_date").a((Number) egVar.q);
            }
            if (egVar.r != null) {
                bmVarB3.a("campaign_id").b(egVar.r);
            }
            if (egVar.t != null) {
                bmVarB3.a("receipt").b(egVar.t);
            }
            if (egVar.u != null) {
                bmVarB3.a("signature").b(egVar.u);
            }
            bmVarA2.a((bq) new br(bmVarB3.d().toString()));
        }
        if (dyVar.B != null) {
            bmVarB.a("exception").b(dyVar.B);
        }
        try {
            if (dyVar.D != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (dyVar.C != null) {
                    bs.b(dyVar.C).a(linkedHashMap);
                }
                ef efVar = dyVar.D;
                if (efVar.d != null) {
                    linkedHashMap.put("fq7_change", efVar.d);
                }
                if (efVar.e != null) {
                    linkedHashMap.put("fq30_change", efVar.e);
                }
                if (efVar.f != null) {
                    linkedHashMap.put("push_id", efVar.f);
                }
                bmVarB.a("meta").a((Map) linkedHashMap);
            } else if (dyVar.C != null) {
                bmVarB.a("meta").a((bq) new br(dyVar.C));
            }
        } catch (IOException e) {
        }
        if (dyVar.I != null) {
            bmVarB.a("dimensions").a((bq) new br(dyVar.I));
        }
        if (dyVar.J != null) {
            bmVarB.a("count").a((Number) dyVar.J);
        }
        if (dyVar.K != null) {
            bmVarB.a("first_time").a((Number) dyVar.K);
        }
        if (dyVar.L != null) {
            bmVarB.a("last_time").a((Number) dyVar.L);
        }
        if (dyVar.E != null) {
            bmVarB.a("category").b(dyVar.E);
        }
        if (dyVar.F != null) {
            bmVarB.a("p1").b(dyVar.F);
        }
        if (dyVar.G != null) {
            bmVarB.a("p2").b(dyVar.G);
        }
        if (dyVar.H.size() > 0) {
            bmVarB.a("values").c();
            for (ec ecVar : dyVar.H) {
                bmVarB.a(ecVar.e).a((Number) ecVar.f);
            }
            bmVarB.d();
        }
        return bmVarB.d().toString();
    }

    public static String a(dz dzVar) {
        ed edVar;
        boolean z;
        dx dxVar;
        boolean z2;
        ek ekVar;
        boolean z3;
        ek ekVar2 = null;
        bm bmVarA = new bm().a();
        dx dxVar2 = null;
        ed edVar2 = null;
        for (dy dyVar : dzVar.d) {
            if (edVar2 == null || !edVar2.equals(dyVar.u)) {
                edVar = dyVar.u;
                z = false;
            } else {
                z = true;
                edVar = edVar2;
            }
            if (dxVar2 == null || !dxVar2.equals(dyVar.v)) {
                dxVar = dyVar.v;
                z2 = false;
            } else {
                z2 = true;
                dxVar = dxVar2;
            }
            if (ekVar2 == null || !ekVar2.equals(dyVar.w)) {
                ekVar = dyVar.w;
                z3 = false;
            } else {
                ekVar = ekVar2;
                z3 = true;
            }
            bmVarA.a((bq) new br(a(dyVar, z, z2, z3)));
            ekVar2 = ekVar;
            dxVar2 = dxVar;
            edVar2 = edVar;
        }
        return bmVarA.b().toString();
    }

    private static String a(eb ebVar) {
        switch (ebVar) {
            case APP:
                return "app";
            case CAMPAIGN:
                return "campaign";
            case CUSTOM:
                return "custom";
            case USAGES:
                return "usages";
            default:
                throw new RuntimeException();
        }
    }
}

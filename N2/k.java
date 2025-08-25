package n2;

import E1.s;
import java.util.LinkedHashSet;
import java.util.Set;
import n1.w;
import z1.l;
import z1.t;
import z1.u;

public final class k implements i {
    public final j A;
    public final j B;
    public final j C;
    public final j D;
    public final j E;
    public final j F;
    public final j G;
    public final j H;
    public final j I;
    public final j J;
    public final j K;
    public final j L;
    public final j M;
    public final j N;
    public final j O;
    public final j P;
    public final j Q;
    public final j R;
    public final j S;
    public final j T;
    public final j U;
    public final j V;
    public static final s[] W;
    public boolean a;
    public final j b;
    public final j c;
    public final j d;
    public final j e;
    public final j f;
    public final j g;
    public final j h;
    public final j i;
    public final j j;
    public final j k;
    public final j l;
    public final j m;
    public final j n;
    public final j o;
    public final j p;
    public final j q;
    public final j r;
    public final j s;
    public final j t;
    public final j u;
    public final j v;
    public final j w;
    public final j x;
    public final j y;
    public final j z;

    static {
        u u0 = t.a;
        Class class0 = k.class;
        l l0 = new l(u0.b(class0), "classifierNamePolicy", "getClassifierNamePolicy()Lorg/jetbrains/kotlin/renderer/ClassifierNamePolicy;");
        l l1 = new l(u0.b(class0), "withDefinedIn", "getWithDefinedIn()Z");
        l l2 = new l(u0.b(class0), "withSourceFileForTopLevel", "getWithSourceFileForTopLevel()Z");
        l l3 = new l(u0.b(class0), "modifiers", "getModifiers()Ljava/util/Set;");
        l l4 = new l(u0.b(class0), "startFromName", "getStartFromName()Z");
        l l5 = new l(u0.b(class0), "startFromDeclarationKeyword", "getStartFromDeclarationKeyword()Z");
        l l6 = new l(u0.b(class0), "debugMode", "getDebugMode()Z");
        l l7 = new l(u0.b(class0), "classWithPrimaryConstructor", "getClassWithPrimaryConstructor()Z");
        l l8 = new l(u0.b(class0), "verbose", "getVerbose()Z");
        l l9 = new l(u0.b(class0), "unitReturnType", "getUnitReturnType()Z");
        l l10 = new l(u0.b(class0), "withoutReturnType", "getWithoutReturnType()Z");
        l l11 = new l(u0.b(class0), "enhancedTypes", "getEnhancedTypes()Z");
        l l12 = new l(u0.b(class0), "normalizedVisibilities", "getNormalizedVisibilities()Z");
        l l13 = new l(u0.b(class0), "renderDefaultVisibility", "getRenderDefaultVisibility()Z");
        l l14 = new l(u0.b(class0), "renderDefaultModality", "getRenderDefaultModality()Z");
        l l15 = new l(u0.b(class0), "renderConstructorDelegation", "getRenderConstructorDelegation()Z");
        l l16 = new l(u0.b(class0), "renderPrimaryConstructorParametersAsProperties", "getRenderPrimaryConstructorParametersAsProperties()Z");
        l l17 = new l(u0.b(class0), "actualPropertiesInPrimaryConstructor", "getActualPropertiesInPrimaryConstructor()Z");
        l l18 = new l(u0.b(class0), "uninferredTypeParameterAsName", "getUninferredTypeParameterAsName()Z");
        l l19 = new l(u0.b(class0), "includePropertyConstant", "getIncludePropertyConstant()Z");
        l l20 = new l(u0.b(class0), "withoutTypeParameters", "getWithoutTypeParameters()Z");
        l l21 = new l(u0.b(class0), "withoutSuperTypes", "getWithoutSuperTypes()Z");
        l l22 = new l(u0.b(class0), "typeNormalizer", "getTypeNormalizer()Lkotlin/jvm/functions/Function1;");
        l l23 = new l(u0.b(class0), "defaultParameterValueRenderer", "getDefaultParameterValueRenderer()Lkotlin/jvm/functions/Function1;");
        l l24 = new l(u0.b(class0), "secondaryConstructorsAsPrimary", "getSecondaryConstructorsAsPrimary()Z");
        l l25 = new l(u0.b(class0), "overrideRenderingPolicy", "getOverrideRenderingPolicy()Lorg/jetbrains/kotlin/renderer/OverrideRenderingPolicy;");
        l l26 = new l(u0.b(class0), "valueParametersHandler", "getValueParametersHandler()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer$ValueParametersHandler;");
        l l27 = new l(u0.b(class0), "textFormat", "getTextFormat()Lorg/jetbrains/kotlin/renderer/RenderingFormat;");
        l l28 = new l(u0.b(class0), "parameterNameRenderingPolicy", "getParameterNameRenderingPolicy()Lorg/jetbrains/kotlin/renderer/ParameterNameRenderingPolicy;");
        l l29 = new l(u0.b(class0), "receiverAfterName", "getReceiverAfterName()Z");
        l l30 = new l(u0.b(class0), "renderCompanionObjectName", "getRenderCompanionObjectName()Z");
        l l31 = new l(u0.b(class0), "propertyAccessorRenderingPolicy", "getPropertyAccessorRenderingPolicy()Lorg/jetbrains/kotlin/renderer/PropertyAccessorRenderingPolicy;");
        l l32 = new l(u0.b(class0), "renderDefaultAnnotationArguments", "getRenderDefaultAnnotationArguments()Z");
        l l33 = new l(u0.b(class0), "eachAnnotationOnNewLine", "getEachAnnotationOnNewLine()Z");
        l l34 = new l(u0.b(class0), "excludedAnnotationClasses", "getExcludedAnnotationClasses()Ljava/util/Set;");
        l l35 = new l(u0.b(class0), "excludedTypeAnnotationClasses", "getExcludedTypeAnnotationClasses()Ljava/util/Set;");
        l l36 = new l(u0.b(class0), "annotationFilter", "getAnnotationFilter()Lkotlin/jvm/functions/Function1;");
        l l37 = new l(u0.b(class0), "annotationArgumentsRenderingPolicy", "getAnnotationArgumentsRenderingPolicy()Lorg/jetbrains/kotlin/renderer/AnnotationArgumentsRenderingPolicy;");
        l l38 = new l(u0.b(class0), "alwaysRenderModifiers", "getAlwaysRenderModifiers()Z");
        l l39 = new l(u0.b(class0), "renderConstructorKeyword", "getRenderConstructorKeyword()Z");
        l l40 = new l(u0.b(class0), "renderUnabbreviatedType", "getRenderUnabbreviatedType()Z");
        l l41 = new l(u0.b(class0), "renderTypeExpansions", "getRenderTypeExpansions()Z");
        l l42 = new l(u0.b(class0), "includeAdditionalModifiers", "getIncludeAdditionalModifiers()Z");
        l l43 = new l(u0.b(class0), "parameterNamesInFunctionalTypes", "getParameterNamesInFunctionalTypes()Z");
        l l44 = new l(u0.b(class0), "renderFunctionContracts", "getRenderFunctionContracts()Z");
        l l45 = new l(u0.b(class0), "presentableUnresolvedTypes", "getPresentableUnresolvedTypes()Z");
        l l46 = new l(u0.b(class0), "boldOnlyForNamesInHtml", "getBoldOnlyForNamesInHtml()Z");
        l l47 = new l(u0.b(class0), "informativeErrorType", "getInformativeErrorType()Z");
        k.W = new s[]{u0.d(l0), u0.d(l1), u0.d(l2), u0.d(l3), u0.d(l4), u0.d(l5), u0.d(l6), u0.d(l7), u0.d(l8), u0.d(l9), u0.d(l10), u0.d(l11), u0.d(l12), u0.d(l13), u0.d(l14), u0.d(l15), u0.d(l16), u0.d(l17), u0.d(l18), u0.d(l19), u0.d(l20), u0.d(l21), u0.d(l22), u0.d(l23), u0.d(l24), u0.d(l25), u0.d(l26), u0.d(l27), u0.d(l28), u0.d(l29), u0.d(l30), u0.d(l31), u0.d(l32), u0.d(l33), u0.d(l34), u0.d(l35), u0.d(l36), u0.d(l37), u0.d(l38), u0.d(l39), u0.d(l40), u0.d(l41), u0.d(l42), u0.d(l43), u0.d(l44), u0.d(l45), u0.d(l46), u0.d(l47)};
    }

    public k() {
        this.b = new j(b.d, this);
        this.c = new j(Boolean.TRUE, this);
        this.d = new j(Boolean.TRUE, this);
        this.e = new j(h.j, this);
        this.f = new j(Boolean.FALSE, this);
        this.g = new j(Boolean.FALSE, this);
        this.h = new j(Boolean.FALSE, this);
        this.i = new j(Boolean.FALSE, this);
        this.j = new j(Boolean.FALSE, this);
        this.k = new j(Boolean.TRUE, this);
        this.l = new j(Boolean.FALSE, this);
        this.m = new j(Boolean.FALSE, this);
        this.n = new j(Boolean.FALSE, this);
        this.o = new j(Boolean.TRUE, this);
        this.p = new j(Boolean.TRUE, this);
        this.q = new j(Boolean.FALSE, this);
        this.r = new j(Boolean.FALSE, this);
        this.s = new j(Boolean.FALSE, this);
        this.t = new j(Boolean.FALSE, this);
        this.u = new j(Boolean.FALSE, this);
        this.v = new j(Boolean.FALSE, this);
        this.w = new j(Boolean.FALSE, this);
        this.x = new j(f.n, this);
        this.y = new j(f.m, this);
        this.z = new j(Boolean.TRUE, this);
        this.A = new j(n.j, this);
        this.B = new j(d.a, this);
        this.C = new j(n2.s.i, this);
        this.D = new j(o.i, this);
        this.E = new j(Boolean.FALSE, this);
        this.F = new j(Boolean.FALSE, this);
        this.G = new j(p.i, this);
        this.H = new j(Boolean.FALSE, this);
        this.I = new j(Boolean.FALSE, this);
        this.J = new j(w.i, this);
        this.K = new j(n2.l.a, this);
        this.L = new j(null, this);
        this.M = new j(a.k, this);
        this.N = new j(Boolean.FALSE, this);
        this.O = new j(Boolean.TRUE, this);
        this.P = new j(Boolean.TRUE, this);
        this.Q = new j(Boolean.FALSE, this);
        this.R = new j(Boolean.TRUE, this);
        this.S = new j(Boolean.TRUE, this);
        this.T = new j(Boolean.FALSE, this);
        this.U = new j(Boolean.FALSE, this);
        this.V = new j(Boolean.TRUE, this);
    }

    @Override  // n2.i
    public final void a() {
        this.E.b(k.W[29], Boolean.TRUE);
    }

    @Override  // n2.i
    public final void b() {
        this.h.b(k.W[6], Boolean.TRUE);
    }

    @Override  // n2.i
    public final void c() {
        this.F.b(k.W[30], Boolean.TRUE);
    }

    @Override  // n2.i
    public final void d() {
        this.f.b(k.W[4], Boolean.TRUE);
    }

    @Override  // n2.i
    public final void e() {
        this.c.b(k.W[1], Boolean.FALSE);
    }

    @Override  // n2.i
    public final Set f() {
        return (Set)this.K.a(k.W[35], this);
    }

    @Override  // n2.i
    public final void g(LinkedHashSet linkedHashSet0) {
        this.K.b(k.W[35], linkedHashSet0);
    }

    @Override  // n2.i
    public final void h() {
        this.v.b(k.W[20], Boolean.TRUE);
    }

    @Override  // n2.i
    public final void i() {
        this.C.b(k.W[27], n2.s.j);
    }

    @Override  // n2.i
    public final void j(c c0) {
        this.b.b(k.W[0], c0);
    }

    @Override  // n2.i
    public final void k() {
        this.w.b(k.W[21], Boolean.TRUE);
    }

    @Override  // n2.i
    public final void l(Set set0) {
        z1.i.e(set0, "<set-?>");
        this.e.b(k.W[3], set0);
    }

    @Override  // n2.i
    public final void m(o o0) {
        this.D.b(k.W[28], o0);
    }

    public final boolean n() {
        return ((Boolean)this.h.a(k.W[6], this)).booleanValue();
    }
}


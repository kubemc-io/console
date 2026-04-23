package io.kubemc.architecture;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.dependencies.SlicesRuleDefinition.slices;

import org.junit.jupiter.api.Tag;

import com.tngtech.archunit.base.DescribedPredicate;
import com.tngtech.archunit.core.domain.JavaClass;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

@Tag("architecture")
@AnalyzeClasses(packages = "io.kubemc", importOptions = ImportOption.DoNotIncludeTests.class)
class DddArchitectureTest {

    @ArchTest
    static final ArchRule domain_must_not_depend_on_application = noClasses()
            .that().resideInAPackage("..domain..")
            .should().dependOnClassesThat().resideInAPackage("..application..");

    @ArchTest
    static final ArchRule domain_must_not_depend_on_presentation = noClasses()
            .that().resideInAPackage("..domain..")
            .should().dependOnClassesThat().resideInAPackage("..presentation..");

    @ArchTest
    static final ArchRule application_must_not_depend_on_presentation = noClasses()
            .that().resideInAPackage("..application..")
            .should().dependOnClassesThat().resideInAPackage("..presentation..");

    @ArchTest
    static final ArchRule bounded_contexts_are_isolated = slices()
            .matching("io.kubemc.(*)..")
            .should().notDependOnEachOther()
            .ignoreDependency(
                    DescribedPredicate.<JavaClass> alwaysTrue(),
                    JavaClass.Predicates.resideInAPackage("io.kubemc.common.presentation.."));

    @ArchTest
    static final ArchRule resolvers_live_in_presentation = classes()
            .that().haveSimpleNameEndingWith("Resolver")
            .should().resideInAPackage("..presentation..");

    @ArchTest
    static final ArchRule no_cycles_between_bounded_contexts = slices()
            .matching("io.kubemc.(*)..")
            .should().beFreeOfCycles();
}

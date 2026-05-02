
package com.xyz;

import com.xyz.endpoint.UserController;
import jdepend.framework.DependencyConstraint;
import jdepend.framework.JDepend;
import jdepend.framework.JavaPackage;
import org.junit.Before;
import org.junit.Test;

import java.io.IOException;
import java.util.Collection;

import static org.junit.Assert.*;

public class ArchitectureTest {

    private JDepend jdepend;

    @Before
    public void setUp() throws IOException {
        // Initialize JDepend with your classpath
        jdepend = new JDepend();

        // Add directories/packages to analyze
        // In a real Maven project, this would be the target/classes directory
        String path = UserController.class.getProtectionDomain().getCodeSource().getLocation().getPath();
        jdepend.addDirectory(path);

        // Or analyze specific packages
 /*       Collection<String> packages = new ArrayList<>();
        packages.add("com.xyz.repo");
        packages.add("com.xyz.endpoint");
        packages.add("com.xyz.helper");
*/
        // Analyze all packages
        jdepend.analyze();
    }

    @Test
    public void testMatch() {
        // Create a dependency constraint
        DependencyConstraint constraint = new DependencyConstraint();

        // Define expected architectural layers
        JavaPackage persistence = constraint.addPackage("com.xyz.repo");
        JavaPackage web = constraint.addPackage("com.xyz.endpoint");
        JavaPackage util = constraint.addPackage("com.xyz.helper");

        // Define allowed dependencies (layered architecture)
        // Persistence CAN depend on Util
        persistence.dependsUpon(util);
        // Web CAN depend on Util
        web.dependsUpon(util);
        web.dependsUpon(persistence);
        persistence.dependsUpon(web);
        // No cycles allowed between persistence and web
        // persistence should NOT depend on web (not declared)
        // web should NOT depend on persistence (not declared)

        // Re-analyze to ensure we have latest
        jdepend.analyze();

        // Verify that actual dependencies match the constraint
        boolean matches = jdepend.dependencyMatch(constraint);

        // Assert the architecture is followed
        assertTrue("Dependency mismatch: Architecture rules violated", matches);
    }

    @Test
    public void testNoCyclicDependencies() {
        // Convenience method to check for cycles
        Collection packages = jdepend.analyze();

        boolean hasCycles = false;
        for (Object pkg : packages) {
            JavaPackage javaPackage = (JavaPackage) pkg;
            if (javaPackage.containsCycle()) {
                System.err.println("Cycle detected in package: " + javaPackage.getName());
                hasCycles = true;
            }
        }

        assertFalse("Cyclic dependencies detected between packages", hasCycles);

    }

    @Test
    public void testDetailedDependencyAnalysis() {
        // Analyze all packages
        Collection packages = jdepend.analyze();

        for (Object pkg : packages) {
            JavaPackage javaPackage = (JavaPackage) pkg;

            System.out.println("Package: " + javaPackage.getName());
            System.out.println("  - Abstractness: " + javaPackage.abstractness());
            System.out.println("  - Instability: " + javaPackage.instability());
            System.out.println("  - Distance from main sequence: " + javaPackage.distance());

            // Check for unwanted dependencies
            if (javaPackage.getName().equals("com.xyz.persistence")) {
                for (Object dep : javaPackage.getEfferents()) {
                    JavaPackage dependency = (JavaPackage) dep;
                    // Persistence should NEVER depend on web
                    assertFalse("Persistence depends on web layer: " + dependency.getName(),
                            dependency.getName().contains("web"));
                }
            }
        }
    }

    @Test
    public void testEnforceLayeredArchitecture() {
        // More strict architecture test
        jdepend.analyze();

        JavaPackage persistence = getPackage(jdepend, "com.xyz.repo");
        JavaPackage web = getPackage(jdepend, "com.xyz.endpoint");
        JavaPackage util = getPackage(jdepend, "com.xyz.helper");

        // Check specific constraints
        assertFalse("Web should not depend on Persistence",
                dependsOn(web, persistence));
        assertFalse("Persistence should not depend on Web",
                dependsOn(persistence, web));
        assertTrue("Persistence must depend on Util",
                dependsOn(persistence, util));
        assertTrue("Web must depend on Util",
                dependsOn(web, util));
    }

    private JavaPackage getPackage(JDepend jdepend, String packageName) {
        Collection packages = jdepend.getPackages();
        for (Object pkg : packages) {
            JavaPackage javaPackage = (JavaPackage) pkg;
            if (javaPackage.getName().equals(packageName)) {
                return javaPackage;
            }
        }
        return null;
    }

    private boolean dependsOn(JavaPackage source, JavaPackage target) {
        if (source == null || target == null) return false;

        for (Object dep : source.getEfferents()) {
            JavaPackage dependency = (JavaPackage) dep;
            if (dependency.getName().equals(target.getName())) {
                return true;
            }
        }
        return false;
    }
}
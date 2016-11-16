/*
 * xnat-data-builder: org.nrg.xnat.plugins.XnatDataBuilderPlugin
 * XNAT http://www.xnat.org
 * Copyright (c) 2016, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */

package org.nrg.xnat.plugins

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.Task
import org.gradle.api.tasks.bundling.Jar
import org.gradle.api.tasks.compile.JavaCompile
import org.gradle.language.jvm.tasks.ProcessResources
import org.nrg.xdat.tasks.XdatDataBuilderBeanJarTask
import org.nrg.xdat.tasks.XdatDataBuilderGenerateSourceTask
import org.nrg.xnat.tasks.XnatPluginInfoTask

class XnatDataBuilderPlugin implements Plugin<Project> {
    void apply(Project project) {
        def final Task xnatDataBuilder = project.task('xnatDataBuilder', type: XdatDataBuilderGenerateSourceTask)

        // This will eventually kick off the source generation task to pre-populate any code dependencies required.
        project.afterEvaluate {
            project.logger.lifecycle "Completed evaluation of project ${project.name}."
        }

        // Set the primary compileJava task to depend on generate source.
        (project.tasks.find { def Task task -> task.name == "compileJava" } as JavaCompile).with {
            def JavaCompile compile ->
                dependsOn xnatDataBuilder
                source xnatDataBuilder.java
                doLast {
                    (project.task('xnatPluginInfo', type: XnatPluginInfoTask) as XnatPluginInfoTask).execute()
                }
        }

        (project.tasks.find { def Task task -> task.name == "jar" } as Jar).with { def Jar jar ->
            // Set the primary jar task to depend on bean jar task.
            jar.dependsOn project.task('xnatBeanJar', type: XdatDataBuilderBeanJarTask)

            // Add "-plugin" to the output jar name if it's not already there.
            jar.baseName = "${project.name}${project.name.endsWith("-plugin") ? "" : "-plugin"}"
        }
    }
}

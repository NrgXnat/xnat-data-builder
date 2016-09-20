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
import org.gradle.api.tasks.compile.JavaCompile
import org.nrg.xnat.tasks.XnatDataBuilderTask
import org.nrg.xnat.tasks.XnatPluginInfoTask

class XnatDataBuilderPlugin implements Plugin<Project> {
    void apply(Project project) {
        def Task xnatDataBuilder = project.task('xnatDataBuilder', type: XnatDataBuilderTask)
        def Task xnatPluginInfo = project.task('xnatPluginInfo', type: XnatPluginInfoTask)

        project.tasks.withType(JavaCompile) { def JavaCompile compile ->
            compile.dependsOn xnatDataBuilder
            compile.doLast {
                xnatPluginInfo.execute()
            }
        }
    }
}

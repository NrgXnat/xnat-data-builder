package org.nrg.xnat.plugins

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.Task
import org.gradle.api.tasks.compile.JavaCompile
import org.nrg.xnat.tasks.XnatDataBuilderTask

class XnatDataBuilderPlugin implements Plugin<Project> {
    void apply(Project project) {
        def Task xnatDataBuilder = project.task('xnatDataBuilder', type: XnatDataBuilderTask)
        project.tasks.withType(JavaCompile) { def JavaCompile task ->
            task.dependsOn xnatDataBuilder
        }
    }
}

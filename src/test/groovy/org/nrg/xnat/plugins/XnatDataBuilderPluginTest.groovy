package org.nrg.xnat.plugins

import org.junit.Test
import org.gradle.testfixtures.ProjectBuilder
import org.gradle.api.Project
import org.nrg.xnat.tasks.XnatDataBuilderTask

import static org.junit.Assert.*

class XnatDataBuilderPluginTest {
    @Test
    public void xnatDataBuilderPluginAddsXnatDataBuilderTaskToProject() {
        Project project = ProjectBuilder.builder().build()
        project.pluginManager.apply XnatDataBuilderPlugin

        assertTrue(project.tasks.xnatDataBuilder instanceof XnatDataBuilderTask)
    }
}

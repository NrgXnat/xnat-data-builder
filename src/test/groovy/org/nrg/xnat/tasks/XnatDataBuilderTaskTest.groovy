/*
 * xnat-data-builder: org.nrg.xnat.tasks.XnatDataBuilderTaskTest
 * XNAT http://www.xnat.org
 * Copyright (c) 2016, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */

package org.nrg.xnat.tasks

import org.junit.Test
import org.gradle.testfixtures.ProjectBuilder
import org.gradle.api.Project
import org.nrg.xnat.tasks.XnatDataBuilderTask

import static org.junit.Assert.*

class XnatDataBuilderTaskTest {
    @Test
    public void canAddTaskToProject() {
        Project project = ProjectBuilder.builder().build()
        def task = project.task('xnatDataBuilder', type: XnatDataBuilderTask)
        assertTrue(task instanceof XnatDataBuilderTask)
    }
}

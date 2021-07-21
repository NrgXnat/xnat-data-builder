package org.nrg.xnat.plugins

/**
 * Configuration for the plugin.
 */
class XnatDataBuilderExtension {
    static final String NAME = "xnatDataBuilderExtension"

    /** The version of XNAT dependencies to use. */
    // TODO: Figure out how to get this from the build instead of hard-coding it.
    String version = "1.8.3-SNAPSHOT"
}

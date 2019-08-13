package org.nrg.xnat.plugins;

/**
 * Configuration for the plugin.
 */
class XnatDataBuilderExtension {
    static final String NAME = "xnatDataBuilder"

    /** The version of XNAT dependencies to use. */
    // TODO: Figure out how to get this from the build instead of hard-coding it.
    String version = "1.7.5.4-SNAPSHOT"
}

/*
 * Copyright 2021 - 2026 Volker Berlin (i-net software)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package de.inetsoftware.jwebassembly.api.sun.security.util;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement methods for the class sun.security.util.Debug.
 * 
 * @author Volker Berlin
 */
class ReplacementForDebug {

    /**
     * Replacement for static code.
     */
    @Replace( "sun/security/util/Debug.<clinit>()V" )
    private static void init() {
        // nothing
    }

    /**
     * Replacement for {@link System#exit(int)}
     */
    @Replace( "sun/security/util/Debug.Help()V" )
    public static void Help() {
        // nothing
    }

    /**
     * Replacement for the details like thread, caller and timestamp in newer Java versions. The original needs a
     * StackWalker and the date formatter.
     */
    @Replace( "sun/security/util/Debug.extraInfo()Ljava/lang/String;" )
    private static String extraInfo( Object THIS ) {
        return "";
    }
}

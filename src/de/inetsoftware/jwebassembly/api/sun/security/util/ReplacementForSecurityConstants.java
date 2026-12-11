/*
 * Copyright 2026 Volker Berlin (i-net software)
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
 * Replacement methods for the class sun.security.util.SecurityConstants.
 * <p>
 * The constants are only used for permission checks if a SecurityManager is installed. There is never a SecurityManager
 * in WebAssembly. But a simple field access, for example in the constructor of java.lang.Thread, pulls in the static
 * code. It creates a SocketPermission and with it String.toLowerCase(Locale), Character.toChars() and String.format()
 * with Formatter, regex, Locale provider and calendar. These are thousands of functions. The fields stay null.
 *
 * @author Volker Berlin
 */
class ReplacementForSecurityConstants {

    /**
     * Replacement for static code.
     */
    @Replace( "sun/security/util/SecurityConstants.<clinit>()V" )
    private static void init() {
        // nothing
    }
}

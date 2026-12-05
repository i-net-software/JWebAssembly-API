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
package de.inetsoftware.jwebassembly.api.sun.security.x509;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement for sun.security.x509.X500Name. The static initializer gets the constructor and a field of
 * javax.security.auth.x500.X500Principal via reflection. Reflection is not supported in WebAssembly. Because all static
 * initializer run in the start function, this would break every module which use for example java.security. The
 * conversion between X500Name and X500Principal is not supported.
 *
 * @author Volker Berlin
 */
class ReplacementForX500Name {

    /**
     * Replacement for the PrivilegedExceptionAction in the static initializer.
     *
     * @param this_
     *            the action
     * @return the constructor and field, both null
     */
    @Replace( "sun/security/x509/X500Name$1.run()[Ljava/lang/Object;" )
    private static Object[] run( Object this_ ) {
        return new Object[2];
    }
}

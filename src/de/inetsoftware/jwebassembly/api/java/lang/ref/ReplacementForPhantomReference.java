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
package de.inetsoftware.jwebassembly.api.java.lang.ref;

import de.inetsoftware.jwebassembly.api.annotation.Partial;

/**
 * Replacement methods for the class java.lang.ref.PhantomReference.
 *
 * @author Volker Berlin
 */
@Partial( value = "java/lang/ref/PhantomReference", minVersion = 16 )
class ReplacementForPhantomReference extends ReplacementForReference {

    /**
     * Replacement for the native method.
     */
    private boolean refersTo0( Object o ) {
        return referent == o;
    }

    /**
     * Replacement for the native method in Java 25.
     */
    private void clear0() {
        referent = null;
    }
}

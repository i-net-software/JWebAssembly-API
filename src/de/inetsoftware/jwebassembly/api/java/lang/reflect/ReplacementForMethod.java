/*
 * Copyright 2023 - 2026 Volker Berlin (i-net software)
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
package de.inetsoftware.jwebassembly.api.java.lang.reflect;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement methods for the class java.lang.reflect.Method.
 * 
 * @author Volker Berlin
 */
class ReplacementForMethod {

    /**
     * Replacement for acquireMethodAccessor().
     */
    @Replace( "java/lang/reflect/Constructor.acquireConstructorAccessor()Ljdk/internal/reflect/ConstructorAccessor;" )
    private Object acquireMethodAccessor() {
        throw new UnsupportedOperationException();
    }

    /**
     * Replacement for acquireConstructorAccessor() in Java 8.
     */
    @Replace( "java/lang/reflect/Constructor.acquireConstructorAccessor()Lsun/reflect/ConstructorAccessor;" )
    private Object acquireConstructorAccessor8() {
        throw new UnsupportedOperationException();
    }
}

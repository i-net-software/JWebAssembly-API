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
package de.inetsoftware.jwebassembly.api.jdk.internal.vm;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement methods for the class jdk.internal.vm.ScopedValueContainer in Java 25. It is used from
 * java.lang.ScopedValue.
 *
 * @author Volker Berlin
 */
class ReplacementForScopedValueContainer {

    /**
     * Replacement for throwIfFailed(). The original use Unsafe.throwException(). There is only one thread, that the scope
     * is ever on the top.
     *
     * @param ex
     *            the exception of the operation or null
     * @param atTop
     *            true, if the scope was on the top of the stack
     */
    @Replace( "jdk/internal/vm/ScopedValueContainer.throwIfFailed(Ljava/lang/Throwable;Z)V" )
    private static void throwIfFailed( Throwable ex, boolean atTop ) {
        if( ex != null ) {
            ReplacementForScopedValueContainer.<RuntimeException> throwUnchecked( ex );
        }
    }

    /**
     * Throw any exception without declaring it.
     *
     * @param <E>
     *            the type of the exception for the compiler
     * @param ex
     *            the exception
     * @throws E
     *             ever
     */
    @SuppressWarnings( "unchecked" )
    private static <E extends Throwable> void throwUnchecked( Throwable ex ) throws E {
        throw (E)ex;
    }
}

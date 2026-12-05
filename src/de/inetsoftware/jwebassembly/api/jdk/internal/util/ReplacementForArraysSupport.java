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
package de.inetsoftware.jwebassembly.api.jdk.internal.util;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement methods for the class jdk.internal.util.ArraysSupport of Java 9 and higher.
 *
 * @author Volker Berlin
 */
public class ReplacementForArraysSupport {

    /**
     * Replacement for vectorizedMismatch(). The original reads 8 bytes at once with Unsafe.getLongUnaligned() from any
     * array type. This is not possible with WebAssembly arrays. We check nothing and return the bitwise complement of
     * the number of remaining elements. Then the caller compare all elements in its tail loop.
     *
     * @param a
     *            the first array
     * @param aOffset
     *            the offset in bytes of the first array
     * @param b
     *            the second array
     * @param bOffset
     *            the offset in bytes of the second array
     * @param length
     *            the number of array elements to test
     * @param log2ArrayIndexScale
     *            log2 of the array index scale
     * @return the bitwise complement of the number of remaining pairs of elements
     */
    @Replace( "jdk/internal/util/ArraysSupport.vectorizedMismatch(Ljava/lang/Object;JLjava/lang/Object;JII)I" )
    static int vectorizedMismatch( Object a, long aOffset, Object b, long bOffset, int length, int log2ArrayIndexScale ) {
        return ~length;
    }
}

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
package de.inetsoftware.jwebassembly.api.java.lang;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement methods for the class java.lang.StringConcatHelper.
 * 
 * @author Volker Berlin
 */
class ReplacementForStringConcatHelper {

    /**
     * Replacement for {@link StringConcatHelper.newArray(long)}. The original use Unsafe.allocateUninitializedArray(),
     * an uninitialized array does not exist in WebAssembly.
     * 
     * @param indexCoder
     *            the length in the lower 32 bits and the coder in the upper 32 bits
     */
    @Replace( "java/lang/StringConcatHelper.newArray(J)[B" )
    static byte[] newArray( long indexCoder ) {
        byte coder = (byte)(indexCoder >> 32);
        int index = ((int)indexCoder) << coder;
        if( index < 0 ) {
            throw new OutOfMemoryError( "Overflow: String length out of range" );
        }
        return new byte[index];
    }

    /**
     * Replacement for {@link StringConcatHelper.newArray(int)} in Java 25.
     *
     * @param length
     *            the length in bytes
     */
    @Replace( "java/lang/StringConcatHelper.newArray(I)[B" )
    static byte[] newArray( int length ) {
        if( length < 0 ) {
            throw new OutOfMemoryError( "Overflow: String length out of range" );
        }
        return new byte[length];
    }
}

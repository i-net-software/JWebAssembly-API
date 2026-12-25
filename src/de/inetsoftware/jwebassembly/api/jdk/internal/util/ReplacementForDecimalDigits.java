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
 * Replacement methods for the class jdk.internal.util.DecimalDigits in Java 25. It is used to convert numbers to strings.
 * The original writes the characters with Unsafe into the byte[].
 *
 * @author Volker Berlin
 */
class ReplacementForDecimalDigits {

    /**
     * Replacement for DecimalDigits.uncheckedPutCharLatin1(byte[],int,int)
     *
     * @param buf
     *            the target
     * @param charPos
     *            the index of the character
     * @param c
     *            the character
     */
    @Replace( "jdk/internal/util/DecimalDigits.uncheckedPutCharLatin1([BII)V" )
    private static void uncheckedPutCharLatin1( byte[] buf, int charPos, int c ) {
        buf[charPos] = (byte)c;
    }

    /**
     * Replacement for DecimalDigits.uncheckedPutCharUTF16(byte[],int,int). The byte order is little endian like in
     * StringUTF16.
     *
     * @param buf
     *            the target
     * @param charPos
     *            the index of the character
     * @param c
     *            the character
     */
    @Replace( "jdk/internal/util/DecimalDigits.uncheckedPutCharUTF16([BII)V" )
    private static void uncheckedPutCharUTF16( byte[] buf, int charPos, int c ) {
        int idx = charPos << 1;
        buf[idx] = (byte)c;
        buf[idx + 1] = (byte)(c >> 8);
    }
}

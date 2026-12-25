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
 * Replacement methods for the class java.lang.Integer.
 *
 * @author Volker Berlin
 */
class ReplacementForInteger {

    /**
     * Replacement for parseInt(String,int) in Java 22 and higher. The original use String.format() for the error messages.
     * It is called from the static code of the IntegerCache. This pulls the Formatter with BigDecimal, ForkJoinPool, regular
     * expressions, calendars and many more into every module.
     *
     * @param s
     *            the string to parse
     * @param radix
     *            the radix
     * @return the value
     */
    @Replace( value = "java/lang/Integer.parseInt(Ljava/lang/String;I)I", minVersion = 22 )
    static int parseInt( String s, int radix ) {
        return (int)ReplacementForLong.parse( s, radix, Integer.MIN_VALUE );
    }
}

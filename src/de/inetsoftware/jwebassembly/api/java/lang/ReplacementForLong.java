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
 * Replacement methods for the class java.lang.Long.
 *
 * @author Volker Berlin
 */
class ReplacementForLong {

    /**
     * Replacement for parseLong(String,int) in Java 22 and higher. The original use String.format() for the error messages.
     * See {@link ReplacementForInteger#parseInt(String, int)}.
     *
     * @param s
     *            the string to parse
     * @param radix
     *            the radix
     * @return the value
     */
    @Replace( value = "java/lang/Long.parseLong(Ljava/lang/String;I)J", minVersion = 22 )
    static long parseLong( String s, int radix ) {
        return parse( s, radix, Long.MIN_VALUE );
    }

    /**
     * Parse a signed number.
     *
     * @param s
     *            the string to parse
     * @param radix
     *            the radix
     * @param min
     *            the smallest value of the number type
     * @return the value
     */
    static long parse( String s, int radix, long min ) {
        if( s == null ) {
            throw new NumberFormatException( "Cannot parse null string" );
        }
        if( radix < Character.MIN_RADIX ) {
            throw new NumberFormatException( "radix " + radix + " less than Character.MIN_RADIX" );
        }
        if( radix > Character.MAX_RADIX ) {
            throw new NumberFormatException( "radix " + radix + " greater than Character.MAX_RADIX" );
        }

        int length = s.length();
        int i = 0;
        boolean negative = false;
        if( length > 0 ) {
            char sign = s.charAt( 0 );
            negative = sign == '-';
            if( negative || sign == '+' ) {
                i++;
            }
        }
        if( i < length ) {
            // the value is calculated negative because the negative range is larger
            long limit = negative ? min : min + 1;
            long multLimit = limit / radix;
            long result = 0;
            do {
                int digit = Character.digit( s.charAt( i++ ), radix );
                if( digit < 0 || result < multLimit ) {
                    break;
                }
                result *= radix;
                if( result < limit + digit ) {
                    break;
                }
                result -= digit;
                if( i == length ) {
                    return negative ? result : -result;
                }
            } while( true );
        }
        String msg = "For input string: \"" + s + '"';
        throw new NumberFormatException( radix == 10 ? msg : msg + " under radix " + radix );
    }
}

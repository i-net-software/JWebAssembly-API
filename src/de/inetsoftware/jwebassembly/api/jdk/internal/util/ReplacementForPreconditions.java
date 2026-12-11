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

import java.util.List;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement methods for the class jdk.internal.util.Preconditions of Java 9 and higher.
 *
 * @author Volker Berlin
 */
class ReplacementForPreconditions {

    /**
     * Replacement for outOfBoundsMessage(). The original creates the message of an IndexOutOfBoundsException with
     * String.format(). Because many index checks of the JDK (Objects.checkIndex(), Objects.checkFromIndexSize(), ...)
     * end here, this pulls java.util.Formatter with regex, Locale, Calendar and much more into nearly every module.
     * These are thousands of functions. We create the same messages with a simple string concatenation.
     *
     * @param checkKind
     *            the kind of check, can be null
     * @param args
     *            the values of the failed check
     * @return the message
     */
    @Replace( "jdk/internal/util/Preconditions.outOfBoundsMessage(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;" )
    private static String outOfBoundsMessage( String checkKind, List<?> args ) {
        if( checkKind == null ) {
            return "Range check failed: " + args;
        }
        int size = args.size();
        if( size == 2 && "checkIndex".equals( checkKind ) ) {
            return "Index " + args.get( 0 ) + " out of bounds for length " + args.get( 1 );
        }
        if( size == 3 && "checkFromToIndex".equals( checkKind ) ) {
            return "Range [" + args.get( 0 ) + ", " + args.get( 1 ) + ") out of bounds for length " + args.get( 2 );
        }
        if( size == 3 && "checkFromIndexSize".equals( checkKind ) ) {
            return "Range [" + args.get( 0 ) + ", " + args.get( 0 ) + " + " + args.get( 1 ) + ") out of bounds for length " + args.get( 2 );
        }
        return "Range check failed: " + checkKind + " " + args;
    }
}

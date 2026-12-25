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
package de.inetsoftware.jwebassembly.api.jdk.internal.access;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement methods for the class jdk.internal.access.SharedSecrets.
 *
 * @author Volker Berlin
 */
class ReplacementForSharedSecrets {

    /**
     * Replacement for getJavaLangAccess(). In a Java VM the instance is set on starting of the VM. Since Java 17 it is
     * used from many classes like StringJoiner or the charsets.
     */
    @Replace( value = "jdk/internal/access/SharedSecrets.getJavaLangAccess()Ljdk/internal/access/JavaLangAccess;", minVersion = 17, maxVersion = 23 )
    static ReplacementForJavaLangAccess getJavaLangAccess() {
        return new ReplacementForJavaLangAccess();
    }

    /**
     * Replacement for getJavaLangAccess() in Java 24 and higher.
     */
    @Replace( value = "jdk/internal/access/SharedSecrets.getJavaLangAccess()Ljdk/internal/access/JavaLangAccess;", minVersion = 24 )
    static ReplacementForJavaLangAccess24 getJavaLangAccess24() {
        return new ReplacementForJavaLangAccess24();
    }

    /**
     * Replacement for getJavaUtilCollectionAccess(). The original use Class.forName() to initialize it. It is used from
     * Stream.toList().
     */
    @Replace( value = "jdk/internal/access/SharedSecrets.getJavaUtilCollectionAccess()Ljdk/internal/access/JavaUtilCollectionAccess;", minVersion = 17 )
    static ReplacementForJavaUtilCollectionAccess getJavaUtilCollectionAccess() {
        return new ReplacementForJavaUtilCollectionAccess();
    }

    /**
     * Replacement for getJavaUtilConcurrentTLRAccess(). The original use Class.forName() to initialize it. It is used from
     * Striped64 which is the base of LongAdder.
     */
    @Replace( value = "jdk/internal/access/SharedSecrets.getJavaUtilConcurrentTLRAccess()Ljdk/internal/access/JavaUtilConcurrentTLRAccess;", minVersion = 25 )
    static ReplacementForJavaUtilConcurrentTLRAccess getJavaUtilConcurrentTLRAccess() {
        return new ReplacementForJavaUtilConcurrentTLRAccess();
    }
}

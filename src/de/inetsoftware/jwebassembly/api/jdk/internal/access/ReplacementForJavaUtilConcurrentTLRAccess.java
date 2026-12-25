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

import de.inetsoftware.jwebassembly.api.annotation.Partial;

/**
 * Placeholder for the implementation of jdk.internal.access.JavaUtilConcurrentTLRAccess which is an anonymous class in
 * java.util.concurrent.ThreadLocalRandom. This class is needed to create an instance.
 *
 * @author Volker Berlin
 */
@Partial( value = "java/util/concurrent/ThreadLocalRandom$Access$1", minVersion = 25 )
class ReplacementForJavaUtilConcurrentTLRAccess {
    // nothing, use the methods of the original
}

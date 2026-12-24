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
package de.inetsoftware.jwebassembly.api.java.util.concurrent;

import java.security.AccessControlContext;
import java.security.Permission;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement methods for the class java.util.concurrent.ForkJoinPool.
 *
 * @author Volker Berlin
 */
class ReplacementForForkJoinPool {

    /**
     * There is no security check in WASM. The context is ignored from the replacement of AccessController.
     */
    @Replace( "java/util/concurrent/ForkJoinPool.contextWithPermissions([Ljava/security/Permission;)Ljava/security/AccessControlContext;" )
    static AccessControlContext contextWithPermissions( Permission... perms ) {
        return null;
    }
}

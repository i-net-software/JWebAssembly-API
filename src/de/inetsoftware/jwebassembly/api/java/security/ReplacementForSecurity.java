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
package de.inetsoftware.jwebassembly.api.java.security;

import java.util.Properties;

import de.inetsoftware.jwebassembly.api.annotation.Partial;
import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement methods for the class java.security.Security.
 *
 * @author Volker Berlin
 */
@Partial( "java/security/Security" )
class ReplacementForSecurity {

    private static Properties props;

    /**
     * Replacement for initialize(). The original reads the file "java.security" from the Java home. There is no file
     * system in WebAssembly. Because all static initializer run in the start function, this would break every module
     * which use for example java.net.InetAddress. There are no security properties.
     */
    @Replace( "java/security/Security.initialize()V" )
    private static void initialize() {
        props = new Properties();
    }
}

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

import java.util.Properties;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement methods for the class jdk.internal.util.StaticProperty of Java 11 and higher.
 *
 * @author Volker Berlin
 */
class ReplacementForStaticProperty {

    /**
     * Replacement for initProperty(String). The original throws an InternalError if the system property is not set.
     * In WebAssembly there are no properties like "java.home" or "user.dir".
     *
     * @param key
     *            the property name
     * @return the value or an empty string
     */
    @Replace( "jdk/internal/util/StaticProperty.initProperty(Ljava/lang/String;)Ljava/lang/String;" )
    private static String initProperty( String key ) {
        String value = System.getProperty( key );
        return value == null ? "" : value;
    }

    /**
     * Replacement for getProperty(Properties,String) in newer Java versions. It is the successor of initProperty(String).
     *
     * @param props
     *            the system properties
     * @param key
     *            the property name
     * @return the value or an empty string
     */
    @Replace( "jdk/internal/util/StaticProperty.getProperty(Ljava/util/Properties;Ljava/lang/String;)Ljava/lang/String;" )
    private static String getProperty( Properties props, String key ) {
        String value = props.getProperty( key );
        return value == null ? "" : value;
    }
}

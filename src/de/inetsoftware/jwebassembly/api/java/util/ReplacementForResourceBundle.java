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
package de.inetsoftware.jwebassembly.api.java.util;

import java.util.Locale;
import java.util.ResourceBundle;

import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement methods for the class java.util.ResourceBundle and its inner classes.
 *
 * @author Volker Berlin
 */
class ReplacementForResourceBundle {

    /**
     * Replacement for needsReload(). A resource can not change at runtime. The original code checks the time stamp of
     * the file or of the entry in the jar file.
     */
    @Replace( "java/util/ResourceBundle$Control.needsReload(Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;Ljava/lang/ClassLoader;Ljava/util/ResourceBundle;J)Z" )
    private boolean needsReload( String baseName, Locale locale, String format, ClassLoader loader, ResourceBundle bundle, long loadTime ) {
        return false;
    }

    /**
     * Replacement for static code in Java 8. There is no extension class loader. The original code dereferences the system
     * class loader which is null.
     */
    @Replace( "java/util/ResourceBundle$RBClassLoader.<clinit>()V" )
    private static void initRBClassLoader() {
        // nothing
    }
}

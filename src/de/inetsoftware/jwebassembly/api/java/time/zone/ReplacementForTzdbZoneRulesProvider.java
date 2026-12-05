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
package de.inetsoftware.jwebassembly.api.java.time.zone;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import de.inetsoftware.jwebassembly.api.annotation.Partial;
import de.inetsoftware.jwebassembly.api.annotation.Replace;

/**
 * Replacement for java.time.zone.TzdbZoneRulesProvider. The original constructor loads the time zone database
 * "lib/tzdb.dat" from the Java home. There is no file system in WebAssembly. Because all static initializer run in the
 * start function, this would break every module which use for example java.time.ZoneId. The provider has no region
 * ids. Only zone offsets like "Z" or "+01:00" are supported.
 *
 * @author Volker Berlin
 */
@Partial( "java/time/zone/TzdbZoneRulesProvider" )
class ReplacementForTzdbZoneRulesProvider {

    private List<String>        regionIds;

    private String              versionId;

    private Map<String, Object> regionToRules;

    /**
     * Replacement of the constructor. Load nothing.
     */
    @Replace( "java/time/zone/TzdbZoneRulesProvider.<init>()V" )
    ReplacementForTzdbZoneRulesProvider() {
        regionIds = new ArrayList<>();
        versionId = "";
        regionToRules = new ConcurrentHashMap<>();
    }
}

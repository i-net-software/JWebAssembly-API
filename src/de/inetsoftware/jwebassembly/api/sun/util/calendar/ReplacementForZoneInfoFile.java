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
package de.inetsoftware.jwebassembly.api.sun.util.calendar;

import java.util.Collections;
import java.util.Map;
import java.util.stream.Stream;

import de.inetsoftware.jwebassembly.api.annotation.Replace;
import sun.util.calendar.ZoneInfo;

/**
 * Replacement methods for the class sun.util.calendar.ZoneInfoFile. The original loads the time zone database
 * "lib/tzdb.dat" from the Java home in the static initializer. This is not possible in WebAssembly. Because all static
 * initializer run in the start function, this would break every module which use for example java.util.TimeZone or a
 * calendar. Only the time zones GMT and UTC and custom ids like "GMT+01:00" are supported.
 *
 * @author Volker Berlin
 */
class ReplacementForZoneInfoFile {

    /**
     * Replacement for the static initializer. Load no data.
     */
    @Replace( "sun/util/calendar/ZoneInfoFile.<clinit>()V" )
    private static void init() {
        // nothing
    }

    /**
     * Replacement for getZoneInfo(String) without the time zone database.
     *
     * @param zoneId
     *            the time zone id
     * @return the time zone for GMT and UTC, else null like for an unknown id
     */
    @Replace( "sun/util/calendar/ZoneInfoFile.getZoneInfo(Ljava/lang/String;)Lsun/util/calendar/ZoneInfo;" )
    private static ZoneInfo getZoneInfo( String zoneId ) {
        if( "GMT".equals( zoneId ) || "UTC".equals( zoneId ) ) {
            return new ZoneInfo( zoneId, 0 );
        }
        return null;
    }

    /**
     * Replacement for getZoneIds() without the time zone database.
     *
     * @return the supported ids
     */
    @Replace( "sun/util/calendar/ZoneInfoFile.getZoneIds()[Ljava/lang/String;" )
    private static String[] getZoneIds() {
        return new String[] { "GMT", "UTC" };
    }

    /**
     * Replacement for getZoneIds(int) without the time zone database.
     *
     * @param rawOffset
     *            the GMT offset in milliseconds
     * @return the supported ids with the offset
     */
    @Replace( "sun/util/calendar/ZoneInfoFile.getZoneIds(I)[Ljava/lang/String;" )
    private static String[] getZoneIds( int rawOffset ) {
        return rawOffset == 0 ? getZoneIds() : new String[0];
    }

    /**
     * Replacement for zoneIds() in Java 25 without the time zone database.
     *
     * @return the supported ids
     */
    @Replace( "sun/util/calendar/ZoneInfoFile.zoneIds()Ljava/util/stream/Stream;" )
    private static Stream<String> zoneIds() {
        return Stream.of( getZoneIds() );
    }

    /**
     * Replacement for zoneIds(int) in Java 25 without the time zone database.
     *
     * @param rawOffset
     *            the GMT offset in milliseconds
     * @return the supported ids with the offset
     */
    @Replace( "sun/util/calendar/ZoneInfoFile.zoneIds(I)Ljava/util/stream/Stream;" )
    private static Stream<String> zoneIds( int rawOffset ) {
        return Stream.of( getZoneIds( rawOffset ) );
    }

    /**
     * Replacement for getAliasMap() without the time zone database.
     *
     * @return an empty map
     */
    @Replace( "sun/util/calendar/ZoneInfoFile.getAliasMap()Ljava/util/Map;" )
    private static Map<String, String> getAliasMap() {
        return Collections.emptyMap();
    }
}
